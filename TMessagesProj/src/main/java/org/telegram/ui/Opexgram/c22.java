package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

public final class c22 implements LayoutInflater.Factory2 {
    public final l22 a;

    public c22(l22 l22Var) {
        this.a = l22Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        t22 f;
        boolean equals = u12.class.getName().equals(str);
        l22 l22Var = this.a;
        if (equals) {
            return new u12(context, attributeSet, l22Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, u75.a);
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try { if (false) OpexgramThrow.declare(ClassNotFoundException.class);
                    z = m12.class.isAssignableFrom(g22.a(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    z = false;
                }
                if (z) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    m12 z2 = resourceId != -1 ? l22Var.z(resourceId) : null;
                    if (z2 == null && string != null) {
                        z2 = l22Var.A(string);
                    }
                    if (z2 == null && id != -1) {
                        z2 = l22Var.z(id);
                    }
                    if (z2 == null) {
                        g22 D = l22Var.D();
                        context.getClassLoader();
                        z2 = m12.instantiate(D.a.t.b, attributeValue, null);
                        z2.mFromLayout = true;
                        z2.mFragmentId = resourceId != 0 ? resourceId : id;
                        z2.mContainerId = id;
                        z2.mTag = string;
                        z2.mInLayout = true;
                        z2.mFragmentManager = l22Var;
                        a22 a22Var = l22Var.t;
                        z2.mHost = a22Var;
                        z2.onInflate(a22Var.b, attributeSet, z2.mSavedFragmentState);
                        f = l22Var.a(z2);
                        if (l22.G(2)) {
                            Log.v("FragmentManager", "Fragment " + z2 + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (z2.mInLayout) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        z2.mInLayout = true;
                        z2.mFragmentManager = l22Var;
                        a22 a22Var2 = l22Var.t;
                        z2.mHost = a22Var2;
                        z2.onInflate(a22Var2.b, attributeSet, z2.mSavedFragmentState);
                        f = l22Var.f(z2);
                        if (l22.G(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + z2 + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    u22 u22Var = v22.a;
                    v22.b(new q22(z2, "Attempting to use <fragment> tag to add fragment " + z2 + " to container " + viewGroup));
                    v22.a(z2).getClass();
                    z2.mContainer = viewGroup;
                    f.j();
                    f.i();
                    View view2 = z2.mView;
                    if (view2 == null) {
                        le6.f(x93.j("Fragment ", attributeValue, " did not create a view."));
                        return null;
                    }
                    if (resourceId != 0) {
                        view2.setId(resourceId);
                    }
                    if (z2.mView.getTag() == null) {
                        z2.mView.setTag(string);
                    }
                    z2.mView.addOnAttachStateChangeListener(new b22(this, f));
                    return z2.mView;
                }
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
