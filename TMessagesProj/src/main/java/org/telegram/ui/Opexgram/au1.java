package org.telegram.ui.Opexgram;
import androidx.car.app.navigation.model.Maneuver;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

public final class au1 {
    public static final /* synthetic */ int c = 0;
    public final mw5 a = mw5.f();
    public boolean b;

    static {
        new au1(0);
    }

    public au1(int i) {
        a();
        a();
    }

    public static void b(jv0 jv0Var, w77 w77Var, int i, Object obj) {
        if (w77Var == w77.d) {
            jv0Var.A(i, 3);
            ((l2) obj).b(jv0Var);
            jv0Var.A(i, 4);
        }
        jv0Var.A(i, w77Var.b);
        switch (w77Var.ordinal()) {
            case 0:
                jv0Var.t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                jv0Var.r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                jv0Var.E(((Long) obj).longValue());
                break;
            case 3:
                jv0Var.E(((Long) obj).longValue());
                break;
            case 4:
                jv0Var.v(((Integer) obj).intValue());
                break;
            case 5:
                jv0Var.t(((Long) obj).longValue());
                break;
            case 6:
                jv0Var.r(((Integer) obj).intValue());
                break;
            case 7:
                jv0Var.l(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof t60)) {
                    jv0Var.z((String) obj);
                    break;
                } else {
                    jv0Var.p((t60) obj);
                    break;
                }
            case 9:
                ((l2) obj).b(jv0Var);
                break;
            case 10:
                l2 l2Var = (l2) obj;
                jv0Var.C(((w52) l2Var).a(null));
                l2Var.b(jv0Var);
                break;
            case 11:
                if (!(obj instanceof t60)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    jv0Var.C(length);
                    jv0Var.m(bArr, 0, length);
                    break;
                } else {
                    jv0Var.p((t60) obj);
                    break;
                }
            case 12:
                jv0Var.C(((Integer) obj).intValue());
                break;
            case 13:
                jv0Var.v(((Integer) obj).intValue());
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                jv0Var.r(((Integer) obj).intValue());
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                jv0Var.t(((Long) obj).longValue());
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                jv0Var.C((intValue << 1) ^ (intValue >> 31));
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                long longValue = ((Long) obj).longValue();
                jv0Var.E((longValue << 1) ^ (longValue >> 63));
                break;
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        mw5 mw5Var = this.a;
        int size = mw5Var.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry c2 = mw5Var.c(i);
            if (c2.getValue() instanceof w52) {
                w52 w52Var = (w52) c2.getValue();
                w52Var.getClass();
                u45 u45Var = u45.c;
                u45Var.getClass();
                u45Var.a(w52Var.getClass()).c(w52Var);
                w52Var.h();
            }
        }
        if (!mw5Var.c) {
            if (mw5Var.a.size() > 0) {
                mw5Var.c(0).getKey().getClass();
                be4.c();
                return;
            } else {
                Iterator it = mw5Var.d().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    be4.c();
                    return;
                }
            }
        }
        if (!mw5Var.c) {
            mw5Var.b = mw5Var.b.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(mw5Var.b);
            mw5Var.e = mw5Var.e.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(mw5Var.e);
            mw5Var.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        au1 au1Var = new au1();
        mw5 mw5Var = this.a;
        if (mw5Var.a.size() > 0) {
            Map.Entry c2 = mw5Var.c(0);
            if (c2.getKey() != null) {
                be4.c();
                return null;
            }
            c2.getValue();
            throw null;
        }
        Iterator it = mw5Var.d().iterator();
        if (!it.hasNext()) {
            return au1Var;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            be4.c();
            return null;
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof au1) {
            return this.a.equals(((au1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public au1() {
    }
}
