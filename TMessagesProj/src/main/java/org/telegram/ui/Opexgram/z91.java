package org.telegram.ui.Opexgram;
import java.util.List;

public final class z91 implements z81 {
    public final qv1 a;
    public final j53 b;
    public final b31 c;
    public int f;
    public zy5 h;
    public final ir5 n;
    public final ir5 s;
    public final w72 d = new w72((Object) new l91(this, null), (byte) 27);
    public final fy3 e = new fy3();
    public final zd7 l = new zd7((byte) 13);
    public final yb6 p = new yb6(new e91(this, 1));
    public final yb6 r = new yb6(new e91(this, 0));

    public z91(qv1 qv1Var, List list, j53 j53Var, b31 b31Var) {
        this.a = qv1Var;
        this.b = j53Var;
        this.c = b31Var;
        this.n = new ir5(this, list);
        this.s = new ir5(b31Var, new w91(this), new f81(this, null, (byte) 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:11:0x0046, B:13:0x004e, B:15:0x0052, B:16:0x0055), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(k21 k21Var) {
        z91 current = this;
        m91 m91Var;
        int i;
        fy3 fy3Var = null;
        int i2;
        try {
            if (k21Var instanceof m91) {
                m91Var = (m91) k21Var;
                int i3 = m91Var.e;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    m91Var.e = i3 - Integer.MIN_VALUE;
                    Object obj = m91Var.c;
                    i = m91Var.e;
                    if (i != 0) {
                        a09.b(obj);
                        m91Var.a = current;
                        fy3Var = current.e;
                        m91Var.b = fy3Var;
                        m91Var.e = 1;
                        Object c = fy3Var.c(m91Var);
                        c31 c31Var = c31.a;
                        if (c == c31Var) {
                            return c31Var;
                        }
                    } else {
                        if (i != 1) {
                            le6.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        fy3 fy3Var2 = m91Var.b;
                        z91 z91Var = m91Var.a;
                        fy3Var = fy3Var2;
                        a09.b(obj);
                        current = z91Var;
                    }
                    i2 = current.f - 1;
                    current.f = i2;
                    if (i2 == 0) {
                        zy5 zy5Var = current.h;
                        if (zy5Var != null) {
                            zy5Var.cancel(null);
                        }
                        current.h = null;
                    }
                    fy3Var.e(null);
                    return kr6.a;
                }
            }
            i2 = current.f - 1;
            current.f = i2;
            if (i2 == 0) {
            }
            fy3Var.e(null);
            return kr6.a;
        } catch (Throwable th) {
            if (fy3Var != null) {
                fy3Var.e(null);
            }
            throw th;
        }
        m91Var = new m91(current, k21Var);
        Object obj2 = m91Var.c;
        i = m91Var.e;
        if (i != 0) {
        }
    }

    public final yv5 b() {
        return (yv5) this.r.a();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(6:5|6|7|(8:49|(1:(1:(2:53|54))(3:55|56|57))|58|59|18|(1:20)(1:24)|21|22)(5:9|10|11|(2:13|14)(3:27|(1:29)|(2:31|(1:33)(2:38|39))(2:40|(2:42|43)(2:44|45)))|26)|35|36))|63|6|7|(0)(0)|35|36|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x006f, code lost:

        if (r9 == r6) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00a8, code lost:

        r8 = r11;
        r11 = r9;
        r9 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008a, code lost:

        if (r1 != r6) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a5, code lost:

        if (r9 != r6) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ae, code lost:

        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00ac, code lost:

        r10 = r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0024 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004b  */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object, rx0] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [me5] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [z91] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v12, types: [z91] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [rx0, wo2] */
    /* JADX WARN: Type inference failed for: r9v8, types: [qx0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(en3 en3Var, k21 k21Var) {
        z91 current = this;
        Object continuationReceiver = null;
        n91 n91Var;
        int i;
        Throwable th;
        Throwable a;
        rx0 rx0Var;
        z91 r9;
        Object b;
        rx0 rx0Var2;
        if (k21Var instanceof n91) {
            n91Var = (n91) k21Var;
            int i2 = n91Var.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                n91Var.f = i2 - Integer.MIN_VALUE;
                Object r11 = n91Var.d;
                i = n91Var.f;
                c31 c31Var = c31.a;
                if (i == 0) {
                    try {
                        if (i != 1) {
                            if (i == 2) {
                                rx0 rx0Var3 = n91Var.c;
                                z91 z91Var = n91Var.b;
                                en3 en3Var2 = (en3) n91Var.a;
                                a09.b(r11);
                                rx0Var = rx0Var3;
                                r9 = z91Var;
                                en3Var = en3Var2;
                            } else if (i != 3) {
                                le6.f("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        }
                        continuationReceiver = (qx0) n91Var.a;
                        a09.b(r11);
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = new me5(th);
                        a = ne5.a(r11);
                        rx0 r92 = (rx0) continuationReceiver;
                        if (a == null) {
                        }
                        return kr6.a;
                    }
                    a = ne5.a(r11);
                    rx0 r922 = (rx0) continuationReceiver;
                    if (a == null) {
                        r922.B(r11);
                    } else {
                        r922.P(a);
                    }
                    return kr6.a;
                }
                a09.b(r11);
                r11 = en3Var.b;
                try {
                    h56 l = current.l.l();
                    if (l instanceof u71) {
                        j42 j42Var = en3Var.a;
                        t21 t21Var = en3Var.d;
                        n91Var.a = r11;
                        n91Var.f = 1;
                        b = current.b().b(new v91(current, t21Var, j42Var, (j21) null), n91Var);
                        rx0Var2 = r11;
                    } else {
                        if (!(l instanceof r85 ? true : l instanceof xq6)) {
                            if (l instanceof xw1) {
                                throw ((xw1) l).b;
                            }
                            throw new vx0();
                        }
                        if (l != en3Var.c) {
                            l.getClass();
                            throw ((r85) l).b;
                        }
                        n91Var.a = en3Var;
                        n91Var.b = current;
                        n91Var.c = r11;
                        n91Var.f = 2;
                        Object e = e(n91Var);
                        rx0Var = r11;
                    }
                    return c31Var;
                } catch (Throwable th3) {
                    th = th3;
                    continuationReceiver = r11;
                    r11 = new me5(th);
                    a = ne5.a(r11);
                    rx0 r9222 = (rx0) continuationReceiver;
                    if (a == null) {
                    }
                    return kr6.a;
                }
                j42 j42Var2 = en3Var.a;
                t21 t21Var2 = en3Var.d;
                n91Var.a = rx0Var;
                n91Var.b = null;
                n91Var.c = null;
                n91Var.f = 3;
                b = r9.b().b(new v91((z91) r9, t21Var2, j42Var2, (j21) null), n91Var);
                rx0Var2 = rx0Var;
            }
        }
        n91Var = new n91(current, k21Var);
        Object r112 = n91Var.d;
        i = n91Var.f;
        c31 c31Var2 = c31.a;
        if (i == 0) {
        }
        j42 j42Var22 = en3Var.a;
        t21 t21Var22 = en3Var.d;
        n91Var.a = rx0Var;
        n91Var.b = null;
        n91Var.c = null;
        n91Var.f = 3;
        b = r9.b().b(new v91((z91) r9, t21Var22, j42Var22, (j21) null), n91Var);
        rx0Var2 = rx0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004d A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #0 {all -> 0x0061, blocks: (B:11:0x0046, B:13:0x004d), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(k21 k21Var) {
        z91 current = this;
        o91 o91Var;
        int i;
        fy3 fy3Var = null;
        int i2;
        try {
            if (k21Var instanceof o91) {
                o91Var = (o91) k21Var;
                int i3 = o91Var.e;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    o91Var.e = i3 - Integer.MIN_VALUE;
                    Object obj = o91Var.c;
                    i = o91Var.e;
                    j21 j21Var = null;
                    if (i != 0) {
                        a09.b(obj);
                        o91Var.a = current;
                        fy3Var = current.e;
                        o91Var.b = fy3Var;
                        o91Var.e = 1;
                        Object c = fy3Var.c(o91Var);
                        c31 c31Var = c31.a;
                        if (c == c31Var) {
                            return c31Var;
                        }
                    } else {
                        if (i != 1) {
                            le6.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        fy3 fy3Var2 = o91Var.b;
                        z91 z91Var = o91Var.a;
                        a09.b(obj);
                        fy3Var = fy3Var2;
                        current = z91Var;
                    }
                    i2 = current.f + 1;
                    current.f = i2;
                    if (i2 == 1) {
                        current.h = nw7.b(current.c, new p91(current, j21Var, (byte) 0));
                    }
                    fy3Var.e(null);
                    return kr6.a;
                }
            }
            i2 = current.f + 1;
            current.f = i2;
            if (i2 == 1) {
            }
            fy3Var.e(null);
            return kr6.a;
        } catch (Throwable th) {
            if (fy3Var != null) {
                fy3Var.e(null);
            }
            throw th;
        }
        o91Var = new o91(current, k21Var);
        Object obj2 = o91Var.c;
        i = o91Var.e;
        j21 j21Var2 = null;
        if (i != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0060, code lost:

        if (r1.D(r0) != r4) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0062, code lost:

        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x004c, code lost:

        if (r7 != r4) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(k21 k21Var) {
        z91 current = this;
        q91 q91Var;
        int i;
        int intValue = 0;
        z91 z91Var;
        int i2;
        Throwable th;
        try {
            if (k21Var instanceof q91) {
                q91Var = (q91) k21Var;
                int i3 = q91Var.e;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    q91Var.e = i3 - Integer.MIN_VALUE;
                    Object obj = q91Var.c;
                    i = q91Var.e;
                    Object obj2 = c31.a;
                    if (i != 0) {
                        a09.b(obj);
                        yv5 b = b();
                        q91Var.a = current;
                        q91Var.e = 1;
                        obj = b.a();
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                le6.f("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            i2 = q91Var.b;
                            z91Var = q91Var.a;
                            try {
                                a09.b(obj);
                                return kr6.a;
                            } catch (Throwable th2) {
                                th = th2;
                                z91Var.l.A(new r85(i2, th));
                                throw th;
                            }
                        }
                        current = q91Var.a;
                        a09.b(obj);
                    }
                    intValue = ((Number) obj).intValue();
                    ir5 ir5Var = current.n;
                    q91Var.a = current;
                    q91Var.b = intValue;
                    q91Var.e = 2;
                }
            }
            ir5 ir5Var2 = current.n;
            q91Var.a = current;
            q91Var.b = intValue;
            q91Var.e = 2;
        } catch (Throwable th3) {
            z91Var = current;
            i2 = intValue;
            th = th3;
            z91Var.l.A(new r85(i2, th));
            throw th;
        }
        q91Var = new q91(current, k21Var);
        Object obj3 = q91Var.c;
        i = q91Var.e;
        Object obj22 = c31.a;
        if (i != 0) {
        }
        intValue = ((Number) obj3).intValue();
    }

    @Override // z81
    public final Object f(j42 j42Var, qb6 qb6Var) {
        is6 is6Var = (is6) qb6Var.getContext().get(cp9.d);
        if (is6Var != null) {
            is6Var.a(this);
        }
        return nw7.c(new is6(is6Var, this), new cd0(this, j42Var, null, (byte) 1), qb6Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(boolean z, j21 j21Var) {
        r91 r91Var;
        int i;
        c31 c31Var;
        z91 z91Var;
        h56 h56Var;
        boolean z2;
        z91 z91Var2;
        gr4 gr4Var;
        if (j21Var instanceof r91) {
            r91Var = (r91) j21Var;
            int i2 = r91Var.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                r91Var.f = i2 - Integer.MIN_VALUE;
                Object obj = r91Var.d;
                i = r91Var.f;
                j21 j21Var2 = null;
                c31Var = c31.a;
                if (i != 0) {
                    a09.b(obj);
                    h56 l = this.l.l();
                    if (l instanceof xq6) {
                        le6.f("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    yv5 b = b();
                    r91Var.a = this;
                    r91Var.b = l;
                    r91Var.c = z;
                    r91Var.f = 1;
                    Integer a = b.a();
                    if (a != c31Var) {
                        z91Var = this;
                        h56Var = l;
                        obj = a;
                    }
                    return c31Var;
                }
                if (i != 1) {
                    if (i == 2) {
                        z91Var2 = r91Var.a;
                        a09.b(obj);
                        gr4Var = (gr4) obj;
                        h56 h56Var2 = (h56) gr4Var.a;
                        if (((Boolean) gr4Var.b).booleanValue()) {
                        }
                        return h56Var2;
                    }
                    if (i != 3) {
                        le6.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z91Var2 = r91Var.a;
                    a09.b(obj);
                    gr4Var = (gr4) obj;
                    h56 h56Var22 = (h56) gr4Var.a;
                    if (((Boolean) gr4Var.b).booleanValue()) {
                        z91Var2.l.A(h56Var22);
                    }
                    return h56Var22;
                }
                z = r91Var.c;
                h56Var = r91Var.b;
                z91Var = r91Var.a;
                a09.b(obj);
                int intValue = ((Number) obj).intValue();
                z2 = h56Var instanceof u71;
                int i3 = !z2 ? h56Var.a : -1;
                if (!z2 && intValue == i3) {
                    return h56Var;
                }
                if (z) {
                    yv5 b2 = z91Var.b();
                    t91 t91Var = new t91(z91Var, i3, j21Var2, (byte) 0);
                    r91Var.a = z91Var;
                    r91Var.b = null;
                    r91Var.f = 3;
                    obj = b2.c(t91Var, r91Var);
                    if (obj != c31Var) {
                        z91Var2 = z91Var;
                        gr4Var = (gr4) obj;
                        h56 h56Var222 = (h56) gr4Var.a;
                        if (((Boolean) gr4Var.b).booleanValue()) {
                        }
                        return h56Var222;
                    }
                } else {
                    yv5 b3 = z91Var.b();
                    s91 s91Var = new s91(z91Var, null);
                    r91Var.a = z91Var;
                    r91Var.b = null;
                    r91Var.f = 2;
                    obj = b3.b(s91Var, r91Var);
                    if (obj != c31Var) {
                        z91Var2 = z91Var;
                        gr4Var = (gr4) obj;
                        h56 h56Var2222 = (h56) gr4Var.a;
                        if (((Boolean) gr4Var.b).booleanValue()) {
                        }
                        return h56Var2222;
                    }
                }
                return c31Var;
            }
        }
        r91Var = new r91(this, j21Var);
        Object obj2 = r91Var.d;
        i = r91Var.f;
        j21 j21Var22 = null;
        c31Var = c31.a;
        if (i != 0) {
        }
        int intValue2 = ((Number) obj2).intValue();
        z2 = h56Var instanceof u71;
        if (!z2) {
        }
        if (!z2) {
        }
        if (z) {
        }
        return c31Var;
    }

    @Override // z81
    public final bz1 getData() {
        return this.d;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|1|(2:3|(4:5|6|7|8))|70|6|7|8|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00fb, code lost:

        if (r12 != r5) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x009e, code lost:

        if (r12 != r5) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00df, code lost:

        if (r12 != r5) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0100, code lost:

        r12 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x013e A[Catch: all -> 0x016a, TryCatch #2 {all -> 0x016a, blocks: (B:27:0x012c, B:29:0x013e, B:33:0x0146), top: B:26:0x012c }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0146 A[Catch: all -> 0x016a, TRY_LEAVE, TryCatch #2 {all -> 0x016a, blocks: (B:27:0x012c, B:29:0x013e, B:33:0x0146), top: B:26:0x012c }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(boolean z, k21 k21Var) {
        z91 current = this;
        u91 u91Var;
        int i;
        ca5 ca5Var;
        g31 g31Var;
        z91 z91Var;
        boolean z2;
        ca5 ca5Var2;
        g31 g31Var2;
        Object b;
        aa5 aa5Var;
        ca5 ca5Var3;
        z91 z91Var2;
        int i2;
        Object obj;
        if (k21Var instanceof u91) {
            u91Var = (u91) k21Var;
            int i3 = u91Var.n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                u91Var.n = i3 - Integer.MIN_VALUE;
                Object obj2 = u91Var.h;
                i = u91Var.n;
                byte b2 = 1;
                j21 j21Var = null;
                c31 c31Var = c31.a;
                switch (i) {
                    case 0:
                        a09.b(obj2);
                        int i4 = 3;
                        if (!z) {
                            yv5 b3 = b();
                            u91Var.a = current;
                            u91Var.e = z;
                            u91Var.n = 3;
                            obj2 = b3.a();
                            break;
                        } else {
                            u91Var.a = current;
                            u91Var.e = z;
                            u91Var.n = 1;
                            obj2 = ((tv1) current.p.a()).a(new i91(i4, j21Var), u91Var);
                            break;
                        }
                        return c31Var;
                    case 1:
                        z = u91Var.e;
                        current = (z91) u91Var.a;
                        a09.b(obj2);
                        int hashCode = obj2 != null ? obj2.hashCode() : 0;
                        yv5 b4 = current.b();
                        u91Var.a = current;
                        u91Var.b = obj2;
                        u91Var.e = z;
                        u91Var.f = hashCode;
                        u91Var.n = 2;
                        Integer a = b4.a();
                        if (a != c31Var) {
                            z91Var2 = current;
                            i2 = hashCode;
                            obj = obj2;
                            obj2 = a;
                            return new u71(obj, i2, ((Number) obj2).intValue());
                        }
                        return c31Var;
                    case 2:
                        i2 = u91Var.f;
                        z = u91Var.e;
                        obj = u91Var.b;
                        z91Var2 = (z91) u91Var.a;
                        try {
                            a09.b(obj2);
                            return new u71(obj, i2, ((Number) obj2).intValue());
                        } catch (g31 e) {
                            e = e;
                            current = z91Var2;
                            ca5Var = new ca5();
                            j53 j53Var = current.b;
                            u91Var.a = current;
                            u91Var.b = e;
                            u91Var.c = ca5Var;
                            u91Var.d = ca5Var;
                            u91Var.e = z;
                            u91Var.n = 5;
                            Object invoke = ((zn2) j53Var.b).invoke(e);
                            if (invoke != c31Var) {
                                g31Var = e;
                                obj2 = invoke;
                                z91Var = current;
                                z2 = z;
                                ca5Var2 = ca5Var;
                                ca5Var2.a = obj2;
                                aa5 aa5Var2 = new aa5();
                                try {
                                    v91 v91Var = new v91(ca5Var, z91Var, aa5Var2, (j21) null);
                                    u91Var.a = g31Var;
                                    u91Var.b = ca5Var;
                                    u91Var.c = aa5Var2;
                                    u91Var.d = null;
                                    u91Var.n = 6;
                                    if (z2) {
                                    }
                                    if (b != c31Var) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    g31Var2 = g31Var;
                                    bn8.a(g31Var2, th);
                                    throw g31Var2;
                                }
                            }
                            return c31Var;
                        }
                    case 3:
                        z = u91Var.e;
                        current = (z91) u91Var.a;
                        a09.b(obj2);
                        int intValue = ((Number) obj2).intValue();
                        yv5 b5 = current.b();
                        t91 t91Var = new t91(current, intValue, j21Var, b2);
                        u91Var.a = current;
                        u91Var.e = z;
                        u91Var.n = 4;
                        obj2 = b5.c(t91Var, u91Var);
                        break;
                    case 4:
                        boolean z3 = u91Var.e;
                        a09.b(obj2);
                        return (u71) obj2;
                    case 5:
                        z2 = u91Var.e;
                        ca5Var2 = u91Var.d;
                        ca5Var = (ca5) u91Var.c;
                        g31Var = (g31) u91Var.b;
                        z91Var = (z91) u91Var.a;
                        a09.b(obj2);
                        ca5Var2.a = obj2;
                        aa5 aa5Var22 = new aa5();
                        v91 v91Var2 = new v91(ca5Var, z91Var, aa5Var22, (j21) null);
                        u91Var.a = g31Var;
                        u91Var.b = ca5Var;
                        u91Var.c = aa5Var22;
                        u91Var.d = null;
                        u91Var.n = 6;
                        if (z2) {
                            b = z91Var.b().b(new h81(v91Var2, j21Var, b2), u91Var);
                        } else {
                            z91Var.getClass();
                            b = v91Var2.invoke(u91Var);
                        }
                        if (b != c31Var) {
                            aa5Var = aa5Var22;
                            ca5Var3 = ca5Var;
                            Object obj3 = ca5Var3.a;
                            return new u71(obj3, obj3 != null ? obj3.hashCode() : 0, aa5Var.a);
                        }
                        return c31Var;
                    case 6:
                        aa5Var = (aa5) u91Var.c;
                        ca5Var3 = (ca5) u91Var.b;
                        g31Var2 = (g31) u91Var.a;
                        try {
                            a09.b(obj2);
                            Object obj32 = ca5Var3.a;
                            return new u71(obj32, obj32 != null ? obj32.hashCode() : 0, aa5Var.a);
                        } catch (Throwable th2) {
                            th = th2;
                            bn8.a(g31Var2, th);
                            throw g31Var2;
                        }
                    default:
                        le6.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            }
        }
        u91Var = new u91(current, k21Var);
        Object obj22 = u91Var.h;
        i = u91Var.n;
        byte b22 = 1;
        j21 j21Var2 = null;
        c31 c31Var2 = c31.a;
        switch (i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, boolean z, k21 k21Var) {
        x91 x91Var;
        int i;
        aa5 aa5Var;
        if (k21Var instanceof x91) {
            x91Var = (x91) k21Var;
            int i2 = x91Var.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                x91Var.d = i2 - Integer.MIN_VALUE;
                Object obj2 = x91Var.b;
                i = x91Var.d;
                if (i != 0) {
                    a09.b(obj2);
                    aa5 aa5Var2 = new aa5();
                    tv1 tv1Var = (tv1) this.p.a();
                    y91 y91Var = new y91(aa5Var2, this, obj, z, null);
                    x91Var.a = aa5Var2;
                    x91Var.d = 1;
                    Object b = tv1Var.b(y91Var, x91Var);
                    c31 c31Var = c31.a;
                    if (b == c31Var) {
                        return c31Var;
                    }
                    aa5Var = aa5Var2;
                } else {
                    if (i != 1) {
                        le6.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    aa5Var = x91Var.a;
                    a09.b(obj2);
                }
                return new Integer(aa5Var.a);
            }
        }
        x91Var = new x91(this, k21Var);
        Object obj22 = x91Var.b;
        i = x91Var.d;
        if (i != 0) {
        }
        return new Integer(aa5Var.a);
    }
}
