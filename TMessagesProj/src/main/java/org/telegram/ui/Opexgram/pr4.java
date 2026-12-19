package org.telegram.ui.Opexgram;
import java.util.Locale;
import java.util.regex.Pattern;

public final class pr4 extends v0 {
    public final or4 a = new or4();
    public final aw2 b = new aw2();

    /* JADX WARN: Code restructure failed: missing block: B:70:0x00fe, code lost:
    
        if (r3 != r4) goto L55;
     */
    @Override // v0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(CharSequence charSequence) {
        int b;
        int i;
        aw2 aw2Var = this.b;
        StringBuilder sb = aw2Var.b;
        if (sb.length() != 0) {
            sb.append('\n');
        }
        sb.append(charSequence);
        int i2 = 0;
        while (i2 < charSequence.length()) {
            int E = yz4.E(aw2Var.a);
            if (E == 0) {
                int c = ly8.c(charSequence, i2, charSequence.length());
                if (c < charSequence.length() && charSequence.charAt(c) == '[') {
                    aw2Var.a = 2;
                    aw2Var.d = new StringBuilder();
                    i2 = c + 1;
                    if (i2 >= charSequence.length()) {
                        aw2Var.d.append('\n');
                    }
                }
                i2 = -1;
            } else if (E == 1) {
                b = tt8.b(i2, charSequence);
                if (b != -1) {
                    aw2Var.d.append(charSequence, i2, b);
                    if (b >= charSequence.length()) {
                        aw2Var.d.append('\n');
                        i2 = b;
                    } else if (charSequence.charAt(b) == ']' && (i = b + 1) < charSequence.length() && charSequence.charAt(i) == ':' && aw2Var.d.length() <= 999) {
                        String sb2 = aw2Var.d.toString();
                        Pattern pattern = aq1.a;
                        String replaceAll = aq1.c.matcher(sb2.trim().toLowerCase(Locale.ROOT)).replaceAll(" ");
                        if (!replaceAll.isEmpty()) {
                            aw2Var.e = replaceAll;
                            aw2Var.a = 3;
                            i2 = ly8.c(charSequence, b + 2, charSequence.length());
                        }
                    }
                }
                i2 = -1;
            } else if (E == 2) {
                int c2 = ly8.c(charSequence, i2, charSequence.length());
                int a = tt8.a(c2, charSequence);
                if (a != -1) {
                    aw2Var.f = charSequence.charAt(c2) == '<' ? charSequence.subSequence(c2 + 1, a - 1).toString() : charSequence.subSequence(c2, a).toString();
                    i2 = ly8.c(charSequence, a, charSequence.length());
                    if (i2 >= charSequence.length()) {
                        aw2Var.i = true;
                        sb.setLength(0);
                    }
                    aw2Var.a = 4;
                }
                i2 = -1;
            } else if (E == 3) {
                i2 = ly8.c(charSequence, i2, charSequence.length());
                if (i2 >= charSequence.length()) {
                    aw2Var.a = 1;
                } else {
                    aw2Var.g = (char) 0;
                    char charAt = charSequence.charAt(i2);
                    if (charAt == '\"' || charAt == '\'') {
                        aw2Var.g = charAt;
                    } else if (charAt == '(') {
                        aw2Var.g = ')';
                    }
                    if (aw2Var.g != 0) {
                        aw2Var.a = 5;
                        aw2Var.h = new StringBuilder();
                        i2++;
                        if (i2 == charSequence.length()) {
                            aw2Var.h.append('\n');
                        }
                    } else {
                        aw2Var.a();
                        aw2Var.a = 1;
                    }
                }
            } else if (E == 4) {
                b = tt8.d(charSequence, i2, aw2Var.g);
                if (b != -1) {
                    aw2Var.h.append(charSequence.subSequence(i2, b));
                    if (b >= charSequence.length()) {
                        aw2Var.h.append('\n');
                        i2 = b;
                    } else {
                        i2 = ly8.c(charSequence, b + 1, charSequence.length());
                        if (i2 == charSequence.length()) {
                            aw2Var.i = true;
                            aw2Var.a();
                            sb.setLength(0);
                            aw2Var.a = 1;
                        }
                    }
                }
                i2 = -1;
            } else if (E == 5) {
                return;
            }
            if (i2 == -1) {
                aw2Var.a = 6;
                return;
            }
        }
    }

    @Override // v0
    public final boolean c() {
        return true;
    }

    @Override // v0
    public final void d() {
        if (this.b.b.length() == 0) {
            this.a.e();
        }
    }

    @Override // v0
    public final zx e() {
        return this.a;
    }

    @Override // v0
    public final void g(sk2 sk2Var) {
        StringBuilder sb = this.b.b;
        if (sb.length() > 0) {
            sk2Var.a(sb.toString(), this.a);
        }
    }

    @Override // v0
    public final cv0 h(jk1 jk1Var) {
        if (jk1Var.h) {
            return null;
        }
        return cv0.a(jk1Var.b);
    }
}
