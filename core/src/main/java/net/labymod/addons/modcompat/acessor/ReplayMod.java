package net.labymod.addons.modcompat.acessor;

public interface ReplayMod {

  void displayViewer();

  boolean isRelayOverlayVisible();

  boolean hasReplayHandler();

  RecordingControls recordingControls();

  interface RecordingControls {

    String getPauseResumeLabel();

    void clickPauseResume();

    String getStartStopLabel();

    void clickStartStop();

    boolean isRecording();

  }

}
