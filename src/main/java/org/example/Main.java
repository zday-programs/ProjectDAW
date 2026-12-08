
package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class Main extends Application {

    private final AudioPlayer audioPlayer = new AudioPlayer();
    private final AudioRecorder audioRecorder = new AudioRecorder();

    private File currentAudioFile;
    private boolean isRecording = false;

    @Override
    public void start(Stage primaryStage) {

        // Application header
        Label title = new Label("PROJECT DAW");
        title.setStyle(
                "-fx-font-size: 28px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: white;"
        );

        Label subtitle = new Label(
                "Version 0.1 | Single Track Audio Recorder"
        );
        subtitle.setStyle(
                "-fx-font-size: 13px;" +
                        "-fx-text-fill: #aab4c4;"
        );

        VBox header = new VBox(5, title, subtitle);
        header.setPadding(new Insets(20));
        header.setStyle(
                "-fx-background-color: #202734;"
        );

        // Track workspace
        Label trackTitle = new Label("TRACK 01");
        trackTitle.setStyle(
                "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #8bbaff;"
        );

        Label trackLabel = new Label("No Audio Loaded");
        trackLabel.setStyle(
                "-fx-font-size: 18px;" +
                        "-fx-text-fill: white;"
        );

        Label statusLabel = new Label("Ready");
        statusLabel.setStyle(
                "-fx-font-size: 14px;" +
                        "-fx-text-fill: #9ca3af;"
        );

        VBox trackArea = new VBox(
                15, trackTitle, trackLabel, statusLabel
        );
        trackArea.setPadding(new Insets(25));
        trackArea.setStyle(
                "-fx-background-color: #303847;" +
                        "-fx-background-radius: 10;"
        );

        // Transport buttons
        Button openButton = new Button("Open WAV");
        Button saveButton = new Button("Save WAV");
        Button playButton = new Button("Play");
        Button stopButton = new Button("Stop");
        Button recordButton = new Button("Record");

        styleButton(openButton, "#48566c");
        styleButton(saveButton, "#48566c");
        styleButton(playButton, "#217b55");
        styleButton(stopButton, "#4b5563");
        styleButton(recordButton, "#a03944");

        playButton.setDisable(true);
        saveButton.setDisable(true);

        // Open WAV
        openButton.setOnAction(event -> {

            FileChooser chooser = new FileChooser();
            chooser.setTitle("Open WAV File");
            chooser.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter(
                            "WAV Files", "*.wav"
                    )
            );

            File file = chooser.showOpenDialog(primaryStage);

            if (file != null) {
                try {
                    audioPlayer.loadAudio(file);
                    currentAudioFile = file;

                    trackLabel.setText(file.getName());
                    setStatus(statusLabel, "Audio Loaded",
                            "#8bbaff");

                    playButton.setDisable(false);
                    saveButton.setDisable(false);

                } catch (Exception e) {
                    currentAudioFile = null;
                    trackLabel.setText("Unable to load audio");
                    setStatus(statusLabel, "Error: " +
                            e.getMessage(), "#ff7777");
                    playButton.setDisable(true);
                    saveButton.setDisable(true);
                    e.printStackTrace();
                }
            }
        });

        // Play audio
        playButton.setOnAction(event -> {
            audioPlayer.play();
            setStatus(statusLabel, "Playing Audio",
                    "#68d9a0");
        });

        // Record audio
        recordButton.setOnAction(event -> {

            try {
                audioPlayer.stop();
                currentAudioFile = null;
                audioPlayer.close();

                audioRecorder.startRecording(
                        file -> {
                            isRecording = false;

                            try {
                                audioPlayer.loadAudio(file);
                                currentAudioFile = file;

                                trackLabel.setText(
                                        "Track 01 - Recorded Audio"
                                );
                                setStatus(statusLabel,
                                        "Recording Complete",
                                        "#68d9a0");

                                playButton.setDisable(false);
                                saveButton.setDisable(false);

                            } catch (Exception e) {
                                trackLabel.setText(
                                        "Recording Load Error"
                                );
                                setStatus(statusLabel,
                                        "Error: " + e.getMessage(),
                                        "#ff7777");

                                playButton.setDisable(true);
                                saveButton.setDisable(
                                        currentAudioFile == null
                                );
                                e.printStackTrace();
                            }

                            openButton.setDisable(false);
                            recordButton.setDisable(false);
                        },

                        error -> {
                            isRecording = false;

                            setStatus(statusLabel,
                                    "Recording Error: " +
                                            error.getMessage(),
                                    "#ff7777");

                            openButton.setDisable(false);
                            recordButton.setDisable(false);
                            saveButton.setDisable(
                                    currentAudioFile == null
                            );
                            playButton.setDisable(
                                    currentAudioFile == null
                            );

                            error.printStackTrace();
                        }
                );

                isRecording = true;

                trackLabel.setText("Track 01 - Recording...");
                setStatus(statusLabel, "RECORDING",
                        "#ff6666");

                openButton.setDisable(true);
                playButton.setDisable(true);
                saveButton.setDisable(true);
                recordButton.setDisable(true);

            } catch (Exception e) {
                setStatus(statusLabel,
                        "Microphone Error: " + e.getMessage(),
                        "#ff7777");
                e.printStackTrace();
            }
        });

        // Stop recording or playback
        stopButton.setOnAction(event -> {

            if (isRecording) {
                isRecording = false;
                setStatus(statusLabel,
                        "Finishing Recording...",
                        "#ffcc66");
                audioRecorder.stopRecording();

            } else {
                audioPlayer.stop();

                if (!recordButton.isDisabled()) {
                    setStatus(statusLabel, "Stopped",
                            "#aab4c4");
                }
            }
        });

        // Save WAV
        saveButton.setOnAction(event -> {

            if (currentAudioFile == null) {
                setStatus(statusLabel, "No Audio to Save",
                        "#ff7777");
                return;
            }

            FileChooser chooser = new FileChooser();
            chooser.setTitle("Save WAV File");
            chooser.setInitialFileName("MyRecording.wav");

            chooser.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter(
                            "WAV Files", "*.wav"
                    )
            );

            File saveFile = chooser.showSaveDialog(primaryStage);

            if (saveFile != null) {
                try {
                    if (!saveFile.getName().toLowerCase()
                            .endsWith(".wav")) {
                        saveFile = new File(
                                saveFile.getParentFile(),
                                saveFile.getName() + ".wav"
                        );
                    }

                    if (!currentAudioFile.toPath()
                            .toAbsolutePath().normalize()
                            .equals(saveFile.toPath()
                                    .toAbsolutePath().normalize())) {

                        Files.copy(
                                currentAudioFile.toPath(),
                                saveFile.toPath(),
                                StandardCopyOption.REPLACE_EXISTING
                        );
                    }

                    trackLabel.setText(saveFile.getName());
                    setStatus(statusLabel,
                            "Audio Saved Successfully!",
                            "#68d9a0");

                } catch (IOException e) {
                    setStatus(statusLabel,
                            "Save Error: " + e.getMessage(),
                            "#ff7777");
                    e.printStackTrace();
                }
            }
        });

        // Transport panel
        HBox transportBar = new HBox(
                12, openButton, saveButton,
                playButton, stopButton, recordButton
        );
        transportBar.setAlignment(Pos.CENTER);
        transportBar.setPadding(new Insets(20));
        transportBar.setStyle(
                "-fx-background-color: #202734;" +
                        "-fx-background-radius: 10;"
        );

        // Main layout
        BorderPane root = new BorderPane();
        root.setTop(header);
        root.setCenter(trackArea);
        root.setBottom(transportBar);

        BorderPane.setMargin(
                trackArea, new Insets(20)
        );
        BorderPane.setMargin(
                transportBar, new Insets(0, 20, 20, 20)
        );

        root.setStyle(
                "-fx-background-color: #171b24;"
        );

        Scene scene = new Scene(root, 1000, 600);

        primaryStage.setTitle("Project DAW - V0.1");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // Apply consistent button styling
    private void styleButton(Button button, String color) {
        button.setStyle(
                "-fx-background-color: " + color + ";" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-padding: 12px 20px;" +
                        "-fx-background-radius: 6;" +
                        "-fx-cursor: hand;"
        );
    }

    // Update application status
    private void setStatus(
            Label label, String message, String color) {

        label.setText(message);
        label.setStyle(
                "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: " + color + ";"
        );
    }

    @Override
    public void stop() {
        audioRecorder.stopRecording();
        audioPlayer.close();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
