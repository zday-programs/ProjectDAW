# Project DAW - Version 0.1

## Overview

Project DAW is a basic Digital Audio Workstation developed using Java and JavaFX. The application allows users to record, play, import, and save audio files through a simple graphical user interface.

This project was developed as an individual Software Engineering final project to demonstrate software development, object-oriented programming, audio processing, and graphical user interface design.

## Features

- Record audio from a compatible microphone or audio input device.
- Play and stop audio recordings.
- Import existing WAV audio files.
- Save recordings as WAV files.
- Display the current audio track and application status.
- Simple, dark-themed graphical interface.
- Single-track recording and playback.

## Technologies Used

- **Java 17** - Main programming language and runtime.
- **JavaFX 17** - Graphical user interface.
- **Java Sound API** - Audio recording and playback.
- **Gradle** - Build automation and dependency management.
- **IntelliJ IDEA** - Development environment.
- **Git and GitHub** - Version control and source code management.

## Project Structure

The application contains three primary Java classes:

- **Main.java:** Creates the JavaFX interface and handles user interactions.
- **AudioPlayer.java:** Loads WAV files and manages audio playback.
- **AudioRecorder.java:** Captures audio from an input device and creates WAV recordings.

## How to Run

1. Clone the repository or download the source code.
2. Open the project in IntelliJ IDEA.
3. Ensure Java 17 is installed and configured.
4. Allow Gradle to download the required JavaFX dependencies.
5. Open the project terminal.
6. Run the following command:

```powershell
.\gradlew.bat run
```

The Project DAW application window should appear.

For macOS or Linux, use `./gradlew run` instead.

## How to Use

1. Click **Open WAV** to import an existing WAV audio file.
2. Click **Play** to listen to the loaded audio.
3. Click **Stop** to stop playback.
4. Click **Record** to capture audio from the default compatible input device.
5. Click **Stop** to finish recording.
6. Click **Play** to listen to the recording.
7. Click **Save WAV** to save the audio file to your computer.

## Limitations

Version 0.1 is designed as a simple, single-track audio application.

Current limitations include:

- Only one audio track can be loaded or recorded at a time.
- WAV audio files are supported; other formats are not implemented.
- No multitrack recording or mixing.
- No audio effects or editing tools.
- No waveform visualization.
- No advanced audio device selection.

## Future Improvements

Possible future versions could include:

- Multitrack recording and playback.
- Waveform visualization.
- Audio editing features.
- Additional audio file formats.
- Audio effects and mixing controls.
- Expanded audio device selection.

## Project Status

**Version 0.1 - Initial completed application**

Core recording, playback, import, and export functionality has been implemented and manually tested.

## Author

Developed as an individual Software Engineering final project.
