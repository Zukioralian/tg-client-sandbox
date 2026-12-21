package org.telegram.ui.Opexgram;
import android.util.SparseArray;
import org.telegram.tgnet.ConnectionsManager;

public final class md2 {
    public final fm6 a;
    public final boolean b;
    public final boolean c;
    public final j33 f;
    public byte[] g;
    public int h;
    public int i;
    public long j;
    public boolean k;
    public long l;
    public boolean o;
    public long p;
    public long q;
    public boolean r;
    public boolean s;
    public final SparseArray d = new SparseArray();
    public final SparseArray e = new SparseArray();
    public ld2 m = new ld2();
    public ld2 n = new ld2();

    public md2(fm6 fm6Var, boolean z, boolean z2) {
        this.a = fm6Var;
        this.b = z;
        this.c = z2;
        byte[] bArr = new byte[ConnectionsManager.RequestFlagNeedQuickAck];
        this.g = bArr;
        this.f = new j33(bArr, 0, 0);
        this.k = false;
        this.o = false;
        ld2 ld2Var = this.n;
        ld2Var.b = false;
        ld2Var.a = false;
    }
}
