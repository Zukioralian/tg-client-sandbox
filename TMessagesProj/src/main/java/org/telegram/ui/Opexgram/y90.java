package org.telegram.ui.Opexgram;
import androidx.car.app.model.CarIcon;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.FontInfo;
import org.telegram.tgnet.ConnectionsManager;

public final class y90 implements pm1 {
    public static final y90 c = new y90(new int[]{1, 2});
    public final /* synthetic */ byte a = 1;
    public final int[] b;

    public y90(String str, Charset charset) {
        int i;
        om1 om1Var = new om1(str, charset);
        CharsetEncoder[] charsetEncoderArr = om1Var.a;
        int i2 = 0;
        int i3 = -1;
        if (charsetEncoderArr.length == 1) {
            this.b = new int[str.length()];
            while (i2 < this.b.length) {
                char charAt = str.charAt(i2);
                int[] iArr = this.b;
                if (charAt == 65535) {
                    charAt = 1000;
                }
                iArr[i2] = charAt;
                i2++;
            }
            return;
        }
        int length = str.length();
        kv3[][] kv3VarArr = (kv3[][]) Array.newInstance((Class<?>) kv3.class, length + 1, charsetEncoderArr.length);
        c(str, om1Var, kv3VarArr, 0, null);
        for (int i4 = 1; i4 <= length; i4++) {
            for (int i5 = 0; i5 < charsetEncoderArr.length; i5++) {
                kv3 kv3Var = kv3VarArr[i4][i5];
                if (kv3Var != null && i4 < length) {
                    c(str, om1Var, kv3VarArr, i4, kv3Var);
                }
            }
            for (int i6 = 0; i6 < charsetEncoderArr.length; i6++) {
                kv3VarArr[i4 - 1][i6] = null;
            }
        }
        int i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i8 = 0; i8 < charsetEncoderArr.length; i8++) {
            kv3 kv3Var2 = kv3VarArr[length][i8];
            if (kv3Var2 != null && (i = kv3Var2.d) < i7) {
                i3 = i8;
                i7 = i;
            }
        }
        if (i3 < 0) {
            le6.f(x93.j("Failed to encode \"", str, "\""));
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        kv3 kv3Var3 = kv3VarArr[length][i3];
        while (kv3Var3 != null) {
            kv3 kv3Var4 = kv3Var3.c;
            int i9 = kv3Var3.b;
            char c2 = kv3Var3.a;
            if (c2 == 1000) {
                arrayList.add(0, 1000);
            } else {
                byte[] bytes = String.valueOf(c2).getBytes(charsetEncoderArr[i9].charset());
                for (int length2 = bytes.length - 1; length2 >= 0; length2--) {
                    arrayList.add(0, Integer.valueOf(bytes[length2] & 255));
                }
            }
            if ((kv3Var4 == null ? 0 : kv3Var4.b) != i9) {
                arrayList.add(0, Integer.valueOf(ke0.a(charsetEncoderArr[i9].charset()).a[0] + FontInfo.NUMBER_OF_CHAR_CODES));
            }
            kv3Var3 = kv3Var4;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        while (i2 < size) {
            iArr2[i2] = ((Integer) arrayList.get(i2)).intValue();
            i2++;
        }
        this.b = iArr2;
    }

    public static void c(String str, om1 om1Var, kv3[][] kv3VarArr, int i, kv3 kv3Var) {
        char charAt = str.charAt(i);
        CharsetEncoder[] charsetEncoderArr = om1Var.a;
        int length = charsetEncoderArr.length;
        int i2 = om1Var.b;
        if (i2 < 0 || !(charAt == 65535 || charsetEncoderArr[i2].canEncode(String.valueOf(charAt)))) {
            i2 = 0;
        } else {
            length = i2 + 1;
        }
        while (i2 < length) {
            if (charAt == 65535 || charsetEncoderArr[i2].canEncode(String.valueOf(charAt))) {
                kv3 kv3Var2 = new kv3(charAt, om1Var, i2, kv3Var);
                kv3[] kv3VarArr2 = kv3VarArr[i + 1];
                kv3 kv3Var3 = kv3VarArr2[i2];
                if (kv3Var3 == null || kv3Var3.d > kv3Var2.d) {
                    kv3VarArr2[i2] = kv3Var2;
                }
            }
            i2++;
        }
    }

    @Override // pm1
    public final int a(int i) {
        if (i >= 0) {
            if (i < this.b.length) {
                if (b(i)) {
                    return this.b[i] - 256;
                }
                bq2.j(nv1.j(i, "value at ", " is not an ECI but a character"));
                return 0;
            }
        }
        cn1.h(String.valueOf(i));
        return 0;
    }

    @Override // pm1
    public final boolean b(int i) {
        if (i >= 0) {
            int[] iArr = this.b;
            if (i < iArr.length) {
                int i2 = iArr[i];
                return i2 > 255 && i2 <= 999;
            }
        }
        cn1.h(String.valueOf(i));
        return false;
    }

    @Override // pm1
    public final char charAt(int i) {
        if (i >= 0) {
            int[] iArr = this.b;
            if (i < iArr.length) {
                if (b(i)) {
                    bq2.j(nv1.j(i, "value at ", " is not a character but an ECI"));
                    return (char) 0;
                }
                if (i < 0 || i >= iArr.length) {
                    cn1.h(String.valueOf(i));
                    return (char) 0;
                }
                int i2 = iArr[i];
                if (i2 == 1000) {
                    return (char) 65535;
                }
                return (char) i2;
            }
        }
        cn1.h(String.valueOf(i));
        return (char) 0;
    }

    public final void d(CarIcon carIcon) {
        if (carIcon == null || carIcon.getType() != 1) {
            return;
        }
        IconCompat icon = carIcon.getIcon();
        if (icon == null) {
            le6.f("Custom icon does not have a backing IconCompat");
            return;
        }
        int i = icon.getType();
        for (int i2 : this.b) {
            if (i == i2) {
                if (i != 4 || "content".equalsIgnoreCase(icon.getUri().getScheme())) {
                    return;
                }
                h12.m(icon, "Unsupported URI scheme for: ");
                return;
            }
        }
        bq2.j(rq5.o(i, "Custom icon type is not allowed: "));
    }

    @Override // pm1
    public final int length() {
        return this.b.length;
    }

    @Override // pm1
    public final CharSequence subSequence(int i, int i2) {
        if (i < 0 || i > i2 || i2 > this.b.length) {
            cn1.h(String.valueOf(i));
            return null;
        }
        StringBuilder sb = new StringBuilder();
        while (i < i2) {
            if (b(i)) {
                bq2.j(nv1.j(i, "value at ", " is not a character but an ECI"));
                return null;
            }
            sb.append(charAt(i));
            i++;
        }
        return sb;
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < this.b.length; i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    if (b(i)) {
                        sb.append("ECI(");
                        sb.append(a(i));
                        sb.append(')');
                    } else if (charAt(i) < 128) {
                        sb.append('\'');
                        sb.append(charAt(i));
                        sb.append('\'');
                    } else {
                        sb.append((int) charAt(i));
                    }
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public y90(int[] iArr) {
        this.b = iArr;
    }
}
