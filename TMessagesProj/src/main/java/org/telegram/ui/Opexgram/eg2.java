package org.telegram.ui.Opexgram;
import android.net.Uri;
import java.util.ArrayList;
import java.util.HashMap;

public final class eg2 {
    public final dg2 a;
    public final HashMap b;
    public final ArrayList c;
    public String d;

    public eg2(dg2 dg2Var, String str, Uri uri, int i) {
        this.a = dg2Var;
        HashMap hashMap = new HashMap();
        this.b = hashMap;
        hashMap.put(str, uri);
        this.d = str;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        if (i != -1) {
            arrayList.add(Integer.valueOf(i));
        }
    }

    public final ek2 a() {
        return ek2.q(this.b.keySet());
    }

    public final Uri b() {
        Uri uri = (Uri) this.b.get(this.d);
        uri.getClass();
        return uri;
    }
}
