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

public final class w45 implements m44 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final zt1 f = new zt1("key", yz4.o(yz4.n(t45.class, new fl(1))));
    public static final zt1 g = new zt1("value", yz4.o(yz4.n(t45.class, new fl(2))));
    public static final mp2 h = new mp2((byte) 1);
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final y45 d = new y45(this, (byte) 0);

    public w45(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int h(zt1 zt1Var) {
        t45 t45Var = (t45) zt1Var.b(t45.class);
        if (t45Var != null) {
            return t45Var.tag();
        }
        throw new mp1("Field has no @Protobuf config");
    }

    @Override // m44
    public final m44 a(zt1 zt1Var, Object obj) {
        f(zt1Var, obj, true);
        return this;
    }

    public final void b(zt1 zt1Var, int i, boolean z) {
        try {
        if (z && i == 0) {
            return;
        }
        t45 t45Var = (t45) zt1Var.b(t45.class);
        if (t45Var == null) {
            throw new mp1("Field has no @Protobuf config");
        }
        int ordinal = t45Var.intEncoding().ordinal();
        if (ordinal == 0) {
            i(t45Var.tag() << 3);
            i(i);
        } else if (ordinal == 1) {
            i(t45Var.tag() << 3);
            i((i << 1) ^ (i >> 31));
        } else {
            if (ordinal != 2) {
                return;
            }
            i((t45Var.tag() << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // m44
    public final m44 c(zt1 zt1Var, int i) {
        b(zt1Var, i, true);
        return this;
    }

    @Override // m44
    public final m44 d(zt1 zt1Var, long j) {
        e(zt1Var, j, true);
        return this;
    }

    public final void e(zt1 zt1Var, long j, boolean z) {
        try {
        if (z && j == 0) {
            return;
        }
        t45 t45Var = (t45) zt1Var.b(t45.class);
        if (t45Var == null) {
            throw new mp1("Field has no @Protobuf config");
        }
        int ordinal = t45Var.intEncoding().ordinal();
        if (ordinal == 0) {
            i(t45Var.tag() << 3);
            j(j);
        } else if (ordinal == 1) {
            i(t45Var.tag() << 3);
            j((j << 1) ^ (j >> 63));
        } else {
            if (ordinal != 2) {
                return;
            }
            i((t45Var.tag() << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void f(zt1 zt1Var, Object obj, boolean z) {
        try {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (z && charSequence.length() == 0) {
                    return;
                }
                i((h(zt1Var) << 3) | 2);
                byte[] bytes = charSequence.toString().getBytes(e);
                i(bytes.length);
                this.a.write(bytes);
                return;
            }
            if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    f(zt1Var, it.next(), false);
                }
                return;
            }
            if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    g(h, zt1Var, (Map.Entry) it2.next(), false);
                }
                return;
            }
            if (obj instanceof Double) {
                double doubleValue = ((Double) obj).doubleValue();
                if (z && doubleValue == 0.0d) {
                    return;
                }
                i((h(zt1Var) << 3) | 1);
                this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(doubleValue).array());
                return;
            }
            if (obj instanceof Float) {
                float floatValue = ((Float) obj).floatValue();
                if (z && floatValue == 0.0f) {
                    return;
                }
                i((h(zt1Var) << 3) | 5);
                this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
                return;
            }
            if (obj instanceof Number) {
                e(zt1Var, ((Number) obj).longValue(), z);
                return;
            }
            if (obj instanceof Boolean) {
                b(zt1Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
                return;
            }
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                if (z && bArr.length == 0) {
                    return;
                }
                i((h(zt1Var) << 3) | 2);
                i(bArr.length);
                this.a.write(bArr);
                return;
            }
            l44 l44Var = (l44) this.b.get(obj.getClass());
            if (l44Var != null) {
                g(l44Var, zt1Var, obj, z);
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
            if (obj instanceof r45) {
                b(zt1Var, ((r45) obj).a(), true);
            } else if (obj instanceof Enum) {
                b(zt1Var, ((Enum) obj).ordinal(), true);
            } else {
                g(zl7.a, zt1Var, obj, z);
            }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void g(l44 l44Var, zt1 zt1Var, Object obj, boolean z) {
        try {
        bu2 bu2Var = new bu2((byte) 0);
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
                i((h(zt1Var) << 3) | 2);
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
                th2.addSuppressed(th3);
            }
            throw th2;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void i(int i) {
        try {
        while (true) {
            long j = i & (-128);
            OutputStream outputStream = this.a;
            if (j == 0) {
                outputStream.write(i & 127);
                return;
            } else {
                outputStream.write((i & 127) | ConnectionsManager.RequestFlagNeedQuickAck);
                i >>>= 7;
            }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void j(long j) {
        try {
        while (true) {
            long j2 = (-128) & j;
            OutputStream outputStream = this.a;
            if (j2 == 0) {
                outputStream.write(((int) j) & 127);
                return;
            } else {
                outputStream.write((((int) j) & 127) | ConnectionsManager.RequestFlagNeedQuickAck);
                j >>>= 7;
            }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }
}
