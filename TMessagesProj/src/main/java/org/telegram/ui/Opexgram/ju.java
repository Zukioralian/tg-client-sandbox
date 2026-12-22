package org.telegram.ui.Opexgram;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public abstract class ju implements j21, d31, Serializable {
    private final j21 completion;

    public ju(j21 j21Var) {
        this.completion = j21Var;
    }

    public j21 create(j21 j21Var) {
        j21Var.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override // d31
    public d31 getCallerFrame() {
        j21 j21Var = this.completion;
        if (j21Var instanceof d31) {
            return (d31) j21Var;
        }
        return null;
    }

    public final j21 getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int i;
        String str;
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        ba1 ba1Var = (ba1) getClass().getAnnotation(ba1.class);
        String str2 = null;
        if (ba1Var == null) {
            return null;
        }
        int v = ba1Var.v();
        if (v > 1) {
            throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + v + ". Please update the Kotlin standard library.").toString());
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            i = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            i = -1;
        }
        int i2 = i >= 0 ? ba1Var.l()[i] : -1;
        dw3 dw3Var = jk7.b;
        dw3 dw3Var2 = jk7.a;
        if (dw3Var == null) {
            try {
                dw3 dw3Var3 = new dw3(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                jk7.b = dw3Var3;
                dw3Var = dw3Var3;
            } catch (Exception unused2) {
                jk7.b = dw3Var2;
                dw3Var = dw3Var2;
            }
        }
        try {
            if (dw3Var != dw3Var2 && (method = dw3Var.a) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = dw3Var.b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
                Method method3 = dw3Var.c;
                Object invoke3 = method3 != null ? method3.invoke(invoke2, null) : null;
                if (invoke3 instanceof String) {
                    str2 = (String) invoke3;
                }
            }
        } catch (Exception unused3) {
            str2 = null;
        }
        if (str2 == null) {
            str = ba1Var.c();
        } else {
            str = str2 + '/' + ba1Var.c();
        }
        return new StackTraceElement(str, ba1Var.m(), ba1Var.f(), i2);
    }

    public Object invokeSuspend(Object obj) {
        a09.b(obj);
        return kr6.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // j21
    public final void resumeWith(Object obj) {
        ju juVar = this;
        while (true) {
            j21 j21Var = juVar.completion;
            j21Var.getClass();
            try {
                obj = juVar.invokeSuspend(obj);
                if (obj == c31.a) {
                    return;
                }
            } catch (Throwable th) {
                obj = new me5(th);
            }
            juVar.releaseIntercepted();
            if (!(j21Var instanceof ju)) {
                j21Var.resumeWith(obj);
                return;
            }
            juVar = (ju) j21Var;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    public j21 create(Object obj, j21 j21Var) {
        j21Var.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
