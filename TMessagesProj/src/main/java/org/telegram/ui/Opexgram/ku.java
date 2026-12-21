package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

public abstract class ku implements s81 {
    private y81 dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<um6> listeners = new ArrayList<>(1);

    public ku(boolean z) {
        this.isNetwork = z;
    }

    @Override // s81
    public final void addTransferListener(um6 um6Var) {
        um6Var.getClass();
        if (this.listeners.contains(um6Var)) {
            return;
        }
        this.listeners.add(um6Var);
        this.listenerCount++;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001f, code lost:

        if ((r0.h & 8) != 8) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void bytesTransferred(int i) {
        y81 y81Var = this.dataSpec;
        String str = et6.a;
        for (int i2 = 0; i2 < this.listenerCount; i2++) {
            um6 um6Var = this.listeners.get(i2);
            boolean z = this.isNetwork;
            gb1 gb1Var = (gb1) um6Var;
            synchronized (gb1Var) {
                if (z) {
                    if (y81Var != null) {
                    }
                    gb1Var.i += i;
                }
            }
        }
    }

    @Override // s81
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    public final void transferEnded() {
        y81 y81Var = this.dataSpec;
        String str = et6.a;
        for (int i = 0; i < this.listenerCount; i++) {
            ((gb1) this.listeners.get(i)).g(y81Var, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void transferInitializing(y81 y81Var) {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void transferStarted(y81 y81Var) {
        this.dataSpec = y81Var;
        for (int i = 0; i < this.listenerCount; i++) {
            ((gb1) this.listeners.get(i)).h(y81Var, this.isNetwork);
        }
    }
}
