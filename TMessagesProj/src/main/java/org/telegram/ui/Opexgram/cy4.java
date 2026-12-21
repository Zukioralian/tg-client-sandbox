package org.telegram.ui.Opexgram;
import android.os.Handler;
import android.os.Message;
import java.util.TreeMap;

public final class cy4 implements Handler.Callback {
    public final di a;
    public final j53 b;
    public j71 f;
    public boolean h;
    public boolean l;
    public boolean n;
    public final TreeMap e = new TreeMap();
    public final Handler d = et6.q(this);
    public final ci c = new ci((byte) 1);

    public cy4(j71 j71Var, j53 j53Var, di diVar) {
        this.f = j71Var;
        this.b = j53Var;
        this.a = diVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (!this.n) {
            if (message.what != 1) {
                return false;
            }
            ay4 ay4Var = (ay4) message.obj;
            long j = ay4Var.a;
            long j2 = ay4Var.b;
            Long valueOf = Long.valueOf(j2);
            TreeMap treeMap = this.e;
            Long l = (Long) treeMap.get(valueOf);
            if (l == null) {
                treeMap.put(Long.valueOf(j2), Long.valueOf(j));
                return true;
            }
            if (l.longValue() > j) {
                treeMap.put(Long.valueOf(j2), Long.valueOf(j));
            }
        }
        return true;
    }
}
