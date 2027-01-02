package org.telegram.ui.Opexgram;
import java.util.Arrays;

public final class cf2 extends bt0 {
    public byte[] p;
    public volatile boolean r;
    public byte[] s;

    public cf2(s81 dataSource, y81 dataSpec, int type, t02 format, int selectionReason, Object selectionData, long startTimeUs, long endTimeUs, String key) {
        super(dataSource, dataSpec, type, format, selectionReason, selectionData, startTimeUs, endTimeUs, key);
    }

    @Override // qy2
    public final void j() {
        this.r = true;
    }

    @Override // qy2
    public final void load() {
        try {
        try {
            this.n.open(this.b);
            int i = 0;
            int i2 = 0;
            while (i != -1 && !this.r) {
                byte[] bArr = this.p;
                if (bArr.length < i2 + 16384) {
                    bArr = Arrays.copyOf(bArr, bArr.length + 16384);
                    this.p = bArr;
                }
                i = this.n.read(bArr, i2, 16384);
                if (i != -1) {
                    i2 += i;
                }
            }
            if (!this.r) {
                this.s = Arrays.copyOf(this.p, i2);
            }
        } finally {
            q38.a(this.n);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
