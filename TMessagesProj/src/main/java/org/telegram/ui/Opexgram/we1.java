package org.telegram.ui.Opexgram;
import androidx.car.app.navigation.model.Maneuver;
import java.util.Objects;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.HashMap;

public abstract class we1 {
    public static final int[] a = {16, 17, 18, 0, 8, 7, 9, 6, 10, 5, 11, 4, 12, 3, 13, 2, 14, 1, 15};
    public static final Type[] b = new Type[0];

    public static Type a(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            return cls.isArray() ? new a(a(cls.getComponentType())) : cls;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new b(parameterizedType.getOwnerType(), parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            return new a(((GenericArrayType) type).getGenericComponentType());
        }
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        return new c(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
    }

    public static void b(Type type) {
        nt7.a(((type instanceof Class) && ((Class) type).isPrimitive()) ? false : true);
    }

    public static boolean c(Type type, Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            return Objects.equals(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return c(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
            }
            return false;
        }
        if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
        }
        if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) type;
        TypeVariable typeVariable2 = (TypeVariable) type2;
        return Objects.equals(typeVariable.getGenericDeclaration(), typeVariable2.getGenericDeclaration()) && typeVariable.getName().equals(typeVariable2.getName());
    }

    public static Type d(Type type, Class cls, Class cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i = 0; i < length; i++) {
                Class<?> cls3 = interfaces[i];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return d(cls.getGenericInterfaces()[i], interfaces[i], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                Class<?> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return d(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    public static Class e(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            nt7.a(rawType instanceof Class);
            return (Class) rawType;
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance((Class<?>) e(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return e(((WildcardType) type).getUpperBounds()[0]);
        }
        h12.j("Expected a Class, ParameterizedType, or GenericArrayType, but <", type, "> is of type ", type == null ? "null" : type.getClass().getName());
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0052 A[LOOP:1: B:16:0x0050->B:17:0x0052, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void f(i8 i8Var, int[] iArr, int[] iArr2, eh ehVar) {
        int i;
        int p;
        int p2;
        int i2;
        int i3 = 0;
        while (i3 < iArr2.length) {
            int j = ehVar.j(i8Var, iArr);
            if (j < 0 || j > 15) {
                switch (j) {
                    case 16:
                        i = iArr2[i3 - 1];
                        p = i8Var.p(2, iArr) + 3;
                        for (i2 = 0; i2 < p; i2++) {
                            iArr2[i3 + i2] = i;
                        }
                        i3 += p - 1;
                        break;
                    case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                        p2 = i8Var.p(3, iArr) + 3;
                        p = p2;
                        i = 0;
                        while (i2 < p) {
                        }
                        i3 += p - 1;
                        break;
                    case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                        p2 = i8Var.p(7, iArr) + 11;
                        p = p2;
                        i = 0;
                        while (i2 < p) {
                        }
                        i3 += p - 1;
                        break;
                    default:
                        throw new wo(String.format("[%s] Bad code length '%d' at the bit index '%d'.", we1.class.getSimpleName(), Integer.valueOf(j), iArr));
                }
            } else {
                iArr2[i3] = j;
            }
            i3++;
        }
    }

    public static int g(i8 i8Var, int[] iArr, eh ehVar) {
        int i;
        int j = ehVar.j(i8Var, iArr);
        int i2 = 2;
        int i3 = 5;
        switch (j) {
            case 0:
            case 1:
            case 2:
            case 3:
                return j + 1;
            case 4:
                i2 = 1;
                return i8Var.p(i2, iArr) + i3;
            case 5:
                i2 = 1;
                i3 = 7;
                return i8Var.p(i2, iArr) + i3;
            case 6:
                i3 = 9;
                return i8Var.p(i2, iArr) + i3;
            case 7:
                i3 = 13;
                return i8Var.p(i2, iArr) + i3;
            case 8:
                i3 = 17;
                i2 = 3;
                return i8Var.p(i2, iArr) + i3;
            case 9:
                i3 = 25;
                i2 = 3;
                return i8Var.p(i2, iArr) + i3;
            case 10:
                i3 = 33;
                i2 = 4;
                return i8Var.p(i2, iArr) + i3;
            case 11:
                i3 = 49;
                i2 = 4;
                return i8Var.p(i2, iArr) + i3;
            case 12:
                i = 65;
                i2 = 5;
                i3 = i;
                return i8Var.p(i2, iArr) + i3;
            case 13:
                i = 97;
                i2 = 5;
                i3 = i;
                return i8Var.p(i2, iArr) + i3;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                i3 = 129;
                i2 = 6;
                return i8Var.p(i2, iArr) + i3;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                i3 = 193;
                i2 = 6;
                return i8Var.p(i2, iArr) + i3;
            case 16:
                i3 = 257;
                i2 = 7;
                return i8Var.p(i2, iArr) + i3;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                i3 = 385;
                i2 = 7;
                return i8Var.p(i2, iArr) + i3;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                i3 = 513;
                i2 = 8;
                return i8Var.p(i2, iArr) + i3;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                i3 = 769;
                i2 = 8;
                return i8Var.p(i2, iArr) + i3;
            case 20:
                i3 = 1025;
                i2 = 9;
                return i8Var.p(i2, iArr) + i3;
            case 21:
                i3 = 1537;
                i2 = 9;
                return i8Var.p(i2, iArr) + i3;
            case 22:
                i3 = 2049;
                i2 = 10;
                return i8Var.p(i2, iArr) + i3;
            case 23:
                i3 = 3073;
                i2 = 10;
                return i8Var.p(i2, iArr) + i3;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                i3 = 4097;
                i2 = 11;
                return i8Var.p(i2, iArr) + i3;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                i3 = 6145;
                i2 = 11;
                return i8Var.p(i2, iArr) + i3;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                i3 = 8193;
                i2 = 12;
                return i8Var.p(i2, iArr) + i3;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                i3 = 12289;
                i2 = 12;
                return i8Var.p(i2, iArr) + i3;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                i3 = 16385;
                i2 = 13;
                return i8Var.p(i2, iArr) + i3;
            case Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED /* 29 */:
                i3 = 24577;
                i2 = 13;
                return i8Var.p(i2, iArr) + i3;
            default:
                throw new wo(String.format("[%s] Bad distance code '%d' at the bit index '%d'.", we1.class.getSimpleName(), Integer.valueOf(j), Integer.valueOf(iArr[0])));
        }
    }

    public static void h(i8 i8Var, int[] iArr, eh[] ehVarArr) {
        int p = i8Var.p(5, iArr) + 257;
        int p2 = i8Var.p(5, iArr) + 1;
        int p3 = i8Var.p(4, iArr) + 4;
        int[] iArr2 = new int[19];
        for (int i = 0; i < p3; i++) {
            iArr2[a[i]] = (byte) i8Var.p(3, iArr);
        }
        eh ehVar = new eh(iArr2);
        int[] iArr3 = new int[p];
        f(i8Var, iArr, iArr3, ehVar);
        eh ehVar2 = new eh(iArr3);
        int[] iArr4 = new int[p2];
        f(i8Var, iArr, iArr4, ehVar);
        eh ehVar3 = new eh(iArr4);
        ehVarArr[0] = ehVar2;
        ehVarArr[1] = ehVar3;
    }

    public static int i(i8 i8Var, int[] iArr, int i) {
        int i2;
        int i3 = 1;
        switch (i) {
            case 257:
            case 258:
            case 259:
            case 260:
            case 261:
            case 262:
            case 263:
            case 264:
                return i - 254;
            case 265:
                i2 = 11;
                return i8Var.p(i3, iArr) + i2;
            case 266:
                i2 = 13;
                return i8Var.p(i3, iArr) + i2;
            case 267:
                i2 = 15;
                return i8Var.p(i3, iArr) + i2;
            case 268:
                i2 = 17;
                return i8Var.p(i3, iArr) + i2;
            case 269:
                i2 = 19;
                i3 = 2;
                return i8Var.p(i3, iArr) + i2;
            case 270:
                i2 = 23;
                i3 = 2;
                return i8Var.p(i3, iArr) + i2;
            case 271:
                i2 = 27;
                i3 = 2;
                return i8Var.p(i3, iArr) + i2;
            case 272:
                i2 = 31;
                i3 = 2;
                return i8Var.p(i3, iArr) + i2;
            case 273:
                i2 = 35;
                i3 = 3;
                return i8Var.p(i3, iArr) + i2;
            case 274:
                i2 = 43;
                i3 = 3;
                return i8Var.p(i3, iArr) + i2;
            case 275:
                i2 = 51;
                i3 = 3;
                return i8Var.p(i3, iArr) + i2;
            case 276:
                i2 = 59;
                i3 = 3;
                return i8Var.p(i3, iArr) + i2;
            case 277:
                i2 = 67;
                i3 = 4;
                return i8Var.p(i3, iArr) + i2;
            case 278:
                i2 = 83;
                i3 = 4;
                return i8Var.p(i3, iArr) + i2;
            case 279:
                i2 = 99;
                i3 = 4;
                return i8Var.p(i3, iArr) + i2;
            case 280:
                i2 = 115;
                i3 = 4;
                return i8Var.p(i3, iArr) + i2;
            case 281:
                i2 = 131;
                i3 = 5;
                return i8Var.p(i3, iArr) + i2;
            case 282:
                i2 = 163;
                i3 = 5;
                return i8Var.p(i3, iArr) + i2;
            case 283:
                i2 = 195;
                i3 = 5;
                return i8Var.p(i3, iArr) + i2;
            case 284:
                i2 = 227;
                i3 = 5;
                return i8Var.p(i3, iArr) + i2;
            case 285:
                return 258;
            default:
                throw new wo(String.format("[%s] Bad literal/length code '%d' at the bit index '%d'.", we1.class.getSimpleName(), Integer.valueOf(i), Integer.valueOf(iArr[0])));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x013a, code lost:

        if (r1 == null) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x013c, code lost:

        r12.put(r1, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x013f, code lost:

        return r11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x013a A[EDGE_INSN: B:24:0x013a->B:25:0x013a BREAK  A[LOOP:0: B:2:0x0002->B:29:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[LOOP:0: B:2:0x0002->B:29:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object, java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v17, types: [java.lang.reflect.Type[]] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r11v3, types: [c] */
    /* JADX WARN: Type inference failed for: r11v4, types: [c] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.reflect.ParameterizedType] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.reflect.GenericArrayType] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.HashMap] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Type j(Type type, Class cls, Type type2, HashMap hashMap) {
        Type bVar;
        TypeVariable typeVariable = null;
        while (true) {
            int i = 0;
            if (type2 instanceof TypeVariable) {
                TypeVariable typeVariable2 = type2;
                Type type3 = (Type) hashMap.get(typeVariable2);
                Class cls2 = Void.TYPE;
                if (type3 != null) {
                    return type3 == cls2 ? type2 : type3;
                }
                hashMap.put(typeVariable2, cls2);
                if (typeVariable == null) {
                    typeVariable = typeVariable2;
                }
                GenericDeclaration genericDeclaration = typeVariable2.getGenericDeclaration();
                Class cls3 = genericDeclaration instanceof Class ? (Class) genericDeclaration : null;
                if (cls3 != null) {
                    Type d = d(type, cls, cls3);
                    if (d instanceof ParameterizedType) {
                        TypeVariable[] typeParameters = cls3.getTypeParameters();
                        int length = typeParameters.length;
                        while (i < length) {
                            if (typeVariable2.equals(typeParameters[i])) {
                                type2 = ((ParameterizedType) d).getActualTypeArguments()[i];
                                if (type2 != typeVariable2) {
                                    break;
                                }
                            } else {
                                i++;
                            }
                        }
                        bq2.h();
                        return null;
                    }
                }
                type2 = typeVariable2;
                if (type2 != typeVariable2) {
                }
            } else {
                if (type2 instanceof Class) {
                    Class cls4 = type2;
                    if (cls4.isArray()) {
                        Class<?> componentType = cls4.getComponentType();
                        Type j = j(type, cls, componentType, hashMap);
                        if (Objects.equals(componentType, j)) {
                            type2 = cls4;
                        } else {
                            bVar = new a(j);
                            type2 = bVar;
                        }
                    }
                }
                if (type2 instanceof GenericArrayType) {
                    type2 = (GenericArrayType) type2;
                    Type genericComponentType = type2.getGenericComponentType();
                    Type j2 = j(type, cls, genericComponentType, hashMap);
                    if (!Objects.equals(genericComponentType, j2)) {
                        bVar = new a(j2);
                        type2 = bVar;
                    }
                } else if (type2 instanceof ParameterizedType) {
                    type2 = (ParameterizedType) type2;
                    Type ownerType = type2.getOwnerType();
                    Type j3 = j(type, cls, ownerType, hashMap);
                    boolean z = !Objects.equals(j3, ownerType);
                    Type[] actualTypeArguments = type2.getActualTypeArguments();
                    int length2 = actualTypeArguments.length;
                    while (i < length2) {
                        Type j4 = j(type, cls, actualTypeArguments[i], hashMap);
                        if (!Objects.equals(j4, actualTypeArguments[i])) {
                            if (!z) {
                                actualTypeArguments = (Type[]) actualTypeArguments.clone();
                                z = true;
                            }
                            actualTypeArguments[i] = j4;
                        }
                        i++;
                    }
                    if (z) {
                        bVar = new b(j3, type2.getRawType(), actualTypeArguments);
                        type2 = bVar;
                    }
                } else if (type2 instanceof WildcardType) {
                    type2 = (WildcardType) type2;
                    Type[] lowerBounds = type2.getLowerBounds();
                    Type[] upperBounds = type2.getUpperBounds();
                    if (lowerBounds.length == 1) {
                        Type j5 = j(type, cls, lowerBounds[0], hashMap);
                        if (j5 != lowerBounds[0]) {
                            type2 = new c(new Type[]{Object.class}, j5 instanceof WildcardType ? ((WildcardType) j5).getLowerBounds() : new Type[]{j5});
                        }
                    } else if (upperBounds.length == 1) {
                        Type j6 = j(type, cls, upperBounds[0], hashMap);
                        if (j6 != upperBounds[0]) {
                            type2 = new c(j6 instanceof WildcardType ? ((WildcardType) j6).getUpperBounds() : new Type[]{j6}, b);
                        }
                    }
                }
            }
        }
    }

    public static String k(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }
}
