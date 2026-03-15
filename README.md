# MCXboxBroadcast-launcher

A lightweight Java launcher to automatically download and run the latest version of MCXboxBroadcast.

## Overview

This project aims to fetch the latest release of [MCXboxBroadcast](https://github.com/MCXboxBroadcast/Broadcaster) from GitHub and launch it with the appropriate settings. It eliminates the need for manual downloads and updates, ensuring you are always using the latest broadcaster.

## Features

- **Automatic Updates**: Automatically checks and downloads the latest `MCXboxBroadcastStandalone.jar` on startup.
- **Easy Execution**: Can be started with a double-click or via a batch file without complex commands.
- **Integrated Configuration**: Manage session information and server settings through `config.yml`.

## Project Structure

- `MCXboxLauncher.java`: Main source code for the launcher.
- `build.bat`: Script to compile the Java source and create an executable JAR file.
- `MANIFEST.MF`: Manifest defining the execution entry point for the JAR file.

## Usage

### Running

1. Execute `MCXboxBroadcast-launcher.jar`.
2. The launcher will download the latest `xbox.jar` and start it automatically.

### Building (For Developers)

If you modify the source code or want to create a new JAR, run `build.bat`.

```batch
build.bat
```

*Requires Java 17 or later installed.

## Disclaimer

This launcher is an auxiliary tool not directly affiliated with the original developers of [MCXboxBroadcast](https://github.com/MCXboxBroadcast/Broadcaster). If any issues occur, please check the respective project's issues page.
