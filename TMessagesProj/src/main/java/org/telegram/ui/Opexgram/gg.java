package org.telegram.ui.Opexgram;
import android.widget.ImageView;
import android.graphics.Shader;
import android.content.res.ColorStateList;

import android.util.SparseArray;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

public class gg implements qw {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;
    public Object d;


    public gg() {
        this.a = (byte) 11;
        this.c = new Object[8];
        this.b = 0;
    }

    public gg(byte b) {
        this.a = b;
    }

    public gg(Shader shader, ColorStateList colorStateList, int i) {
        this.a = (byte) 1;
        this.c = shader;
        this.d = colorStateList;
        this.b = i;
    }

    public gg(ImageView imageView) {
        this.a = (byte) 0;
        this.b = 0;
        this.c = imageView;
    }

    public gg(pj3 pj3Var, rh3 rh3Var, int i) {
        this.a = (byte) 5;
        this.d = pj3Var;
        this.c = rh3Var;
        this.b = i;
    }

    public gg(t02 t02Var, int i, String str) {
        this.a = (byte) 4;
        this.c = t02Var;
        this.b = i;
        this.d = str;
    }

    public gg(int i) {
        this.a = (byte) 3;
        this.c = new Object[i << 1];
        this.b = 0;
    }

    public gg(fi5 fi5Var) {
        this.a = (byte) 8;
        this.c = new SparseArray();
        this.d = fi5Var;
        this.b = -1;
    }

    public gg(CopyOnWriteArrayList copyOnWriteArrayList, int i, uk3 uk3Var) {
        this.a = (byte) 6;
        this.d = copyOnWriteArrayList;
        this.b = i;
        this.c = uk3Var;
    }

    public gg(jy1 jy1Var, int i) {
        this.a = (byte) 2;
        this.c = jy1Var;
        this.b = i;
        this.d = new hy1();
    }

    public gg(int i, String str, byte[] bArr) {
        this.a = (byte) 7;
        this.b = i;
        this.c = bArr;
        this.d = str;
    }
    public gg(int i, qg6 qg6Var) {
        this.a = (byte) 10;
        this.b = i;
        this.c = qg6Var;
        this.d = new sr4();
    }


    @Override
    public pw a(ys1 ys1Var, long j) {
        if (this.a == 2) {
            long position = ys1Var.getPosition();
            long firstTime = h(ys1Var);
            long firstPosition = ys1Var.g();
            ys1Var.h(Math.max(6, ((jy1) this.c).c));
            long secondTime = h(ys1Var);
            long secondPosition = ys1Var.g();
            if (firstTime <= j && secondTime > j) {
                return new pw(0, -9223372036854775807L, firstPosition);
            }
            if (secondTime <= j) {
                return new pw(-2, secondTime, secondPosition);
            }
            return new pw(-1, firstTime, position);
        }
        long position = ys1Var.getPosition();
        int length = (int) Math.min(112800L, ys1Var.getLength() - position);
        sr4 sr4Var = (sr4) this.d;
        sr4Var.K(length);
        ys1Var.a(0, length, sr4Var.a);
        int limit = sr4Var.c;
        long lastPacketEnd = -1L;
        long lastTimestampPosition = -1L;
        long lastTime = -9223372036854775807L;
        while (sr4Var.a() >= 188) {
            byte[] data = sr4Var.a;
            int packetStart = sr4Var.b;
            while (packetStart < limit && data[packetStart] != 71) {
                packetStart++;
            }
            int packetEnd = packetStart + 188;
            if (packetEnd > limit) {
                break;
            }
            long time = v29.a(sr4Var, packetStart, this.b);
            if (time != -9223372036854775807L) {
                time = ((qg6) this.c).b(time);
                if (time > j) {
                    if (lastTime == -9223372036854775807L) {
                        return new pw(-1, time, position);
                    }
                    return new pw(0, -9223372036854775807L, position + lastTimestampPosition);
                }
                lastTime = time;
                if (lastTime + 100000L > j) {
                    return new pw(0, -9223372036854775807L, position + packetStart);
                }
                lastTimestampPosition = packetStart;
            }
            sr4Var.N(packetEnd);
            lastPacketEnd = packetEnd;
        }
        if (lastTime != -9223372036854775807L) {
            return new pw(-2, lastTime, position + lastPacketEnd);
        }
        return pw.d;
    }

    @Override
    public void n() {
        if (this.a != 2) {
            byte[] bArr = et6.b;
            ((sr4) this.d).L(bArr.length, bArr);
        }
    }

    public final lb5 c(boolean z) {
        vj2 vj2Var;
        if (z && (vj2Var = (vj2) this.d) != null) {
            throw vj2Var.a();
        }
        lb5 result = lb5.f(this.b, (Object[]) this.c, this);
        if (z && (vj2Var = (vj2) this.d) != null) {
            throw vj2Var.a();
        }
        return result;
    }

    public wj2 d() {
        return c(false);
    }

