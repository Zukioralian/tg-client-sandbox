package org.telegram.ui.Opexgram;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ClipDescription;
import android.content.ComponentName;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.PersistableBundle;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.Choreographer;
import android.view.View;
import androidx.car.app.navigation.model.Maneuver;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessagingService;
import java.io.BufferedReader;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.Signature;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.Adler32;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.DialogsActivity;

public class di implements ty2, il2, c53, y42 {
    public static volatile di e;
    public static final Object f = new Object();
    public static final byte[] h = new byte[0];
    public static final oy2 l = new oy2(0, -9223372036854775807L);
    public static final oy2 n = new oy2(2, -9223372036854775807L);
    public static final oy2 p = new oy2(3, -9223372036854775807L);
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public di(ax1 ax1Var, gu6 gu6Var, lv3 lv3Var) {
        uv3 uv3Var;
        int i = 0;
        int i2;
        this.a = (byte) 29;
        this.d = ax1Var;
        this.b = new ArrayList();
        lv3 lv3Var2 = lv3Var;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            uv3Var = uv3.l;
            if (lv3Var2 == null) {
                break;
            }
            int i5 = lv3Var2.c;
            int i6 = i3 + lv3Var2.d;
            lv3 lv3Var3 = lv3Var2.e;
            int i7 = i4;
            uv3 uv3Var2 = lv3Var2.a;
            boolean z = (uv3Var2 == uv3.h && lv3Var3 == null && i5 != 0) || !(lv3Var3 == null || i5 == lv3Var3.c);
            i = z ? 1 : i7;
            if (lv3Var3 == null || lv3Var3.a != uv3Var2 || z) {
                ((ArrayList) this.b).add(0, new mv3(this, uv3Var2, lv3Var2.b, i5, i6));
                i2 = 0;
            } else {
                i2 = i6;
            }
            if (z) {
                ((ArrayList) this.b).add(0, new mv3(this, uv3Var, lv3Var2.b, lv3Var2.c, 0));
            }
            i4 = i;
            lv3Var2 = lv3Var3;
            i3 = i2;
        }
        int i8 = i4;
        boolean z2 = ax1Var.a;
        xp1 xp1Var = (xp1) ax1Var.d;
        if (z2) {
            mv3 mv3Var = (mv3) ((ArrayList) this.b).get(0);
            if (mv3Var != null && mv3Var.a != uv3Var && i8 != 0) {
                ((ArrayList) this.b).add(0, new mv3(this, uv3Var, 0, 0, 0));
            }
            ((ArrayList) this.b).add(((mv3) ((ArrayList) this.b).get(0)).a == uv3Var ? 1 : 0, new mv3(this, uv3.p, 0, 0, 0));
        }
        int i9 = gu6Var.a;
        int i10 = 26;
        int E = yz4.E(i9 <= 9 ? 1 : i9 <= 26 ? 2 : 3);
        if (E == 0) {
            i10 = 9;
        } else if (E != 1) {
            i = 27;
            i10 = 40;
        } else {
            i = 10;
        }
        int F = F(gu6Var);
        while (i9 < i10 && !ip1.d(F, gu6.c(i9), xp1Var)) {
            i9++;
        }
        while (i9 > i && ip1.d(F, gu6.c(i9 - 1), xp1Var)) {
            i9--;
        }
        this.c = gu6.c(i9);
    }

    public static di D(Context context) {
        if (e == null) {
            synchronized (f) {
                if (e == null) {
                    e = new di(context);
                }
            }
        }
        return e;
    }

    public static void T(File file, File file2) {
        if (file2.isDirectory() && !file2.delete()) {
            Log.e("AtomicFile", "Failed to delete file which is a directory " + file2);
        }
        if (file.renameTo(file2)) {
            return;
        }
        Log.e("AtomicFile", "Failed to rename " + file + " to " + file2);
    }

    public static vb1 s(rd3 rd3Var) {
        ax1 ax1Var = new ax1((byte) 3);
        ax1Var.d = null;
        Uri uri = rd3Var.b;
        ax1 ax1Var2 = new ax1(uri == null ? null : uri.toString(), rd3Var.f, ax1Var);
        wj2 wj2Var = rd3Var.c;
        ek2 ek2Var = wj2Var.a;
        if (ek2Var == null) {
            ek2Var = wj2Var.b();
            wj2Var.a = ek2Var;
        }
        Iterator it = ek2Var.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            str.getClass();
            str2.getClass();
            synchronized (((HashMap) ax1Var2.d)) {
                ((HashMap) ax1Var2.d).put(str, str2);
            }
        }
        HashMap hashMap = new HashMap();
        int i = u60.a;
        kf9 kf9Var = new kf9((byte) 16);
        UUID uuid = rd3Var.a;
        uuid.getClass();
        boolean z = rd3Var.d;
        boolean z2 = rd3Var.e;
        int[] e2 = wr8.e(rd3Var.g);
        for (int i2 : e2) {
            boolean z3 = true;
            if (i2 != 2 && i2 != 1) {
                z3 = false;
            }
            wy8.g(z3);
        }
        vb1 vb1Var = new vb1(uuid, ax1Var2, hashMap, z, (int[]) e2.clone(), z2, kf9Var);
        byte[] bArr = rd3Var.h;
        byte[] copyOf = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        wy8.p(vb1Var.s.isEmpty());
        vb1Var.G = copyOf;
        return vb1Var;
    }

    public final rh3 A(Object obj) {
        Z();
        return (rh3) ((qi) this.b).get(obj);
    }

    public final long B() {
        bc1 bc1Var = (bc1) this.d;
        if (bc1Var != null) {
            return bc1Var.d;
        }
        return -1L;
    }

    public final ByteBuffer C() {
        Bitmap bitmap = (Bitmap) this.d;
        if (bitmap == null) {
            return (ByteBuffer) this.c;
        }
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = ((Bitmap) this.d).getHeight();
        int i = width * height;
        int[] pixels = new int[i];
        ((Bitmap) this.d).getPixels(pixels, 0, width, 0, 0, width, height);
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) ((Color.blue(pixels[i2]) * 0.114f) + (Color.green(pixels[i2]) * 0.587f) + (Color.red(pixels[i2]) * 0.299f));
        }
        return ByteBuffer.wrap(bArr);
    }

    public final v30 E(rh3 rh3Var) {
        Z();
        qz0 qz0Var = (qz0) ((qi) this.c).get(rh3Var);
        if (qz0Var != null) {
            return qz0Var.b;
        }
        return null;
    }

    public final int F(gu6 gu6Var) {
        ArrayList arrayList = (ArrayList) this.b;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            mv3 mv3Var = (mv3) obj;
            int i3 = mv3Var.d;
            uv3 uv3Var = mv3Var.a;
            int a = uv3Var.a(gu6Var);
            int i4 = a + 4;
            int ordinal = uv3Var.ordinal();
            if (ordinal != 1) {
                if (ordinal == 2) {
                    i4 = ((i3 / 2) * 11) + i4 + (i3 % 2 != 1 ? 0 : 6);
                } else if (ordinal == 4) {
                    i4 += mv3Var.a() << 3;
                } else if (ordinal == 5) {
                    i4 = a + 12;
                } else if (ordinal == 6) {
                    i4 += i3 * 13;
                }
            } else {
                int i5 = ((i3 / 3) * 10) + i4;
                int i6 = i3 % 3;
                i4 = i5 + (i6 != 1 ? i6 == 2 ? 7 : 0 : 4);
            }
            i += i4;
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean G() {
        ti2 ti2Var = null;
        if (((zd7) this.d).k("gcm.n.noui")) {
            return true;
        }
        FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.c;
        if (!((KeyguardManager) firebaseMessagingService.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            int myPid = Process.myPid();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) firebaseMessagingService.getSystemService("activity")).getRunningAppProcesses();
            if (runningAppProcesses != null) {
                Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ActivityManager.RunningAppProcessInfo next = it.next();
                    if (next.pid == myPid) {
                        if (next.importance == 100) {
                            return false;
                        }
                    }
                }
            }
        }
        String q = ((zd7) this.d).q("gcm.n.image");
        if (!TextUtils.isEmpty(q)) {
            ti2Var = null;
            try {
                ti2Var = new ti2(new URL(q));
            } catch (MalformedURLException unused) {
                Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + q);
            }
            if (ti2Var != null) {
                ExecutorService executorService = (ExecutorService) this.b;
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                ti2Var.b = executorService.submit(new py1(ti2Var, taskCompletionSource, (byte) 17));
                ti2Var.c = taskCompletionSource.getTask();
            }
            ni3 a = jw0.a((FirebaseMessagingService) this.c, (zd7) this.d);
            j24 j24Var = (j24) a.b;
            if (ti2Var != null) {
                try {
                    Task task = ti2Var.c;
                    vy8.h(task);
                    Bitmap bitmap = (Bitmap) Tasks.await(task, 5L, TimeUnit.SECONDS);
                    j24Var.g(bitmap);
                    d24 d24Var = new d24();
                    d24Var.e = bitmap == null ? null : IconCompat.createWithBitmap(bitmap);
                    d24Var.f = null;
                    d24Var.g = true;
                    j24Var.j(d24Var);
                } catch (InterruptedException unused2) {
                    Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
                    ti2Var.close();
                    Thread.currentThread().interrupt();
                } catch (ExecutionException e2) {
                    Log.w("FirebaseMessaging", "Failed to download image: " + e2.getCause());
                } catch (TimeoutException unused3) {
                    Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
                    ti2Var.close();
                }
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Showing notification");
            }
            ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify((String) a.c, 0, ((j24) a.b).b());
            return true;
        }
        ti2Var = null;
        if (ti2Var != null) {
        }
        ni3 a2 = jw0.a((FirebaseMessagingService) this.c, (zd7) this.d);
        j24 j24Var2 = (j24) a2.b;
        if (ti2Var != null) {
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
        }
        ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify((String) a2.c, 0, ((j24) a2.b).b());
        return true;
    }

    public final boolean H() {
        return ((IOException) this.d) != null;
    }

    public final boolean I() {
        String trim;
        ArrayDeque arrayDeque = (ArrayDeque) this.c;
        if (((String) this.d) == null) {
            if (!arrayDeque.isEmpty()) {
                String str = (String) arrayDeque.poll();
                str.getClass();
                this.d = str;
                return true;
            }
            do {
                String readLine;
                try {
                    readLine = ((BufferedReader) this.b).readLine();
                } catch (IOException exception) {
                    di.<RuntimeException>throwUnchecked(exception);
                    return false;
                }
                this.d = readLine;
                if (readLine == null) {
                    return false;
                }
                trim = readLine.trim();
                this.d = trim;
            } while (trim.isEmpty());
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0052, code lost:

        if (r1.d != r11) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0076, code lost:

        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0074, code lost:

        if (r1.d != r11) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J(j81 j81Var, Uri uri, Map map, long j, long j2, i45 i45Var) {
        try {
        xs1 xs1Var;
        bc1 bc1Var = new bc1(j81Var, j, j2);
        this.d = bc1Var;
        if (((xs1) this.c) != null) {
            return;
        }
        xs1[] b = ((at1) this.b).b(uri, map);
        int length = b.length;
        qj2 qj2Var = sj2.b;
        uz7.b(length, "expectedSize");
        pj2 pj2Var = new pj2(length);
        boolean z = true;
        byte b2 = 0;
        if (b.length == 1) {
            xs1Var = b[0];
            this.c = xs1Var;
        } else {
            int length2 = b.length;
            int i = 0;
            while (true) {
                if (i >= length2) {
                    break;
                }
                xs1 xs1Var2 = b[i];
                try {
                } catch (Throwable th) {
                    if (((xs1) this.c) == null && bc1Var.d != j) {
                        z = false;
                    }
                    wy8.p(z);
                    bc1Var.f = 0;
                    throw th;
                }
                if (xs1Var2.sniff(bc1Var)) {
                    this.c = xs1Var2;
                    bc1Var.f = 0;
                    break;
                }
                pj2Var.d(xs1Var2.getSniffFailureDetails());
                if (((xs1) this.c) == null) {
                }
                boolean z2 = true;
                wy8.p(z2);
                bc1Var.f = 0;
                i++;
            }
            xs1 xs1Var3 = (xs1) this.c;
            if (xs1Var3 == null) {
                String str = "None of the available extractors (" + new gp2(", ", (byte) 0).d(ut8.b(sj2.r(b), new m50(b2))) + ") could read the stream.";
                uri.getClass();
                di.<RuntimeException>throwUnchecked(new wr6(str, pj2Var.f()));
            }
            xs1Var = xs1Var3;
        }
        xs1Var.init(i45Var);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final boolean K(rh3 rh3Var) {
        Z();
        return ((qi) this.c).get(rh3Var) != null;
    }

    public final boolean L() {
        return ((py2) this.c) != null;
    }

    public final boolean M(rh3 rh3Var, int i) {
        Z();
        qz0 qz0Var = (qz0) ((qi) this.c).get(rh3Var);
        wi3 wi3Var = (wi3) ((WeakReference) this.d).get();
        if (qz0Var == null || !qz0Var.e.a(i) || wi3Var == null) {
            return false;
        }
        wi3Var.t();
        return wi3Var.t.i().a(i);
    }

    public final boolean N(rh3 rh3Var, int i) {
        Z();
        qz0 qz0Var = (qz0) ((qi) this.c).get(rh3Var);
        if (qz0Var != null) {
            mr5 mr5Var = qz0Var.d;
            mr5Var.getClass();
            wy8.f("Use contains(Command) for custom command", i != 0);
            Iterator<lr5> it = mr5Var.a.iterator();
            while (it.hasNext()) {
                if (((lr5) it.next()).a == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean O(rh3 rh3Var, lr5 lr5Var) {
        Z();
        qz0 qz0Var = (qz0) ((qi) this.c).get(rh3Var);
        if (qz0Var == null) {
            return false;
        }
        ek2 ek2Var = qz0Var.d.a;
        lr5Var.getClass();
        return ek2Var.contains(lr5Var) || gw0.i(lr5Var.b);
    }

    public final String P() {
        if (!I()) {
            bq2.h();
            return null;
        }
        String str = (String) this.d;
        this.d = null;
        return str;
    }

    public final void Q(ry2 ry2Var) {
        ob5 ob5Var = (ob5) this.b;
        py2 py2Var = (py2) this.c;
        if (py2Var != null) {
            py2Var.a(true);
        }
        if (ry2Var != null) {
            ob5Var.execute(new cn2((Object) ry2Var, (byte) 13));
        }
        bq2 bq2Var = ob5Var.b;
        ob5Var.a.shutdown();
    }

    public final void R(tc tcVar) {
        ey4 ey4Var = (ey4) ((HashMap) this.b).remove(tcVar);
        ey4Var.getClass();
        cd1 cd1Var = (cd1) ((dd1) this.d).o.get(ey4Var);
        if (cd1Var != null) {
            synchronized (cd1Var) {
                cd1Var.d--;
            }
        }
    }

    public final void S(rh3 rh3Var) {
        ArrayList arrayList;
        Z();
        qz0 qz0Var = (qz0) ((qi) this.c).remove(rh3Var);
        if (qz0Var != null) {
            ((qi) this.b).remove(qz0Var.a);
            v30 v30Var = qz0Var.b;
            synchronized (v30Var.c) {
                v30Var.b = true;
                arrayList = new ArrayList(((qi) v30Var.d).values());
                ((qi) v30Var.d).clear();
            }
            int size = arrayList.size();
            byte b = 0;
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((br5) obj).o();
            }
            wi3 wi3Var = (wi3) ((WeakReference) this.d).get();
            if (wi3Var == null || wi3Var.i()) {
                return;
            }
            et6.X(wi3Var.l, new mz0(wi3Var, rh3Var, b));
        }
    }

    public final void U(zr zrVar, int i, boolean z) {
        char c;
        vr vrVar = (vr) this.c;
        Context context = (Context) this.d;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = zrVar.a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer allocate = ByteBuffer.allocate(4);
        o05 o05Var = zrVar.c;
        adler32.update(allocate.putInt(p05.a(o05Var)).array());
        byte[] bArr = zrVar.b;
        if (bArr != null) {
            adler32.update(bArr);
        }
        int value = (int) adler32.getValue();
        if (!z) {
            Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                JobInfo next = it.next();
                int i2 = next.getExtras().getInt("attemptNumber");
                if (next.getId() == value) {
                    if (i2 >= i) {
                        yt8.a(zrVar, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((ni5) this.b).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(p05.a(o05Var))});
        try {
            Long valueOf = rawQuery.moveToNext() ? Long.valueOf(rawQuery.getLong(0)) : 0L;
            rawQuery.close();
            long longValue = valueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(vrVar.a(o05Var, longValue, i));
            Set set = ((wr) vrVar.b.get(o05Var)).c;
            Long l2 = valueOf;
            if (set.contains(hk5.a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(hk5.c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(hk5.b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", p05.a(o05Var));
            if (bArr != null) {
                c = 0;
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            } else {
                c = 0;
            }
            builder.setExtras(persistableBundle);
            Integer valueOf2 = Integer.valueOf(value);
            Long valueOf3 = Long.valueOf(vrVar.a(o05Var, longValue, i));
            Integer valueOf4 = Integer.valueOf(i);
            Object[] objArr = new Object[5];
            objArr[c] = zrVar;
            objArr[1] = valueOf2;
            objArr[2] = valueOf3;
            objArr[3] = l2;
            objArr[4] = valueOf4;
            String c2 = yt8.c("JobInfoScheduler");
            if (Log.isLoggable(c2, 3)) {
                Log.d(c2, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    public final void V(String str) {
        if (str != null) {
            this.b = str;
        } else {
            f67.j("Null backendName");
        }
    }

    public final void W(qy2 qy2Var, ny2 ny2Var, int i) {
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        this.d = null;
        py2 py2Var = new py2(this, myLooper, qy2Var, ny2Var, i, SystemClock.elapsedRealtime());
        wy8.p(((py2) this.c) == null);
        this.c = py2Var;
        py2Var.b();
    }

    public final FileOutputStream X() throws IOException {
        File file = (File) this.c;
        File file2 = (File) this.d;
        if (file2.exists()) {
            T(file2, (File) this.b);
        }
        try {
            return new FileOutputStream(file);
        } catch (FileNotFoundException unused) {
            if (!file.getParentFile().mkdirs()) {
                throw new IOException("Failed to create directory for " + file);
            }
            try {
                return new FileOutputStream(file);
            } catch (FileNotFoundException e2) {
                throw new IOException("Failed to create new file " + file, e2);
            }
        }
    }

    public final synchronized void Y() {
        ((dd1) this.d).c.F();
    }

    public final void Z() {
        wi3 wi3Var = (wi3) ((WeakReference) this.d).get();
        if (wi3Var != null) {
            wy8.p(Looper.myLooper() == wi3Var.l.getLooper());
        }
    }

    @Override // il2
    public final Uri a() {
        return (Uri) this.b;
    }

    @Override // ty2
    public final void b() {
        IOException iOException = (IOException) this.d;
        if (iOException != null) {
            di.<RuntimeException>throwUnchecked(iOException);
        }
        py2 py2Var = (py2) this.c;
        if (py2Var != null) {
            int i = py2Var.a;
            IOException iOException2 = py2Var.e;
            if (iOException2 != null && py2Var.f > i) {
                di.<RuntimeException>throwUnchecked(iOException2);
            }
        }
    }

    @Override // c53
    public final boolean c(View view) {
        return true;
    }

    @Override // c53
    public final float d(RecyclerListView recyclerListView) {
        hh1 hh1Var = (hh1) this.b;
        return DialogsActivity.j2(hh1Var.a, hh1Var.b);
    }

    @Override // c53
    public final boolean e() {
        return false;
    }

    @Override // il2
    public final Uri g() {
        return (Uri) this.d;
    }

    @Override // il2
    public final ClipDescription getDescription() {
        return (ClipDescription) this.c;
    }

    @Override // c53
    public final boolean h(View view) {
        return DialogsActivity.w1((DialogsActivity.ViewPage) ((rs0) this.c).b, view);
    }

    @Override // c53
    public final boolean i() {
        return false;
    }

    @Override // c53
    public final float j(View view) {
        return view.getWidth() * 0.5f;
    }

    @Override // y42
    public final void k(Throwable th) {
        pj3 pj3Var = (pj3) this.d;
        qi qiVar = pj3Var.g;
        qj3 qj3Var = (qj3) this.b;
        pj3Var.h.remove(qj3Var);
    }

    @Override // il2
    public final Object l() {
        return null;
    }

    public final void n(Object obj, rh3 rh3Var, mr5 mr5Var, vx4 vx4Var) {
        qi qiVar = (qi) this.c;
        Z();
        rh3 A = A(obj);
        if (A != null) {
            qz0 qz0Var = (qz0) qiVar.get(A);
            qz0Var.getClass();
            qz0Var.d = mr5Var;
            qz0Var.e = vx4Var;
            return;
        }
        ((qi) this.b).put(obj, rh3Var);
        kg6 kg6Var = kg6.a;
        nm6 nm6Var = nm6.b;
        wi3 wi3Var = (wi3) ((WeakReference) this.d).get();
        if (wi3Var != null) {
            wi3Var.t();
            ky4 ky4Var = wi3Var.t;
            kg6Var = ky4Var.L0();
            if (ky4Var.f0(30)) {
                nm6Var = ky4Var.Y();
            }
        }
        qiVar.put(rh3Var, new qz0(obj, new v30((byte) 2), mr5Var, vx4Var, kg6Var, nm6Var));
    }

    public final void o(rh3 rh3Var, int i, pz0 pz0Var) {
        Z();
        qz0 qz0Var = (qz0) ((qi) this.c).get(rh3Var);
        if (qz0Var != null) {
            vx4 vx4Var = qz0Var.g;
            vx4Var.getClass();
            ux4 ux4Var = new ux4(vx4Var);
            ux4Var.a.b(i);
            qz0Var.g = ux4Var.b();
            qz0Var.c.add(pz0Var);
        }
    }

    @Override // c53
    public final void onFrame() {
        ((zg0) this.d).run();
    }

    @Override // y42
    public final void onSuccess(Object obj) {
        ph3 ph3Var = (ph3) obj;
        ((pj3) this.d).g.remove((qj3) this.b);
        List list = (List) ((pj3) this.d).h.remove((qj3) this.b);
        if (((pj3) this.d).i.i() || ph3Var == null) {
            return;
        }
        di diVar = ((pj3) this.d).f;
        rh3 rh3Var = (rh3) this.c;
        diVar.n(rh3Var.a, rh3Var, ph3Var.a, ph3Var.b);
        wi3 wi3Var = ((pj3) this.d).i;
        rh3 rh3Var2 = (rh3) this.c;
        if (!wi3Var.x || !wi3.j(rh3Var2)) {
            wi3Var.e.getClass();
        }
        pj3 pj3Var = (pj3) this.d;
        bl blVar = pj3Var.l;
        rh3 rh3Var3 = (rh3) this.c;
        long j = pj3Var.s;
        blVar.removeMessages(1001, rh3Var3);
        blVar.sendMessageDelayed(blVar.obtainMessage(1001, rh3Var3), j);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                oj3 callback = (oj3) it.next();
                try {
                    callback.a((rh3) this.c);
                } catch (android.os.RemoteException exception) {
                    ak7.g("MediaSessionLegacyStub", "Exception in " + this.c, exception);
                }
            }
        }
    }

    public final zr p() {
        String str = ((String) this.b) == null ? " backendName" : "";
        if (((o05) this.d) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new zr((String) this.b, (byte[]) this.c, (o05) this.d);
        }
        le6.f("Missing required properties:".concat(str));
        return null;
    }

    public final void q() {
        py2 py2Var = (py2) this.c;
        py2Var.getClass();
        py2Var.a(false);
    }

    public final void r() {
        oi3 oi3Var = (oi3) this.b;
        if (oi3Var != null) {
            int i = ((a82) this.d).n.d;
            bi3 bi3Var = oi3Var.a;
            bi3Var.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i);
            bi3Var.a.setPlaybackToLocal(builder.build());
            this.c = null;
        }
    }

    public final void t(Bundle bundle) {
        HashSet hashSet = (HashSet) this.c;
        String string = ((Context) this.d).getString(2131689503);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (rk2.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    u((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e2) {
                throw new vx0(e2);
            }
        }
    }

    public final String toString() {
        switch (this.a) {
            case Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED /* 29 */:
                StringBuilder sb = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                mv3 mv3Var = null;
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    mv3 mv3Var2 = (mv3) obj;
                    if (mv3Var != null) {
                        sb.append(",");
                    }
                    sb.append(mv3Var2.toString());
                    mv3Var = mv3Var2;
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public final Object u(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = (HashMap) this.b;
        if (q29.b()) {
            try {
                q29.a(cls.getSimpleName());
            } finally {
                Trace.endSection();
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        if (hashMap.containsKey(cls)) {
            obj = hashMap.get(cls);
        } else {
            hashSet.add(cls);
            try {
                rk2 rk2Var = (rk2) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> a = rk2Var.a();
                if (!a.isEmpty()) {
                    for (Class cls2 : a) {
                        if (!hashMap.containsKey(cls2)) {
                            u(cls2, hashSet);
                        }
                    }
                }
                obj = rk2Var.b((Context) this.d);
                hashSet.remove(cls);
                hashMap.put(cls, obj);
            } catch (Throwable th) {
                throw new vx0(th);
            }
        }
        return obj;
    }

    public final void v(qz0 qz0Var) {
        byte b;
        hx2 hx2Var;
        wi3 wi3Var = (wi3) ((WeakReference) this.d).get();
        if (wi3Var == null) {
            return;
        }
        Z();
        do {
            pz0 pz0Var = (pz0) qz0Var.c.poll();
            b = 0;
            if (pz0Var == null) {
                qz0Var.f = false;
                return;
            }
            AtomicReference atomicReference = new AtomicReference();
            A(qz0Var.a);
            atomicReference.set(pz0Var.run());
            hx2Var = (hx2) atomicReference.get();
        } while (hx2Var.isDone());
        hx2Var.a(new oz0(this, wi3Var, qz0Var, b), uj1.a);
    }

    public final void w(final rh3 rh3Var) {
        Z();
        qz0 qz0Var = (qz0) ((qi) this.c).get(rh3Var);
        if (qz0Var != null) {
            qz0Var.g = vx4.b;
            qz0Var.c.add(new pz0() { // from class: nz0
                public final rh3 b = rh3Var;

                @Override // pz0
                public final hx2 run() {
                    wi3 wi3Var = (wi3) ((WeakReference) di.this.d).get();
                    if (wi3Var != null) {
                        wi3Var.n(this.b);
                    }
                    return hj2.b;
                }
            });
            if (qz0Var.f) {
                return;
            }
            qz0Var.f = true;
            v(qz0Var);
        }
    }

    public final jl1 x(zd3 zd3Var) {
        vb1 vb1Var;
        zd3Var.b.getClass();
        rd3 rd3Var = zd3Var.b.c;
        if (rd3Var == null) {
            return (jl1) jl1.m;
        }
        synchronized (this.b) {
            if (!rd3Var.equals((rd3) this.c)) {
                this.c = rd3Var;
                this.d = s(rd3Var);
            }
            vb1Var = (vb1) this.d;
            vb1Var.getClass();
        }
        return vb1Var;
    }

    public rx y() {
        int[] iArr;
        z33 z33Var = (z33) this.b;
        int i = z33Var.a;
        int i2 = z33Var.b;
        rx rxVar = new rx(i, i2);
        if (((byte[]) this.c).length < i) {
            this.c = new byte[i];
        }
        int i3 = 0;
        while (true) {
            iArr = (int[]) this.d;
            if (i3 >= 32) {
                break;
            }
            iArr[i3] = 0;
            i3++;
        }
        for (int i4 = 1; i4 < 5; i4++) {
            byte[] b = z33Var.b((i2 * i4) / 5, (byte[]) this.c);
            int i5 = (i << 2) / 5;
            for (int i6 = i / 5; i6 < i5; i6++) {
                int i7 = (b[i6] & 255) >> 3;
                iArr[i7] = iArr[i7] + 1;
            }
        }
        int length = iArr.length;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = iArr[i11];
            if (i12 > i8) {
                i10 = i11;
                i8 = i12;
            }
            if (i12 > i9) {
                i9 = i12;
            }
        }
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < length; i15++) {
            int i16 = i15 - i10;
            int i17 = iArr[i15] * i16 * i16;
            if (i17 > i14) {
                i13 = i15;
                i14 = i17;
            }
        }
        if (i10 <= i13) {
            int i18 = i10;
            i10 = i13;
            i13 = i18;
        }
        if (i10 - i13 <= length / 16) {
            di.<RuntimeException>throwUnchecked(s14.a());
        }
        int i19 = i10 - 1;
        int i20 = -1;
        int i21 = i19;
        while (i19 > i13) {
            int i22 = i19 - i13;
            int i23 = (i9 - iArr[i19]) * (i10 - i19) * i22 * i22;
            if (i23 > i20) {
                i21 = i19;
                i20 = i23;
            }
            i19--;
        }
        int i24 = i21 << 3;
        byte[] a = z33Var.a();
        for (int i25 = 0; i25 < i2; i25++) {
            int i26 = i25 * i;
            for (int i27 = 0; i27 < i; i27++) {
                if ((a[i26 + i27] & 255) < i24) {
                    rxVar.c(i27, i25);
                }
            }
        }
        return rxVar;
    }

    public final sj2 z() {
        Z();
        return sj2.q(((qi) this.b).values());
    }

    @Override // il2
    public final void f() {
    }

    @Override // il2
    public final void m() {
    }

    public /* synthetic */ di(Context context, Object obj, Object obj2, byte b) {
        this.a = b;
        this.d = context;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ di(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ di(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public di(CastDevice castDevice, ur9 ur9Var) {
        this.a = (byte) 8;
        vy8.i(castDevice, "CastDevice parameter cannot be null");
        this.b = castDevice;
        this.c = ur9Var;
    }

    public di(z33 z33Var) {
        this.a = (byte) 1;
        this.b = z33Var;
        this.c = h;
        this.d = new int[32];
    }

    public di(FirebaseMessagingService firebaseMessagingService, zd7 zd7Var, ExecutorService executorService) {
        this.a = (byte) 18;
        this.b = executorService;
        this.c = firebaseMessagingService;
        this.d = zd7Var;
    }

    public di(File file) {
        this.a = (byte) 4;
        this.b = file;
        this.c = new File(file.getPath() + ".new");
        this.d = new File(file.getPath() + ".bak");
    }

    public di(wi3 wi3Var) {
        this.a = (byte) 13;
        this.b = new qi(0);
        this.c = new qi(0);
        this.d = new WeakReference(wi3Var);
    }

    public di(Context context) {
        this.a = (byte) 0;
        this.d = context.getApplicationContext();
        this.c = new HashSet();
        this.b = new HashMap();
    }

    public di(byte[] bArr, hx2 hx2Var) {
        this.a = (byte) 7;
        this.b = bArr;
        this.c = null;
        this.d = hx2Var;
    }

    public di(he3 he3Var, hx2 hx2Var) {
        this.a = (byte) 7;
        this.b = he3Var.k;
        this.c = he3Var.n;
        this.d = hx2Var;
    }

    public di(fo[] foVarArr) {
        this.a = (byte) 15;
        gv5 gv5Var = new gv5();
        gv5Var.m = 0;
        gv5Var.o = 0;
        gv5Var.p = 0;
        byte[] bArr = et6.b;
        gv5Var.n = bArr;
        gv5Var.q = bArr;
        fx5 fx5Var = new fx5();
        fx5Var.b = 1.0f;
        fx5Var.c = 1.0f;
        ao aoVar = ao.e;
        fx5Var.d = aoVar;
        fx5Var.e = aoVar;
        fx5Var.f = aoVar;
        fx5Var.g = aoVar;
        ByteBuffer byteBuffer = fo.a;
        fx5Var.j = byteBuffer;
        fx5Var.k = byteBuffer;
        fo[] foVarArr2 = new fo[foVarArr.length + 2];
        this.b = foVarArr2;
        System.arraycopy(foVarArr, 0, foVarArr2, 0, foVarArr.length);
        this.c = gv5Var;
        this.d = fx5Var;
        foVarArr2[foVarArr.length] = gv5Var;
        foVarArr2[foVarArr.length + 1] = fx5Var;
    }

    public di(byte b) {
        this.a = b;
        switch (b) {
            case 16:
                this.b = new Object();
                break;
            case 20:
                this.b = new ls();
                this.c = null;
                this.d = null;
                break;
            default:
                this.b = new yo0();
                this.c = "";
                this.d = "";
                break;
        }
    }

    public di(Signature signature) {
        this.a = (byte) 19;
        this.b = signature;
        this.c = null;
        this.d = null;
    }

    public di(Cipher cipher) {
        this.a = (byte) 19;
        this.c = cipher;
        this.b = null;
        this.d = null;
    }

    public di(Mac mac) {
        this.a = (byte) 19;
        this.d = mac;
        this.c = null;
        this.b = null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void throwUnchecked(Throwable throwable) throws T {
        throw (T) throwable;
    }

    public di(String str) {
        this((Object) new ob5(Executors.newSingleThreadExecutor(new xy0("ExoPlayer:Loader:".concat(str), (byte) 1)), new bq2((byte) 9)), (byte) 2);
        String str2 = et6.a;
    }

    public di(w72 w72Var) {
        this.a = (byte) 3;
        this.b = w72Var;
        this.c = Choreographer.getInstance();
        this.d = new oe(this);
    }

    public /* synthetic */ di(byte b, boolean z) {
        this.a = b;
    }

    public di(dd1 dd1Var, ey4 ey4Var) {
        this.a = (byte) 17;
        this.d = dd1Var;
        this.b = new HashMap();
        this.c = ey4Var;
    }

    public di(pj3 pj3Var, qj3 qj3Var, mj3 mj3Var, rh3 rh3Var) {
        this.a = (byte) 28;
        this.d = pj3Var;
        this.b = qj3Var;
        this.c = rh3Var;
    }

    public di(a82 a82Var, oi3 oi3Var) {
        this.a = (byte) 21;
        this.d = a82Var;
        this.b = oi3Var;
    }

    public di(ArrayDeque arrayDeque, BufferedReader bufferedReader) {
        this.a = (byte) 22;
        this.c = arrayDeque;
        this.b = bufferedReader;
    }
}
