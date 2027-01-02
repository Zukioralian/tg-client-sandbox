package org.telegram.ui.Opexgram;
import java.nio.ByteBuffer;
import org.telegram.tgnet.ConnectionsManager;

public final class ff1 extends qv5 implements na6 {
    public final String r;
    public final wa6 s;

    public ff1(String str, wa6 wa6Var) {
        super(new sa6[2], new ta6[2]);
        this.r = str;
        q(ConnectionsManager.RequestFlagDoNotWaitFloodWait);
        this.s = wa6Var;
    }

    @Override // qv5
    public final la1 f() {
        return new sa6();
    }

    @Override // qv5
    public final na1 g() {
        return new sv5(this);
    }

    @Override // ga1
    public final String getName() {
        return this.r;
    }

    @Override // qv5
    public final ja1 h(Throwable th) {
        return new oa6("Unexpected decode error", th);
    }

    @Override // qv5
    public final ja1 i(la1 la1Var, na1 na1Var, boolean z) {
        sa6 sa6Var = (sa6) la1Var;
        ta6 ta6Var = (ta6) na1Var;
        try { if (false) OpexgramThrow.declare(oa6.class);
            ByteBuffer byteBuffer = sa6Var.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            wa6 wa6Var = this.s;
            if (z) {
                wa6Var.reset();
            }
            ma6 t = wa6Var.t(0, limit, array);
            long j = sa6Var.e;
            long j2 = sa6Var.n;
            ta6Var.timeUs = j;
            ta6Var.a = t;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            ta6Var.b = j;
            ta6Var.shouldBeSkipped = false;
            return null;
        } catch (oa6 e) {
            return e;
        }
    }

    @Override // na6
    public final void b(long j) {
    }
}
