
package org.example;

import javafx.application.Platform;
import javax.sound.sampled.*;
import java.io.*;
import java.util.function.Consumer;

public class AudioRecorder {

    private TargetDataLine microphone;
    private volatile boolean recording = false;

    public void startRecording(
            Consumer<File> onFinished,
            Consumer<Exception> onError) throws LineUnavailableException {

        if (recording) {
            return;
        }

        // Audio format: 44.1 kHz, 16-bit, mono
        AudioFormat format = new AudioFormat(
                44100, 16, 1, true, false
        );

        DataLine.Info info = new DataLine.Info(
                TargetDataLine.class, format
        );

        microphone = (TargetDataLine) AudioSystem.getLine(info);
        microphone.open(format);
        microphone.start();
        recording = true;

        // Record on a separate thread
        Thread thread = new Thread(() -> {

            ByteArrayOutputStream output =
                    new ByteArrayOutputStream();

            byte[] buffer = new byte[4096];

            try {
                while (recording) {
                    int count = microphone.read(
                            buffer, 0, buffer.length
                    );

                    if (count > 0) {
                        output.write(buffer, 0, count);
                    }
                }

                byte[] audioData = output.toByteArray();

                if (audioData.length == 0) {
                    throw new IOException("No audio was recorded.");
                }

                ByteArrayInputStream input =
                        new ByteArrayInputStream(audioData);

                AudioInputStream audioStream =
                        new AudioInputStream(
                                input,
                                format,
                                audioData.length / format.getFrameSize()
                        );

                // Temporary WAV for immediate playback
                File file = File.createTempFile(
                        "projectdaw_", ".wav"
                );
                file.deleteOnExit();

                try (audioStream) {
                    AudioSystem.write(
                            audioStream,
                            AudioFileFormat.Type.WAVE,
                            file
                    );
                }

                Platform.runLater(() -> onFinished.accept(file));

            } catch (Exception e) {
                Platform.runLater(() -> onError.accept(e));

            } finally {
                recording = false;

                if (microphone != null && microphone.isOpen()) {
                    microphone.close();
                }
            }

        }, "Audio Recording Thread");

        thread.setDaemon(true);
        thread.start();
    }

    public void stopRecording() {
        if (recording) {
            recording = false;
            microphone.stop();
            microphone.close();
        }
    }
}
