package org.telegram.ui.Opexgram;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

public abstract class z70 implements eq2, Serializable {
    public static final Object NO_RECEIVER = y70.a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient eq2 reflected;
    private final String signature;

    public z70(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // eq2
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // eq2
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public eq2 compute() {
        eq2 eq2Var = this.reflected;
        if (eq2Var != null) {
            return eq2Var;
        }
        eq2 computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    public eq2 computeReflected() {
        ga5.a.getClass();
        return this;
    }

    @Override // dq2
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public fq2 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return ga5.a(cls);
        }
        ga5.a.getClass();
        return new hq4(cls);
    }

    @Override // eq2
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract eq2 getReflected();

    @Override // eq2
    public iq2 getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // eq2
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // eq2
    public jq2 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // eq2
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // eq2
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // eq2
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
