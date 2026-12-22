package org.telegram.ui.Opexgram;
import java.lang.ref.SoftReference;
import java.lang.reflect.Modifier;

public final class cv3 {
    public static boolean h = true;
    public int a;
    public String b;
    public String c;
    public Class d;
    public k95 e;
    public Class[] f;
    public Class g;

    /* JADX WARN: Removed duplicated region for block: B:46:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String a() {
        String str;
        h96 h96Var = h96.e;
        boolean z = false;
        if (h) {
            k95 k95Var = this.e;
            if (k95Var == null) {
                try {
                    k95 k95Var2 = new k95((byte) 2, z);
                    k95Var2.b = new SoftReference(new String[3]);
                    this.e = k95Var2;
                } catch (Throwable unused) {
                    h = false;
                }
            } else {
                String[] strArr = (String[]) ((SoftReference) k95Var.b).get();
                if (strArr != null) {
                    str = strArr[0];
                    if (str == null) {
                        StringBuffer stringBuffer = new StringBuffer();
                        int i = this.a;
                        if (i == -1) {
                            throw null;
                        }
                        String str2 = "";
                        if (h96Var.c) {
                            String modifier = Modifier.toString(i);
                            if (modifier.length() != 0) {
                                str2 = modifier.concat(" ");
                            }
                        }
                        stringBuffer.append(str2);
                        if (h96Var.b) {
                            this.g.getClass();
                            Class cls = this.g;
                            stringBuffer.append(h96.a(cls.getName(), cls, h96Var.a));
                        }
                        if (h96Var.b) {
                            stringBuffer.append(" ");
                        }
                        this.d.getClass();
                        Class cls2 = this.d;
                        String str3 = this.c;
                        if (str3 == null) {
                            cls2.getClass();
                            str3 = this.d.getName();
                            this.c = str3;
                        }
                        stringBuffer.append(h96.a(str3, cls2, h96Var.d));
                        stringBuffer.append(".");
                        this.b.getClass();
                        stringBuffer.append(this.b);
                        Class[] clsArr = this.f;
                        if (h96Var.b) {
                            stringBuffer.append("(");
                            for (int i2 = 0; i2 < clsArr.length; i2++) {
                                if (i2 > 0) {
                                    stringBuffer.append(", ");
                                }
                                Class cls3 = clsArr[i2];
                                stringBuffer.append(h96.a(cls3.getName(), cls3, h96Var.a));
                            }
                            stringBuffer.append(")");
                        } else if (clsArr.length == 0) {
                            stringBuffer.append("()");
                        } else {
                            stringBuffer.append("(..)");
                        }
                        str = stringBuffer.toString();
                    }
                    if (h) {
                        k95 k95Var3 = this.e;
                        String[] strArr2 = (String[]) ((SoftReference) k95Var3.b).get();
                        if (strArr2 == null) {
                            strArr2 = new String[3];
                            k95Var3.b = new SoftReference(strArr2);
                        }
                        strArr2[0] = str;
                    }
                    return str;
                }
            }
        }
        str = null;
        if (str == null) {
        }
        if (h) {
        }
        return str;
    }

    public final String toString() {
        h96 h96Var = h96.e;
        return a();
    }
}
