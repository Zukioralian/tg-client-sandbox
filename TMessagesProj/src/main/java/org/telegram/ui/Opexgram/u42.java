package org.telegram.ui.Opexgram;

public abstract class u42 extends z70 implements t42, gq2 {
    private final int arity;
    private final int flags;

    public u42(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = 0;
    }

    @Override // z70
    public eq2 computeReflected() {
        ga5.a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u42) {
            u42 u42Var = (u42) obj;
            return getName().equals(u42Var.getName()) && getSignature().equals(u42Var.getSignature()) && this.flags == u42Var.flags && this.arity == u42Var.arity && em2.a(getBoundReceiver(), u42Var.getBoundReceiver()) && em2.a(getOwner(), u42Var.getOwner());
        }
        if (obj instanceof gq2) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // t42
    public int getArity() {
        return this.arity;
    }

    @Override // z70
    public gq2 getReflected() {
        eq2 compute = compute();
        if (compute != this) {
            return (gq2) compute;
        }
        throw new f31("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // gq2
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // gq2
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // gq2
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // gq2
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // gq2
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        eq2 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
