package org.telegram.ui.Opexgram;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.scilab.forge.jlatexmath.TeXFormulaSettingsParser;

public abstract class zi8 {
    public static final char[] a;

    static {
        char[] cArr = new char[80];
        a = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static void a(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                a(sb, i, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                a(sb, i, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        b(i, sb);
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i2 = 1; i2 < str.length(); i2++) {
                char charAt = str.charAt(i2);
                if (Character.isUpperCase(charAt)) {
                    sb2.append("_");
                }
                sb2.append(Character.toLowerCase(charAt));
            }
            str = sb2.toString();
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            s48 s48Var = s48.c;
            sb.append(n89.a(new s48(((String) obj).getBytes(bd8.a))));
            sb.append('\"');
            return;
        }
        if (obj instanceof s48) {
            sb.append(": \"");
            sb.append(n89.a((s48) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof wb8) {
            sb.append(" {");
            c((wb8) obj, sb, i + 2);
            sb.append("\n");
            b(i, sb);
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        int i3 = i + 2;
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        a(sb, i3, "key", entry.getKey());
        a(sb, i3, "value", entry.getValue());
        sb.append("\n");
        b(i, sb);
        sb.append("}");
    }

    public static void b(int i, StringBuilder sb) {
        while (i > 0) {
            int i2 = 80;
            if (i <= 80) {
                i2 = i;
            }
            sb.append(a, 0, i2);
            i -= i2;
        }
    }

    public static void c(wb8 wb8Var, StringBuilder sb, int i) {
        int i2;
        int i3;
        boolean equals = false;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap hashMap = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = wb8Var.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i4 = 0;
        while (true) {
            i2 = 3;
            if (i4 >= length) {
                break;
            }
            Method method3 = declaredMethods[i4];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        hashMap.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i4++;
        }
        for (Map.Entry entry : ((Map<?, ?>) treeMap).entrySet()) {
            String substring = ((String) entry.getKey()).substring(i2);
            if (!substring.endsWith("List") || substring.endsWith("OrBuilderList") || substring.equals("List") || (method2 = (Method) entry.getValue()) == null) {
                i3 = i2;
            } else {
                i3 = i2;
                if (method2.getReturnType().equals(List.class)) {
                    a(sb, i, substring.substring(0, substring.length() - 4), wb8.i(method2, wb8Var, new Object[0]));
                    i2 = i3;
                }
            }
            if (substring.endsWith(TeXFormulaSettingsParser.CHARTODEL_MAPPING_EL) && !substring.equals(TeXFormulaSettingsParser.CHARTODEL_MAPPING_EL) && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                a(sb, i, substring.substring(0, substring.length() - 3), wb8.i(method, wb8Var, new Object[0]));
            } else if (hashSet.contains("set".concat(substring)) && (!substring.endsWith("Bytes") || !treeMap.containsKey("get".concat(substring.substring(0, substring.length() - 5))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) hashMap.get("has".concat(substring));
                if (method4 != null) {
                    Object i5 = wb8.i(method4, wb8Var, new Object[0]);
                    if (method5 != null) {
                        if (!((Boolean) wb8.i(method5, wb8Var, new Object[0])).booleanValue()) {
                        }
                        a(sb, i, substring, i5);
                    } else if (i5 instanceof Boolean) {
                        if (!((Boolean) i5).booleanValue()) {
                        }
                        a(sb, i, substring, i5);
                    } else if (i5 instanceof Integer) {
                        if (((Integer) i5).intValue() == 0) {
                        }
                        a(sb, i, substring, i5);
                    } else if (i5 instanceof Float) {
                        if (Float.floatToRawIntBits(((Float) i5).floatValue()) == 0) {
                        }
                        a(sb, i, substring, i5);
                    } else if (i5 instanceof Double) {
                        if (Double.doubleToRawLongBits(((Double) i5).doubleValue()) == 0) {
                        }
                        a(sb, i, substring, i5);
                    } else {
                        if (i5 instanceof String) {
                            equals = i5.equals("");
                        } else if (i5 instanceof s48) {
                            equals = i5.equals(s48.c);
                        } else if (i5 instanceof k18) {
                            if (i5 == ((wb8) ((wb8) ((k18) i5)).d(6))) {
                            }
                            a(sb, i, substring, i5);
                        } else {
                            if ((i5 instanceof Enum) && ((Enum) i5).ordinal() == 0) {
                            }
                            a(sb, i, substring, i5);
                        }
                        if (equals) {
                        }
                        a(sb, i, substring, i5);
                    }
                }
            }
            i2 = i3;
        }
        co8 co8Var = wb8Var.zzc;
        if (co8Var != null) {
            for (int i6 = 0; i6 < co8Var.a; i6++) {
                a(sb, i, String.valueOf(co8Var.b[i6] >>> 3), co8Var.c[i6]);
            }
        }
    }
}
