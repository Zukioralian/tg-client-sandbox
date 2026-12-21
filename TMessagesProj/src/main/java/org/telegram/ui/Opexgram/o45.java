package org.telegram.ui.Opexgram;

public abstract class o45 extends z70 implements hq2 {
    public final boolean a;

    public o45(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.a = false;
    }

    @Override // z70
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final hq2 getReflected() {
        if (this.a) {
            c37.b("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        eq2 compute = compute();
        if (compute != this) {
            return (hq2) compute;
        }
        throw new f31("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    @Override // z70
    public final eq2 compute() {
        return this.a ? this : super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o45) {
            o45 o45Var = (o45) obj;
            return getOwner().equals(o45Var.getOwner()) && getName().equals(o45Var.getName()) && getSignature().equals(o45Var.getSignature()) && em2.a(getBoundReceiver(), o45Var.getBoundReceiver());
        }
        if (obj instanceof hq2) {
            return obj.equals(compute());
        }
        return false;
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        eq2 compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
