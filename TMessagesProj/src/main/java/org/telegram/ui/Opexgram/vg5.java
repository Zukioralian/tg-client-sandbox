package org.telegram.ui.Opexgram;
import android.app.Dialog;
import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import androidx.car.app.navigation.model.Maneuver;
import androidx.recyclerview.widget.RecyclerView;
import java.io.EOFException;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;

public final class vg5 implements fx2, sm3, q44, dm3, g44, z45, ty2, c02, e6, vo, qw6 {
    public static vg5 c;
    public static final wg5 d = new wg5(0, 0, 0, false, false);
    public static final Object e = new Object();
    public static volatile vg5 f;
    public final /* synthetic */ byte a;
    public Object b;

    public vg5(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                this.b = new CopyOnWriteArrayList();
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                this.b = new w72((Object) x52.l, (byte) 26);
                break;
            case 23:
                this.b = new sr4(10);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                this.b = Collections.newSetFromMap(new WeakHashMap());
                break;
            default:
                this.b = new AtomicInteger(0);
                break;
        }
    }

    public static kx2 i(Looper looper, Object obj, String str) {
        vy8.i(obj, "Listener must not be null");
        vy8.i(looper, "Looper must not be null");
        return new kx2(looper, obj, str);
    }

    public static synchronized vg5 n() {
        vg5 vg5Var;
        synchronized (vg5.class) {
            vg5Var = c;
            if (vg5Var == null) {
                vg5Var = new vg5((byte) 0, false);
                c = vg5Var;
            }
        }
        return vg5Var;
    }

    public static vg5 o(Context context) {
        vg5 vg5Var;
        synchronized (e) {
            if (f == null) {
                Context applicationContext = context.getApplicationContext();
                boolean z = false;
                vg5 vg5Var2 = new vg5((byte) 1, z);
                pr1 pr1Var = new pr1((byte) 17, z);
                pr1Var.b = applicationContext;
                pr1Var.c = applicationContext.getContentResolver();
                vg5Var2.b = pr1Var;
                f = vg5Var2;
            }
            vg5Var = f;
        }
        return vg5Var;
    }

    @Override // vo
    public final void A(Exception exc) {
        po poVar;
        ak7.d("MediaCodecAudioRenderer", "Audio sink error", exc);
        poVar = p83.access$300((p83) this.b);
        Handler handler = poVar.a;
        if (handler != null) {
            handler.post(new ko(poVar, exc, (byte) 1));
        }
    }

    @Override // vo
    public final void B() {
        ((p83) this.b).onPositionDiscontinuity();
    }

    @Override // vo
    public final void G() {
        bc5 wakeupListener;
        wakeupListener = ((p83) this.b).getWakeupListener();
        if (wakeupListener != null) {
            ((as1) wakeupListener).a();
        }
    }

    @Override // g44
    public final Object J() {
        Type type = (Type) this.b;
        if (!(type instanceof ParameterizedType)) {
            bw0.g(type, "Invalid EnumMap type: ");
            return null;
        }
        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        if (type2 instanceof Class) {
            return new EnumMap((Class) type2);
        }
        bw0.g(type, "Invalid EnumMap type: ");
        return null;
    }

    @Override // sm3
    public final boolean K(zl3 zl3Var) {
        Window.Callback callback = ((xf) this.b).f.getCallback();
        if (callback == null) {
            return true;
        }
        callback.onMenuOpened(108, zl3Var);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0041, code lost:

        if (r4 == 1) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0045, code lost:

        if (r4 == 3) goto L19;
     */
    @Override // q44
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L(Object obj) {
        boolean z;
        Dialog dialog;
        Dialog dialog2;
        Dialog dialog3;
        switch (this.a) {
            case 7:
                dx dxVar = (dx) this.b;
                if (((Boolean) obj).booleanValue()) {
                    if (dxVar.k()) {
                        dxVar.p(dxVar.getString(2131689611));
                    }
                    px pxVar = dxVar.b;
                    if (pxVar.l) {
                        Executor executor = pxVar.b;
                        if (executor == null) {
                            executor = new bx((byte) 1);
                        }
                        executor.execute(new uw(dxVar, (byte) 0));
                    } else {
                        Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
                    }
                    px pxVar2 = dxVar.b;
                    ay3 ay3Var = pxVar2.s;
                    if (ay3Var == null) {
                        ay3Var = new ay3();
                        pxVar2.s = ay3Var;
                    }
                    px.f(ay3Var, Boolean.FALSE);
                    break;
                }
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                qu2 qu2Var = (qu2) obj;
                eg1 eg1Var = (eg1) this.b;
                if (qu2Var != null) {
                    z = eg1.access$200(eg1Var);
                    if (z) {
                        View requireView = eg1Var.requireView();
                        if (requireView.getParent() != null) {
                            le6.f("DialogFragment can not be attached to a container view");
                            break;
                        } else {
                            dialog = eg1.access$000(eg1Var);
                            if (dialog != null) {
                                if (l22.G(3)) {
                                    StringBuilder sb = new StringBuilder("DialogFragment ");
                                    sb.append(this);
                                    sb.append(" setting the content view on ");
                                    dialog3 = eg1.access$000(eg1Var);
                                    sb.append(dialog3);
                                    Log.d("FragmentManager", sb.toString());
                                }
                                dialog2 = eg1.access$000(eg1Var);
                                dialog2.setContentView(requireView);
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                Integer num = (Integer) obj;
                dx1 dx1Var = (dx1) this.b;
                Handler handler = dx1Var.a;
                cn2 cn2Var = dx1Var.b;
                handler.removeCallbacks(cn2Var);
                int intValue = num.intValue();
                if (dx1Var.f != null) {
                    int i = dx1Var.c.w;
                    Context context = dx1Var.getContext();
                    Drawable drawable = null;
                    if (context == null) {
                        Log.w("FingerprintFragment", "Unable to get asset. Context is null.");
                    } else {
                        int i2 = 2131231201;
                        if (i != 0 || intValue != 1) {
                            if (i == 1 && intValue == 2) {
                                i2 = 2131231200;
                            } else {
                                if (i == 2) {
                                }
                                if (i == 1) {
                                }
                            }
                        }
                        drawable = context.getDrawable(i2);
                    }
                    if (drawable != null) {
                        dx1Var.f.setImageDrawable(drawable);
                        if ((i != 0 || intValue != 1) && ((i == 1 && intValue == 2) || (i == 2 && intValue == 1))) {
                            bx1.a(drawable);
                        }
                        dx1Var.c.w = intValue;
                    }
                }
                int intValue2 = num.intValue();
                TextView textView = dx1Var.h;
                if (textView != null) {
                    textView.setTextColor(intValue2 == 2 ? dx1Var.d : dx1Var.e);
                }
                handler.postDelayed(cn2Var, 2000L);
                break;
        }
    }

    @Override // vo
    public final void a(int i) {
        po poVar;
        s33 s33Var;
        s33 s33Var2;
        p83 p83Var = (p83) this.b;
        if (Build.VERSION.SDK_INT >= 35) {
            s33Var = p83.access$700(p83Var);
            if (s33Var != null) {
                s33Var2 = p83.access$700(p83Var);
                s33Var2.d(i);
            }
        }
        poVar = p83.access$300(p83Var);
        Handler handler = poVar.a;
        if (handler != null) {
            handler.post(new v8((Object) poVar, i, (byte) 4));
        }
    }

    @Override // ty2
    public final void b() {
        try {
        s71 s71Var = (s71) this.b;
        s71Var.F.b();
        IOException iOException = s71Var.H;
        if (iOException != null) {
            throw iOException;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // sm3
    public final void c(zl3 zl3Var, boolean z) {
        ((xf) this.b).h(zl3Var);
    }

    @Override // c02
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    @Override // vo
    public final void d(boolean z) {
        po poVar;
        poVar = p83.access$300((p83) this.b);
        Handler handler = poVar.a;
        if (handler != null) {
            handler.post(new n((byte) 3, poVar, z));
        }
    }

    @Override // e6
    public final void e(Object obj) {
        d6 d6Var = (d6) obj;
        l22 l22Var = (l22) this.b;
        i22 i22Var = (i22) l22Var.C.pollFirst();
        if (i22Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = i22Var.a;
        int i = i22Var.b;
        m12 n = l22Var.c.n(str);
        if (n != null) {
            n.onActivityResult(i, d6Var.a, d6Var.b);
            return;
        }
        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
    }

    @Override // vo
    public final void f(long j) {
        po poVar;
        p83 p83Var = (p83) this.b;
        byte b = 1;
        p83.access$202(p83Var, true);
        poVar = p83.access$300(p83Var);
        Handler handler = poVar.a;
        if (handler != null) {
            handler.post(new kj(poVar, j, b));
        }
    }

    @Override // dm3
    public final void g(zl3 zl3Var, em3 em3Var) {
        ((ma0) this.b).f.removeCallbacksAndMessages(zl3Var);
    }

    @Override // z45
    public final Object get() {
        return new di((Context) ((nl2) this.b).a, (Object) new wv3((byte) 24), (Object) new dc9((byte) 23), (byte) 14);
    }

    public final h71 h() {
        Context context = (Context) this.b;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        h71 h71Var = new h71();
        h71Var.a = lk1.a(mj7.a);
        nl2 nl2Var = new nl2(context);
        h71Var.b = nl2Var;
        h71Var.c = lk1.a(new pr1((Object) nl2Var, (Object) new vg5((Object) nl2Var, (byte) 12), (byte) 19));
        nl2 nl2Var2 = h71Var.b;
        h71Var.d = new j53((Object) nl2Var2, (byte) 29);
        z45 a = lk1.a(new pr1((Object) h71Var.d, (Object) lk1.a((z45) new zd7(nl2Var2)), (byte) 28));
        h71Var.e = a;
        su0 su0Var = new su0((byte) 22);
        nl2 nl2Var3 = h71Var.b;
        pw3 pw3Var = new pw3((Object) nl2Var3, (Object) a, (Object) su0Var, (byte) 3);
        z45 z45Var = h71Var.a;
        z45 z45Var2 = h71Var.c;
        wv0 wv0Var = new wv0((byte) 5);
        wv0Var.a = z45Var;
        wv0Var.b = z45Var2;
        wv0Var.c = pw3Var;
        wv0Var.d = a;
        wv0Var.e = a;
        sk6 sk6Var = new sk6();
        sk6Var.a = nl2Var3;
        sk6Var.b = z45Var2;
        sk6Var.c = a;
        sk6Var.d = pw3Var;
        sk6Var.e = z45Var;
        sk6Var.f = a;
        sk6Var.h = a;
        h71Var.f = lk1.a(new pw3((Object) wv0Var, (Object) sk6Var, (Object) new ir5(z45Var, a, pw3Var, a, (byte) 26), (byte) 7));
        return h71Var;
    }

    @Override // vo
    public final void j(dc9 dc9Var) {
        po poVar;
        poVar = p83.access$300((p83) this.b);
        Handler handler = poVar.a;
        if (handler != null) {
            handler.post(new no(poVar, dc9Var, (byte) 0));
        }
    }

    @Override // dm3
    public final void k(zl3 zl3Var, em3 em3Var) {
        ma0 ma0Var = (ma0) this.b;
        Handler handler = ma0Var.f;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = ma0Var.l;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (zl3Var == ((la0) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        handler.postAtTime(new ka0(this, i2 < arrayList.size() ? (la0) arrayList.get(i2) : null, em3Var, zl3Var), zl3Var, SystemClock.uptimeMillis() + 200);
    }

    @Override // vo
    public final void l() {
        p83.access$102((p83) this.b, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:237:0x033b, code lost:

        throw u02.a();
     */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0397 A[LOOP:21: B:146:0x022e->B:193:0x0397, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0362 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final oa1 m(ax1 ax1Var) {
        try {
        uv3 uv3Var;
        xp1 xp1Var;
        int i = 0;
        int e2;
        int e3;
        gu6 x = ax1Var.x();
        xp1 xp1Var2 = ax1Var.w().a;
        w02 w = ax1Var.w();
        gu6 x2 = ax1Var.x();
        int i2 = yz4.F(8)[w.b];
        rx rxVar = (rx) ax1Var.b;
        int i3 = rxVar.b;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            for (int i6 = 0; i6 < i3; i6++) {
                if (xu0.a(i2, i5, i6)) {
                    rxVar.a(i6, i5);
                }
            }
        }
        int i7 = 2;
        int i8 = x2.a << 2;
        int i9 = i8 + 17;
        int i10 = x2.d;
        rx rxVar2 = new rx(i9, i9);
        rxVar2.d(0, 0, 9, 9);
        int i11 = i8 + 9;
        rxVar2.d(i11, 0, 8, 9);
        rxVar2.d(0, i11, 9, 8);
        int[] iArr = x2.b;
        int length = iArr.length;
        int i12 = 0;
        while (i12 < length) {
            int i13 = iArr[i12] - 2;
            int i14 = i7;
            for (int i15 = i4; i15 < length; i15++) {
                if ((i12 != 0 || (i15 != 0 && i15 != length - 1)) && (i12 != length - 1 || i15 != 0)) {
                    rxVar2.d(iArr[i15] - 2, i13, 5, 5);
                }
            }
            i12++;
            i7 = i14;
            i4 = 0;
        }
        int i16 = i7;
        int i17 = 6;
        int i18 = 1;
        rxVar2.d(6, 9, 1, i8);
        rxVar2.d(9, 6, i8, 1);
        if (x2.a > 6) {
            int i19 = i8 + 6;
            rxVar2.d(i19, 0, 3, 6);
            rxVar2.d(0, i19, 6, 3);
        }
        byte[] bArr = new byte[i10];
        int i20 = i3 - 1;
        int i21 = i20;
        boolean z = true;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        while (i21 > 0) {
            if (i21 == i17) {
                i21--;
            }
            int i25 = 0;
            while (i25 < i3) {
                int i26 = z ? i20 - i25 : i25;
                int i27 = i18;
                int i28 = 0;
                for (int i29 = i16; i28 < i29; i29 = 2) {
                    int i30 = i21 - i28;
                    if (!rxVar2.b(i30, i26)) {
                        i23++;
                        i24 <<= 1;
                        if (rxVar.b(i30, i26)) {
                            i24 |= 1;
                        }
                        if (i23 == 8) {
                            bArr[i22] = (byte) i24;
                            i22++;
                            i23 = 0;
                            i24 = 0;
                        }
                    }
                    i28++;
                }
                i25++;
                i18 = i27;
                i16 = 2;
            }
            z = !z;
            i21 -= 2;
            i16 = 2;
            i17 = 6;
        }
        int i31 = i18;
        if (i22 != i10) {
            throw u02.a();
        }
        if (i10 != x.d) {
            eu4.f();
            return null;
        }
        ap7 ap7Var = x.c[xp1Var2.ordinal()];
        fu6[] fu6VarArr = (fu6[]) ap7Var.b;
        byte b = ap7Var.a;
        int i32 = 0;
        for (fu6 fu6Var : fu6VarArr) {
            i32 += fu6Var.a;
        }
        ap7[] ap7VarArr = new ap7[i32];
        int i33 = 0;
        for (fu6 fu6Var2 : fu6VarArr) {
            int i34 = 0;
            while (i34 < fu6Var2.a) {
                byte b2 = fu6Var2.b;
                ap7VarArr[i33] = new ap7(b2, new byte[b + b2]);
                i34++;
                i33++;
            }
        }
        int length2 = ((byte[]) ap7VarArr[0].b).length;
        int i35 = i32 - 1;
        while (i35 >= 0 && ((byte[]) ap7VarArr[i35].b).length != length2) {
            i35--;
        }
        int i36 = i35 + 1;
        int i37 = length2 - b;
        int i38 = 0;
        int i39 = 0;
        while (i38 < i37) {
            int i40 = i39;
            int i41 = 0;
            while (i41 < i33) {
                ((byte[]) ap7VarArr[i41].b)[i38] = bArr[i40];
                i41++;
                i40++;
            }
            i38++;
            i39 = i40;
        }
        int i42 = i36;
        while (i42 < i33) {
            ((byte[]) ap7VarArr[i42].b)[i37] = bArr[i39];
            i42++;
            i39++;
        }
        boolean z2 = false;
        int length3 = ((byte[]) ap7VarArr[0].b).length;
        while (i37 < length3) {
            int i43 = i39;
            int i44 = 0;
            while (i44 < i33) {
                ((byte[]) ap7VarArr[i44].b)[i44 < i36 ? i37 : i37 + 1] = bArr[i43];
                i44++;
                i43++;
            }
            i37++;
            i39 = i43;
        }
        int i45 = 0;
        for (int i46 = 0; i46 < i32; i46++) {
            i45 += ap7VarArr[i46].a;
        }
        byte[] bArr2 = new byte[i45];
        int i47 = 0;
        int i48 = 0;
        int i49 = 0;
        while (i48 < i32) {
            ap7 ap7Var2 = ap7VarArr[i48];
            byte[] bArr3 = (byte[]) ap7Var2.b;
            byte b3 = ap7Var2.a;
            int length4 = bArr3.length;
            int[] iArr2 = new int[length4];
            for (int i50 = 0; i50 < length4; i50++) {
                iArr2[i50] = bArr3[i50] & 255;
            }
            try { if (false) OpexgramThrow.declare(y95.class);
                int O = ((w72) this.b).O(bArr3.length - b3, iArr2);
                for (int i51 = 0; i51 < b3; i51++) {
                    bArr3[i51] = (byte) iArr2[i51];
                }
                i47 += O;
                int i52 = i49;
                int i53 = 0;
                while (i53 < b3) {
                    bArr2[i52] = bArr3[i53];
                    i53++;
                    i52++;
                }
                i48++;
                i49 = i52;
            } catch (y95 unused) {
                ss0 ss0Var = ss0.c;
                if (s85.a) {
                    throw new ss0();
                }
                throw ss0.c;
            }
        }
        tx txVar = new tx(bArr2);
        StringBuilder sb = new StringBuilder(50);
        ArrayList arrayList = new ArrayList(i31);
        int i54 = -1;
        int i55 = -1;
        boolean z3 = false;
        boolean z4 = false;
        ke0 ke0Var = null;
        while (true) {
            try {
                int d2 = txVar.d();
                uv3 uv3Var2 = uv3.c;
                if (d2 < 4 || (e3 = txVar.e(4)) == 0) {
                    uv3Var = uv3Var2;
                } else if (e3 == 1) {
                    uv3Var = uv3.d;
                } else if (e3 == 2) {
                    uv3Var = uv3.e;
                } else if (e3 == 3) {
                    uv3Var = uv3.f;
                } else if (e3 == 4) {
                    uv3Var = uv3.h;
                } else if (e3 == 5) {
                    uv3Var = uv3.p;
                } else if (e3 == 7) {
                    uv3Var = uv3.l;
                } else if (e3 == 8) {
                    uv3Var = uv3.n;
                } else if (e3 == 9) {
                    uv3Var = uv3.r;
                } else {
                    if (e3 != 13) {
                        throw new IllegalArgumentException();
                    }
                    uv3Var = uv3.s;
                }
                int ordinal = uv3Var.ordinal();
                if (ordinal != 0) {
                    if (ordinal == 3) {
                        xp1Var = xp1Var2;
                        i = 1;
                        if (txVar.d() < 16) {
                            throw u02.a();
                        }
                        i54 = txVar.e(8);
                        i55 = txVar.e(8);
                    } else if (ordinal == 5) {
                        xp1Var = xp1Var2;
                        i = 1;
                        int e4 = txVar.e(8);
                        if ((e4 & ConnectionsManager.RequestFlagNeedQuickAck) == 0) {
                            e2 = e4 & 127;
                        } else if ((e4 & 192) == 128) {
                            e2 = ((e4 & 63) << 8) | txVar.e(8);
                        } else {
                            if ((e4 & 224) != 192) {
                                throw u02.a();
                            }
                            e2 = ((e4 & 31) << 16) | txVar.e(16);
                        }
                        HashMap hashMap = ke0.c;
                        if (e2 < 0 || e2 >= 900) {
                            break;
                        }
                        ke0Var = (ke0) ke0.c.get(Integer.valueOf(e2));
                        if (ke0Var == null) {
                            throw u02.a();
                        }
                    } else if (ordinal == 7) {
                        xp1Var = xp1Var2;
                        i = 1;
                        z3 = true;
                        z2 = true;
                    } else if (ordinal == 8) {
                        xp1Var = xp1Var2;
                        i = 1;
                        z3 = true;
                        z4 = true;
                    } else if (ordinal != 9) {
                        int e5 = txVar.e(uv3Var.a(x));
                        int ordinal2 = uv3Var.ordinal();
                        xp1Var = xp1Var2;
                        if (ordinal2 == 1) {
                            ii7.e(txVar, sb, e5);
                        } else if (ordinal2 == 2) {
                            ii7.a(txVar, sb, e5, z3);
                        } else if (ordinal2 == 4) {
                            ii7.b(txVar, sb, e5, ke0Var, arrayList);
                        } else {
                            if (ordinal2 != 6) {
                                throw u02.a();
                            }
                            ii7.d(txVar, sb, e5);
                        }
                    } else {
                        xp1Var = xp1Var2;
                        int e6 = txVar.e(4);
                        int e7 = txVar.e(uv3Var.a(x));
                        i = 1;
                        if (e6 == 1) {
                            ii7.c(txVar, sb, e7);
                        }
                    }
                    if (uv3Var != uv3Var2) {
                        oa1 oa1Var = new oa1(bArr2, sb.toString(), arrayList.isEmpty() ? null : arrayList, xp1Var.toString(), i54, i55, ke0Var != null ? z2 ? 4 : z4 ? 6 : 2 : z2 ? 3 : z4 ? 5 : i);
                        oa1Var.d = Integer.valueOf(i47);
                        return oa1Var;
                    }
                    xp1Var2 = xp1Var;
                } else {
                    xp1Var = xp1Var2;
                }
                i = 1;
                if (uv3Var != uv3Var2) {
                }
            } catch (IllegalArgumentException unused2) {
                throw u02.a();
            }
        }


        return null;
        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // fx2
    public final void onChanged(int i, int i2, Object obj) {
        ((RecyclerView.Adapter) this.b).notifyItemRangeChanged(i, i2, obj);
    }

    @Override // fx2
    public final void onInserted(int i, int i2) {
        ((RecyclerView.Adapter) this.b).notifyItemRangeInserted(i, i2);
    }

    @Override // fx2
    public final void onMoved(int i, int i2) {
        ((RecyclerView.Adapter) this.b).notifyItemMoved(i, i2);
    }

    @Override // fx2
    public final void onRemoved(int i, int i2) {
        ((RecyclerView.Adapter) this.b).notifyItemRangeRemoved(i, i2);
    }

    public final boolean p(qj3 qj3Var) {
        pr1 pr1Var = (pr1) this.b;
        tj3 tj3Var = qj3Var.a;
        pr1Var.getClass();
        int i = tj3Var.c;
        String str = tj3Var.a;
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 == 23 && str.equals("android.media.session.MediaController")) {
                return true;
            }
            ApplicationInfo applicationInfo = ((Context) pr1Var.b).getPackageManager().getApplicationInfo(str, 0);
            if (applicationInfo != null) {
                if (i2 < 28) {
                    i = applicationInfo.uid;
                }
                if (i == 1000 || i == Process.myUid() || pr1Var.K(tj3Var, "android.permission.STATUS_BAR_SERVICE") || pr1Var.K(tj3Var, "android.permission.MEDIA_CONTENT_CONTROL")) {
                    return true;
                }
                String string = Settings.Secure.getString((ContentResolver) pr1Var.c, "enabled_notification_listeners");
                if (string != null) {
                    for (String str2 : string.split(":")) {
                        ComponentName unflattenFromString = ComponentName.unflattenFromString(str2);
                        if (unflattenFromString != null && unflattenFromString.getPackageName().equals(str)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            ak7.b("MediaSessionManager", "Package " + str + " doesn't exist");
            return false;
        }
    }

    @Override // vo
    public final void q() {
        bc5 wakeupListener;
        wakeupListener = ((p83) this.b).getWakeupListener();
        if (wakeupListener != null) {
            ((as1) wakeupListener).a.e0 = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:

        r12.N(r5);
        r4 = r12.b;
        r12.O(6);
        r5 = r12.z();
        r6 = r5 + 10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0065, code lost:

        if (r13.getLength() == (-1)) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0073, code lost:

        if ((r13.g() + r5) <= r13.getLength()) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0075, code lost:

        r12 = rq5.r(r6, "Skipping ID3 tag with tagLength=", " greater than input length=");
        r12.append(r13.getLength());
        ak7.f("Id3Peeker", r12.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008e, code lost:

        if (r2 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0090, code lost:

        r2 = new byte[r6];
        java.lang.System.arraycopy(r12.a, r4, r2, 0, 10);
        r13.a(10, r5, r2);
        r2 = new li2(r14).c(r6, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a4, code lost:

        r13.h(r5);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final tu3 r(ys1 ys1Var, ji2 ji2Var, int i) {
        try {
        int i2 = 0;
        sr4 sr4Var = (sr4) this.b;
        int i3 = 0;
        tu3 tu3Var = null;
        loop0: while (true) {
            int i4 = 0;
            while (true) {
                int i5 = i4 % 10;
                int i6 = i5 + 10;
                if (i5 == 0 && i4 != 0) {
                    byte[] bArr = sr4Var.a;
                    System.arraycopy(bArr, 10, bArr, 0, 9);
                }
                int i7 = i4 == 0 ? 10 : 1;
                try {
                    ys1Var.a(i6 - i7, i7, sr4Var.a);
                    sr4Var.N(i5);
                    sr4Var.M(i6);
                    if (sr4Var.a() < 3) {
                        h12.i("position=", sr4Var.b, ", limit=", sr4Var.c);
                        return null;
                    }
                    int D = sr4Var.D();
                    sr4Var.b -= 3;
                    if (D != 4801587) {
                        if (lk7.a(sr4Var.i()) != -1) {
                            break loop0;
                        }
                    } else {
                        sr4Var.O(3);
                        int A = sr4Var.A();
                        if (A >= 2 && A <= 4) {
                            break;
                        }
                    }
                    if (i4 == 0) {
                        sr4Var.c(20);
                    }
                    i4++;
                    if (i4 > i) {
                        break loop0;
                    }
                } catch (EOFException unused) {
                }
            }
            i3 += i2;
        }
        ys1Var.j();
        ys1Var.h(i3);
        return tu3Var;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final String toString() {
        switch (this.a) {
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                return "ProviderMetadata{ componentName=" + ((ComponentName) this.b).flattenToShortString() + " }";
            default:
                return super.toString();
        }
    }

    @Override // vo
    public final void u(int i, long j, long j2) {
        po poVar;
        poVar = p83.access$300((p83) this.b);
        Handler handler = poVar.a;
        if (handler != null) {
            handler.post(new mo((Object) poVar, i, j, j2, (byte) 0));
        }
    }

    @Override // vo
    public final void w(dc9 dc9Var) {
        po poVar;
        poVar = p83.access$300((p83) this.b);
        Handler handler = poVar.a;
        if (handler != null) {
            handler.post(new no(poVar, dc9Var, (byte) 1));
        }
    }

    @Override // c02
    public final Cursor y(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient == null) {
            return null;
        }
        try {
            return contentProviderClient.query(uri, strArr, "query = ?", strArr2, null, null);
        } catch (RemoteException e2) {
            Log.w("FontsProvider", "Unable to query the content provider", e2);
            return null;
        }
    }

    @Override // vo
    public final void z() {
        ((p83) this.b).onRendererCapabilitiesChanged();
    }

    public /* synthetic */ vg5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public vg5(xh2 xh2Var) {
        this.a = (byte) 8;
        vy8.h(xh2Var);
        this.b = xh2Var;
    }

    public vg5(JSONArray jSONArray) {
        this.a = (byte) 28;
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    arrayList.add(new l15(optJSONObject));
                }
            }
        }
        this.b = arrayList;
    }

    public /* synthetic */ vg5(byte b, boolean z) {
        this.a = b;
    }

    public vg5(EditText editText) {
        this.a = (byte) 18;
        this.b = new ni3(editText, (byte) 27);
    }

    public vg5(Context context, Uri uri) {
        this.a = (byte) 20;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }
}
