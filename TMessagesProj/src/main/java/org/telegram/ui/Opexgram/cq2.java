package org.telegram.ui.Opexgram;
import java.util.Objects;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;

public class cq2 implements Closeable, Flushable {
    public static final Pattern s = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");
    public static final String[] t = new String[ConnectionsManager.RequestFlagNeedQuickAck];
    public static final String[] v;
    public final Writer a;
    public int[] b;
    public int c;
    public x02 d;
    public String e;
    public String f;
    public boolean h;
    public int l;
    public boolean n;
    public String p;
    public boolean r;

    static {
        int i = 0;
        while (true) {
            String[] strArr = t;
            if (i > 31) {
                strArr[34] = "\\\"";
                strArr[92] = "\\\\";
                strArr[9] = "\\t";
                strArr[8] = "\\b";
                strArr[10] = "\\n";
                strArr[13] = "\\r";
                strArr[12] = "\\f";
                String[] strArr2 = (String[]) strArr.clone();
                v = strArr2;
                strArr2[60] = "\\u003c";
                strArr2[62] = "\\u003e";
                strArr2[38] = "\\u0026";
                strArr2[61] = "\\u003d";
                strArr2[39] = "\\u0027";
                break;
            }
            strArr[i] = String.format("\\u%04x", Integer.valueOf(i));
            i++;
        }
    }

    public cq2(Writer writer) {
        int[] iArr = new int[32];
        this.b = iArr;
        this.c = 0;
        if (iArr.length == 0) {
            iArr = Arrays.copyOf(iArr, 0);
            this.b = iArr;
        }
        int i = this.c;
        this.c = i + 1;
        iArr[i] = 6;
        this.l = 2;
        this.r = true;
        Objects.requireNonNull(writer, "out == null");
        this.a = writer;
        k(x02.d);
    }

    public final void a() throws IOException {
        int j = j();
        if (j == 1) {
            this.b[this.c - 1] = 2;
            h();
            return;
        }
        Writer writer = this.a;
        if (j == 2) {
            writer.append((CharSequence) this.f);
            h();
            return;
        }
        if (j == 4) {
            writer.append((CharSequence) this.e);
            this.b[this.c - 1] = 5;
            return;
        }
        if (j != 6) {
            if (j != 7) {
                le6.f("Nesting problem.");
                return;
            } else if (this.l != 1) {
                le6.f("JSON must have only one top-level value.");
                return;
            }
        }
        this.b[this.c - 1] = 7;
    }

    public void b() throws IOException {
        t();
        a();
        int i = this.c;
        int[] iArr = this.b;
        if (i == iArr.length) {
            iArr = Arrays.copyOf(iArr, i << 1);
            this.b = iArr;
        }
        int i2 = this.c;
        this.c = i2 + 1;
        iArr[i2] = 1;
        this.a.write(91);
    }

    public void c() throws IOException {
        t();
        a();
        int i = this.c;
        int[] iArr = this.b;
        if (i == iArr.length) {
            iArr = Arrays.copyOf(iArr, i << 1);
            this.b = iArr;
        }
        int i2 = this.c;
        this.c = i2 + 1;
        iArr[i2] = 3;
        this.a.write(123);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
        int i = this.c;
        if (i > 1 || (i == 1 && this.b[i - 1] != 7)) {
            cn1.f("Incomplete document");
        } else {
            this.c = 0;
        }
    }

    public final void d(char c, int i, int i2) throws IOException {
        int j = j();
        if (j != i2 && j != i) {
            le6.f("Nesting problem.");
            return;
        }
        if (this.p != null) {
            h12.q(this.p, "Dangling name: ");
            return;
        }
        this.c--;
        if (j == i2) {
            h();
        }
        this.a.write(c);
    }

    public void e() throws IOException {
        d(']', 1, 2);
    }

    public void f() throws IOException {
        d('}', 3, 5);
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        if (this.c != 0) {
            this.a.flush();
        } else {
            le6.f("JsonWriter is closed.");
        }
    }

