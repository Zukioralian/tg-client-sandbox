package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.util.Log;
import android.util.SparseArray;
import androidx.car.app.navigation.model.Maneuver;
import com.google.firebase.components.ComponentRegistrar;
import java.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.scilab.forge.jlatexmath.FontInfo;
import org.telegram.tgnet.ConnectionsManager;

public final class ny0 implements gy0, wa6 {
    public static final ly0 l = new ly0((byte) 0);
    public static final byte[] n = {0, 7, 8, 15};
    public static final byte[] p = {0, 119, -120, -1};
    public static final byte[] r = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;
    private com.google.firebase.components.ComponentRuntime runtime;

    public ny0() {
        super();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ny0(Executor executor, ArrayList arrayList, ArrayList arrayList2, ky0 ky0Var) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashSet();
        this.f = new AtomicReference();
        cq1 eventBus = new cq1(executor);
        this.e = eventBus;
        this.h = ky0Var;

        com.google.firebase.components.ComponentRuntime.Builder builder =
                com.google.firebase.components.ComponentRuntime.builder(executor)
                        .setProcessor(registrar -> (java.util.List<com.google.firebase.components.Component<?>>) (java.util.List<?>) ky0Var.a(registrar));
        for (com.google.firebase.components.Component<?> component : toPublicComponents(zx0.c(eventBus, cq1.class, la6.class, v55.class))) {
            builder.addComponent(component);
        }
        for (com.google.firebase.components.Component<?> component : toPublicComponents(zx0.c(this, ny0.class))) {
            builder.addComponent(component);
        }
        for (Object component : arrayList2) {
            for (com.google.firebase.components.Component<?> publicComponent : toPublicComponents((zx0) component)) {
                builder.addComponent(publicComponent);
            }
        }
        ArrayList<com.google.firebase.inject.Provider<com.google.firebase.components.ComponentRegistrar>> registrars = new ArrayList<>();
        for (Object registrar : arrayList) {
            a55 provider = (a55) registrar;
            registrars.add(() -> (com.google.firebase.components.ComponentRegistrar) provider.get());
        }
        builder.addLazyComponentRegistrars(registrars);
        this.runtime = builder.build();
    }

    private static com.google.firebase.components.Qualified<?> toQualified(p65 key) {
        return key.a == o65.class
                ? com.google.firebase.components.Qualified.unqualified(key.b)
                : new com.google.firebase.components.Qualified(key.a, key.b);
    }

    private java.util.List<com.google.firebase.components.Component<?>> toPublicComponents(zx0 component) {
        java.util.ArrayList<com.google.firebase.components.Component<?>> result = new java.util.ArrayList<>();
        if (!component.e) {
            result.add(toPublicComponent(component, null, null));
            return result;
        }
        Object[] cachedValue = component.b.size() > 1 ? new Object[2] : null;
        for (Object key : component.b) {
            result.add(toPublicComponent(component, (p65) key, cachedValue));
        }
        return result;
    }

    private com.google.firebase.components.Component<?> toPublicComponent(zx0 component, p65 setKey, Object[] cachedValue) {
        p65 firstKey = setKey == null ? (p65) component.b.iterator().next() : setKey;
        com.google.firebase.components.Qualified[] additionalKeys = setKey == null
                ? new com.google.firebase.components.Qualified[Math.max(0, component.b.size() - 1)]
                : new com.google.firebase.components.Qualified[0];
        int keyIndex = 0;
        if (setKey == null) {
            for (Object key : component.b) {
                if (!key.equals(firstKey)) additionalKeys[keyIndex++] = toQualified((p65) key);
            }
        }
        com.google.firebase.components.Component.Builder builder = component.e
                ? com.google.firebase.components.Component.intoSetBuilder(toQualified(firstKey))
                : com.google.firebase.components.Component.builder(toQualified(firstKey), additionalKeys);
        if (component.a != null) builder.name(component.a);
        for (Object dependency : component.c) {
            nf1 dep = (nf1) dependency;
            com.google.firebase.components.Qualified<?> key = toQualified(dep.a);
            com.google.firebase.components.Dependency publicDependency;
            if (dep.b == 2) {
                publicDependency = dep.c
                        ? com.google.firebase.components.Dependency.setOfProvider(key)
                        : com.google.firebase.components.Dependency.setOf(key);
            } else if (dep.b == 1) {
                publicDependency = dep.c
                        ? com.google.firebase.components.Dependency.requiredProvider(key)
                        : com.google.firebase.components.Dependency.required(key);
            } else {
                if (dep.a.a != o65.class && !dep.c) {
                    throw new IllegalArgumentException("Firebase Components 19.0.0 cannot represent a qualified optional direct dependency.");
                }
                publicDependency = dep.c
                        ? com.google.firebase.components.Dependency.optionalProvider(key)
                        : com.google.firebase.components.Dependency.optional(dep.a.b);
            }
            builder.add(publicDependency);
        }
        if (component.d) builder.alwaysEager();
        for (Object event : component.g) builder.publishes((Class<?>) event);
        return builder.factory(container -> {
            if (cachedValue == null) return component.f.b(new ir5(component, this));
            synchronized (cachedValue) {
                if (!Boolean.TRUE.equals(cachedValue[1])) {
                    cachedValue[0] = component.f.b(new ir5(component, this));
                    cachedValue[1] = Boolean.TRUE;
                }
                return cachedValue[0];
            }
        }).build();
    }

