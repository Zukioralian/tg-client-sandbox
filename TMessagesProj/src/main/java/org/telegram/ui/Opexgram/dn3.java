package org.telegram.ui.Opexgram;
import android.util.LongSparseArray;
import java.nio.ByteBuffer;
import java.util.List;

public final class dn3 implements ij5 {
    public final g45 a;
    public final g45 b;
    public final v02 c = new v02();
    public final la1 d = new la1(1, 0);
    public final LongSparseArray e = new LongSparseArray();
    public final int f;
    public byte[] h;
    public long l;
    public boolean n;
    public boolean p;

    public dn3(g45 g45Var, g45 g45Var2, t02 t02Var) {
        this.a = g45Var;
        this.b = g45Var2;
        int i = t02Var.v;
        this.f = i != -1 ? i + 2 : 18;
        this.l = -9223372036854775807L;
    }

    @Override // ij5
    public final int a() {
        return this.a.a();
    }

    @Override // ij5
    public final void b() {
        this.a.b();
        if (this.n) {
            return;
        }
        this.b.b();
    }

    @Override // ij5
    public final boolean isReady() {
        return this.a.isReady();
    }

    @Override // ij5
    public final int m(long j) {
        return this.a.m(j);
    }

    @Override // ij5
    public final int n(v02 v02Var, la1 la1Var, int i) {
        byte[] bArr;
        boolean z;
        int i2;
        int i3;
        int n = this.a.n(v02Var, la1Var, i);
        if (n == -4 && !la1Var.isEndOfStream() && (i & 4) == 0) {
            boolean z2 = true;
            if ((i & 1) == 0 && !this.n) {
                long j = la1Var.e;
                boolean z3 = this.p;
                byte[] bArr2 = null;
                LongSparseArray longSparseArray = this.e;
                if (!z3) {
                    while (true) {
                        la1 la1Var2 = this.d;
                        la1Var2.clear();
                        g45 g45Var = this.b;
                        v02 v02Var2 = this.c;
                        int n2 = g45Var.n(v02Var2, la1Var2, 0);
                        if (n2 == -3) {
                            break;
                        }
                        if (n2 != -5) {
                            if (la1Var2.isEndOfStream()) {
                                this.p = z2;
                                break;
                            }
                            long j2 = la1Var2.e;
                            long j3 = this.l;
                            if (j3 != -9223372036854775807L && j2 < j3) {
                                this.n = z2;
                                longSparseArray.clear();
                                this.h = bArr2;
                            }
                            this.l = j2;
                            ByteBuffer byteBuffer = la1Var2.c;
                            if (this.n || byteBuffer == null) {
                                z = z2;
                            } else {
                                la1Var2.c();
                                t02 t02Var = v02Var2.b;
                                if (t02Var != null) {
                                    List list = t02Var.w;
                                    z = z2;
                                    i2 = 0;
                                    for (int i4 = 0; i4 < list.size(); i4++) {
                                        i2 += ((byte[]) list.get(i4)).length;
                                    }
                                } else {
                                    z = z2;
                                    i2 = 0;
                                }
                                byte[] bArr3 = new byte[byteBuffer.remaining() + i2];
                                if (t02Var != null) {
                                    List list2 = t02Var.w;
                                    i3 = 0;
                                    for (int i5 = 0; i5 < list2.size(); i5++) {
                                        byte[] bArr4 = (byte[]) list2.get(i5);
                                        System.arraycopy(bArr4, 0, bArr3, i3, bArr4.length);
                                        i3 += bArr4.length;
                                    }
                                } else {
                                    i3 = 0;
                                }
                                byteBuffer.get(bArr3, i3, byteBuffer.remaining());
                                longSparseArray.put(j2, bArr3);
                                while (longSparseArray.size() > this.f) {
                                    longSparseArray.removeAt(0);
                                }
                            }
                            if (j2 > j) {
                                break;
                            }
                            z2 = z;
                            bArr2 = null;
                        }
                    }
                }
                long j4 = la1Var.e;
                int size = longSparseArray.size() - 1;
                while (true) {
                    if (size < 0) {
                        bArr = null;
                        break;
                    }
                    if (longSparseArray.keyAt(size) <= j4) {
                        bArr = (byte[]) longSparseArray.valueAt(size);
                        break;
                    }
                    size--;
                }
                if (bArr != null) {
                    this.h = bArr;
                }
                byte[] bArr5 = this.h;
                if (bArr5 != null) {
                    int length = bArr5.length;
                    ByteBuffer byteBuffer2 = la1Var.f;
                    if (byteBuffer2 == null || byteBuffer2.capacity() < length) {
                        la1Var.f = ByteBuffer.allocate(length);
                    } else {
                        la1Var.f.clear();
                    }
                    la1Var.f.put(bArr5);
                    la1Var.addFlag(268435456);
                    return n;
                }
            }
        }
        return n;
    }
}
