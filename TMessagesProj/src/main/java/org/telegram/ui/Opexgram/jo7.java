package org.telegram.ui.Opexgram;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

public abstract class jo7 {
    public static final String a(String name) {
        StringBuilder out = new StringBuilder();
        for (int index = 0; index < name.length(); index++) {
            char character = name.charAt(index);
            if (Character.isUpperCase(character)) {
                out.append("_");
            }
            out.append(Character.toLowerCase(character));
        }
        return out.toString();
    }

    public static final void b(StringBuilder out, int indent, String name, Object value) {
        if (value instanceof List) {
            for (Object element : (List) value) {
                b(out, indent, name, element);
            }
            return;
        }
        if (value instanceof Map) {
            for (Object entry : ((Map) value).entrySet()) {
                b(out, indent, name, (Map.Entry) entry);
            }
            return;
        }
        out.append('\n');
        for (int index = 0; index < indent; index++) {
            out.append(' ');
        }
        out.append(name);
        if (value instanceof String) {
            out.append(": \"");
            ms8 empty = ms8.c;
            out.append(h99.a(new ms8(((String) value).getBytes(ay8.a))));
            out.append('"');
        } else if (value instanceof ms8) {
            out.append(": \"");
            out.append(h99.a((ms8) value));
            out.append('"');
        } else if (value instanceof hx8) {
            out.append(" {");
            c((hx8) value, out, indent + 2);
            out.append("\n");
            for (int index = 0; index < indent; index++) {
                out.append(' ');
            }
            out.append("}");
        } else if (value instanceof Map.Entry) {
            out.append(" {");
            Map.Entry entry = (Map.Entry) value;
            int childIndent = indent + 2;
            b(out, childIndent, "key", entry.getKey());
            b(out, childIndent, "value", entry.getValue());
            out.append("\n");
            for (int index = 0; index < indent; index++) {
                out.append(' ');
            }
            out.append("}");
        } else {
            out.append(": ");
            out.append(value.toString());
        }
    }

    public static void c(hx8 message, StringBuilder out, int indent) {
        HashMap<String, Method> noArgumentMethods = new HashMap<>();
        HashMap<String, Method> allMethods = new HashMap<>();
        TreeSet<String> getters = new TreeSet<>();
        for (Method method : message.getClass().getDeclaredMethods()) {
            allMethods.put(method.getName(), method);
            if (method.getParameterTypes().length == 0) {
                noArgumentMethods.put(method.getName(), method);
                if (method.getName().startsWith("get")) {
                    getters.add(method.getName());
                }
            }
        }
        for (String getterName : getters) {
            String name = getterName.startsWith("get") ? getterName.substring(3) : getterName;
            if (name.endsWith("List") && !name.endsWith("OrBuilderList") && !name.equals("List")) {
                String first = String.valueOf(name.substring(0, 1).toLowerCase());
                String rest = xu0.p(4, 1, name);
                String fieldName = rest.length() != 0 ? first.concat(rest) : new String(first);
                Method getter = noArgumentMethods.get(getterName);
                if (getter != null && getter.getReturnType().equals(List.class)) {
                    b(out, indent, a(fieldName), hx8.e(getter, message, new Object[0]));
                    continue;
                }
            }
            if (name.endsWith("Map") && !name.equals("Map")) {
                String first = String.valueOf(name.substring(0, 1).toLowerCase());
                String rest = xu0.p(3, 1, name);
                String fieldName = rest.length() != 0 ? first.concat(rest) : new String(first);
                Method getter = noArgumentMethods.get(getterName);
                if (getter != null && getter.getReturnType().equals(Map.class) && !getter.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(getter.getModifiers())) {
                    b(out, indent, a(fieldName), hx8.e(getter, message, new Object[0]));
                    continue;
                }
            }
            if (allMethods.get(name.length() != 0 ? "set".concat(name) : new String("set")) == null) {
                continue;
            }
            if (name.endsWith("Bytes")) {
                String textName = xu0.p(5, 0, name);
                if (noArgumentMethods.containsKey(textName.length() != 0 ? "get".concat(textName) : new String("get"))) {
                    continue;
                }
            }
            String first = String.valueOf(name.substring(0, 1).toLowerCase());
            String rest = name.substring(1);
            String fieldName = rest.length() != 0 ? first.concat(rest) : new String(first);
            Method getter = noArgumentMethods.get(name.length() != 0 ? "get".concat(name) : new String("get"));
            Method presence = noArgumentMethods.get(name.length() != 0 ? "has".concat(name) : new String("has"));
            if (getter == null) {
                continue;
            }
            Object value = hx8.e(getter, message, new Object[0]);
            if (presence != null) {
                if (!((Boolean) hx8.e(presence, message, new Object[0])).booleanValue()) {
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
                if (((Float) value).floatValue() == 0.0f) {
                    continue;
                }
            } else if (value instanceof Double) {
                if (((Double) value).doubleValue() == 0.0d) {
                    continue;
                }
            } else if (value instanceof String) {
                if (value.equals("")) {
                    continue;
                }
            } else if (value instanceof ms8) {
                if (value.equals(ms8.c)) {
                    continue;
                }
            } else if (value instanceof jn8) {
                hx8 nested = (hx8) (jn8) value;
                if (value == (hx8) nested.d(6)) {
                    continue;
                }
            } else if (value instanceof Enum && ((Enum) value).ordinal() == 0) {
                continue;
            }
            b(out, indent, a(fieldName), value);
        }
        i99 unknownFields = message.zzb;
        if (unknownFields != null) {
            for (int index = 0; index < unknownFields.a; index++) {
                b(out, indent, String.valueOf(unknownFields.b[index] >>> 3), unknownFields.c[index]);
            }
        }
    }
}
