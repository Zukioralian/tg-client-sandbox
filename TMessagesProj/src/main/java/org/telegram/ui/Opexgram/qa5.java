package org.telegram.ui.Opexgram;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

public final class qa5 implements ap6 {
    public final ni3 a;
    public final nq1 b;
    public final kp2 c;
    public final ArrayList d;

    public qa5(ni3 ni3Var, nq1 nq1Var, kp2 kp2Var, ArrayList arrayList) {
        this.a = ni3Var;
        this.b = nq1Var;
        this.c = kp2Var;
        this.d = arrayList;
    }

    public static void a(Class cls, String str, Field field, Field field2) {
        throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + str + "'; conflict is caused by fields " + ka5.c(field) + " and " + ka5.c(field2) + "\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#duplicate-fields");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x019d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01dc A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0113  */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v7, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final oa5 b(fd2 fd2Var, kq6 kq6Var, Class cls, boolean z) {
        boolean z2;
        Method method;
        hr5 hr5Var;
        List r14;
        int r3;
        List singletonList = null;
        kq6 kq6Var2;
        Class cls2;
        int modifiers;
        ip2 ip2Var;
        boolean z3;
        Field field = null;
        boolean z4 = false;
        Field[] fieldArr = null;
        int i = 0;
        fd2 fd2Var2 = null;
        Method method2 = null;
        String str = null;
        zo6 zo6Var = null;
        boolean z5;
        la5 la5Var = null;
        String name;
        qa5 qa5Var = this;
        if (cls.isInterface()) {
            return oa5.b;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        kq6 kq6Var3 = kq6Var;
        Class cls3 = cls;
        while (cls3 != Object.class) {
            Field[] declaredFields = cls3.getDeclaredFields();
            if (cls3 != cls && declaredFields.length > 0) {
                vz8.a(qa5Var.d);
            }
            int length = declaredFields.length;
            boolean z6 = false;
            int i2 = 0;
            while (i2 < length) {
                Field field2 = declaredFields[i2];
                boolean c = qa5Var.c(field2, true);
                boolean c2 = qa5Var.c(field2, z6);
                if (c || c2) {
                    if (!z) {
                        z2 = c2;
                    } else if (Modifier.isStatic(field2.getModifiers())) {
                        z2 = z6;
                    } else {
                        method = ka5.a.a(cls3, field2);
                        ka5.f(method);
                        if (method.getAnnotation(hr5.class) != null && field2.getAnnotation(hr5.class) == null) {
                            throw new rp2(x93.j("@SerializedName on ", ka5.d(method, z6), " is not supported"));
                        }
                        z2 = c2;
                        if (method == null) {
                            ka5.f(field2);
                        }
                        Type j = we1.j(kq6Var3.b, cls3, field2.getGenericType(), new HashMap());
                        hr5Var = (hr5) field2.getAnnotation(hr5.class);
                        if (hr5Var != null) {
                            switch (1) {
                                case 1:
                                    name = field2.getName();
                                    break;
                                case 2:
                                    name = xu0.c(field2.getName());
                                    break;
                                case 3:
                                    name = xu0.c(xu0.b(' ', field2.getName()));
                                    break;
                                case 4:
                                    name = xu0.b('_', field2.getName()).toUpperCase(Locale.ENGLISH);
                                    break;
                                case 5:
                                    name = xu0.b('_', field2.getName()).toLowerCase(Locale.ENGLISH);
                                    break;
                                case 6:
                                    name = xu0.b('-', field2.getName()).toLowerCase(Locale.ENGLISH);
                                    break;
                                default:
                                    name = xu0.b('.', field2.getName()).toLowerCase(Locale.ENGLISH);
                                    break;
                            }
                            singletonList = Collections.singletonList(name);
                        } else {
                            String value = hr5Var.value();
                            String[] alternate = hr5Var.alternate();
                            if (alternate.length == 0) {
                                singletonList = Collections.singletonList(value);
                            } else {
                                ArrayList arrayList = new ArrayList(alternate.length + 1);
                                arrayList.add(value);
                                Collections.addAll(arrayList, alternate);
                                r14 = arrayList;
                                r3 = 0;
                                String str2 = (String) r14.get(r3);
                                kq6Var2 = new kq6(j);
                                cls2 = kq6Var2.a;
                                if (cls2 != null) {
                                    cls2.isPrimitive();
                                }
                                modifiers = field2.getModifiers();
                                if (Modifier.isStatic(modifiers)) {
                                    Modifier.isFinal(modifiers);
                                }
                                ip2Var = (ip2) field2.getAnnotation(ip2.class);
                                if (ip2Var != null) {
                                    ni3 ni3Var = qa5Var.a;
                                    kp2 kp2Var = qa5Var.c;
                                    z3 = true;
                                    fieldArr = declaredFields;
                                    method2 = method;
                                    i = length;
                                    str = str2;
                                    field = field2;
                                    z4 = r3 != 0;
                                    fd2Var2 = fd2Var;
                                    zo6Var = kp2Var.a(ni3Var, fd2Var2, kq6Var2, ip2Var, false);
                                } else {
                                    z3 = true;
                                    field = field2;
                                    z4 = r3 != 0;
                                    fieldArr = declaredFields;
                                    i = length;
                                    fd2Var2 = fd2Var;
                                    method2 = method;
                                    str = str2;
                                    zo6Var = null;
                                }
                                if (zo6Var != null) {
                                    z5 = z3;
                                } else {
                                    zo6Var = fd2Var2.b(kq6Var2);
                                    z5 = z4;
                                }
                                if (c && !z5) {
                                    zo6Var = new bp6(fd2Var2, zo6Var, kq6Var2.b);
                                }
                                la5 la5Var2 = new la5(str, field, method2, zo6Var);
                                if (z2) {
                                    for (Object objS : r14) {
                                        String str3 = (String) objS;
                                        la5 la5Var3 = (la5) linkedHashMap.put(str3, la5Var2);
                                        if (la5Var3 != null) {
                                            a(cls, str3, la5Var3.b, field);
                                            throw null;
                                        }
                                    }
                                }
                                if (!c && (la5Var = (la5) linkedHashMap2.put(str, la5Var2)) != null) {
                                    a(cls, str, la5Var.b, field);
                                    throw null;
                                }
                            }
                        }
                        boolean z7 = z6;
                        r14 = singletonList;
                        r3 = z7 ? 1 : 0;
                        String str22 = (String) r14.get(r3);
                        kq6Var2 = new kq6(j);
                        cls2 = kq6Var2.a;
                        if (cls2 != null) {
                        }
                        modifiers = field2.getModifiers();
                        if (Modifier.isStatic(modifiers)) {
                        }
                        ip2Var = (ip2) field2.getAnnotation(ip2.class);
                        if (ip2Var != null) {
                        }
                        if (zo6Var != null) {
                        }
                        if (c) {
                            zo6Var = new bp6(fd2Var2, zo6Var, kq6Var2.b);
                        }
                        la5 la5Var22 = new la5(str, field, method2, zo6Var);
                        if (z2) {
                        }
                        if (!c) {
                            a(cls, str, la5Var.b, field);
                            throw null;
                        }
                        continue;
                    }
                    method = null;
                    if (method == null) {
                    }
                    Type j2 = we1.j(kq6Var3.b, cls3, field2.getGenericType(), new HashMap());
                    hr5Var = (hr5) field2.getAnnotation(hr5.class);
                    if (hr5Var != null) {
                    }
                    boolean z72 = z6;
                    r14 = singletonList;
                    r3 = z72 ? 1 : 0;
                    String str222 = (String) r14.get(r3);
                    kq6Var2 = new kq6(j2);
                    cls2 = kq6Var2.a;
                    if (cls2 != null) {
                    }
                    modifiers = field2.getModifiers();
                    if (Modifier.isStatic(modifiers)) {
                    }
                    ip2Var = (ip2) field2.getAnnotation(ip2.class);
                    if (ip2Var != null) {
                    }
                    if (zo6Var != null) {
                    }
                    if (c) {
                    }
                    la5 la5Var222 = new la5(str, field, method2, zo6Var);
                    if (z2) {
                    }
                    if (!c) {
                    }
                } else {
                    fieldArr = declaredFields;
                    i = length;
                    z4 = z6;
                }
                i2++;
                qa5Var = this;
                declaredFields = fieldArr;
                length = i;
                z6 = z4;
            }
            kq6Var3 = new kq6(we1.j(kq6Var3.b, cls3, cls3.getGenericSuperclass(), new HashMap()));
            cls3 = kq6Var3.a;
            qa5Var = this;
        }
        return new oa5(new ArrayList(linkedHashMap2.values()));
    }

    public final boolean c(Field field, boolean z) {
        boolean z2;
        nq1 nq1Var = this.b;
        nq1Var.getClass();
        if ((136 & field.getModifiers()) == 0 && !field.isSynthetic() && !nq1Var.b(field.getType(), z)) {
            List list = z ? nq1Var.a : nq1Var.b;
            if (!list.isEmpty()) {
                yt1 yt1Var = new yt1(field);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((oq1) it.next()).shouldSkipField(yt1Var)) {
                    }
                }
            }
            z2 = false;
            return !z2;
        }
        z2 = true;
        return !z2;
    }

    @Override // ap6
    public final zo6 create(fd2 fd2Var, kq6 kq6Var) {
        Class cls = kq6Var.a;
        if (!Object.class.isAssignableFrom(cls)) {
            return null;
        }
        wz8 wz8Var = ka5.a;
        if (!Modifier.isStatic(cls.getModifiers()) && (cls.isAnonymousClass() || cls.isLocalClass())) {
            return new v34((byte) 3);
        }
        vz8.a(this.d);
        if (ka5.a.d(cls)) {
            return new pa5(cls, b(fd2Var, kq6Var, cls, true));
        }
        this.a.q(kq6Var);
        return new na5(b(fd2Var, kq6Var, cls, false));
    }
}
