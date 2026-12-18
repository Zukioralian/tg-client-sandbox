package org.telegram.ui.Opexgram;

import android.os.Build;

import org.telegram.messenger.ApplicationLoader;

public final class pk {
    public static pk d;
    public static boolean e;

    public final String a;
    public final String b;
    public final ok[] c;

    public pk(String str, String str2, ok... okVarArr) {
        this.a = str;
        this.b = str2;
        this.c = okVarArr;
    }

    public static String a() {
        try {
            String str = ApplicationLoader.applicationContext.getApplicationInfo().nativeLibraryDir;
            if (str != null) {
                String substring = str.substring(str.lastIndexOf('/') + 1);
                switch (substring) {
                    case "arm64":
                        return "arm64-v8a";
                    case "x86":
                        return substring;
                    case "arm":
                        return "armeabi-v7a";
                    case "x86_64":
                        return substring;
                }
            }
        } catch (Throwable unused) {
        }
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr != null && strArr.length > 0) {
            return strArr[0];
        }
        return "";
    }

    public static synchronized pk b() {
        pk pkVar;
        synchronized (pk.class) {
            if (!e) {
                e = true;
                d = c(a());
            }
            pkVar = d;
        }
        return pkVar;
    }

    public static pk c(String str) {
        if ("arm64-v8a".equals(str)) {
            return new pk(
                    "sherpa-1.13.8-arm64-v8a",
                    "https://github.com/k2-fsa/sherpa-onnx/releases/download/v1.13.8/sherpa-onnx-static-link-onnxruntime-1.13.8.aar",
                    new ok("jni/arm64-v8a/libsherpa-onnx-jni.so", 0x170cb88L, 0x891c57L, "b4a53d915c19cb6d09b1cdc9a8084be54419b647aab9097ffdfb46f30c3c4dd8")
            );
        }
        if ("armeabi-v7a".equals(str)) {
            return new pk(
                    "sherpa-1.13.8-armeabi-v7a",
                    "https://github.com/k2-fsa/sherpa-onnx/releases/download/v1.13.8/sherpa-onnx-static-link-onnxruntime-1.13.8.aar",
                    new ok("jni/armeabi-v7a/libsherpa-onnx-jni.so", 0xfad024L, 0x7b7ae3L, "2c0350f9c23dda60318c0d195fcc02d505f05cdbfba89492a4468d2c4276be28")
            );
        }
        if ("x86".equals(str)) {
            return new pk(
                    "sherpa-1.13.8-x86",
                    "https://github.com/k2-fsa/sherpa-onnx/releases/download/v1.13.8/sherpa-onnx-static-link-onnxruntime-1.13.8.aar",
                    new ok("jni/x86/libonnxruntime.so", 0x194390cL, 0x8c58f1L, "fcb6cd80415f7951e58fdd8158a238946dce3710d5fee492b67174d5131f9eee"),
                    new ok("jni/x86/libsherpa-onnx-jni.so", 0x548b7cL, 0x21a650L, "914ce3d8e77c4ec13b178a8657b2bb9d6187ea6deddbdd519be0373c71eb681d")
            );
        }
        if ("x86_64".equals(str)) {
            return new pk(
                    "sherpa-1.13.8-x86_64",
                    "https://github.com/k2-fsa/sherpa-onnx/releases/download/v1.13.8/sherpa-onnx-static-link-onnxruntime-1.13.8.aar",
                    new ok("jni/x86_64/libsherpa-onnx-jni.so", 0x1a17a80L, 0x98630eL, "968e24f61d1e4dae0d5e7860aded42fee45b0f804e1c5a42dfa49186864cefc4")
            );
        }
        return null;
    }
}
