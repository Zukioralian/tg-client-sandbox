package org.telegram.ui.Opexgram;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

public final class ds7 implements m44 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final zt1 f = new zt1("key", yz4.o(s47.k(ur7.class, new op7(1))));
    public static final zt1 g = new zt1("value", yz4.o(s47.k(ur7.class, new op7(2))));
    public static final hh7 h = hh7.f;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final y45 d = new y45(this, (byte) 3);

    public ds7(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int g(zt1 zt1Var) {
        ur7 ur7Var = (ur7) zt1Var.b(ur7.class);
        if (ur7Var != null) {
            return ur7Var.zza();
        }
        throw new mp1("Field has no @Protobuf config");
    }

    @Override // m44
    public final m44 a(zt1 zt1Var, Object obj) {
        b(zt1Var, obj, true);
        return this;
    }

    public final void b(zt1 zt1Var, Object obj, boolean z) {
        try {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (z && charSequence.length() == 0) {
                    return;
                }
                i((g(zt1Var) << 3) | 2);
                byte[] bytes = charSequence.toString().getBytes(e);
                i(bytes.length);
                this.a.write(bytes);
                return;
            }
            if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    b(zt1Var, it.next(), false);
                }
                return;
            }
            if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    h(h, zt1Var, (Map.Entry) it2.next(), false);
                }
                return;
            }
            if (obj instanceof Double) {
                double doubleValue = ((Double) obj).doubleValue();
                if (z && doubleValue == 0.0d) {
                    return;
                }
                i((g(zt1Var) << 3) | 1);
                this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(doubleValue).array());
                return;
            }
            if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (z && floatValue == 0.0f) {
                    return;
                }
                i((g(zt1Var) << 3) | 5);
                this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                return;
            }
            if (obj instanceof Number) {
                f(zt1Var, ((Number) obj).longValue(), z);
                return;
            }
            if (obj instanceof Boolean) {
                e(zt1Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
                return;
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                i((g(zt1Var) << 3) | 2);
                i(bArr.length);
                this.a.write(bArr);
                return;
            }
            l44 l44Var = (l44) this.b.get(obj.getClass());
            if (l44Var != null) {
                h(l44Var, zt1Var, obj, z);
                return;
            }
            it6 it6Var = (it6) this.c.get(obj.getClass());
            if (it6Var != null) {
                y45 y45Var = this.d;
                y45Var.b = false;
                y45Var.d = zt1Var;
                y45Var.c = z;
                it6Var.a(obj, y45Var);
                return;
            }
            if (obj instanceof hr7) {
                e(zt1Var, ((hr7) obj).zza(), true);
            } else if (obj instanceof Enum) {
                e(zt1Var, ((Enum) obj).ordinal(), true);
            } else {
                h(hh7.g, zt1Var, obj, z);
            }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // m44
    public final /* synthetic */ m44 c(zt1 zt1Var, int i) {
        e(zt1Var, i, true);
        return this;
    }

    @Override // m44
    public final /* synthetic */ m44 d(zt1 zt1Var, long j) {
        f(zt1Var, j, true);
        return this;
    }

    public final void e(zt1 zt1Var, int i, boolean z) {
        try {
        if (z && i == 0) {
            return;
        }
        ur7 ur7Var = (ur7) zt1Var.b(ur7.class);
        if (ur7Var == null) {
            throw new mp1("Field has no @Protobuf config");
        }
        int ordinal = ur7Var.zzb().ordinal();
        if (ordinal == 0) {
            i(ur7Var.zza() << 3);
            i(i);
        } else if (ordinal == 1) {
            i(ur7Var.zza() << 3);
            i((i << 1) ^ (i >> 31));
        } else {
            if (ordinal != 2) {
                return;
            }
            i((ur7Var.zza() << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final void f(zt1 zt1Var, long j, boolean z) {
        try {
        if (z && j == 0) {
            return;
        }
        ur7 ur7Var = (ur7) zt1Var.b(ur7.class);
        if (ur7Var == null) {
            throw new mp1("Field has no @Protobuf config");
        }
        int ordinal = ur7Var.zzb().ordinal();
        if (ordinal == 0) {
            i(ur7Var.zza() << 3);
            j(j);
        } else if (ordinal == 1) {
            i(ur7Var.zza() << 3);
            j((j << 1) ^ (j >> 63));
        } else {
            if (ordinal != 2) {
                return;
            }
            i((ur7Var.zza() << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final void h(l44 l44Var, zt1 zt1Var, Object obj, boolean z) {
        try {
        bu2 bu2Var = new bu2((byte) 3);
        bu2Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = bu2Var;
            try {
                l44Var.a(obj, this);
                this.a = outputStream;
                long j = bu2Var.b;
                bu2Var.close();
                if (z && j == 0) {
                    return;
                }
                i((g(zt1Var) << 3) | 2);
                j(j);
                l44Var.a(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                bu2Var.close();
            } catch (Throwable th3) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                } catch (Exception unused) {
                }
            }
            throw th2;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final void i(int i) {
        try {
        while (true) {
            long j = i & (-128);
            int i2 = i & 127;
            OutputStream outputStream = this.a;
            if (j == 0) {
                outputStream.write(i2);
                return;
            } else {
                outputStream.write(i2 | ConnectionsManager.RequestFlagNeedQuickAck);
                i >>>= 7;
            }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final void j(long j) {
        try {
        while (true) {
            long j2 = (-128) & j;
            int i = ((int) j) & 127;
            OutputStream outputStream = this.a;
            if (j2 == 0) {
                outputStream.write(i);
                return;
            } else {
                outputStream.write(i | ConnectionsManager.RequestFlagNeedQuickAck);
                j >>>= 7;
            }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
