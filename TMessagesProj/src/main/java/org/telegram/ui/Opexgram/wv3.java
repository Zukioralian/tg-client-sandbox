package org.telegram.ui.Opexgram;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import androidx.core.graphics.Insets;
import org.telegram.ui.Components.inset.WindowInsetsProvider;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
import java.util.Collections;
import java.util.TreeMap;

public final class wv3 implements qy2, WindowInsetsProvider, jl1, g44, pu0, uw6, zs1, com.google.android.gms.tasks.Continuation {
    public static final wv3 b = new wv3((byte) 1);
    public static final wv3 f = new wv3((byte) 5);
    public static final wv3 l = new wv3((byte) 7);
    public static final wv3 n = new wv3((byte) 8);
    public static final wv3 p = new wv3((byte) 9);
    public static final wv3 r = new wv3((byte) 10);
    public static final wv3 s = new wv3((byte) 11);
    public static final wv3 w = new wv3((byte) 25);

    @Override
    public Object then(com.google.android.gms.tasks.Task task) throws java.io.IOException {
        if (task.isSuccessful()) {
            return (android.os.Bundle) task.getResult();
        }
        if (android.util.Log.isLoggable("Rpc", 3)) {
            android.util.Log.d("Rpc", "Error making request: " + task.getException());
        }
        throw new java.io.IOException("SERVICE_NOT_AVAILABLE", task.getException());
    }
    public static wv3 v = new wv3((byte) 20);
    public final /* synthetic */ byte a;

    @Override
    public final void j() {
        // The original SNTP load has no cancellation hook.
    }

    @Override
    public final void load() throws java.io.IOException {
        synchronized (km7.a) {
            synchronized (km7.b) {
                if (km7.c) {
                    return;
                }
            }
            long offset = km7.b();
            synchronized (km7.b) {
                android.os.SystemClock.elapsedRealtime();
                km7.d = offset;
                km7.c = true;
            }
        }
    }

    public /* synthetic */ wv3(byte b2) {
        this.a = b2;
    }

    @Override
    public sw6 i(Class cls, w41 creationExtras) {
        creationExtras.getClass();
        return new wy2();
    }

    @Override
    public sw6 l(pt0 modelClass, w41 creationExtras) {
        modelClass.getClass();
        return i(modelClass.a(), creationExtras);
    }

