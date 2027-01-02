package org.telegram.ui.Opexgram;
import java.io.FileOutputStream;

public final class zv1 extends fv1 {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj, k21 k21Var) {
        try {
        Throwable th = null;
        yv1 yv1Var;
        int i;
        FileOutputStream fileOutputStream = null;
        FileOutputStream fileOutputStream2 = null;
        if (k21Var instanceof yv1) {
            yv1Var = (yv1) k21Var;
            int i2 = yv1Var.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                yv1Var.e = i2 - Integer.MIN_VALUE;
                Object obj2 = yv1Var.c;
                i = yv1Var.e;
                kr6 kr6Var = kr6.a;
                if (i != 0) {
                    a09.b(obj2);
                    if (this.b.get()) {
                        le6.f("This scope has already been closed.");
                        return null;
                    }
                    FileOutputStream fileOutputStream3 = new FileOutputStream(this.a);
                    try {
                        yq6 yq6Var = new yq6(fileOutputStream3);
                        yv1Var.a = fileOutputStream3;
                        yv1Var.b = fileOutputStream3;
                        yv1Var.e = 1;
                        dc9.i(obj, yq6Var);
                        c31 c31Var = c31.a;
                        if ((Object) kr6Var == c31Var) {
                            return c31Var;
                        }
                        fileOutputStream2 = fileOutputStream3;
                        fileOutputStream = fileOutputStream2;
                    } catch (Throwable th$1) {
                        th = th$1;
                        fileOutputStream = fileOutputStream3;
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        le6.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fileOutputStream2 = yv1Var.b;
                    fileOutputStream = yv1Var.a;
                    try {
                        a09.b(obj2);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            oz7.a(fileOutputStream, th);
                            throw th3;
                        }
                    }
                }
                fileOutputStream2.getFD().sync();
                oz7.a(fileOutputStream, null);
                return kr6Var;
            }
        }
        yv1Var = new yv1(this, k21Var);
        Object obj22 = yv1Var.c;
        i = yv1Var.e;
        kr6 kr6Var2 = kr6.a;
        if (i != 0) {
        }
        fileOutputStream2.getFD().sync();
        oz7.a(fileOutputStream, null);
        return kr6Var2;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
    public zv1(java.io.File file) {
        super(file);
    }

}
