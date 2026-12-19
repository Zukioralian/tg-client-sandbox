package com.opexgram.core;

public abstract class OpexgramSecrets {
    public static volatile String a;
    public static volatile String b;
    public static volatile Boolean c;

    public static String a() {
        String str = b;
        if (str == null) {
            str = "";
            b = str;
        }
        return str;
    }

    public static String b() {
        String str = a;
        if (str == null) {
            str = "";
            a = str;
        }
        return str;
    }

    public static boolean c() {
        Boolean bool = c;
        if (bool == null) {
            bool = Boolean.FALSE;
            c = bool;
        }
        return bool.booleanValue();
    }
}
