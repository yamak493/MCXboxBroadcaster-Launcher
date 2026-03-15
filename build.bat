@echo off
javac --release 17 MCXboxLauncher.java
jar cfm MCXboxBroadcast-launcher.jar MANIFEST.MF MCXboxLauncher.class
pause