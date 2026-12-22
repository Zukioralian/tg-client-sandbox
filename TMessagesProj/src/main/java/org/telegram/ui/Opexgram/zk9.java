package org.telegram.ui.Opexgram;
import android.util.LruCache;
import java.util.ArrayList;

public final class zk9 extends LruCache {
    public final /* synthetic */ ve3 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zk9(ve3 ve3Var) {
        super(20);
        this.a = ve3Var;
    }

    @Override // android.util.LruCache
    public final /* bridge */ /* synthetic */ void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = this.a.g;
        Integer num = (Integer) obj;
        if (z) {
            vy8.h(arrayList);
            arrayList.add(num);
        }
    }
}
