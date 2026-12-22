package org.telegram.ui.Opexgram;
import org.telegram.tgnet.TLRPC;

public final class zp0 {
    public final int a;
    public final long b;
    public final int c;
    public final TLRPC.InputPeer d;
    public final String e;
    public final String f;
    public final byte g;
    public final long h;

    /* JADX WARN: Multi-variable type inference failed */
    public zp0(int i, long j, int i2, TLRPC.InputPeer inputPeer, String str, String str2, int i3, long j2) {
        this.a = i;
        this.b = j;
        this.c = i2;
        this.d = inputPeer;
        this.e = str;
        this.f = str2;
        this.g = (byte) i3;
        this.h = j2;
    }

    public final vo0 a() {
        vo0 vo0Var = new vo0();
        vo0Var.a = (byte) 0;
        vo0Var.c = "";
        vo0Var.d = "";
        vo0Var.g = "";
        vo0Var.a = this.g;
        long j = this.b;
        vo0Var.b = j;
        vo0Var.c = this.e;
        vo0Var.e = jp0.j(Math.abs(j));
        vo0Var.f = this.c;
        vo0Var.g = this.f;
        return vo0Var;
    }
}
