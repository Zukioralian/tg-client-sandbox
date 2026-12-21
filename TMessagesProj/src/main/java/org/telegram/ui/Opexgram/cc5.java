package org.telegram.ui.Opexgram;

public interface cc5 extends hy4 {
    void disable();

    void enable(fc5 fc5Var, t02[] t02VarArr, ij5 ij5Var, long j, boolean z, boolean z2, long j2, long j3, uk3 uk3Var);

    void enableMayRenderStartOfStream();

    ec5 getCapabilities();

    long getDurationToProgressUs(long j, long j2);

    l83 getMediaClock();

    String getName();

    long getReadingPositionUs();

    int getState();

    ij5 getStream();

    int getTrackType();

    boolean hasReadStreamToEnd();

    void init(int i, ey4 ey4Var, qu0 qu0Var);

    boolean isCurrentStreamFinal();

    boolean isEnded();

    boolean isReady();

    void maybeThrowStreamError();

    void release();

    void render(long j, long j2);

    void replaceStream(t02[] t02VarArr, ij5 ij5Var, long j, long j2, uk3 uk3Var);

    void reset();

    void resetPosition(long j, boolean z);

    void setCurrentStreamFinal();

    void setPlaybackSpeed(float f, float f2);

    void setTimeline(kg6 kg6Var);

    void start();

    void stop();

    boolean supportsResetPositionWithoutKeyFrameReset(long j);
}
