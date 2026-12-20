package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

public final class kl2 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public kl2(Bitmap bitmap, int i) {
        vy8.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        vy8.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static kl2 a(Bitmap bitmap, int i) {
        za9 a;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        kl2 kl2Var = new kl2(bitmap, i);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (ub9.class) {
            a = ub9.a(new da9());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        ov8 ov8Var = ov8.INPUT_IMAGE_CONSTRUCTION;
        Task task = a.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = a.i;
        if (hashMap.get(ov8Var) != null && elapsedRealtime3 - ((Long) hashMap.get(ov8Var)).longValue() <= 30000) {
            return kl2Var;
        }
        hashMap.put(ov8Var, Long.valueOf(elapsedRealtime3));
        ny0 ny0Var = new ny0();
        ny0Var.c = ht8.BITMAP;
        ny0Var.b = iu8.BITMAP;
        ny0Var.d = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        ny0Var.f = Integer.valueOf(height & ConnectionsManager.DEFAULT_DATACENTER_ID);
        ny0Var.e = Integer.valueOf(width & ConnectionsManager.DEFAULT_DATACENTER_ID);
        ny0Var.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        ny0Var.h = Integer.valueOf(i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        ru8 ru8Var = new ru8(ny0Var);
        nv8 nv8Var = new nv8();
        nv8Var.c = ru8Var;
        s47.a(1, new ad5(a, new by5(nv8Var), task.isSuccessful() ? (String) task.getResult() : du2.c.a(a.g)));
        return kl2Var;
    }
}
