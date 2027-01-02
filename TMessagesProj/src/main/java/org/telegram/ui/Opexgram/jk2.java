package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;

public final class jk2 implements uw5 {
    public static final jk2 c;
    public static final jk2 d;
    public final /* synthetic */ byte a;
    public boolean b;

    static {
        byte b = 0;
        c = new jk2(b, true);
        d = new jk2(b, false);
    }

    public jk2(t44 t44Var, s44 s44Var) {
        try {
        this.a = (byte) 1;
        byte b = s44Var.a;
        ByteBuffer byteBuffer = s44Var.b;
        wy8.g(b == 6 || b == 3);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        cb0 cb0Var = new cb0(bArr, min);
        if (t44Var.a) {
            throw new r44();
        }
        if (cb0Var.e()) {
            this.b = false;
            return;
        }
        int f = cb0Var.f(2);
        boolean e = cb0Var.e();
        if (t44Var.b) {
            throw new r44();
        }
        if (!e) {
            this.b = true;
            return;
        }
        boolean e2 = (f == 3 || f == 0) ? true : cb0Var.e();
        cb0Var.m();
        if (!t44Var.d) {
            throw new r44();
        }
        if (cb0Var.e()) {
            if (!t44Var.e) {
                throw new r44();
            }
            cb0Var.m();
        }
        if (t44Var.c) {
            throw new r44();
        }
        if (f != 3) {
            cb0Var.m();
        }
        cb0Var.n(t44Var.f);
        if (f != 2 && f != 0 && !e2) {
            cb0Var.n(3);
        }
        this.b = ((f == 3 || f == 0) ? 255 : cb0Var.f(8)) != 0;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void a(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("IncorrectFragmentation{expected=");
                sb.append(!this.b);
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public jk2(Context context, Looper looper, ac6 ac6Var) {
        this.a = (byte) 3;
        new wf8(context.getApplicationContext(), (byte) 24);
        ac6Var.a(looper, null);
        ac6Var.a(Looper.getMainLooper(), null);
    }

    public /* synthetic */ jk2(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }
}
