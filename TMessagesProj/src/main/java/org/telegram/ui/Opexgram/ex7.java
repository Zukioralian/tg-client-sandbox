package org.telegram.ui.Opexgram;
import dalvik.system.PathClassLoader;

public final class ex7 extends PathClassLoader {
    public ex7(String dexPath, ClassLoader parent) {
        super(dexPath, parent);
    }
    @Override // java.lang.ClassLoader
    public final Class loadClass(String str, boolean z) {
        if (!str.startsWith("java.") && !str.startsWith("android.")) {
            try {
                return findClass(str);
            } catch (ClassNotFoundException unused) {
            }
        }
        return super.loadClass(str, z);
    }
}
