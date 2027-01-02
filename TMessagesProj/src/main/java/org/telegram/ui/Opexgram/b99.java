package org.telegram.ui.Opexgram;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Parcel;
import android.os.Trace;
import android.util.Base64;
import android.view.View;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.components.ComponentRegistrar;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import org.telegram.ui.Components.RecyclerListView;

public class b99 implements jy0, uw5, wm6, ky0, com.google.firebase.components.ComponentRegistrarProcessor, g44, c53, tk2, zo9 {
    public static b99 b;
    public static final b99 c = new b99((byte) 1);
    public static final b99 d = new b99((byte) 2);
    public static final /* synthetic */ b99 e = new b99((byte) 4);
    public static final b99 f = new b99((byte) 5);
    public static final b99 h = new b99((byte) 6);
    public static final b99 l = new b99((byte) 7);
    public static final b99 n = new b99((byte) 8);
    public static final /* synthetic */ b99 p = new b99((byte) 9);
    public static final b99 r = new b99((byte) 10);
    public static final b99 s = new b99((byte) 11);
    public static final /* synthetic */ b99 t = new b99((byte) 12);
    public final /* synthetic */ byte a;

    public /* synthetic */ b99(byte b2) {
        this.a = b2;
    }

    public static String g() {
        UUID randomUUID = UUID.randomUUID();
        ByteBuffer wrap = ByteBuffer.wrap(new byte[17]);
        wrap.putLong(randomUUID.getMostSignificantBits());
        wrap.putLong(randomUUID.getLeastSignificantBits());
        byte[] array = wrap.array();
        byte b2 = array[0];
        array[16] = b2;
        array[0] = (byte) ((15 & b2) | 112);
        return new String(Base64.encode(array, 11), Charset.defaultCharset()).substring(0, 22);
    }

    public static final kh8 m(Object obj, Object obj2) {
        kh8 kh8Var = (kh8) obj;
        kh8 kh8Var2 = (kh8) obj2;
        if (!kh8Var2.isEmpty()) {
            if (!kh8Var.a) {
                if (kh8Var.isEmpty()) {
                    kh8Var = new kh8();
                } else {
                    kh8 kh8Var3 = new kh8();
                    kh8Var3.putAll(kh8Var);
                    kh8Var3.a = true;
                    kh8Var = kh8Var3;
                }
            }
            kh8Var.b();
            if (!kh8Var2.isEmpty()) {
                kh8Var.putAll(kh8Var2);
            }
        }
        return kh8Var;
    }

    public static synchronized void n() {
        synchronized (b99.class) {
            if (b == null) {
                b = new b99((byte) 0);
            }
        }
    }

    public static void o(gx7 gx7Var, ix2 ix2Var, boolean z, TaskCompletionSource taskCompletionSource) {
        nt1 nt1Var;
        synchronized (gx7Var.G) {
            tv7 tv7Var = (tv7) gx7Var.G.remove(ix2Var);
            if (tv7Var == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            tv7Var.b.c().b = null;
            if (z) {
                rw8 rw8Var = gx7Var.B;
                nt1[] nt1VarArr = rw8Var == null ? null : rw8Var.b;
                if (nt1VarArr != null) {
                    int length = nt1VarArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            nt1Var = null;
                            break;
                        }
                        nt1Var = nt1VarArr[i];
                        if ("location_updates_with_callback".equals(nt1Var.a)) {
                            break;
                        } else {
                            i++;
                        }
                    }
                    if (nt1Var != null && nt1Var.b() >= 1) {
                        uc9 uc9Var = (uc9) gx7Var.k();
                        nx7 nx7Var = new nx7(2, null, tv7Var, null, null, null);
                        pt7 pt7Var = new pt7(Boolean.TRUE, taskCompletionSource);
                        Parcel p2 = uc9Var.p();
                        eq7.c(p2, nx7Var);
                        eq7.d(p2, pt7Var);
                        uc9Var.t(p2, 89);
                    }
                }
                uc9 uc9Var2 = (uc9) gx7Var.k();
                ly7 ly7Var = new ly7(2, null, null, tv7Var, null, new bu7(taskCompletionSource), null);
                Parcel p3 = uc9Var2.p();
                eq7.c(p3, ly7Var);
                uc9Var2.t(p3, 59);
            } else {
                taskCompletionSource.setResult(Boolean.TRUE);
            }
        }
    }

    @Override // g44
    public final Object J() {
        hf3 hf3Var = fw2.n;
        return new fw2(true);
    }

    private static <T> com.google.firebase.components.Component<T> withTrace(
            com.google.firebase.components.Component<T> component) {
        String name = component.getName();
        com.google.firebase.components.ComponentFactory<T> factory = component.getFactory();
        return component.withFactory(container -> {
            Trace.beginSection(name);
            try {
                return factory.create(container);
            } finally {
                Trace.endSection();
            }
        });
    }

    @Override
    public final List<com.google.firebase.components.Component<?>> processRegistrar(ComponentRegistrar componentRegistrar) {
        return (List<com.google.firebase.components.Component<?>>) (List<?>) a(componentRegistrar);
    }

    @Override // ky0
    public final List a(ComponentRegistrar componentRegistrar) {
        ArrayList<com.google.firebase.components.Component<?>> components = new ArrayList<>();
        for (com.google.firebase.components.Component<?> component : componentRegistrar.getComponents()) {
            String name = component.getName();
            components.add(name == null ? component : withTrace(component));
        }
        return components;
    }

    @Override // wm6
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // jy0
    public final Object b(ir5 ir5Var) {
        switch (this.a) {
            case 1:
                Object e2 = ir5Var.e(new p65(at.class, Executor.class));
                e2.getClass();
                return new sq1((Executor) e2);
            case 4:
                return new px3(ir5Var.H(ox3.class));
            case 9:
                return new ox3(ir5Var.c(zw7.class));
            default:
                return new qv3();
        }
    }

    @Override // c53
    public final boolean c(View view) {
        return true;
    }

    @Override // c53
    public final float d(RecyclerListView recyclerListView) {
        return recyclerListView.getPaddingTop();
    }

    @Override // c53
    public final boolean e() {
        return false;
    }

    @Override // tk2
    public final sk2 f(pr1 pr1Var) {
        return new vk2(pr1Var);
    }

    @Override // c53
    public final boolean h(View view) {
        return false;
    }

    @Override // c53
    public final boolean i() {
        return false;
    }

    @Override // c53
    public final float j(View view) {
        return view.getWidth() * 0.5f;
    }

    public Signature[] k(PackageManager packageManager, String str) {
        try {
        return packageManager.getPackageInfo(str, 64).signatures;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public boolean l(CharSequence charSequence) {
        return charSequence instanceof fz4;
    }

    @Override // c53
    public final void onFrame() {
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                return "NoDeclaredBrand";
            default:
                return super.toString();
        }
    }
}
