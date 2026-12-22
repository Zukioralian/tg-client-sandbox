package org.telegram.ui.Opexgram;
import java.util.List;

public abstract class p67 {
    l77 mDispachedInsets;
    private final int mDispatchMode = 0;

    public final int getDispatchMode() {
        return this.mDispatchMode;
    }

    public abstract void onEnd(w67 w67Var);

    public abstract l77 onProgress(l77 l77Var, List list);

    public abstract o67 onStart(w67 w67Var, o67 o67Var);

    public void onPrepare(w67 w67Var) {
    }
}
