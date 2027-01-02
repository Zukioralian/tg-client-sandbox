package org.telegram.ui.Opexgram;
import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.media.session.MediaSession;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import android.util.SparseBooleanArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.car.app.navigation.model.Maneuver;
import androidx.core.graphics.drawable.IconCompat;
import java.util.Collections;
import java.io.IOException;
import java.net.Socket;
import java.net.URI;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.zip.Inflater;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.FileLog;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Cells.ChatActionCell;
import org.telegram.ui.Cells.ChatMessageCell;

public final class ir5 implements d90, y42, wa6, gy0, z45 {
    public static ir5 f;
    public static final String[] h = {"Connection", "Upgrade"};
    public static final String[] l = {"Upgrade", "websocket"};
    public static final String[] n = {"Sec-WebSocket-Version", "13"};
    public static final ir4 p = new ir4();
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public ir5(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new ArrayList();
                this.c = new HashMap();
                this.d = new HashMap();
                break;
            case 6:
                Random random = new Random();
                this.d = new HashMap();
                this.e = random;
                this.b = new HashMap();
                this.c = new HashMap();
                break;
            case 7:
                this.b = "";
                this.c = "";
                this.d = "";
                this.e = new xo0();
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                this.c = new ArrayList();
                this.d = new ArrayList();
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                this.b = new sr4();
                this.c = new sr4();
                this.d = new av4();
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                this.b = new Rect();
                this.c = new Rect();
                this.d = new Rect();
                this.e = new Paint(2);
                break;
            default:
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = new ArrayDeque();
                break;
        }
    }

    public static void A(long j, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        for (Object __obj1 : hashMap.entrySet()) {
            Map.Entry entry = (Map.Entry) __obj1;
            if (((Long) entry.getValue()).longValue() <= j) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            hashMap.remove(arrayList.get(i));
        }
    }

    public static synchronized ir5 s() {
        ir5 ir5Var;
        synchronized (ir5.class) {
            ir5Var = f;
            if (ir5Var == null) {
                ir5Var = new ir5((byte) 0);
                f = ir5Var;
            }
        }
        return ir5Var;
    }

    public final Bitmap B(r75 r75Var, Bitmap bitmap, int i, int i2, int i3, int i4, boolean z) {
        int i5;
        int i6 = 0;
        int i7;
        int i8;
        int i9;
        Rect rect = (Rect) this.b;
        if (r75Var.getMeasuredWidth() <= 0) {
            return null;
        }
        k75 k75Var = r75Var.f;
        int i10 = 0;
        int i11 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i12 = 0;
        int i13 = Integer.MIN_VALUE;
        int i14 = Integer.MIN_VALUE;
        int i15 = Integer.MAX_VALUE;
        while (i12 < k75Var.getChildCount()) {
            View childAt = k75Var.getChildAt(i12);
            int left = childAt.getLeft();
            int right = childAt.getRight();
            if (childAt instanceof ChatMessageCell) {
                ChatMessageCell chatMessageCell = (ChatMessageCell) childAt;
                left = Math.max(i10, chatMessageCell.getBoundsLeft()) + childAt.getLeft();
                right = Math.min(chatMessageCell.getMeasuredWidth(), AndroidUtilities.dp(4.0f) + chatMessageCell.getBoundsRight()) + childAt.getLeft();
            } else if (childAt instanceof ChatActionCell) {
                ChatActionCell chatActionCell = (ChatActionCell) childAt;
                left = chatActionCell.getBoundsLeft() + childAt.getLeft();
                right = chatActionCell.getBoundsRight() + childAt.getLeft();
            }
            int i16 = right;
            i11 = Math.min(i11, left);
            i13 = Math.max(i13, i16);
            i15 = Math.min(i15, childAt.getTop());
            i14 = Math.max(i14, childAt.getBottom());
            i12++;
            i10 = 0;
        }
        if (i13 <= i11 || i14 <= i15) {
            return null;
        }
        rect.set(Math.max(0, i11), Math.max(0, i15), Math.min(r75Var.getMeasuredWidth(), i13), i14);
        int dp = AndroidUtilities.dp(z ? 4.0f : 12.0f);
        int i17 = dp << 1;
        int width = rect.width() + i17;
        int height = rect.height() + i17;
        float f2 = height > 8192 ? 8192.0f / height : 1.0f;
        if (width * height * f2 * f2 > 2.5165824E7f) {
            f2 = (float) Math.sqrt(2.5165824E7d / (width * height));
        }
        float f3 = width;
        try {
            Bitmap createBitmap = Bitmap.createBitmap(Math.max(1, Math.round(f3 * f2)), Math.max(1, Math.round(height * f2)), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.scale(f2, f2);
            if (z) {
                i5 = dp;
            } else if (i != 0 || bitmap == null || bitmap.isRecycled()) {
                i5 = dp;
                if (i == 2) {
                    i6 = i2;
                } else if (i == 0) {
                    i6 = -16777216;
                }
                canvas.drawColor(i6);
            } else {
                int i18 = rect.left - dp;
                Rect rect2 = (Rect) this.d;
                Rect rect3 = (Rect) this.c;
                int width2 = bitmap.getWidth();
                int height2 = bitmap.getHeight();
                i5 = dp;
                float f4 = width2;
                float max = Math.max(1.0f, f3 / f4);
                int max2 = Math.max(1, Math.round(f4 * max));
                int max3 = Math.max(1, Math.round(height2 * max));
                int i19 = -Math.max(0, Math.min(max2 - width, i18));
                int i20 = height >= max3 ? 0 : (height - max3) / 2;
                rect3.set(0, 0, width2, height2);
                int i21 = i20;
                boolean z2 = false;
                while (i21 < height) {
                    canvas.save();
                    if (z2) {
                        i7 = max2;
                        i8 = max3;
                        i9 = height;
                        canvas.scale(1.0f, -1.0f, 0.0f, (max3 / 2.0f) + i21);
                    } else {
                        i7 = max2;
                        i8 = max3;
                        i9 = height;
                    }
                    int i22 = i21 + i8;
                    rect2.set(i19, i21, i19 + i7, i22);
                    canvas.drawBitmap(bitmap, rect3, rect2, (Paint) this.e);
                    canvas.restore();
                    z2 = !z2;
                    max2 = i7;
                    i21 = i22;
                    height = i9;
                    max3 = i8;
                }
            }
            c75 c75Var = new c75();
            canvas.save();
            canvas.translate(i5 - rect.left, i5 - rect.top);
            try {
                r75Var.b(canvas, c75Var);
            } catch (Throwable th) {
                FileLog.e(th);
            }
            canvas.restore();
            if (createBitmap != null) {
                Canvas canvas2 = new Canvas(createBitmap);
                if ((i3 & 1) != 0) {
                    ArrayList arrayList = c75Var.c;
                    int size = arrayList.size();
                    int i23 = 0;
                    while (i23 < size) {
                        Object obj = arrayList.get(i23);
                        i23++;
                        c75.c(canvas2, createBitmap, (RectF) obj, false, i4);
                    }
                }
                if ((i3 & 2) != 0) {
                    ArrayList arrayList2 = c75Var.d;
                    int size2 = arrayList2.size();
                    int i24 = 0;
                    while (i24 < size2) {
                        Object obj2 = arrayList2.get(i24);
                        i24++;
                        c75.c(canvas2, createBitmap, (RectF) obj2, true, i4);
                    }
                }
            }
            return createBitmap;
        } catch (Throwable th2) {
            FileLog.e(th2);
            return null;
        }
    }

    @Override // wa6
    public final void C(byte[] bArr, int i, int i2, va6 va6Var, m01 m01Var) {
        m61 m61Var;
        int i3;
        int i4;
        int i5 = 0;
        int D;
        av4 av4Var = (av4) this.d;
        int[] iArr = av4Var.b;
        sr4 sr4Var = av4Var.a;
        sr4 sr4Var2 = (sr4) this.c;
        sr4 sr4Var3 = (sr4) this.b;
        sr4Var3.L(i + i2, bArr);
        sr4Var3.N(i);
        Inflater inflater = (Inflater) this.e;
        if (inflater == null) {
            inflater = new Inflater();
            this.e = inflater;
        }
        if (et6.R(sr4Var3, sr4Var2, inflater)) {
            sr4Var3.L(sr4Var2.c, sr4Var2.a);
        }
        int i6 = 0;
        av4Var.d = 0;
        av4Var.e = 0;
        av4Var.f = 0;
        av4Var.g = 0;
        av4Var.h = 0;
        av4Var.i = 0;
        sr4Var.K(0);
        av4Var.c = false;
        ArrayList arrayList = new ArrayList();
        while (sr4Var3.a() >= 3) {
            int i7 = sr4Var3.c;
            int A = sr4Var3.A();
            int H = sr4Var3.H();
            int i8 = sr4Var3.b + H;
            if (i8 > i7) {
                sr4Var3.N(i7);
                i3 = i6;
                m61Var = null;
            } else {
                char c = 128;
                if (A != 128) {
                    switch (A) {
                        case 20:
                            if (H % 5 == 2) {
                                sr4Var3.O(2);
                                Arrays.fill(iArr, i6);
                                int i9 = H / 5;
                                int i10 = i6;
                                while (i10 < i9) {
                                    int A2 = sr4Var3.A();
                                    char c2 = c;
                                    double A3 = sr4Var3.A();
                                    double A4 = sr4Var3.A() - 128;
                                    double A5 = sr4Var3.A() - 128;
                                    iArr[A2] = (sr4Var3.A() << 24) | (et6.i((int) ((1.402d * A4) + A3), 0, 255) << 16) | (et6.i((int) ((A3 - (0.34414d * A5)) - (A4 * 0.71414d)), 0, 255) << 8) | et6.i((int) ((A5 * 1.772d) + A3), 0, 255);
                                    i10++;
                                    c = c2;
                                    av4Var = av4Var;
                                }
                                av4Var.c = true;
                                break;
                            }
                            break;
                        case 21:
                            if (H >= 4) {
                                sr4Var3.O(3);
                                int i11 = H - 4;
                                if (((sr4Var3.A() & ConnectionsManager.RequestFlagNeedQuickAck) != 0 ? 1 : i6) != 0) {
                                    if (i11 >= 7 && (D = sr4Var3.D()) >= 4) {
                                        av4Var.h = sr4Var3.H();
                                        av4Var.i = sr4Var3.H();
                                        sr4Var.K(D - 4);
                                        i11 = H - 11;
                                    }
                                }
                                int i12 = sr4Var.b;
                                int i13 = sr4Var.c;
                                if (i12 < i13 && i11 > 0) {
                                    int min = Math.min(i11, i13 - i12);
                                    sr4Var3.k(i12, min, sr4Var.a);
                                    sr4Var.N(i12 + min);
                                    break;
                                }
                            }
                            break;
                        case 22:
                            if (H >= 19) {
                                av4Var.d = sr4Var3.H();
                                av4Var.e = sr4Var3.H();
                                sr4Var3.O(11);
                                av4Var.f = sr4Var3.H();
                                av4Var.g = sr4Var3.H();
                                break;
                            }
                            break;
                    }
                    m61Var = null;
                    i3 = 0;
                } else {
                    if (av4Var.d == 0 || av4Var.e == 0 || av4Var.h == 0 || av4Var.i == 0 || (i4 = sr4Var.c) == 0 || sr4Var.b != i4 || !av4Var.c) {
                        m61Var = null;
                    } else {
                        sr4Var.N(0);
                        int i14 = av4Var.h * av4Var.i;
                        int[] iArr2 = new int[i14];
                        int i15 = 0;
                        while (i15 < i14) {
                            int A6 = sr4Var.A();
                            if (A6 != 0) {
                                i5 = i15 + 1;
                                iArr2[i15] = iArr[A6];
                            } else {
                                int A7 = sr4Var.A();
                                if (A7 != 0) {
                                    i5 = ((A7 & 64) == 0 ? A7 & 63 : ((A7 & 63) << 8) | sr4Var.A()) + i15;
                                    Arrays.fill(iArr2, i15, i5, (A7 & ConnectionsManager.RequestFlagNeedQuickAck) == 0 ? iArr[0] : iArr[sr4Var.A()]);
                                }
                            }
                            i15 = i5;
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(iArr2, av4Var.h, av4Var.i, Bitmap.Config.ARGB_8888);
                        float f2 = av4Var.f;
                        float f3 = av4Var.d;
                        float f4 = f2 / f3;
                        float f5 = av4Var.g;
                        float f6 = av4Var.e;
                        m61Var = new m61(null, null, null, createBitmap, f5 / f6, 0, 0, f4, 0, Integer.MIN_VALUE, -3.4028235E38f, av4Var.h / f3, av4Var.i / f6, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
                    }
                    i3 = 0;
                    av4Var.d = 0;
                    av4Var.e = 0;
                    av4Var.f = 0;
                    av4Var.g = 0;
                    av4Var.h = 0;
                    av4Var.i = 0;
                    sr4Var.K(0);
                    av4Var.c = false;
                }
                sr4Var3.N(i8);
            }
            if (m61Var != null) {
                arrayList.add(m61Var);
            }
            i6 = i3;
        }
        m01Var.accept(new p61(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x005f, code lost:

        if (r9.c(r0) != r6) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0071 A[Catch: all -> 0x008d, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x008d, blocks: (B:25:0x0061, B:29:0x0071), top: B:24:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object D(k21 k21Var) {
        try {
        ir5 current = this;
        ii5 ii5Var;
        int i;
        fy3 fy3Var = null;
        Throwable th;
        fy3 fy3Var2;
        ir5 ir5Var;
        try {
            if (k21Var instanceof ii5) {
                ii5Var = (ii5) k21Var;
                int i2 = ii5Var.e;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    ii5Var.e = i2 - Integer.MIN_VALUE;
                    Object obj = ii5Var.c;
                    i = ii5Var.e;
                    kr6 kr6Var = kr6.a;
                    c31 c31Var = c31.a;
                    if (i != 0) {
                        a09.b(obj);
                        if (!(((rx0) current.c).v() instanceof hk2)) {
                            return kr6Var;
                        }
                        fy3Var = (fy3) current.b;
                        ii5Var.a = current;
                        ii5Var.b = fy3Var;
                        ii5Var.e = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                le6.f("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            fy3Var2 = ii5Var.b;
                            ir5Var = ii5Var.a;
                            try {
                                a09.b(obj);
                                ((rx0) ir5Var.c).B(kr6Var);
                                fy3Var2.e(null);
                                return kr6Var;
                            } catch (Throwable th2) {
                                th = th2;
                                fy3Var2.e(null);
                                throw th;
                            }
                        }
                        fy3 fy3Var3 = ii5Var.b;
                        ir5 ir5Var2 = ii5Var.a;
                        a09.b(obj);
                        fy3Var = fy3Var3;
                        current = ir5Var2;
                    }
                    if (((rx0) current.c).v() instanceof hk2) {
                        fy3Var.e(null);
                        return kr6Var;
                    }
                    ii5Var.a = current;
                    ii5Var.b = fy3Var;
                    ii5Var.e = 2;
                    if (current.j(ii5Var) != c31Var) {
                        ir5Var = current;
                        fy3Var2 = fy3Var;
                        ((rx0) ir5Var.c).B(kr6Var);
                        fy3Var2.e(null);
                        return kr6Var;
                    }
                    return c31Var;
                }
            }
            if (((rx0) current.c).v() instanceof hk2) {
            }
        } catch (Throwable th3) {
            fy3 fy3Var4 = fy3Var;
            th = th3;
            fy3Var2 = fy3Var4;
            fy3Var2.e(null);
            throw th;
        }
        ii5Var = new ii5(current, k21Var);
        Object obj2 = ii5Var.c;
        i = ii5Var.e;
        kr6 kr6Var2 = kr6.a;
        c31 c31Var2 = c31.a;
        if (i != 0) {
        }


        return null;
        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final fv E(List list) {
        fv fvVar;
        HashMap hashMap = (HashMap) this.d;
        ArrayList h2 = h(list);
        if (h2.size() < 2) {
            return (fv) is8.a(h2, null);
        }
        Collections.sort(h2, new mm((byte) 4));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = ((fv) h2.get(0)).c;
        int i3 = 0;
        while (true) {
            if (i3 >= h2.size()) {
                break;
            }
            fv fvVar2 = (fv) h2.get(i3);
            if (i2 == fvVar2.c) {
                arrayList.add(new Pair(fvVar2.b, Integer.valueOf(fvVar2.d)));
                i3++;
            } else if (arrayList.size() == 1) {
                return (fv) h2.get(0);
            }
        }
        fv fvVar3 = (fv) hashMap.get(arrayList);
        if (fvVar3 != null) {
            return fvVar3;
        }
        List subList = h2.subList(0, arrayList.size());
        int i4 = 0;
        for (int i5 = 0; i5 < subList.size(); i5++) {
            i4 += ((fv) subList.get(i5)).d;
        }
        int nextInt = ((Random) this.e).nextInt(i4);
        int i6 = 0;
        while (true) {
            if (i >= subList.size()) {
                fvVar = (fv) is8.b(subList);
                break;
            }
            fvVar = (fv) subList.get(i);
            i6 += fvVar.d;
            if (nextInt < i6) {
                break;
            }
            i++;
        }
        hashMap.put(arrayList, fvVar);
        return fvVar;
    }

    @Override // wa6
    public final int F() {
        return 2;
    }

    public final synchronized void G(Exception exc) {
        CountDownLatch countDownLatch = (CountDownLatch) this.b;
        if (countDownLatch == null || ((ArrayList) this.c) == null) {
            throw new IllegalStateException("Cannot set exception before awaiting!");
        }
        if (((Exception) this.e) == null) {
            this.e = exc;
        }
        countDownLatch.countDown();
    }

    public final Set H(Class cls) {
        return b(p65.a(cls));
    }

    public final synchronized void I(ww5 ww5Var, Socket socket) {
        ArrayList arrayList;
        if (((CountDownLatch) this.b) == null || (arrayList = (ArrayList) this.c) == null) {
            throw new IllegalStateException("Cannot set socket before awaiting!");
        }
        if (((Socket) this.d) == null) {
            this.d = socket;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ww5 ww5Var2 = (ww5) obj;
                if (ww5Var2 != ww5Var) {
                    ww5Var2.a(new InterruptedException());
                    ww5Var2.interrupt();
                }
            }
        } else {
            try {
                socket.close();
            } catch (IOException unused) {
            }
        }
        ((CountDownLatch) this.b).countDown();
    }

    @Override // gy0
    public final Object a(Class cls) {
        if (!((Set) this.b).contains(p65.a(cls))) {
            eu4.h(cls, ".", "Attempting to request an undeclared dependency ");
            return null;
        }
        Object a = ((gy0) this.e).a(cls);
        if (!cls.equals(v55.class)) {
            return a;
        }
        return new je5();
    }

    @Override // gy0
    public final Set b(p65 p65Var) {
        if (((Set) this.d).contains(p65Var)) {
            return ((gy0) this.e).b(p65Var);
        }
        eu4.h(p65Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override // gy0
    public final a55 c(Class cls) {
        return d(p65.a(cls));
    }

    public final Object clone() {
        try {
        switch (this.a) {
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                ir5 ir5Var = new ir5((byte) 15);
                ir5Var.c = new ArrayList((ArrayList) this.c);
                ir5Var.d = new ArrayList((ArrayList) this.d);
                ir5Var.b = (String) this.b;
                ir5Var.e = (String) this.e;
                return ir5Var;
            default:
                return super.clone();
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // gy0
    public final a55 d(p65 p65Var) {
        if (((Set) this.c).contains(p65Var)) {
            return ((gy0) this.e).d(p65Var);
        }
        eu4.h(p65Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override // gy0
    public final Object e(p65 p65Var) {
        if (((Set) this.b).contains(p65Var)) {
            return ((gy0) this.e).e(p65Var);
        }
        eu4.h(p65Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    public final void f(y14 y14Var) {
        ((ArrayList) this.c).add(y14Var);
    }

    public final void g(m12 m12Var) {
        if (((ArrayList) this.b).contains(m12Var)) {
            h12.g(m12Var, "Fragment already added: ");
            return;
        }
        synchronized (((ArrayList) this.b)) {
            ((ArrayList) this.b).add(m12Var);
        }
        m12Var.mAdded = true;
    }

    @Override // z45
    public final Object get() {
        return new ir5((Executor) ((z45) this.b).get(), (ni5) ((z45) this.c).get(), (di) ((pw3) this.d).get(), (ni5) ((z45) this.e).get(), (byte) 25);
    }

    public final ArrayList h(List list) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = (HashMap) this.b;
        A(elapsedRealtime, hashMap);
        HashMap hashMap2 = (HashMap) this.c;
        A(elapsedRealtime, hashMap2);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            fv fvVar = (fv) list.get(i);
            if (!hashMap.containsKey(fvVar.b) && !hashMap2.containsKey(Integer.valueOf(fvVar.c))) {
                arrayList.add(fvVar);
            }
        }
        return arrayList;
    }

    public final so i() {
        uk3 uk3Var;
        if (!((kg6) this.d).p() && (uk3Var = (uk3) this.e) != null) {
            wy8.g(((kg6) this.d).b(uk3Var.a) != -1);
        }
        return new so(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:

        if (r7 != r2) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006b, code lost:

        if (r7 == r2) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(k21 k21Var) {
        ir5 current = this;
        a91 a91Var;
        int i;
        u71 u71Var = null;
        z91 z91Var = (z91) current.e;
        if (k21Var instanceof a91) {
            a91Var = (a91) k21Var;
            int i2 = a91Var.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                a91Var.d = i2 - Integer.MIN_VALUE;
                Object obj = a91Var.b;
                i = a91Var.d;
                if (i != 0) {
                    a09.b(obj);
                    List list = (List) current.d;
                    c31 c31Var = c31.a;
                    if (list == null || list.isEmpty()) {
                        a91Var.a = current;
                        a91Var.d = 1;
                        obj = z91Var.h(false, a91Var);
                    } else {
                        yv5 b = z91Var.b();
                        d91 d91Var = new d91(z91Var, current, null);
                        a91Var.a = current;
                        a91Var.d = 2;
                        obj = b.b(d91Var, a91Var);
                    }
                    return c31Var;
                }
                if (i == 1) {
                    current = a91Var.a;
                    a09.b(obj);
                    u71Var = (u71) obj;
                } else {
                    if (i != 2) {
                        le6.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    current = a91Var.a;
                    a09.b(obj);
                    u71Var = (u71) obj;
                }
                ((z91) current.e).l.A(u71Var);
                return kr6.a;
            }
        }
        a91Var = new a91(current, k21Var);
        Object obj2 = a91Var.b;
        i = a91Var.d;
        if (i != 0) {
        }
        ((z91) current.e).l.A(u71Var);
        return kr6.a;
    }

    @Override // y42
    public final void k(Throwable th) {
        ((rk3) this.e).c.remove((rh3) this.b);
        q09.a((lh2) this.d);
    }

    public final void l(j24 j24Var) {
        Bundle bundle = new Bundle();
        if (!((ArrayList) this.c).isEmpty()) {
            ArrayList arrayList = new ArrayList(((ArrayList) this.c).size());
            ArrayList arrayList2 = (ArrayList) this.c;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                y14 y14Var = (y14) obj;
                IconCompat a = y14Var.a();
                boolean z = y14Var.d;
                Bundle bundle2 = y14Var.a;
                Notification.Action.Builder a2 = u24.a(a != null ? lq8.a(a, null) : null, y14Var.h, y14Var.i);
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.putBoolean("android.support.allowGeneratedReplies", z);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 24) {
                    v24.a(a2, z);
                }
                if (i2 >= 31) {
                    w24.a(a2, false);
                }
                t24.a(a2, bundle3);
                qb5[] qb5VarArr = y14Var.c;
                if (qb5VarArr != null) {
                    for (RemoteInput remoteInput : qb5.a(qb5VarArr)) {
                        t24.b(a2, remoteInput);
                    }
                }
                arrayList.add(t24.c(a2));
            }
            bundle.putParcelableArrayList("actions", arrayList);
        }
        if (!((ArrayList) this.d).isEmpty()) {
            ArrayList arrayList3 = (ArrayList) this.d;
            bundle.putParcelableArray("pages", (Parcelable[]) arrayList3.toArray(new Notification[arrayList3.size()]));
        }
        String str = (String) this.b;
        if (str != null) {
            bundle.putString("dismissalId", str);
        }
        String str2 = (String) this.e;
        if (str2 != null) {
            bundle.putString("bridgeTag", str2);
        }
        Bundle bundle4 = j24Var.v;
        if (bundle4 == null) {
            bundle4 = new Bundle();
            j24Var.v = bundle4;
        }
        bundle4.putBundle("android.wearable.EXTENSIONS", bundle);
    }

    public final m12 m(String str) {
        t22 t22Var = (t22) ((HashMap) this.c).get(str);
        if (t22Var != null) {
            return t22Var.c;
        }
        return null;
    }

    public final m12 n(String str) {
        m12 findFragmentByWho;
        for (Object __obj2 : ((HashMap) this.c).values()) {
            t22 t22Var = (t22) __obj2;
            if (t22Var != null && (findFragmentByWho = t22Var.c.findFragmentByWho(str)) != null) {
                return findFragmentByWho;
            }
        }
        return null;
    }

    public final hb6 o(v5 v5Var) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            hb6 hb6Var = (hb6) arrayList.get(i);
            if (hb6Var != null && hb6Var.b == v5Var) {
                return hb6Var;
            }
        }
        hb6 hb6Var2 = new hb6((Context) this.c, v5Var);
        arrayList.add(hb6Var2);
        return hb6Var2;
    }

    @Override // d90
    public final void onCancel() {
        View view = (View) this.b;
        view.clearAnimation();
        ((ViewGroup) this.c).endViewTransition(view);
        ((ud1) this.d).d();
        if (l22.G(2)) {
            Log.v("FragmentManager", "Animation from operation " + ((nx5) this.e) + " has been cancelled.");
        }
    }

    @Override // y42
    public final void onSuccess(Object obj) {
        ph3 ph3Var = (ph3) obj;
        lh2 lh2Var = (lh2) this.d;
        wi3 wi3Var = (wi3) this.c;
        rk3 rk3Var = (rk3) this.e;
        CopyOnWriteArraySet copyOnWriteArraySet = rk3Var.c;
        di diVar = rk3Var.b;
        rh3 rh3Var = (rh3) this.b;
        copyOnWriteArraySet.remove(rh3Var);
        boolean z = false;
        try {
            if (!wi3Var.i()) {
                kk3 kk3Var = (kk3) rh3Var.e;
                kk3Var.getClass();
                IBinder asBinder = kk3Var.a.asBinder();
                ph3Var.getClass();
                if (diVar.K(rh3Var)) {
                    ak7.f("MediaSessionStub", "Controller " + rh3Var + " has sent connection request multiple times");
                }
                diVar.n(asBinder, rh3Var, ph3Var.a, ph3Var.b);
                v30 E = diVar.E(rh3Var);
                if (E == null) {
                    ak7.f("MediaSessionStub", "Ignoring connection request from unknown controller info");
                } else {
                    wi3Var.t();
                    ky4 ky4Var = wi3Var.t;
                    gy4 gy4Var = wi3Var.s;
                    wi3Var.t();
                    vx4 vx4Var = ph3Var.b;
                    gy4 y = rk3Var.y(rk3Var.z(gy4Var));
                    if (diVar.K(rh3Var)) {
                        kg6 kg6Var = y.j;
                        nm6 nm6Var = y.F;
                        diVar.Z();
                        qz0 qz0Var = (qz0) ((qi) diVar.c).get(rh3Var);
                        if (qz0Var != null) {
                            qz0Var.h = kg6Var;
                            qz0Var.i = nm6Var;
                        }
                    }
                    MediaSession.Token token = ((di3) wi3Var.h.o.b).c.b;
                    wi3Var.t();
                    sj2 sj2Var = ph3Var.c;
                    if (sj2Var == null) {
                        wi3Var.t();
                        sj2Var = wi3Var.y;
                    }
                    sj2 sj2Var2 = ph3Var.d;
                    if (sj2Var2 == null) {
                        wi3Var.t();
                        sj2Var2 = wi3Var.z;
                    }
                    wi3Var.t();
                    sj2 sj2Var3 = sj2Var;
                    gb5 gb5Var = wi3Var.r;
                    sj2 sj2Var4 = sj2Var2;
                    mr5 mr5Var = ph3Var.a;
                    vx4 i = ky4Var.i();
                    Bundle bundle = new Bundle(wi3Var.j.a.d);
                    Bundle bundle2 = ph3Var.e;
                    if (bundle2 == null) {
                        wi3Var.t();
                        bundle2 = wi3Var.A;
                    }
                    tz0 tz0Var = new tz0(rk3Var, sj2Var3, sj2Var4, gb5Var, mr5Var, vx4Var, i, bundle, bundle2, y, token);
                    if (!wi3Var.i()) {
                        try { if (false) OpexgramThrow.declare(RemoteException.class);
                            ((kh2) lh2Var).a(E.b(), tz0Var.a(rh3Var.c));
                            z = true;
                        } catch (RemoteException unused) {
                        }
                        if (!z) {
                            q09.a(lh2Var);
                            return;
                        } else {
                            if (wi3Var.x && wi3.j(rh3Var)) {
                                return;
                            }
                            wi3Var.e.getClass();
                            return;
                        }
                    }
                }
            }
            q09.a(lh2Var);
        } catch (Throwable th) {
            if (0 == 0) {
                q09.a(lh2Var);
            }
            throw th;
        }
    }

    public final ArrayList p() {
        ArrayList arrayList = new ArrayList();
        for (Object __obj3 : ((HashMap) this.c).values()) {
            t22 t22Var = (t22) __obj3;
            if (t22Var != null) {
                arrayList.add(t22Var);
            }
        }
        return arrayList;
    }

    public final ArrayList q() {
        ArrayList arrayList = new ArrayList();
        for (Object __obj4 : ((HashMap) this.c).values()) {
            t22 t22Var = (t22) __obj4;
            if (t22Var != null) {
                arrayList.add(t22Var.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public final List r() {
        ArrayList arrayList;
        if (((ArrayList) this.b).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.b)) {
            arrayList = new ArrayList((ArrayList) this.b);
        }
        return arrayList;
    }

    @Override // wa6
    public final void reset() {
    }

    @Override // wa6
    public final /* synthetic */ ma6 t(int i, int i2, byte[] bArr) {
        return rq5.d(this, bArr, i2);
    }

    public final String toString() {
        switch (this.a) {
            case 11:
                return ((j53) this.e).toString();
            default:
                return super.toString();
        }
    }

    public final boolean u(Context context) {
        if (((Boolean) this.d) == null) {
            this.d = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (!((Boolean) this.c).booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.d).booleanValue();
    }

    public final boolean v(Context context) {
        Boolean bool = (Boolean) this.c;
        if (bool == null) {
            bool = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
            this.c = bool;
        }
        if (!bool.booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.c).booleanValue();
    }

    public final void w(t22 t22Var) {
        m12 m12Var = t22Var.c;
        String str = m12Var.mWho;
        HashMap hashMap = (HashMap) this.c;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(m12Var.mWho, t22Var);
        if (m12Var.mRetainInstanceChangedWhileDetached) {
            boolean z = m12Var.mRetainInstance;
            o22 o22Var = (o22) this.e;
            if (z) {
                HashMap hashMap2 = o22Var.b;
                if (o22Var.g) {
                    if (l22.G(2)) {
                        Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
                    }
                } else if (!hashMap2.containsKey(m12Var.mWho)) {
                    hashMap2.put(m12Var.mWho, m12Var);
                    if (l22.G(2)) {
                        Log.v("FragmentManager", "Updating retained Fragments: Added " + m12Var);
                    }
                }
            } else {
                o22Var.e(m12Var);
            }
            m12Var.mRetainInstanceChangedWhileDetached = false;
        }
        if (l22.G(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + m12Var);
        }
    }

    public final void x(t22 t22Var) {
        m12 m12Var = t22Var.c;
        if (m12Var.mRetainInstance) {
            ((o22) this.e).e(m12Var);
        }
        if (((t22) ((HashMap) this.c).put(m12Var.mWho, null)) == null || !l22.G(2)) {
            return;
        }
        Log.v("FragmentManager", "Removed fragment from active set " + m12Var);
    }

    public final boolean y(v5 v5Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.b).onActionItemClicked(o(v5Var), new im3((Context) this.c, (mb6) menuItem));
    }

    public final boolean z(v5 v5Var, zl3 zl3Var) {
        ActionMode.Callback callback = (ActionMode.Callback) this.b;
        hb6 o = o(v5Var);
        nv5 nv5Var = (nv5) this.e;
        Menu menu = (Menu) nv5Var.get(zl3Var);
        if (menu == null) {
            menu = new xm3((Context) this.c, zl3Var);
            nv5Var.put(zl3Var, menu);
        }
        return callback.onCreateActionMode(o, menu);
    }

    public /* synthetic */ ir5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ ir5(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public ir5(b31 b31Var, w91 w91Var, f81 f81Var) {
        this.a = (byte) 21;
        this.b = b31Var;
        this.c = f81Var;
        this.d = oy7.a(ConnectionsManager.DEFAULT_DATACENTER_ID, null, 6);
        this.e = new vg5((byte) 5);
        io2 io2Var = (io2) b31Var.c().get(ke2.c);
        if (io2Var != null) {
            io2Var.invokeOnCompletion(new lv5(w91Var, this));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ir5(zx0 zx0Var, gy0 gy0Var) {
        this.a = (byte) 20;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<nf1> set = zx0Var.c;
        Set set2 = zx0Var.g;
        for (nf1 nf1Var : set) {
            boolean z = nf1Var.c;
            byte b = nf1Var.b;
            p65 p65Var = nf1Var.a;
            if (!z) {
                if (b == 2) {
                    hashSet4.add(p65Var);
                } else {
                    hashSet.add(p65Var);
                }
            } else if (b == 2) {
                hashSet5.add(p65Var);
            } else {
                hashSet2.add(p65Var);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(p65.a(v55.class));
        }
        this.b = Collections.unmodifiableSet(hashSet);
        this.c = Collections.unmodifiableSet(hashSet2);
        Collections.unmodifiableSet(hashSet3);
        this.d = Collections.unmodifiableSet(hashSet4);
        Collections.unmodifiableSet(hashSet5);
        this.e = gy0Var;
    }

    public ir5(String str, String str2, String str3, boolean z) {
        this.a = (byte) 2;
        this.b = str;
        this.c = str2;
        this.d = str3;
        URI.create((z ? "wss" : "ws") + "://" + str2 + str3);
    }

    public ir5(Typeface typeface, xu3 xu3Var) {
        int i;
        int i2;
        int i3;
        int i4;
        this.a = (byte) 13;
        this.e = typeface;
        this.b = xu3Var;
        this.d = new av3(ConnectionsManager.RequestFlagDoNotWaitFloodWait);
        int a = xu3Var.a(6);
        if (a != 0) {
            int i5 = a + xu3Var.a;
            i = xu3Var.b.getInt(xu3Var.b.getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.c = new char[i << 1];
        int a2 = xu3Var.a(6);
        if (a2 != 0) {
            int i6 = a2 + xu3Var.a;
            i2 = xu3Var.b.getInt(xu3Var.b.getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            ao1 ao1Var = new ao1(this, i7);
            wu3 b = ao1Var.b();
            int a3 = b.a(4);
            Character.toChars(a3 != 0 ? b.b.getInt(a3 + b.a) : 0, (char[]) this.c, i7 << 1);
            wu3 b2 = ao1Var.b();
            int a4 = b2.a(16);
            if (a4 != 0) {
                int i8 = a4 + b2.a;
                i3 = b2.b.getInt(b2.b.getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            if (i3 > 0) {
                av3 av3Var = (av3) this.d;
                wu3 b3 = ao1Var.b();
                int a5 = b3.a(16);
                if (a5 != 0) {
                    int i9 = a5 + b3.a;
                    i4 = b3.b.getInt(b3.b.getInt(i9) + i9);
                } else {
                    i4 = 0;
                }
                av3Var.a(ao1Var, 0, i4 - 1);
            } else {
                bq2.j("invalid metadata codepoint length");
                throw null;
            }
        }
    }

    public ir5(Context context) {
        this.a = (byte) 5;
        this.b = context != null ? context.getApplicationContext() : null;
        this.d = wv3.b;
        if (context == null) {
            this.e = im.f;
        }
    }

    public ir5(s81 s81Var, y81 y81Var, xr4 xr4Var) {
        this.a = (byte) 16;
        this.c = s81Var;
        this.d = y81Var;
        this.e = xr4Var;
    }

    public /* synthetic */ ir5(byte b, boolean z) {
        this.a = b;
    }

    public ir5(Context context, ActionMode.Callback callback) {
        this.a = (byte) 23;
        this.c = context;
        this.b = callback;
        this.d = new ArrayList();
        this.e = new nv5(0);
    }

    public ir5(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 3;
        this.b = arrayList;
        this.d = new SparseBooleanArray();
        this.c = new qi(0);
        int size = arrayList.size();
        int i = Integer.MIN_VALUE;
        jr4 jr4Var = null;
        for (int i2 = 0; i2 < size; i2++) {
            jr4 jr4Var2 = (jr4) arrayList.get(i2);
            int i3 = jr4Var2.e;
            if (i3 > i) {
                jr4Var = jr4Var2;
                i = i3;
            }
        }
        this.e = jr4Var;
    }

    public ir5(t02 t02Var) {
        this.a = (byte) 4;
        this.b = t02Var;
        this.c = null;
        this.d = kg6.a;
        this.e = null;
    }

    public ir5(gb5 gb5Var, jy3 jy3Var, jy3 jy3Var2, jy3 jy3Var3) {
        Object obj;
        this.a = (byte) 14;
        if (gb5Var != null) {
            obj = sj2.q(gb5Var);
        } else {
            qj2 qj2Var = sj2.b;
            obj = gb5.e;
        }
        this.b = obj;
        this.c = jy3Var;
        this.d = jy3Var2;
        this.e = jy3Var3;
    }

    public ir5(z91 z91Var, List list) {
        this.a = (byte) 9;
        this.e = z91Var;
        this.b = new fy3();
        this.c = k08.a();
        this.d = ov0.j(list);
    }

    public ir5(cm6 cm6Var, boolean[] zArr) {
        this.a = (byte) 18;
        this.b = cm6Var;
        this.c = zArr;
        int i = cm6Var.a;
        this.d = new boolean[i];
        this.e = new boolean[i];
    }
}
