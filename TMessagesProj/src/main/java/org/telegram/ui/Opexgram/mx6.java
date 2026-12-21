package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

public final class mx6 implements qo9 {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public mx6() {
        this.a = -1L;
        this.f = new lx6(this);
        this.c = new ArrayList();
    }

    public final void a() {
        if (this.b) {
            ArrayList arrayList = (ArrayList) this.c;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((kx6) obj).b();
            }
            this.b = false;
        }
    }

    public final void b() {
        View view;
        if (this.b) {
            return;
        }
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            kx6 kx6Var = (kx6) obj;
            long j = this.a;
            if (j >= 0) {
                kx6Var.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) kx6Var.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((p39) this.e) != null) {
                kx6Var.d((lx6) this.f);
            }
            View view2 = (View) kx6Var.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.b = true;
    }

    @Override // qo9
    public final zk zza() {
        pw8 pw8Var = (pw8) this.c;
        long j = this.a;
        if9 if9Var = (if9) this.d;
        boolean z = this.b;
        kl2 kl2Var = (kl2) this.e;
        vp9 vp9Var = (vp9) this.f;
        wv0 wv0Var = new wv0();
        nv8 nv8Var = new nv8();
        nv8Var.a = Long.valueOf(j & Long.MAX_VALUE);
        nv8Var.b = if9Var;
        nv8Var.c = Boolean.valueOf(z);
        wv0Var.a = new wd9(nv8Var);
        pw8.l.getClass();
        Bitmap bitmap = kl2Var.a;
        vy8.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        boolean z2 = false;
        by5 by5Var = new by5((byte) 29, z2);
        by5Var.b = id9.BITMAP;
        by5Var.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        wv0Var.b = new ld9(by5Var);
        wv0Var.c = pw8Var.e.a();
        if (vp9Var != null) {
            ArrayList arrayList = vp9Var.d;
            zi7 zi7Var = pj7.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            b59.a(length, array);
            wv0Var.e = pj7.m(length, array);
            ArrayList arrayList2 = vp9Var.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    sp9 sp9Var = (sp9) obj;
                    ir5 ir5Var = new ir5((byte) 28, z2);
                    ir5Var.b = Integer.valueOf(sp9Var.c & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    ir5Var.c = Integer.valueOf(sp9Var.d & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    ir5Var.d = Integer.valueOf(sp9Var.e & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    ir5Var.e = Integer.valueOf(sp9Var.f & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    hm9 hm9Var = new hm9(ir5Var);
                    int i3 = i + 1;
                    int length2 = objArr.length;
                    if (length2 < i3) {
                        int i4 = length2 + (length2 >> 1) + 1;
                        if (i4 < i3) {
                            i4 = Integer.highestOneBit(i) << 1;
                        }
                        if (i4 < 0) {
                            i4 = Integer.MAX_VALUE;
                        }
                        objArr = Arrays.copyOf(objArr, i4);
                    }
                    objArr[i] = hm9Var;
                    i = i3;
                }
                wv0Var.d = pj7.m(i, objArr);
            }
        }
        sk6 sk6Var = new sk6();
        sk6Var.c = re9.TYPE_THIN;
        sk6Var.f = new fl9(wv0Var);
        return new zk(sk6Var, 0);
    }

    public /* synthetic */ mx6(pw8 pw8Var, long j, if9 if9Var, boolean z, kl2 kl2Var, vp9 vp9Var) {
        this.c = pw8Var;
        this.a = j;
        this.d = if9Var;
        this.b = z;
        this.e = kl2Var;
        this.f = vp9Var;
    }
}
