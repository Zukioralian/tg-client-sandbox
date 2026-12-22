package org.telegram.ui.Opexgram;
import java.util.ArrayDeque;

public abstract class gb0 implements na6 {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final ArrayDeque c;
    public eb0 d;
    public long e;
    public long f;
    public long g;

    public gb0() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new eb0());
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque arrayDeque = this.b;
            d10 d10Var = new d10(this, (byte) 13);
            fb0 fb0Var = new fb0();
            fb0Var.c = d10Var;
            arrayDeque.add(fb0Var);
        }
        this.c = new ArrayDeque();
        this.g = -9223372036854775807L;
    }

    @Override // ga1
    public final void a(long j) {
        this.g = j;
    }

    @Override // na6
    public final void b(long j) {
        this.e = j;
    }

    @Override // ga1
    public final Object d() {
        wy8.p(this.d == null);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        eb0 eb0Var = (eb0) arrayDeque.pollFirst();
        this.d = eb0Var;
        return eb0Var;
    }

    @Override // ga1
    public final void e(Object obj) {
        sa6 sa6Var = (sa6) obj;
        wy8.g(sa6Var == this.d);
        eb0 eb0Var = (eb0) sa6Var;
        if (!eb0Var.isEndOfStream()) {
            long j = eb0Var.e;
            if (j != Long.MIN_VALUE) {
                long j2 = this.g;
                if (j2 != -9223372036854775807L && j < j2) {
                    eb0Var.clear();
                    this.a.add(eb0Var);
                    this.d = null;
                }
            }
        }
        long j3 = this.f;
        this.f = 1 + j3;
        eb0Var.p = j3;
        this.c.add(eb0Var);
        this.d = null;
    }

    public abstract w72 f();

    @Override // ga1
    public void flush() {
        ArrayDeque arrayDeque;
        this.f = 0L;
        this.e = 0L;
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            boolean isEmpty = arrayDeque2.isEmpty();
            arrayDeque = this.a;
            if (isEmpty) {
                break;
            }
            eb0 eb0Var = (eb0) arrayDeque2.poll();
            String str = et6.a;
            eb0Var.clear();
            arrayDeque.add(eb0Var);
        }
        eb0 eb0Var2 = this.d;
        if (eb0Var2 != null) {
            eb0Var2.clear();
            arrayDeque.add(eb0Var2);
            this.d = null;
        }
    }

    public abstract void g(eb0 eb0Var);

    @Override // ga1
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public ta6 c() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            if (arrayDeque2.isEmpty()) {
                return null;
            }
            eb0 eb0Var = (eb0) arrayDeque2.peek();
            String str = et6.a;
            if (eb0Var.e > this.e) {
                return null;
            }
            eb0 eb0Var2 = (eb0) arrayDeque2.poll();
            boolean isEndOfStream = eb0Var2.isEndOfStream();
            ArrayDeque arrayDeque3 = this.a;
            if (isEndOfStream) {
                ta6 ta6Var = (ta6) arrayDeque.pollFirst();
                ta6Var.addFlag(4);
                eb0Var2.clear();
                arrayDeque3.add(eb0Var2);
                return ta6Var;
            }
            g(eb0Var2);
            if (i()) {
                w72 f = f();
                ta6 ta6Var2 = (ta6) arrayDeque.pollFirst();
                long j = eb0Var2.e;
                ta6Var2.timeUs = j;
                ta6Var2.a = f;
                ta6Var2.b = j;
                eb0Var2.clear();
                arrayDeque3.add(eb0Var2);
                return ta6Var2;
            }
            eb0Var2.clear();
            arrayDeque3.add(eb0Var2);
        }
    }

    public abstract boolean i();

    @Override // ga1
    public void release() {
    }
}
