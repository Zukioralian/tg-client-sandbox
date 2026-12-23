package org.telegram.ui.Opexgram;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public abstract class fq9 {
    public static final char[] a;

    static {
        char[] spaces = new char[80];
        a = spaces;
        Arrays.fill(spaces, ' ');
    }

    public static void a(StringBuilder out, int indent, String name, Object value) {
        if (value instanceof List) {
            for (Object element : (List) value) {
                a(out, indent, name, element);
            }
            return;
        }
        if (value instanceof Map) {
            for (Object entry : ((Map) value).entrySet()) {
                a(out, indent, name, (Map.Entry) entry);
            }
            return;
        }
        out.append('\n');
        b(indent, out);
        if (!name.isEmpty()) {
            StringBuilder fieldName = new StringBuilder();
            fieldName.append(Character.toLowerCase(name.charAt(0)));
            for (int index = 1; index < name.length(); index++) {
                char character = name.charAt(index);
                if (Character.isUpperCase(character)) {
                    fieldName.append("_");
                }
                fieldName.append(Character.toLowerCase(character));
            }
            name = fieldName.toString();
        }
        out.append(name);
        if (value instanceof String) {
            out.append(": \"");
            out.append(ma9.a(new wn9(((String) value).getBytes(ep9.a))));
            out.append('"');
        } else if (value instanceof wn9) {
            out.append(": \"");
            out.append(ma9.a((wn9) value));
            out.append('"');
        } else if (value instanceof vo9) {
            out.append(" {");
            c((vo9) value, out, indent + 2);
            out.append("\n");
            b(indent, out);
            out.append("}");
        } else if (value instanceof Map.Entry) {
            int childIndent = indent + 2;
            out.append(" {");
            Map.Entry entry = (Map.Entry) value;
            a(out, childIndent, "key", entry.getKey());
            a(out, childIndent, "value", entry.getValue());
            out.append("\n");
            b(indent, out);
            out.append("}");
        } else {
            out.append(": ");
            out.append(value);
        }
    }

    public static void b(int indent, StringBuilder out) {
        while (indent > 0) {
            int count = indent <= 80 ? indent : 80;
            out.append(a, 0, count);
            indent -= count;
        }
    }

    public static void c(vo9 message, StringBuilder out, int indent) {
        HashSet<String> setters = new HashSet<>();
        HashMap<String, Method> presenceMethods = new HashMap<>();
        TreeMap<String, Method> getters = new TreeMap<>();
        for (Method method : message.getClass().getDeclaredMethods()) {
            if (!Modifier.isStatic(method.getModifiers()) && method.getName().length() >= 3) {
                if (method.getName().startsWith("set")) {
                    setters.add(method.getName());
                } else if (Modifier.isPublic(method.getModifiers()) && method.getParameterTypes().length == 0) {
                    if (method.getName().startsWith("has")) {
                        presenceMethods.put(method.getName(), method);
                    } else if (method.getName().startsWith("get")) {
                        getters.put(method.getName(), method);
                    }
                }
            }
        }
        for (Map.Entry<String, Method> entry : getters.entrySet()) {
            String name = entry.getKey().substring(3);
            Method getter = entry.getValue();
            if (name.endsWith("List") && !name.endsWith("OrBuilderList") && !name.equals("List") && getter != null && getter.getReturnType().equals(List.class)) {
                a(out, indent, name.substring(0, name.length() - 4), vo9.c(getter, message, new Object[0]));
                continue;
            }
            if (name.endsWith("Map") && !name.equals("Map") && getter != null && getter.getReturnType().equals(Map.class) && !getter.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(getter.getModifiers())) {
                a(out, indent, name.substring(0, name.length() - 3), vo9.c(getter, message, new Object[0]));
                continue;
            }
            if (!setters.contains("set".concat(name))) {
                continue;
            }
            if (name.endsWith("Bytes") && getters.containsKey("get".concat(name.substring(0, name.length() - 5)))) {
                continue;
            }
            Method presence = presenceMethods.get("has".concat(name));
            if (getter == null) {
                continue;
            }
            Object value = vo9.c(getter, message, new Object[0]);
            if (presence != null) {
                if (!((Boolean) vo9.c(presence, message, new Object[0])).booleanValue()) {
                    continue;
                }
            } else if (value instanceof Boolean) {
                if (!((Boolean) value).booleanValue()) {
                    continue;
                }
            } else if (value instanceof Integer) {
                if (((Integer) value).intValue() == 0) {
                    continue;
                }
            } else if (value instanceof Float) {
                if (Float.floatToRawIntBits(((Float) value).floatValue()) == 0) {
                    continue;
                }
            } else if (value instanceof Double) {
                if (Double.doubleToRawLongBits(((Double) value).doubleValue()) == 0) {
                    continue;
                }
            } else if (value instanceof String) {
                if (value.equals("")) {
                    continue;
                }
            } else if (value instanceof wn9) {
                if (value.equals(wn9.c)) {
                    continue;
                }
            } else if (value instanceof in9) {
                vo9 nested = (vo9) (in9) value;
                if (value == (vo9) nested.h(6, null)) {
                    continue;
                }
            } else if (value instanceof Enum && ((Enum) value).ordinal() == 0) {
                continue;
            }
            a(out, indent, name, value);
        }
    }
}