    private static a55 internalProvider(com.google.firebase.inject.Provider<?> provider) {
        return provider::get;
    }

    public static byte[] f(int i, int i2, cb0 cb0Var) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) cb0Var.f(i2);
        }
        return bArr;
    }

    public static int[] h() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < 16; i++) {
            if (i < 8) {
                iArr[i] = j(255, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) != 0 ? 255 : 0);
            } else {
                iArr[i] = j(255, (i & 1) != 0 ? 127 : 0, (i & 2) != 0 ? 127 : 0, (i & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    public static int[] i() {
        int[] iArr = new int[FontInfo.NUMBER_OF_CHAR_CODES];
        iArr[0] = 0;
        for (int i = 0; i < 256; i++) {
            if (i < 8) {
                iArr[i] = j(63, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) == 0 ? 0 : 255);
            } else {
                int i2 = i & 136;
                if (i2 == 0) {
                    iArr[i] = j(255, ((i & 1) != 0 ? 85 : 0) + ((i & 16) != 0 ? 170 : 0), ((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? 170 : 0), ((i & 4) == 0 ? 0 : 85) + ((i & 64) == 0 ? 0 : 170));
                } else if (i2 == 8) {
                    iArr[i] = j(127, ((i & 1) != 0 ? 85 : 0) + ((i & 16) != 0 ? 170 : 0), ((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? 170 : 0), ((i & 4) == 0 ? 0 : 85) + ((i & 64) == 0 ? 0 : 170));
                } else if (i2 == 128) {
                    iArr[i] = j(255, ((i & 1) != 0 ? 43 : 0) + 127 + ((i & 16) != 0 ? 85 : 0), ((i & 2) != 0 ? 43 : 0) + 127 + ((i & 32) != 0 ? 85 : 0), ((i & 4) == 0 ? 0 : 43) + 127 + ((i & 64) == 0 ? 0 : 85));
                } else if (i2 == 136) {
                    iArr[i] = j(255, ((i & 1) != 0 ? 43 : 0) + ((i & 16) != 0 ? 85 : 0), ((i & 2) != 0 ? 43 : 0) + ((i & 32) != 0 ? 85 : 0), ((i & 4) == 0 ? 0 : 43) + ((i & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    public static int j(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    public static void l(byte[] bArr, int[] iArr, int i, int i2, int i3, Paint paint, Canvas canvas) {
        boolean z;
        int i4;
        int i5;
        int f;
        int i6;
        byte[] bArr2;
        boolean z2;
        int i7;
        int f2;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z3;
        boolean z4;
        int f3;
        int i12;
        Paint paint2 = paint;
        cb0 cb0Var = new cb0(bArr, bArr.length);
        int i13 = i2;
        int i14 = i3;
        byte[] bArr3 = null;
        byte[] bArr4 = null;
        byte[] bArr5 = null;
        while (cb0Var.b() != 0) {
            int i15 = 8;
            int f4 = cb0Var.f(8);
            if (f4 != 240) {
                int i16 = 3;
                int i17 = 2;
                int i18 = 4;
                switch (f4) {
                    case 16:
                        byte[] bArr6 = i == 3 ? bArr3 == null ? p : bArr3 : i == 2 ? bArr5 == null ? n : bArr5 : null;
                        boolean z5 = false;
                        while (true) {
                            int f5 = cb0Var.f(2);
                            if (f5 != 0) {
                                z = z5;
                                i4 = f5;
                                i5 = 1;
                            } else {
                                if (cb0Var.e()) {
                                    i5 = cb0Var.f(3) + 3;
                                    z = z5;
                                    i4 = cb0Var.f(2);
                                } else {
                                    if (cb0Var.e()) {
                                        z = z5;
                                        i5 = 1;
                                        i4 = 0;
                                    } else {
                                        int f6 = cb0Var.f(2);
                                        if (f6 == 0) {
                                            z = true;
                                            i4 = 0;
                                            i5 = 0;
                                        } else if (f6 == 1) {
                                            z = z5;
                                            i5 = 2;
                                            i4 = 0;
                                        } else if (f6 == 2) {
                                            i5 = cb0Var.f(4) + 12;
                                            i4 = cb0Var.f(2);
                                            z = z5;
                                        } else if (f6 != 3) {
                                            z = z5;
                                            i4 = 0;
                                            i5 = 0;
                                        } else {
                                            i5 = cb0Var.f(8) + 29;
                                            i4 = cb0Var.f(2);
                                            z = z5;
                                        }
                                    }
                                }
                            }
                            if (i5 == 0 || paint2 == null) {
                                i6 = i13;
                            } else {
                                if (bArr6 != null) {
                                    i4 = bArr6[i4];
                                }
                                paint2.setColor(iArr[i4]);
                                i6 = i13;
                                canvas.drawRect(i13, i14, i13 + i5, i14 + 1, paint2);
                            }
                            i13 = i6 + i5;
                            if (z) {
                                cb0Var.c();
                                break;
                            } else {
                                paint2 = paint;
                                z5 = z;
                            }
                        }
                    case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                        if (i == 3) {
                            bArr2 = bArr4 == null ? r : bArr4;
                        } else {
                            bArr2 = null;
                        }
                        boolean z6 = false;
                        while (true) {
                            int f7 = cb0Var.f(i18);
                            if (f7 != 0) {
                                z2 = z6;
                                i8 = f7;
                                i7 = 1;
                            } else if (cb0Var.e()) {
                                if (cb0Var.e()) {
                                    int f8 = cb0Var.f(i17);
                                    if (f8 == 0) {
                                        z2 = z6;
                                        i7 = 1;
                                        i8 = 0;
                                    } else if (f8 != 1) {
                                        if (f8 == i17) {
                                            i7 = cb0Var.f(i18) + 9;
                                            i8 = cb0Var.f(i18);
                                        } else if (f8 != i16) {
                                            z2 = z6;
                                            i7 = 0;
                                            i8 = 0;
                                        } else {
                                            i7 = cb0Var.f(i15) + 25;
                                            i8 = cb0Var.f(i18);
                                        }
                                    } else {
                                        z2 = z6;
                                        i7 = i17;
                                        i8 = 0;
                                    }
                                } else {
                                    i7 = cb0Var.f(i17) + 4;
                                    i8 = cb0Var.f(i18);
                                }
                                z2 = z6;
                            } else {
                                int f9 = cb0Var.f(i16);
                                if (f9 != 0) {
                                    i7 = f9 + 2;
                                    z2 = z6;
                                    i8 = 0;
                                } else {
                                    z2 = true;
                                    i7 = 0;
                                    i8 = 0;
                                }
                            }
                            if (i7 == 0 || paint2 == null) {
                                i9 = i13;
                                i10 = i16;
                                i11 = i17;
                            } else {
                                if (bArr2 != null) {
                                    i8 = bArr2[i8];
                                }
                                paint2.setColor(iArr[i8]);
                                i10 = i16;
                                i11 = 2;
                                i9 = i13;
                                canvas.drawRect(i13, i14, i13 + i7, i14 + 1, paint2);
                            }
                            i13 = i9 + i7;
                            if (z2) {
                                cb0Var.c();
                                break;
                            } else {
                                z6 = z2;
                                i16 = i10;
                                i17 = i11;
                                i18 = 4;
                                i15 = 8;
                            }
                        }
                    case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                        z3 = false;
                        while (true) {
                            int f10 = cb0Var.f(8);
                            if (f10 != 0) {
                                z4 = z3;
                                f3 = 1;
                            } else if (cb0Var.e()) {
                                z4 = z3;
                                f3 = cb0Var.f(7);
                                f10 = cb0Var.f(8);
                            } else {
                                int f11 = cb0Var.f(7);
                                if (f11 != 0) {
                                    z4 = z3;
                                    f3 = f11;
                                    f10 = 0;
                                } else {
                                    z4 = true;
                                    f10 = 0;
                                    f3 = 0;
                                }
                            }
                            if (f3 == 0 || paint2 == null) {
                                i12 = i13;
                            } else {
                                paint2.setColor(iArr[f10]);
                                i12 = i13;
                                canvas.drawRect(i13, i14, i13 + f3, i14 + 1, paint2);
                            }
                            i13 = i12 + f3;
                            if (z4) {
                                break;
                            }
                            z3 = z4;
                        }
                        break;
                    default:
                        switch (f4) {
                            case 32:
                                bArr5 = f(4, 4, cb0Var);
                                break;
                            case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CW_WITH_ANGLE /* 33 */:
                                bArr3 = f(4, 8, cb0Var);
                                break;
                            case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW /* 34 */:
                                bArr4 = f(16, 8, cb0Var);
                                break;
                        }
                }
            } else {
                i14 += 2;
                i13 = i2;
            }
            paint2 = paint;
        }
    }

    public static vl1 m(cb0 cb0Var, int i) {
        int f;
        int i2;
        int f2;
        int i3;
        int i4;
        int i5 = 8;
        int f3 = cb0Var.f(8);
        cb0Var.n(8);
        int i6 = 2;
        int i7 = i - 2;
        int i8 = 0;
        int[] iArr = {0, -1, -16777216, -8421505};
        int[] h = h();
        int[] i9 = i();
        while (i7 > 0) {
            int f4 = cb0Var.f(i5);
            int f5 = cb0Var.f(i5);
            int[] iArr2 = (f5 & ConnectionsManager.RequestFlagNeedQuickAck) != 0 ? iArr : (f5 & 64) != 0 ? h : i9;
            if ((f5 & 1) != 0) {
                i3 = cb0Var.f(i5);
                i4 = cb0Var.f(i5);
                f = cb0Var.f(i5);
                f2 = cb0Var.f(i5);
                i2 = i7 - 6;
            } else {
                int f6 = cb0Var.f(6) << i6;
                int f7 = cb0Var.f(4) << 4;
                f = cb0Var.f(4) << 4;
                i2 = i7 - 4;
                f2 = cb0Var.f(i6) << 6;
                i3 = f6;
                i4 = f7;
            }
            if (i3 == 0) {
                i4 = i8;
                f = i4;
                f2 = 255;
            }
            double d = i3;
            double d2 = i4 - 128;
            double d3 = f - 128;
            iArr2[f4] = j((byte) (255 - (f2 & 255)), et6.i((int) ((1.402d * d2) + d), 0, 255), et6.i((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255), et6.i((int) ((d3 * 1.772d) + d), 0, 255));
            i7 = i2;
            i8 = 0;
            f3 = f3;
            i9 = i9;
            i5 = 8;
            i6 = 2;
        }
        return new vl1(f3, iArr, h, i9);
    }

    public static xl1 n(cb0 cb0Var) {
        byte[] bArr;
        int f = cb0Var.f(16);
        cb0Var.n(4);
        int f2 = cb0Var.f(2);
        boolean e = cb0Var.e();
        cb0Var.n(1);
        byte[] bArr2 = et6.b;
        if (f2 == 1) {
            cb0Var.n(cb0Var.f(8) << 4);
        } else if (f2 == 0) {
            int f3 = cb0Var.f(16);
            int f4 = cb0Var.f(16);
            if (f3 > 0) {
                bArr2 = new byte[f3];
                cb0Var.i(f3, bArr2);
            }
            if (f4 > 0) {
                bArr = new byte[f4];
                cb0Var.i(f4, bArr);
                return new xl1(bArr2, bArr, e, f);
            }
        }
        bArr = bArr2;
        return new xl1(bArr2, bArr, e, f);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // wa6
    public final void C(byte[] bArr, int i, int i2, va6 va6Var, m01 m01Var) {
        p61 p61Var;
        SparseArray sparseArray;
        int i3;
        int i4;
        ArrayList arrayList;
        Paint paint;
        int i5;
        SparseArray sparseArray2;
        int i6;
        zl1 zl1Var;
        int i7;
        int i8;
        int[] iArr;
        int i9;
        int[] iArr2;
        SparseArray sparseArray3;
        int i10;
        Paint paint2;
        int i11;
        zl1 zl1Var2;
        int i12;
        int i13;
        int i14;
        int i15;
        ny0 ny0Var = this;
        cb0 cb0Var = new cb0(bArr, i + i2);
        cb0Var.l(i);
        Paint paint3 = (Paint) ny0Var.b;
        Canvas canvas = (Canvas) ny0Var.c;
        bm1 bm1Var = (bm1) ny0Var.f;
        SparseArray sparseArray4 = bm1Var.f;
        SparseArray sparseArray5 = bm1Var.g;
        int i16 = bm1Var.b;
        SparseArray sparseArray6 = bm1Var.c;
        SparseArray sparseArray7 = bm1Var.d;
        SparseArray sparseArray8 = bm1Var.e;
        int i17 = bm1Var.a;
        while (cb0Var.b() >= 48 && cb0Var.f(8) == 15) {
            int f = cb0Var.f(8);
            int f2 = cb0Var.f(16);
            int f3 = cb0Var.f(16);
            int d = cb0Var.d() + f3;
            if ((f3 << 3) > cb0Var.b()) {
                ak7.f("DvbParser", "Data field length exceeds limit");
                cb0Var.n(cb0Var.b());
                sparseArray3 = sparseArray5;
                i10 = i16;
                paint2 = paint3;
                i11 = i17;
            } else {
                switch (f) {
                    case 16:
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        if (f2 == i17) {
                            tx txVar = bm1Var.i;
                            int i18 = 8;
                            cb0Var.f(8);
                            int f4 = cb0Var.f(4);
                            int f5 = cb0Var.f(2);
                            cb0Var.n(2);
                            int i19 = f3 - 2;
                            SparseArray sparseArray9 = new SparseArray();
                            while (i19 > 0) {
                                int f6 = cb0Var.f(i18);
                                cb0Var.n(i18);
                                sparseArray9.put(f6, new yl1(cb0Var.f(16), cb0Var.f(16)));
                                i17 = i17;
                                i19 -= 6;
                                i18 = 8;
                            }
                            i11 = i17;
                            tx txVar2 = new tx(f4, f5, sparseArray9);
                            if (f5 != 0) {
                                bm1Var.i = txVar2;
                                sparseArray6.clear();
                                sparseArray7.clear();
                                sparseArray8.clear();
                                break;
                            } else if (txVar != null && txVar.a != f4) {
                                bm1Var.i = txVar2;
                                break;
                            }
                        }
                        i11 = i17;
                        break;
                    case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                        tx txVar3 = bm1Var.i;
                        if (f2 == i17 && txVar3 != null) {
                            int f7 = cb0Var.f(8);
                            cb0Var.n(4);
                            boolean e = cb0Var.e();
                            cb0Var.n(3);
                            int f8 = cb0Var.f(16);
                            int f9 = cb0Var.f(16);
                            cb0Var.f(3);
                            int f10 = cb0Var.f(3);
                            int i20 = 2;
                            cb0Var.n(2);
                            int f11 = cb0Var.f(8);
                            int f12 = cb0Var.f(8);
                            int f13 = cb0Var.f(4);
                            int f14 = cb0Var.f(2);
                            cb0Var.n(2);
                            int i21 = f3 - 10;
                            SparseArray sparseArray10 = new SparseArray();
                            while (i21 > 0) {
                                int i22 = i16;
                                int i23 = i21;
                                int f15 = cb0Var.f(16);
                                int f16 = cb0Var.f(i20);
                                cb0Var.f(i20);
                                Paint paint4 = paint3;
                                int f17 = cb0Var.f(12);
                                SparseArray sparseArray11 = sparseArray5;
                                cb0Var.n(4);
                                int f18 = cb0Var.f(12);
                                int i24 = i23 - 6;
                                if (f16 == 1 || f16 == 2) {
                                    cb0Var.f(8);
                                    cb0Var.f(8);
                                    i24 = i23 - 8;
                                }
                                sparseArray10.put(f15, new am1(f17, f18));
                                i21 = i24;
                                i16 = i22;
                                paint3 = paint4;
                                sparseArray5 = sparseArray11;
                                i20 = 2;
                            }
                            sparseArray3 = sparseArray5;
                            i10 = i16;
                            paint2 = paint3;
                            zl1 zl1Var3 = new zl1(f7, e, f8, f9, f10, f11, f12, f13, f14, sparseArray10);
                            if (txVar3.b == 0 && (zl1Var2 = (zl1) sparseArray6.get(f7)) != null) {
                                SparseArray sparseArray12 = zl1Var2.j;
                                for (int i25 = 0; i25 < sparseArray12.size(); i25++) {
                                    zl1Var3.j.put(sparseArray12.keyAt(i25), (am1) sparseArray12.valueAt(i25));
                                }
                            }
                            sparseArray6.put(zl1Var3.a, zl1Var3);
                            i11 = i17;
                            break;
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                        if (f2 == i17) {
                            vl1 m = m(cb0Var, f3);
                            sparseArray7.put(m.a, m);
                        } else if (f2 == i16) {
                            vl1 m2 = m(cb0Var, f3);
                            sparseArray4.put(m2.a, m2);
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                        if (f2 == i17) {
                            xl1 n2 = n(cb0Var);
                            sparseArray8.put(n2.a, n2);
                        } else if (f2 == i16) {
                            xl1 n3 = n(cb0Var);
                            sparseArray5.put(n3.a, n3);
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    case 20:
                        if (f2 == i17) {
                            cb0Var.n(4);
                            boolean e2 = cb0Var.e();
                            cb0Var.n(3);
                            int f19 = cb0Var.f(16);
                            int f20 = cb0Var.f(16);
                            if (e2) {
                                int f21 = cb0Var.f(16);
                                int f22 = cb0Var.f(16);
                                int f23 = cb0Var.f(16);
                                i12 = f22;
                                i13 = cb0Var.f(16);
                                i15 = f23;
                                i14 = f21;
                            } else {
                                i12 = f19;
                                i13 = f20;
                                i14 = 0;
                                i15 = 0;
                            }
                            bm1Var.h = new wl1(f19, f20, i14, i12, i15, i13);
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    default:
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                }
                cb0Var.o(d - cb0Var.d());
            }
            i17 = i11;
            i16 = i10;
            paint3 = paint2;
            sparseArray5 = sparseArray3;
        }
        SparseArray sparseArray13 = sparseArray5;
        Paint paint5 = paint3;
        tx txVar4 = bm1Var.i;
        if (txVar4 == null) {
            qj2 qj2Var = sj2.b;
            p61Var = new p61(-9223372036854775807L, -9223372036854775807L, gb5.e);
        } else {
            wl1 wl1Var = bm1Var.h;
            if (wl1Var == null) {
                wl1Var = (wl1) ny0Var.d;
            }
            int i26 = wl1Var.b;
            int i27 = wl1Var.a;
            Bitmap bitmap = (Bitmap) ny0Var.h;
            if (bitmap == null || i27 + 1 != bitmap.getWidth() || i26 + 1 != ((Bitmap) ny0Var.h).getHeight()) {
                Bitmap createBitmap = Bitmap.createBitmap(i27 + 1, i26 + 1, Bitmap.Config.ARGB_8888);
                ny0Var.h = createBitmap;
                canvas.setBitmap(createBitmap);
            }
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray14 = (SparseArray) txVar4.c;
            int i28 = 0;
            while (i28 < sparseArray14.size()) {
                canvas.save();
                yl1 yl1Var = (yl1) sparseArray14.valueAt(i28);
                zl1 zl1Var4 = (zl1) sparseArray6.get(sparseArray14.keyAt(i28));
                int i29 = yl1Var.a + wl1Var.c;
                int i30 = yl1Var.b + wl1Var.e;
                int i31 = zl1Var4.c;
                int i32 = zl1Var4.f;
                SparseArray sparseArray15 = sparseArray14;
                int i33 = zl1Var4.d;
                int i34 = i26;
                int i35 = i29 + i31;
                int i36 = i27;
                SparseArray sparseArray16 = sparseArray6;
                int i37 = i30 + i33;
                int i38 = i28;
                canvas.clipRect(i29, i30, Math.min(i35, wl1Var.d), Math.min(i37, wl1Var.f));
                vl1 vl1Var = (vl1) sparseArray7.get(i32);
                if (vl1Var == null && (vl1Var = (vl1) sparseArray4.get(i32)) == null) {
                    vl1Var = (vl1) ny0Var.e;
                }
                int[] iArr3 = vl1Var.b;
                int[] iArr4 = vl1Var.c;
                int[] iArr5 = vl1Var.d;
                wl1 wl1Var2 = wl1Var;
                SparseArray sparseArray17 = zl1Var4.j;
                SparseArray sparseArray18 = sparseArray4;
                int i39 = 0;
                while (i39 < sparseArray17.size()) {
                    int keyAt = sparseArray17.keyAt(i39);
                    SparseArray sparseArray19 = sparseArray17;
                    am1 am1Var = (am1) sparseArray17.valueAt(i39);
                    xl1 xl1Var = (xl1) sparseArray8.get(keyAt);
                    int i40 = i39;
                    SparseArray sparseArray20 = sparseArray13;
                    if (xl1Var == null) {
                        xl1Var = (xl1) sparseArray20.get(keyAt);
                    }
                    xl1 xl1Var2 = xl1Var;
                    if (xl1Var2 != null) {
                        sparseArray13 = sparseArray20;
                        Paint paint6 = xl1Var2.b ? null : (Paint) ny0Var.a;
                        zl1 zl1Var5 = zl1Var4;
                        int i41 = zl1Var5.e;
                        int i42 = am1Var.a + i29;
                        int i43 = am1Var.b + i30;
                        if (i41 == 3) {
                            sparseArray2 = sparseArray8;
                            i9 = i30;
                            iArr2 = iArr5;
                        } else {
                            sparseArray2 = sparseArray8;
                            i9 = i30;
                            iArr2 = i41 == 2 ? iArr4 : iArr3;
                        }
                        i7 = i29;
                        i8 = i31;
                        zl1Var = zl1Var5;
                        iArr = iArr4;
                        i5 = i33;
                        i6 = i9;
                        l(xl1Var2.c, iArr2, i41, i42, i43, paint6, canvas);
                        l(xl1Var2.d, iArr2, i41, i42, i43 + 1, paint6, canvas);
                    } else {
                        i5 = i33;
                        sparseArray13 = sparseArray20;
                        sparseArray2 = sparseArray8;
                        i6 = i30;
                        zl1Var = zl1Var4;
                        i7 = i29;
                        i8 = i31;
                        iArr = iArr4;
                    }
                    ny0Var = this;
                    i29 = i7;
                    i30 = i6;
                    zl1Var4 = zl1Var;
                    i39 = i40 + 1;
                    i33 = i5;
                    sparseArray17 = sparseArray19;
                    iArr4 = iArr;
                    sparseArray8 = sparseArray2;
                    i31 = i8;
                }
                int i44 = i33;
                SparseArray sparseArray21 = sparseArray8;
                int i45 = i30;
                zl1 zl1Var6 = zl1Var4;
                int i46 = i29;
                int i47 = i31;
                int[] iArr6 = iArr4;
                if (zl1Var6.b) {
                    int i48 = zl1Var6.e;
                    int i49 = i48 == 3 ? iArr5[zl1Var6.g] : i48 == 2 ? iArr6[zl1Var6.h] : iArr3[zl1Var6.i];
                    paint = paint5;
                    paint.setColor(i49);
                    sparseArray = sparseArray7;
                    i3 = i34;
                    i4 = i36;
                    arrayList = arrayList2;
                    canvas.drawRect(i46, i45, i35, i37, paint);
                } else {
                    sparseArray = sparseArray7;
                    i3 = i34;
                    i4 = i36;
                    arrayList = arrayList2;
                    paint = paint5;
                }
                Bitmap createBitmap2 = Bitmap.createBitmap((Bitmap) this.h, i46, i45, i47, i44);
                float f24 = i4;
                float f25 = i46 / f24;
                float f26 = i45;
                float f27 = i3;
                arrayList.add(new m61(null, null, null, createBitmap2, f26 / f27, 0, 0, f25, 0, Integer.MIN_VALUE, -3.4028235E38f, i47 / f24, i44 / f27, false, -16777216, Integer.MIN_VALUE, 0.0f, 0));
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                ny0Var = this;
                paint5 = paint;
                sparseArray7 = sparseArray;
                i26 = i3;
                i27 = i4;
                arrayList2 = arrayList;
                sparseArray14 = sparseArray15;
                sparseArray6 = sparseArray16;
                sparseArray4 = sparseArray18;
                sparseArray8 = sparseArray21;
                i28 = i38 + 1;
                wl1Var = wl1Var2;
            }
            p61Var = new p61(-9223372036854775807L, -9223372036854775807L, arrayList2);
        }
        m01Var.accept(p61Var);
    }

    @Override // wa6
    public final int F() {
        return 2;
    }

    @Override // gy0
    public final Object a(Class cls) {
        return e(p65.a(cls));
    }

    @Override // gy0
    public final Set b(p65 p65Var) {
        if (runtime != null) return runtime.setOf(toQualified(p65Var));
        a55 a55Var;
        synchronized (this) {
            a55Var = (wt2) ((HashMap) this.c).get(p65Var);
            if (a55Var == null) a55Var = l;
        }
        return (Set) a55Var.get();
    }

    @Override // gy0
    public final a55 c(Class cls) {
        return d(p65.a(cls));
    }

    @Override // gy0
    public final synchronized a55 d(p65 p65Var) {
        xy8.a(p65Var, "Null interface requested.");
        if (runtime != null) return internalProvider(runtime.getProvider(toQualified(p65Var)));
        return (a55) ((HashMap) this.b).get(p65Var);
    }

    @Override // gy0
    public final Object e(p65 p65Var) {
        a55 d = d(p65Var);
        if (d == null) {
            return null;
        }
        return d.get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(HashMap hashMap, boolean z) {
        ArrayDeque arrayDeque;
        for (Object __obj1 : hashMap.entrySet()) {
            Map.Entry entry = (Map.Entry) __obj1;
            zx0 zx0Var = (zx0) entry.getKey();
            a55 a55Var = (a55) entry.getValue();
            if (zx0Var.d) {
                a55Var.get();
            }
        }
        cq1 cq1Var = (cq1) this.e;
        synchronized (cq1Var) {
            arrayDeque = cq1Var.b;
            if (arrayDeque != null) {
                cq1Var.b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                be4.c();
            }
        }
    }

    public final void k(boolean z) {
        if (runtime != null) {
            runtime.initializeEagerComponents(z);
            return;
        }
        HashMap hashMap;
        AtomicReference atomicReference = (AtomicReference) this.f;
        Boolean valueOf = Boolean.valueOf(z);
        while (!atomicReference.compareAndSet(null, valueOf)) {
            if (atomicReference.get() != null) {
                return;
            }
        }
        synchronized (this) {
            hashMap = new HashMap((HashMap) this.a);
        }
        g(hashMap, z);
    }

    public final void o() {
        for (Object __obj2 : ((HashMap) this.a).keySet()) {
            zx0 zx0Var = (zx0) __obj2;
            for (Object __obj3 : zx0Var.c) {
                nf1 nf1Var = (nf1) __obj3;
                if (nf1Var.b == 2 && !((HashMap) this.c).containsKey(nf1Var.a)) {
                    HashMap hashMap = (HashMap) this.c;
                    p65 p65Var = nf1Var.a;
                    Set set = Collections.EMPTY_SET;
                    wt2 wt2Var = new wt2();
                    wt2Var.b = null;
                    wt2Var.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    wt2Var.a.addAll(set);
                    hashMap.put(p65Var, wt2Var);
                } else if (((HashMap) this.b).containsKey(nf1Var.a)) {
                    continue;
                } else {
                    byte b = nf1Var.b;
                    if (b == 1) {
                        throw new of1();
                    }
                    if (b != 2) {
                        HashMap hashMap2 = (HashMap) this.b;
                        p65 p65Var2 = nf1Var.a;
                        be4 be4Var = yp4.c;
                        ly0 ly0Var = yp4.d;
                        yp4 yp4Var = new yp4();
                        yp4Var.a = be4Var;
                        yp4Var.b = ly0Var;
                        hashMap2.put(p65Var2, yp4Var);
                    }
                }
            }
        }
    }

    public final ArrayList p(ArrayList arrayList) {
        HashMap hashMap = (HashMap) this.b;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            zx0 zx0Var = (zx0) obj;
            if (!zx0Var.e) {
                a55 a55Var = (a55) ((HashMap) this.a).get(zx0Var);
                for (Object __obj4 : zx0Var.b) {
                    p65 p65Var = (p65) __obj4;
                    if (hashMap.containsKey(p65Var)) {
                        arrayList2.add(new js0((yp4) ((a55) hashMap.get(p65Var)), a55Var, (byte) 6));
                    } else {
                        hashMap.put(p65Var, a55Var);
                    }
                }
            }
        }
        return arrayList2;
    }

    public final ArrayList q() {
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList = new ArrayList();
        HashMap hashMap2 = new HashMap();
        for (Object __obj5 : ((HashMap) this.a).entrySet()) {
            Map.Entry entry = (Map.Entry) __obj5;
            zx0 zx0Var = (zx0) entry.getKey();
            if (zx0Var.e) {
                a55 a55Var = (a55) entry.getValue();
                for (Object __obj6 : zx0Var.b) {
                    p65 p65Var = (p65) __obj6;
                    if (!hashMap2.containsKey(p65Var)) {
                        hashMap2.put(p65Var, new HashSet());
                    }
                    ((Set) hashMap2.get(p65Var)).add(a55Var);
                }
            }
        }
        for (Object __obj7 : hashMap2.entrySet()) {
            Map.Entry entry2 = (Map.Entry) __obj7;
            if (hashMap.containsKey(entry2.getKey())) {
                wt2 wt2Var = (wt2) hashMap.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new js0(wt2Var, (a55) it.next(), (byte) 7));
                }
            } else {
                p65 p65Var2 = (p65) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                wt2 wt2Var2 = new wt2();
                wt2Var2.b = null;
                wt2Var2.a = Collections.newSetFromMap(new ConcurrentHashMap());
                wt2Var2.a.addAll(set);
                hashMap.put(p65Var2, wt2Var2);
            }
        }
        return arrayList;
    }

    @Override // wa6
    public final void reset() {
        bm1 bm1Var = (bm1) this.f;
        bm1Var.c.clear();
        bm1Var.d.clear();
        bm1Var.e.clear();
        bm1Var.f.clear();
        bm1Var.g.clear();
        bm1Var.h = null;
        bm1Var.i = null;
    }

    @Override // wa6
    public final /* synthetic */ ma6 t(int i, int i2, byte[] bArr) {
        return rq5.d(this, bArr, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.Map] */
    public ny0(Set set, qi qiVar, String str, String str2, bv5 bv5Var) {
        Set unmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.a = unmodifiableSet;
        Map qiVar2 = qiVar == null ? Collections.EMPTY_MAP : qiVar;
        this.c = qiVar2;
        this.d = str;
        this.e = str2;
        this.f = bv5Var == null ? bv5.a : bv5Var;
        HashSet hashSet = new HashSet(unmodifiableSet);
        Iterator it = qiVar2.values().iterator();
        if (!it.hasNext()) {
            this.b = Collections.unmodifiableSet(hashSet);
        } else {
            it.next().getClass();
            be4.c();
            throw null;
        }
    }
}
