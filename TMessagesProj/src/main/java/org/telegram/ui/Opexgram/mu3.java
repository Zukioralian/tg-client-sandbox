package org.telegram.ui.Opexgram;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes.dex */
public enum mu3 implements r45 {
    /* JADX INFO: Fake field, exist only in values array */
    UNKNOWN_EVENT(0),
    MESSAGE_DELIVERED(1),
    /* JADX INFO: Fake field, exist only in values array */
    MESSAGE_OPEN(2);

    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    mu3(int i) {
        this.a = (byte) i;
    }

    @Override // org.telegram.ui.Opexgram.r45
    public final int a() {
        return this.a;
    }
}