    public final Object n(List list, c91 collector, k21 continuation) {
        g81 state;
        if (continuation instanceof g81) {
            state = (g81) continuation;
            int label = state.e;
            if ((label & Integer.MIN_VALUE) != 0) {
                state.e = label - Integer.MIN_VALUE;
            } else {
                state = new g81(this, continuation);
            }
        } else {
            state = new g81(this, continuation);
        }

        Object result = state.c;
        c31 suspended = c31.a;
        int label = state.e;
        Iterator iterator;
        ca5 failures;
        if (label == 0) {
            a09.b(result);
            ArrayList callbacks = new ArrayList();
            state.a = callbacks;
            state.e = 1;
            Object collectResult = collector.a(new i81(list, callbacks, null), state);
            if (collectResult == suspended) {
                return suspended;
            }
            list = callbacks;
            failures = new ca5();
            iterator = list.iterator();
        } else if (label == 1) {
            list = (List) state.a;
            a09.b(result);
            failures = new ca5();
            iterator = list.iterator();
        } else if (label == 2) {
            iterator = state.b;
            failures = (ca5) state.a;
            a09.b(result);
        } else {
            le6.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }

        while (iterator.hasNext()) {
            v32 callback = (v32) iterator.next();
            state.a = failures;
            state.b = iterator;
            state.e = 2;
            try {
                if (callback.invoke(state) == suspended) {
                    return suspended;
                }
            } catch (Throwable failure) {
                if (failures.a == null) {
                    failures.a = failure;
                } else {
                    bn8.a((Throwable) failures.a, failure);
                }
            }
        }

        Throwable failure = (Throwable) failures.a;
        if (failure == null) {
            return kr6.a;
        }
        wv3.<RuntimeException>rethrow(failure);
        return null;
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void rethrow(Throwable throwable) throws T {
        throw (T) throwable;
    }

    @Override
    public Object J() {
        return new java.util.TreeMap();
    }
    @Override
    public void a() {
    }

    @Override
    public dl1 d(gl1 gl1Var, t02 t02Var) {
        if (t02Var.x == null) {
            return null;
        }
        return new zp1(new cl1(0x1771, new Exception()));
    }

    @Override
    public il1 e(gl1 gl1Var, t02 t02Var) {
        return il1.k;
    }

    @Override
    public void g(android.os.Looper looper, ey4 ey4Var) {
    }

    @Override
    public int h(t02 t02Var) {
        return t02Var.x != null ? 1 : 0;
    }

    @Override
    public long f() {
        return 0L;
    }
    @Override
    public void release() {
    }
    @Override
    public float getAnimatedMaxBottomInset() {
        return 0.0f;
    }

    @Override
    public void endTracks() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void seekMap(lm5 lm5Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public fm6 track(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    public ls o(android.content.Context context, String module, lm1 policy) {
        int local;
        int remote;
        int selection;
        if (this.a != 27) {
            local = policy.d(context, module);
            remote = policy.c(context, module, true);
            selection = local == 0 && remote == 0 ? 0 : (remote >= local ? 1 : -1);
        } else {
            remote = policy.c(context, module, true);
            if (remote != 0) {
                local = 0;
                selection = 1;
            } else {
                local = policy.d(context, module);
                selection = local == 0 ? 0 : -1;
            }
        }
        ls result = new ls();
        result.a = local;
        result.b = remote;
        result.c = selection;
        return result;
    }

    @Override
    public float getAnimatedImeBottomInset() {
        return 0.0f;
    }

    @Override
    public float getAnimatedKeyboardVisibility() {
        return 0.0f;
    }

    @Override
    public int getCurrentMaxBottomInset() {
        return 0;
    }

    @Override
    public Insets getInsets(int type) {
        return Insets.NONE;
    }

    @Override
    public int getCurrentNavigationBarInset() {
        return 0;
    }

    @Override
    public boolean inAppViewIsVisible() {
        return false;
    }

    @Override
    public int getInAppKeyboardRecommendedViewHeight() {
        return 0;
    }


    public final boolean p(t02 t02Var) {
        String str = t02Var.t;
        return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
    }


    public final v09 m(t02 t02Var) {
        byte b2;
        byte b3;
        String str = t02Var.t;
        if (str != null) {
            b2 = 1;
            b3 = 0;
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new ci(b3);
                case "application/x-icy":
                    return new gi2();
                case "application/id3":
                    return new li2(null);
                case "application/x-emsg":
                    return new ci(b2);
                case "application/x-scte35":
                    return new wx5();
            }
        }
        bq2.j(yz4.j("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }


    public static boolean q(int i, byte[] bArr) {
        int i2;
        int i3 = 0;
        while (true) {
            if (i3 >= i) {
                i2 = 0;
                break;
            }
            if (bArr[i3] >= 0) {
                i3++;
                continue;
            }
            while (true) {
                if (i3 >= i) {
                    i2 = 0;
                    break;
                }
                int i4 = i3 + 1;
                int i5 = bArr[i3];
                if (i5 >= 0) {
                    i3 = i4;
                    continue;
                }
                if (i5 >= -32) {
                    if (i4 >= i) {
                        i2 = i5;
                        break;
                    }
                    if (i5 >= -62) {
                        i2 = -1;
                        break;
                    }
                    i3 += 2;
                    if (bArr[i4] > -65) {
                        i2 = -1;
                        break;
                    }
                    continue;
                }
                if (i5 >= -16) {
                    if (i4 >= i - 1) {
                        i2 = ir9.a(bArr, i4, i);
                        break;
                    }
                    int i6 = i3 + 2;
                    int i7 = bArr[i4];
                    if (i7 > -65) {
                        i2 = -1;
                        break;
                    }
                    if (i5 == -32 && i7 < -96) {
                        i2 = -1;
                        break;
                    }
                    if (i5 == -19 && i7 >= -96) {
                        i2 = -1;
                        break;
                    }
                    i3 += 3;
                    if (bArr[i6] > -65) {
                        i2 = -1;
                        break;
                    }
                    continue;
                }
                if (i4 >= i - 2) {
                    i2 = ir9.a(bArr, i4, i);
                    break;
                }
                int i6 = i3 + 2;
                int i7 = bArr[i4];
                if (i7 > -65) {
                    i2 = -1;
                    break;
                }
                if ((((i7 + 112) + (i5 << 28)) >> 30) != 0) {
                    i2 = -1;
                    break;
                }
                int i8 = i3 + 3;
                if (bArr[i6] > -65) {
                    i2 = -1;
                    break;
                }
                i3 += 4;
                if (bArr[i8] > -65) {
                    i2 = -1;
                    break;
                }
                continue;
            }
            break;
        }
        return i2 == 0;
    }

    public static final org.telegram.ui.Opexgram.wv3 c;
}
