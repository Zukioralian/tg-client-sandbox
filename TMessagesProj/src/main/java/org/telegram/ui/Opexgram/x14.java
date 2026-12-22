package org.telegram.ui.Opexgram;
import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;

public final class x14 {
    public final IconCompat a;
    public final CharSequence b;
    public final PendingIntent c;
    public boolean d;
    public final Bundle e;
    public ArrayList f;
    public byte g;
    public boolean h;

    public x14(int i, PendingIntent pendingIntent, String str) {
        IconCompat e = i == 0 ? null : IconCompat.createWithResource(null, "", i);
        Bundle bundle = new Bundle();
        this.d = true;
        this.h = true;
        this.a = e;
        this.b = j24.c(str);
        this.c = pendingIntent;
        this.e = bundle;
        this.f = null;
        this.d = true;
        this.g = (byte) 0;
        this.h = true;
    }

    public final void a(qb5 qb5Var) {
        ArrayList arrayList = this.f;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f = arrayList;
        }
        arrayList.add(qb5Var);
    }

    public final y14 b() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f;
        if (arrayList3 != null) {
            int size = arrayList3.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                qb5 qb5Var = (qb5) obj;
                qb5Var.getClass();
                arrayList2.add(qb5Var);
            }
        }
        if (!arrayList.isEmpty()) {
        }
        return new y14(this.a, this.b, this.c, this.e, arrayList2.isEmpty() ? null : (qb5[]) arrayList2.toArray(new qb5[arrayList2.size()]), this.d, this.g, this.h);
    }
}
