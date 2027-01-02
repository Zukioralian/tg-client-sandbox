package org.telegram.ui.Opexgram;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Set;

public final class fw2 extends AbstractMap implements Serializable {
    public static final hf3 n = new hf3((byte) 8);
    public final boolean b;
    public ew2 c;
    public final ew2 f;
    public dw2 h;
    public dw2 l;
    public int d = 0;
    public int e = 0;
    public final hf3 a = n;

    public fw2(boolean z) {
        this.b = z;
        this.f = new ew2(z);
    }

    public final ew2 a(Object obj, boolean z) {
        int i;
        ew2 ew2Var;
        ew2 ew2Var2 = this.c;
        hf3 hf3Var = n;
        hf3 hf3Var2 = this.a;
        if (ew2Var2 != null) {
            Comparable comparable = hf3Var2 == hf3Var ? (Comparable) obj : null;
            while (true) {
                Object obj2 = ew2Var2.f;
                i = comparable != null ? comparable.compareTo(obj2) : hf3Var2.compare(obj, obj2);
                if (i == 0) {
                    return ew2Var2;
                }
                ew2 ew2Var3 = i < 0 ? ew2Var2.b : ew2Var2.c;
                if (ew2Var3 == null) {
                    break;
                }
                ew2Var2 = ew2Var3;
            }
        } else {
            i = 0;
        }
        ew2 ew2Var4 = ew2Var2;
        if (!z) {
            return null;
        }
        ew2 ew2Var5 = this.f;
        if (ew2Var4 != null) {
            ew2Var = new ew2(this.b, ew2Var4, obj, ew2Var5, ew2Var5.e);
            if (i < 0) {
                ew2Var4.b = ew2Var;
            } else {
                ew2Var4.c = ew2Var;
            }
            b(ew2Var4, true);
        } else {
            if (hf3Var2 == hf3Var && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName().concat(" is not Comparable"));
            }
            ew2Var = new ew2(this.b, ew2Var4, obj, ew2Var5, ew2Var5.e);
            this.c = ew2Var;
        }
        this.d++;
        this.e++;
        return ew2Var;
    }

    public final void b(ew2 ew2Var, boolean z) {
        while (ew2Var != null) {
            ew2 ew2Var2 = ew2Var.b;
            ew2 ew2Var3 = ew2Var.c;
            int i = ew2Var2 != null ? ew2Var2.n : 0;
            int i2 = ew2Var3 != null ? ew2Var3.n : 0;
            int i3 = i - i2;
            if (i3 == -2) {
                ew2 ew2Var4 = ew2Var3.b;
                ew2 ew2Var5 = ew2Var3.c;
                int i4 = (ew2Var4 != null ? ew2Var4.n : 0) - (ew2Var5 != null ? ew2Var5.n : 0);
                if (i4 == -1 || (i4 == 0 && !z)) {
                    e(ew2Var);
                } else {
                    f(ew2Var3);
                    e(ew2Var);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 2) {
                ew2 ew2Var6 = ew2Var2.b;
                ew2 ew2Var7 = ew2Var2.c;
                int i5 = (ew2Var6 != null ? ew2Var6.n : 0) - (ew2Var7 != null ? ew2Var7.n : 0);
                if (i5 == 1 || (i5 == 0 && !z)) {
                    f(ew2Var);
                } else {
                    e(ew2Var2);
                    f(ew2Var);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 0) {
                ew2Var.n = i + 1;
                if (z) {
                    return;
                }
            } else {
                ew2Var.n = Math.max(i, i2) + 1;
                if (!z) {
                    return;
                }
            }
            ew2Var = ew2Var.a;
        }
    }

    public final void c(ew2 ew2Var, boolean z) {
        int i;
        if (z) {
            ew2 ew2Var2 = ew2Var.e;
            ew2Var2.d = ew2Var.d;
            ew2Var.d.e = ew2Var2;
        }
        ew2 ew2Var3 = ew2Var.b;
        ew2 ew2Var4 = ew2Var.c;
        ew2 ew2Var5 = ew2Var.a;
        int i2 = 0;
        if (ew2Var3 != null) {
            if (ew2Var4 != null) {
                if (ew2Var3.n > ew2Var4.n) {
                    ew2 ew2Var6 = ew2Var3;
                    while (true) {
                        ew2Var6 = ew2Var6.c;
                        if (ew2Var6 == null) {
                            break;
                        } else {
                            ew2Var3 = ew2Var6;
                        }
                    }
                } else {
                    ew2 ew2Var7 = ew2Var4;
                    while (true) {
                        ew2Var7 = ew2Var7.b;
                        if (ew2Var7 == null) {
                            break;
                        } else {
                            ew2Var4 = ew2Var7;
                        }
                    }
                    ew2Var3 = ew2Var4;
                }
                c(ew2Var3, false);
                ew2 ew2Var8 = ew2Var.b;
                if (ew2Var8 != null) {
                    i = ew2Var8.n;
                    ew2Var3.b = ew2Var8;
                    ew2Var8.a = ew2Var3;
                    ew2Var.b = null;
                } else {
                    i = 0;
                }
                ew2 ew2Var9 = ew2Var.c;
                if (ew2Var9 != null) {
                    i2 = ew2Var9.n;
                    ew2Var3.c = ew2Var9;
                    ew2Var9.a = ew2Var3;
                    ew2Var.c = null;
                }
                ew2Var3.n = Math.max(i, i2) + 1;
                d(ew2Var, ew2Var3);
                return;
            }
            d(ew2Var, ew2Var3);
            ew2Var.b = null;
        } else if (ew2Var4 != null) {
            d(ew2Var, ew2Var4);
            ew2Var.c = null;
        } else {
            d(ew2Var, null);
        }
        b(ew2Var5, false);
        this.d--;
        this.e++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.c = null;
        this.d = 0;
        this.e++;
        ew2 ew2Var = this.f;
        ew2Var.e = ew2Var;
        ew2Var.d = ew2Var;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        ew2 ew2Var = null;
        if (obj != null) {
            try {
                ew2Var = a(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return ew2Var != null;
    }

    public final void d(ew2 ew2Var, ew2 ew2Var2) {
        ew2 ew2Var3 = ew2Var.a;
        ew2Var.a = null;
        if (ew2Var2 != null) {
            ew2Var2.a = ew2Var3;
        }
        if (ew2Var3 == null) {
            this.c = ew2Var2;
        } else if (ew2Var3.b == ew2Var) {
            ew2Var3.b = ew2Var2;
        } else {
            ew2Var3.c = ew2Var2;
        }
    }

    public final void e(ew2 ew2Var) {
        ew2 ew2Var2 = ew2Var.b;
        ew2 ew2Var3 = ew2Var.c;
        ew2 ew2Var4 = ew2Var3.b;
        ew2 ew2Var5 = ew2Var3.c;
        ew2Var.c = ew2Var4;
        if (ew2Var4 != null) {
            ew2Var4.a = ew2Var;
        }
        d(ew2Var, ew2Var3);
        ew2Var3.b = ew2Var;
        ew2Var.a = ew2Var3;
        int max = Math.max(ew2Var2 != null ? ew2Var2.n : 0, ew2Var4 != null ? ew2Var4.n : 0) + 1;
        ew2Var.n = max;
        ew2Var3.n = Math.max(max, ew2Var5 != null ? ew2Var5.n : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        dw2 dw2Var = this.h;
        if (dw2Var != null) {
            return dw2Var;
        }
        dw2 dw2Var2 = new dw2(this, (byte) 0);
        this.h = dw2Var2;
        return dw2Var2;
    }

    public final void f(ew2 ew2Var) {
        ew2 ew2Var2 = ew2Var.b;
        ew2 ew2Var3 = ew2Var.c;
        ew2 ew2Var4 = ew2Var2.b;
        ew2 ew2Var5 = ew2Var2.c;
        ew2Var.b = ew2Var5;
        if (ew2Var5 != null) {
            ew2Var5.a = ew2Var;
        }
        d(ew2Var, ew2Var2);
        ew2Var2.c = ew2Var;
        ew2Var.a = ew2Var2;
        int max = Math.max(ew2Var3 != null ? ew2Var3.n : 0, ew2Var5 != null ? ew2Var5.n : 0) + 1;
        ew2Var.n = max;
        ew2Var2.n = Math.max(max, ew2Var4 != null ? ew2Var4.n : 0) + 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x000f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(Object obj) {
        ew2 ew2Var = null;
        if (obj != null) {
            try {
                ew2Var = a(obj, false);
            } catch (ClassCastException unused) {
            }
            if (ew2Var == null) {
                return ew2Var.l;
            }
            return null;
        }
        ew2Var = null;
        if (ew2Var == null) {
        }

        return null;
}

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        dw2 dw2Var = this.l;
        if (dw2Var != null) {
            return dw2Var;
        }
        dw2 dw2Var2 = new dw2(this, (byte) 1);
        this.l = dw2Var2;
        return dw2Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj == null) {
            f67.j("key == null");
            return null;
        }
        if (obj2 == null && !this.b) {
            f67.j("value == null");
            return null;
        }
        ew2 a = a(obj, true);
        Object obj3 = a.l;
        a.l = obj2;
        return obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0015 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0012  */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object remove(Object obj) {
        ew2 ew2Var = null;
        if (obj != null) {
            try {
                ew2Var = a(obj, false);
            } catch (ClassCastException unused) {
            }
            if (ew2Var != null) {
                c(ew2Var, true);
            }
            if (ew2Var == null) {
                return ew2Var.l;
            }
            return null;
        }
        ew2Var = null;
        if (ew2Var != null) {
        }
        if (ew2Var == null) {
        }

        return null;
}

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.d;
    }
}
