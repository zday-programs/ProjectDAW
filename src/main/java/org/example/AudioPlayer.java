
package org.example;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class AudioPlayer {

    private Clip clip;

    // Load a WAV audio file
    public void loadAudio(File file)
            throws IOException, UnsupportedAudioFileException,
            LineUnavailableException {

        // Close any previously loaded audio
        close();

        try (AudioInputStream audioStream =
                     AudioSystem.getAudioInputStream(file)) {

            clip = AudioSystem.getClip();
            clip.open(audioStream);
        }
    }

    // Play the audio from the beginning
    public void play() {
        if (clip != null) {
            clip.stop();
            clip.setFramePosition(0);
            clip.start();
        }
    }

    // Stop audio playback
    public void stop() {
        if (clip != null) {
            clip.stop();
            clip.setFramePosition(0);
        }
    }

    // Close the audio resource
    public void close() {
        if (clip != null) {
            clip.close();
            clip = null;
        }
    }
}