    public void g(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.p != null) {
            le6.f("Already wrote a name, expecting a value.");
            return;
        }
        int j = j();
        if (j == 3 || j == 5) {
            this.p = str;
        } else {
            le6.f("Please begin an object before writing a name.");
        }
    }

    public final void h() throws IOException {
        if (this.h) {
            return;
        }
        String str = this.d.a;
        Writer writer = this.a;
        writer.write(str);
        int i = this.c;
        for (int i2 = 1; i2 < i; i2++) {
            writer.write(this.d.b);
        }
    }

    public cq2 i() throws IOException {
        if (this.p != null) {
            if (!this.r) {
                this.p = null;
                return this;
            }
            t();
        }
        a();
        this.a.write("null");
        return this;
    }

    public final int j() {
        int i = this.c;
        if (i != 0) {
            return this.b[i - 1];
        }
        le6.f("JsonWriter is closed.");
        return 0;
    }

    public final void k(x02 x02Var) {
        Objects.requireNonNull(x02Var);
        this.d = x02Var;
        this.f = ",";
        if (x02Var.c) {
            this.e = ": ";
            if (x02Var.a.isEmpty()) {
                this.f = ", ";
            }
        } else {
            this.e = ":";
        }
        this.h = this.d.a.isEmpty() && this.d.b.isEmpty();
    }

    public final void l(int i) {
        if (i == 0) {
            throw null;
        }
        this.l = i;
    }

    public final void m(String str) throws IOException {
        String[] replacements = this.n ? v : t;
        Writer writer = this.a;
        writer.write(34);
        int length = str.length();
        int last = 0;
        for (int index = 0; index < length; index++) {
            char value = str.charAt(index);
            String replacement;
            if (value < 128) {
                replacement = replacements[value];
                if (replacement == null) {
                    continue;
                }
            } else if (value == 8232) {
                replacement = "\\u2028";
            } else if (value == 8233) {
                replacement = "\\u2029";
            } else {
                continue;
            }
            if (last < index) {
                writer.write(str, last, index - last);
            }
            writer.write(replacement);
            last = index + 1;
        }
        if (last < length) {
            writer.write(str, last, length - last);
        }
        writer.write(34);
    }

    public void n(double d) throws IOException {
        t();
        if (this.l != 1 && (Double.isNaN(d) || Double.isInfinite(d))) {
            bq2.k("Numeric values must be finite, but was ", d);
        } else {
            a();
            this.a.append((CharSequence) Double.toString(d));
        }
    }

    public void o(long j) throws IOException {
        t();
        a();
        this.a.write(Long.toString(j));
    }

    public void p(Boolean bool) throws IOException {
        if (bool == null) {
            i();
            return;
        }
        t();
        a();
        this.a.write(bool.booleanValue() ? "true" : "false");
    }

    public void q(Number number) throws IOException {
        if (number == null) {
            i();
            return;
        }
        t();
        String obj = number.toString();
        if (!obj.equals("-Infinity") && !obj.equals("Infinity") && !obj.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (cls != Integer.class && cls != Long.class && cls != Double.class && cls != Float.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class && !s.matcher(obj).matches()) {
                h12.j("String created by ", cls, " is not a valid JSON number: ", obj);
                return;
            }
        } else if (this.l != 1) {
            bq2.j("Numeric values must be finite, but was ".concat(obj));
            return;
        }
        a();
        this.a.append((CharSequence) obj);
    }

    public void r(String str) throws IOException {
        if (str == null) {
            i();
            return;
        }
        t();
        a();
        m(str);
    }

    public void s(boolean z) throws IOException {
        t();
        a();
        this.a.write(z ? "true" : "false");
    }

    public final void t() throws IOException {
        if (this.p != null) {
            int j = j();
            if (j == 5) {
                this.a.write(this.f);
            } else if (j != 3) {
                le6.f("Nesting problem.");
                return;
            }
            h();
            this.b[this.c - 1] = 4;
            m(this.p);
            this.p = null;
        }
    }
}
