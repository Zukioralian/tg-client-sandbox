package org.telegram.ui.Opexgram;
import java.nio.ByteBuffer;

public abstract class d1 extends w0 {
    public static final /* synthetic */ j53 c;
    public static final /* synthetic */ j53 d;
    public int a;
    public int b;

    static {
        it1 it1Var = new it1(d1.class, "AbstractFullBox.java");
        c = it1Var.e(it1Var.d("setVersion", "com.googlecode.mp4parser.AbstractFullBox", "int", "version", "void"));
        d = it1Var.e(it1Var.d("setFlags", "com.googlecode.mp4parser.AbstractFullBox", "int", "flags", "void"));
    }

    @Override // w0
    public void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
    }

    public final int d() {
        if (!this.isParsed) {
            parseDetails();
        }
        return this.b;
    }

    public final int e() {
        if (!this.isParsed) {
            parseDetails();
        }
        return this.a;
    }

    public final void f(ByteBuffer byteBuffer) {
        this.a = cs8.i(byteBuffer);
        this.b = cs8.a(byteBuffer.get()) + (cs8.f(byteBuffer) << 8);
    }

    public final void g(int i) {
        w80.u(it1.c(d, this, this, new Integer(i)));
        this.b = i;
    }

    @Override // w0
    public void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
    }

    public final void h() {
        w80.u(it1.c(c, this, this, new Integer(1)));
        this.a = 1;
    }

    public final void i(ByteBuffer byteBuffer) {
        byteBuffer.put((byte) this.a);
        byteBuffer.put((byte) (this.b >>> 16));
        byteBuffer.put((byte) (this.b >>> 8));
        byteBuffer.put((byte) this.b);
    }
    protected d1(String str) {
        super(str);
    }

}