    public final void f(m01 m01Var) {
        Iterator iterator = ((CopyOnWriteArrayList) this.d).iterator();
        while (iterator.hasNext()) {
            yk3 yk3Var = (yk3) iterator.next();
            et6.X(yk3Var.a, new s23(m01Var, yk3Var.b, (byte) 19));
        }
    }

    public final long h(ys1 ys1Var) {
        hy1 hy1Var = (hy1) this.d;
        jy1 jy1Var = (jy1) this.c;
        while (ys1Var.g() < ys1Var.getLength() - 6) {
            int syncCode = this.b;
            long peekPosition = ys1Var.g();
            sr4 sr4Var = new sr4(17);
            int bytesRead = 0;
            boolean found = false;
            ys1Var.a(0, 2, sr4Var.a);
            if (sr4Var.g(0, ByteOrder.BIG_ENDIAN) != syncCode) {
                ys1Var.j();
                ys1Var.h((int) (peekPosition - ys1Var.getPosition()));
            } else {
                byte[] data = sr4Var.a;
                int read;
                while (bytesRead < 15 && (read = ys1Var.d(2 + bytesRead, 15 - bytesRead, data)) != -1) {
                    bytesRead += read;
                }
                sr4Var.M(bytesRead + 2);
                ys1Var.j();
                ys1Var.h((int) (peekPosition - ys1Var.getPosition()));
                found = ln8.a(sr4Var, jy1Var, syncCode, hy1Var);
            }
            if (found) {
                break;
            }
            ys1Var.h(1);
        }
        if (ys1Var.g() < ys1Var.getLength() - 6) {
            return hy1Var.a;
        }
        ys1Var.h((int) (ys1Var.getLength() - ys1Var.g()));
        return jy1Var.j;
    }

    public final Object i(int i) {
        SparseArray sparseArray = (SparseArray) this.c;
        if (this.b == -1) {
            this.b = 0;
        }
        while (this.b > 0 && i < sparseArray.keyAt(this.b)) {
            this.b--;
        }
        while (this.b < sparseArray.size() - 1 && i >= sparseArray.keyAt(this.b + 1)) {
            this.b++;
        }
        return sparseArray.valueAt(this.b);
    }

    public gg u(Object obj, Object obj2) {
        int size = (this.b + 1) << 1;
        Object[] entries = (Object[]) this.c;
        if (size > entries.length) {
            this.c = Arrays.copyOf(entries, lj2.b(entries.length, size));
        }
        uz7.a(obj, obj2);
        entries = (Object[]) this.c;
        int index = this.b << 1;
        entries[index] = obj;
        entries[index + 1] = obj2;
        this.b++;
        return this;
    }

    public gg v(Set set) {
        if (yz4.z(set)) {
            int size = (set.size() + this.b) << 1;
            Object[] entries = (Object[]) this.c;
            if (size > entries.length) {
                this.c = Arrays.copyOf(entries, lj2.b(entries.length, size));
            }
        }
        Iterator iterator = set.iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = (Map.Entry) iterator.next();
            u(entry.getKey(), entry.getValue());
        }
        return this;
    }

    public final void m(my2 my2Var, int i) {
        o(my2Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void q(my2 my2Var, int i, java.io.IOException iOException, boolean z) {
        p(my2Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
    }

    public final void w(int i, long j, long j2) {
        de3 de3Var = new de3(1, i, null, 3, null, et6.i0(j), et6.i0(j2));
        uk3 uk3Var = (uk3) this.c;
        uk3Var.getClass();
        f(new pi1((Object) this, (Object) uk3Var, (Object) de3Var, (byte) 6));
    }

    public final void g(int i, t02 t02Var, int i2, Object obj, long j) {
        de3 de3Var = new de3(1, i, t02Var, i2, obj, et6.i0(j), -9223372036854775807L);
        f(new os2(this, de3Var, (byte) 25));
    }

    public final void l(my2 my2Var, int i, int i2, t02 t02Var, int i3, Object obj, long j, long j2) {
        de3 de3Var = new de3(i, i2, t02Var, i3, obj, et6.i0(j), et6.i0(j2));
        f(new xk3(this, my2Var, de3Var, (byte) 1));
    }

    public final void o(my2 my2Var, int i, int i2, t02 t02Var, int i3, Object obj, long j, long j2) {
        de3 de3Var = new de3(i, i2, t02Var, i3, obj, et6.i0(j), et6.i0(j2));
        f(new xk3(this, my2Var, de3Var, (byte) 0));
    }

    public final void p(my2 my2Var, int i, int i2, t02 t02Var, int i3, Object obj, long j, long j2, java.io.IOException exception, boolean z) {
        de3 de3Var = new de3(i, i2, t02Var, i3, obj, et6.i0(j), et6.i0(j2));
        f(new qa(this, my2Var, de3Var, exception, z));
    }

    public final void s(my2 my2Var, int i, int i2, t02 t02Var, int i3, Object obj, long j, long j2, int i4) {
        de3 de3Var = new de3(i, i2, t02Var, i3, obj, et6.i0(j), et6.i0(j2));
        f(new ez((Object) this, (Object) my2Var, (Object) de3Var, i4, (byte) 3));
    }
}
