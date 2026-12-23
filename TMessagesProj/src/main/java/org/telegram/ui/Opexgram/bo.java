package org.telegram.ui.Opexgram;

public final class bo implements qo9 {
    public long a;
    public Object b;
    public Object c;

    @Override
    public zk zza() {
        pw8 owner = (pw8) this.b;
        sk6 event = new sk6();
        event.c = re9.b;
        nv8 payload = new nv8();
        payload.c = owner.e.a();
        payload.a = (if9) this.c;
        payload.b = Long.valueOf((android.os.SystemClock.elapsedRealtime() - this.a) & Long.MAX_VALUE);
        event.e = new il9(payload);
        return new zk(event, 0);
    }

    public bo() {
        this.a = 0L;
        this.b = null;
        this.c = null;
    }

    public /* synthetic */ bo(long j, Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
        this.a = j;
    }
}
