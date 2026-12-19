package org.telegram.ui.Opexgram;

public interface pr5 {
    void onSessionEnded(jr5 jr5Var, int i);

    void onSessionEnding(jr5 jr5Var);

    void onSessionResumeFailed(jr5 jr5Var, int i);

    void onSessionResumed(jr5 jr5Var, boolean z);

    void onSessionResuming(jr5 jr5Var, String str);

    void onSessionStartFailed(jr5 jr5Var, int i);

    void onSessionStarted(jr5 jr5Var, String str);

    void onSessionStarting(jr5 jr5Var);

    void onSessionSuspended(jr5 jr5Var, int i);
}
