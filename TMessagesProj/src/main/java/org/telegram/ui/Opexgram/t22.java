package org.telegram.ui.Opexgram;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;

public final class t22 {
    public final pr1 a;
    public final ir5 b;
    public final m12 c;
    public boolean d = false;
    public int e = -1;

    public t22(pr1 pr1Var, ir5 ir5Var, ClassLoader classLoader, g22 g22Var, s22 s22Var) {
        this.a = pr1Var;
        this.b = ir5Var;
        m12 instantiate = m12.instantiate(g22Var.a.t.b, s22Var.a, null);
        Bundle bundle = s22Var.p;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        instantiate.setArguments(bundle);
        instantiate.mWho = s22Var.b;
        instantiate.mFromLayout = s22Var.c;
        instantiate.mRestored = true;
        instantiate.mFragmentId = s22Var.d;
        instantiate.mContainerId = s22Var.e;
        instantiate.mTag = s22Var.f;
        instantiate.mRetainInstance = s22Var.h;
        instantiate.mRemoving = s22Var.l;
        instantiate.mDetached = s22Var.n;
        instantiate.mHidden = s22Var.r;
        instantiate.mMaxState = hu2.values()[s22Var.s];
        Bundle bundle2 = s22Var.t;
        if (bundle2 != null) {
            instantiate.mSavedFragmentState = bundle2;
        } else {
            instantiate.mSavedFragmentState = new Bundle();
        }
        this.c = instantiate;
        if (l22.G(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + instantiate);
        }
    }

    public final void a() {
        View view;
        View view2;
        ArrayList arrayList = (ArrayList) this.b.b;
        m12 m12Var = this.c;
        ViewGroup viewGroup = m12Var.mContainer;
        int i = -1;
        if (viewGroup != null) {
            int indexOf = arrayList.indexOf(m12Var);
            int i2 = indexOf - 1;
            while (true) {
                if (i2 < 0) {
                    while (true) {
                        indexOf++;
                        if (indexOf >= arrayList.size()) {
                            break;
                        }
                        m12 m12Var2 = (m12) arrayList.get(indexOf);
                        if (m12Var2.mContainer == viewGroup && (view = m12Var2.mView) != null) {
                            i = viewGroup.indexOfChild(view);
                            break;
                        }
                    }
                } else {
                    m12 m12Var3 = (m12) arrayList.get(i2);
                    if (m12Var3.mContainer == viewGroup && (view2 = m12Var3.mView) != null) {
                        i = viewGroup.indexOfChild(view2) + 1;
                        break;
                    }
                    i2--;
                }
            }
        }
        m12Var.mContainer.addView(m12Var.mView, i);
    }

    public final void b() {
        boolean G = l22.G(3);
        m12 m12Var = this.c;
        if (G) {
            Log.d("FragmentManager", "moveto ATTACHED: " + m12Var);
        }
        m12 m12Var2 = m12Var.mTarget;
        t22 t22Var = null;
        ir5 ir5Var = this.b;
        if (m12Var2 != null) {
            t22 t22Var2 = (t22) ((HashMap) ir5Var.c).get(m12Var2.mWho);
            if (t22Var2 == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(m12Var);
                m12 m12Var3 = m12Var.mTarget;
                sb.append(" declared target fragment ");
                sb.append(m12Var3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
            m12Var.mTargetWho = m12Var.mTarget.mWho;
            m12Var.mTarget = null;
            t22Var = t22Var2;
        } else {
            String str = m12Var.mTargetWho;
            if (str != null && (t22Var = (t22) ((HashMap) ir5Var.c).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(m12Var);
                sb2.append(" declared target fragment ");
                le6.f(w80.m(sb2, m12Var.mTargetWho, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (t22Var != null) {
            t22Var.j();
        }
        l22 l22Var = m12Var.mFragmentManager;
        m12Var.mHost = l22Var.t;
        m12Var.mParentFragment = l22Var.v;
        pr1 pr1Var = this.a;
        pr1Var.w(false);
        m12Var.performAttach();
        pr1Var.r(false);
    }

    public final int c() {
        nx5 nx5Var;
        m12 m12Var = this.c;
        if (m12Var.mFragmentManager == null) {
            return m12Var.mState;
        }
        int i = this.e;
        int ordinal = m12Var.mMaxState.ordinal();
        int i2 = 0;
        if (ordinal == 1) {
            i = Math.min(i, 0);
        } else if (ordinal == 2) {
            i = Math.min(i, 1);
        } else if (ordinal == 3) {
            i = Math.min(i, 5);
        } else if (ordinal != 4) {
            i = Math.min(i, -1);
        }
        if (m12Var.mFromLayout) {
            boolean z = m12Var.mInLayout;
            int i3 = this.e;
            if (z) {
                i = Math.max(i3, 2);
                View view = m12Var.mView;
                if (view != null && view.getParent() == null) {
                    i = 2;
                }
            } else {
                i = i3 < 4 ? Math.min(i, m12Var.mState) : Math.min(i, 1);
            }
        }
        if (!m12Var.mAdded) {
            i = Math.min(i, 1);
        }
        ViewGroup viewGroup = m12Var.mContainer;
        if (viewGroup != null) {
            xd1 h = xd1.h(viewGroup, m12Var.getParentFragmentManager());
            nx5 f = h.f(m12Var);
            int i4 = f != null ? f.b : 0;
            ArrayList arrayList = h.c;
            int size = arrayList.size();
            while (true) {
                if (i2 >= size) {
                    nx5Var = null;
                    break;
                }
                Object obj = arrayList.get(i2);
                i2++;
                nx5Var = (nx5) obj;
                if (nx5Var.c.equals(m12Var) && !nx5Var.f) {
                    break;
                }
            }
            i2 = (nx5Var == null || !(i4 == 0 || i4 == 1)) ? i4 : nx5Var.b;
        }
        if (i2 == 2) {
            i = Math.min(i, 6);
        } else if (i2 == 3) {
            i = Math.max(i, 3);
        } else if (m12Var.mRemoving) {
            i = m12Var.isInBackStack() ? Math.min(i, 1) : Math.min(i, -1);
        }
        if (m12Var.mDeferStart && m12Var.mState < 5) {
            i = Math.min(i, 4);
        }
        if (l22.G(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i + " for " + m12Var);
        }
        return i;
    }

    public final void d() {
        boolean G = l22.G(3);
        m12 m12Var = this.c;
        if (G) {
            Log.d("FragmentManager", "moveto CREATED: " + m12Var);
        }
        boolean z = m12Var.mIsCreated;
        Bundle bundle = m12Var.mSavedFragmentState;
        if (z) {
            m12Var.restoreChildFragmentState(bundle);
            m12Var.mState = 1;
        } else {
            pr1 pr1Var = this.a;
            pr1Var.x(false);
            m12Var.performCreate(m12Var.mSavedFragmentState);
            pr1Var.s(false);
        }
    }

    public final void e() {
        String str;
        m12 m12Var = this.c;
        if (m12Var.mFromLayout) {
            return;
        }
        if (l22.G(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + m12Var);
        }
        LayoutInflater performGetLayoutInflater = m12Var.performGetLayoutInflater(m12Var.mSavedFragmentState);
        ViewGroup viewGroup = m12Var.mContainer;
        if (viewGroup == null) {
            int i = m12Var.mContainerId;
            if (i == 0) {
                viewGroup = null;
            } else {
                if (i == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + m12Var + " for a container view with no id");
                }
                viewGroup = (ViewGroup) m12Var.mFragmentManager.u.b(i);
                if (viewGroup == null) {
                    if (!m12Var.mRestored) {
                        try {
                            str = m12Var.getResources().getResourceName(m12Var.mContainerId);
                        } catch (Resources.NotFoundException unused) {
                            str = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(m12Var.mContainerId) + " (" + str + ") for fragment " + m12Var);
                    }
                } else if (!(viewGroup instanceof u12)) {
                    u22 u22Var = v22.a;
                    v22.b(new q22(m12Var, "Attempting to add fragment " + m12Var + " to container " + viewGroup + " which is not a FragmentContainerView"));
                    v22.a(m12Var).getClass();
                }
            }
        }
        m12Var.mContainer = viewGroup;
        m12Var.performCreateView(performGetLayoutInflater, viewGroup, m12Var.mSavedFragmentState);
        View view = m12Var.mView;
        if (view != null) {
            view.setSaveFromParentEnabled(false);
            m12Var.mView.setTag(2131296441, m12Var);
            if (viewGroup != null) {
                a();
            }
            if (m12Var.mHidden) {
                m12Var.mView.setVisibility(8);
            }
            View view2 = m12Var.mView;
            WeakHashMap weakHashMap = mw6.a;
            boolean isAttachedToWindow = view2.isAttachedToWindow();
            View view3 = m12Var.mView;
            if (isAttachedToWindow) {
                cw6.c(view3);
            } else {
                view3.addOnAttachStateChangeListener(new ja0(view3, (byte) 1));
            }
            m12Var.performViewCreated();
            this.a.C(false);
            int visibility = m12Var.mView.getVisibility();
            m12Var.setPostOnViewCreatedAlpha(m12Var.mView.getAlpha());
            if (m12Var.mContainer != null && visibility == 0) {
                View findFocus = m12Var.mView.findFocus();
                if (findFocus != null) {
                    m12Var.setFocusedView(findFocus);
                    if (l22.G(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + m12Var);
                    }
                }
                m12Var.mView.setAlpha(0.0f);
            }
        }
        m12Var.mState = 2;
    }

    public final void f() {
        m12 m;
        boolean G = l22.G(3);
        m12 m12Var = this.c;
        if (G) {
            Log.d("FragmentManager", "movefrom CREATED: " + m12Var);
        }
        int i = 0;
        boolean z = true;
        boolean z2 = m12Var.mRemoving && !m12Var.isInBackStack();
        ir5 ir5Var = this.b;
        if (z2 && !m12Var.mBeingSaved) {
        }
        if (!z2) {
            o22 o22Var = (o22) ir5Var.e;
            if (!((o22Var.b.containsKey(m12Var.mWho) && o22Var.e) ? o22Var.f : true)) {
                String str = m12Var.mTargetWho;
                if (str != null && (m = ir5Var.m(str)) != null && m.mRetainInstance) {
                    m12Var.mTarget = m;
                }
                m12Var.mState = 0;
                return;
            }
        }
        a22 a22Var = m12Var.mHost;
        if (a22Var instanceof ww6) {
            z = ((o22) ir5Var.e).f;
        } else {
            Context context = a22Var.b;
            if (context instanceof Activity) {
                z = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if ((z2 && !m12Var.mBeingSaved) || z) {
            ((o22) ir5Var.e).c(m12Var);
        }
        m12Var.performDestroy();
        this.a.t(false);
        ArrayList p = ir5Var.p();
        int size = p.size();
        while (i < size) {
            Object obj = p.get(i);
            i++;
            t22 t22Var = (t22) obj;
            if (t22Var != null) {
                m12 m12Var2 = t22Var.c;
                if (m12Var.mWho.equals(m12Var2.mTargetWho)) {
                    m12Var2.mTarget = m12Var;
                    m12Var2.mTargetWho = null;
                }
            }
        }
        String str2 = m12Var.mTargetWho;
        if (str2 != null) {
            m12Var.mTarget = ir5Var.m(str2);
        }
        ir5Var.x(this);
    }

    public final void g() {
        View view;
        boolean G = l22.G(3);
        m12 m12Var = this.c;
        if (G) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + m12Var);
        }
        ViewGroup viewGroup = m12Var.mContainer;
        if (viewGroup != null && (view = m12Var.mView) != null) {
            viewGroup.removeView(view);
        }
        m12Var.performDestroyView();
        this.a.D(false);
        m12Var.mContainer = null;
        m12Var.mView = null;
        m12Var.mViewLifecycleOwner = null;
        m12Var.mViewLifecycleOwnerLiveData.h(null);
        m12Var.mInLayout = false;
    }

    public final void h() {
        boolean G = l22.G(3);
        m12 m12Var = this.c;
        if (G) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + m12Var);
        }
        m12Var.performDetach();
        this.a.u(false);
        m12Var.mState = -1;
        m12Var.mHost = null;
        m12Var.mParentFragment = null;
        m12Var.mFragmentManager = null;
        if (!m12Var.mRemoving || m12Var.isInBackStack()) {
            o22 o22Var = (o22) this.b.e;
            if (!((o22Var.b.containsKey(m12Var.mWho) && o22Var.e) ? o22Var.f : true)) {
                return;
            }
        }
        if (l22.G(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + m12Var);
        }
        m12Var.initState();
    }

    public final void i() {
        m12 m12Var = this.c;
        if (m12Var.mFromLayout && m12Var.mInLayout && !m12Var.mPerformedCreateView) {
            if (l22.G(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + m12Var);
            }
            m12Var.performCreateView(m12Var.performGetLayoutInflater(m12Var.mSavedFragmentState), null, m12Var.mSavedFragmentState);
            View view = m12Var.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                m12Var.mView.setTag(2131296441, m12Var);
                if (m12Var.mHidden) {
                    m12Var.mView.setVisibility(8);
                }
                m12Var.performViewCreated();
                this.a.C(false);
                m12Var.mState = 2;
            }
        }
    }

    public final void j() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        boolean z = this.d;
        m12 m12Var = this.c;
        if (z) {
            if (l22.G(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + m12Var);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int c = c();
                int i = m12Var.mState;
                ir5 ir5Var = this.b;
                if (c == i) {
                    if (!z2 && i == -1 && m12Var.mRemoving && !m12Var.isInBackStack() && !m12Var.mBeingSaved) {
                        if (l22.G(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + m12Var);
                        }
                        ((o22) ir5Var.e).c(m12Var);
                        ir5Var.x(this);
                        if (l22.G(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + m12Var);
                        }
                        m12Var.initState();
                    }
                    if (m12Var.mHiddenChanged) {
                        if (m12Var.mView != null && (viewGroup = m12Var.mContainer) != null) {
                            xd1 h = xd1.h(viewGroup, m12Var.getParentFragmentManager());
                            if (m12Var.mHidden) {
                                if (l22.G(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + m12Var);
                                }
                                h.b(3, 1, this);
                            } else {
                                if (l22.G(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + m12Var);
                                }
                                h.b(2, 1, this);
                            }
                        }
                        l22 l22Var = m12Var.mFragmentManager;
                        if (l22Var != null && m12Var.mAdded && l22.H(m12Var)) {
                            l22Var.D = true;
                        }
                        m12Var.mHiddenChanged = false;
                        m12Var.onHiddenChanged(m12Var.mHidden);
                        m12Var.mChildFragmentManager.n();
                    }
                    return;
                }
                pr1 pr1Var = this.a;
                if (c <= i) {
                    switch (i - 1) {
                        case -1:
                            h();
                            break;
                        case 0:
                            if (m12Var.mBeingSaved) {
                                if (((s22) ((HashMap) ir5Var.d).get(m12Var.mWho)) == null) {
                                    m();
                                }
                            }
                            f();
                            break;
                        case 1:
                            g();
                            m12Var.mState = 1;
                            break;
                        case 2:
                            m12Var.mInLayout = false;
                            m12Var.mState = 2;
                            break;
                        case 3:
                            if (l22.G(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + m12Var);
                            }
                            if (m12Var.mBeingSaved) {
                                m();
                            } else if (m12Var.mView != null && m12Var.mSavedViewState == null) {
                                n();
                            }
                            if (m12Var.mView != null && (viewGroup2 = m12Var.mContainer) != null) {
                                xd1 h2 = xd1.h(viewGroup2, m12Var.getParentFragmentManager());
                                if (l22.G(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + m12Var);
                                }
                                h2.b(1, 3, this);
                            }
                            m12Var.mState = 3;
                            break;
                        case 4:
                            if (l22.G(3)) {
                                Log.d("FragmentManager", "movefrom STARTED: " + m12Var);
                            }
                            m12Var.performStop();
                            pr1Var.B(false);
                            break;
                        case 5:
                            m12Var.mState = 5;
                            break;
                        case 6:
                            if (l22.G(3)) {
                                Log.d("FragmentManager", "movefrom RESUMED: " + m12Var);
                            }
                            m12Var.performPause();
                            pr1Var.v(false);
                            break;
                    }
                } else {
                    switch (i + 1) {
                        case 0:
                            b();
                            break;
                        case 1:
                            d();
                            break;
                        case 2:
                            i();
                            e();
                            break;
                        case 3:
                            if (l22.G(3)) {
                                Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + m12Var);
                            }
                            m12Var.performActivityCreated(m12Var.mSavedFragmentState);
                            pr1Var.q(false);
                            break;
                        case 4:
                            if (m12Var.mView != null && (viewGroup3 = m12Var.mContainer) != null) {
                                xd1 h3 = xd1.h(viewGroup3, m12Var.getParentFragmentManager());
                                int i2 = rq5.i(m12Var.mView.getVisibility());
                                if (l22.G(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + m12Var);
                                }
                                h3.b(i2, 2, this);
                            }
                            m12Var.mState = 4;
                            break;
                        case 5:
                            if (l22.G(3)) {
                                Log.d("FragmentManager", "moveto STARTED: " + m12Var);
                            }
                            m12Var.performStart();
                            pr1Var.A(false);
                            break;
                        case 6:
                            m12Var.mState = 6;
                            break;
                        case 7:
                            l();
                            break;
                    }
                }
                z2 = true;
            }
        } finally {
            this.d = false;
        }
    }

    public final void k(ClassLoader classLoader) {
        boolean z;
        m12 m12Var = this.c;
        Bundle bundle = m12Var.mSavedFragmentState;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            m12Var.mSavedViewState = m12Var.mSavedFragmentState.getSparseParcelableArray("android:view_state");
            m12Var.mSavedViewRegistryState = m12Var.mSavedFragmentState.getBundle("android:view_registry_state");
            String string = m12Var.mSavedFragmentState.getString("android:target_state");
            m12Var.mTargetWho = string;
            if (string != null) {
                m12Var.mTargetRequestCode = m12Var.mSavedFragmentState.getInt("android:target_req_state", 0);
            }
            Boolean bool = m12Var.mSavedUserVisibleHint;
            if (bool != null) {
                z = bool.booleanValue();
                m12Var.mUserVisibleHint = z;
                m12Var.mSavedUserVisibleHint = null;
            } else {
                z = m12Var.mSavedFragmentState.getBoolean("android:user_visible_hint", true);
                m12Var.mUserVisibleHint = z;
            }
            if (z) {
                return;
            }
            m12Var.mDeferStart = true;
        }
    }

    public final void l() {
        boolean G = l22.G(3);
        m12 m12Var = this.c;
        if (G) {
            Log.d("FragmentManager", "moveto RESUMED: " + m12Var);
        }
        View focusedView = m12Var.getFocusedView();
        if (focusedView != null) {
            if (focusedView != m12Var.mView) {
                for (ViewParent parent = focusedView.getParent(); parent != null; parent = parent.getParent()) {
                    if (parent != m12Var.mView) {
                    }
                }
            }
            boolean requestFocus = focusedView.requestFocus();
            if (l22.G(2)) {
                StringBuilder sb = new StringBuilder("requestFocus: Restoring focused view ");
                sb.append(focusedView);
                sb.append(" ");
                sb.append(requestFocus ? "succeeded" : "failed");
                sb.append(" on Fragment ");
                sb.append(m12Var);
                sb.append(" resulting in focused view ");
                sb.append(m12Var.mView.findFocus());
                Log.v("FragmentManager", sb.toString());
            }
        }
        m12Var.setFocusedView(null);
        m12Var.performResume();
        this.a.y(false);
        m12Var.mSavedFragmentState = null;
        m12Var.mSavedViewState = null;
        m12Var.mSavedViewRegistryState = null;
    }

    public final void m() {
        m12 m12Var = this.c;
        s22 s22Var = new s22(m12Var);
        if (m12Var.mState <= -1 || s22Var.t != null) {
            s22Var.t = m12Var.mSavedFragmentState;
        } else {
            Bundle bundle = new Bundle();
            m12Var.performSaveInstanceState(bundle);
            this.a.z(false);
            if (bundle.isEmpty()) {
                bundle = null;
            }
            if (m12Var.mView != null) {
                n();
            }
            if (m12Var.mSavedViewState != null) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                bundle.putSparseParcelableArray("android:view_state", m12Var.mSavedViewState);
            }
            if (m12Var.mSavedViewRegistryState != null) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                bundle.putBundle("android:view_registry_state", m12Var.mSavedViewRegistryState);
            }
            if (!m12Var.mUserVisibleHint) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                bundle.putBoolean("android:user_visible_hint", m12Var.mUserVisibleHint);
            }
            s22Var.t = bundle;
            if (m12Var.mTargetWho != null) {
                if (bundle == null) {
                    bundle = new Bundle();
                    s22Var.t = bundle;
                }
                bundle.putString("android:target_state", m12Var.mTargetWho);
                int i = m12Var.mTargetRequestCode;
                if (i != 0) {
                    s22Var.t.putInt("android:target_req_state", i);
                }
            }
        }
    }

    public final void n() {
        m12 m12Var = this.c;
        if (m12Var.mView != null) {
            if (l22.G(2)) {
                Log.v("FragmentManager", "Saving view state for fragment " + m12Var + " with view " + m12Var.mView);
            }
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            m12Var.mView.saveHierarchyState(sparseArray);
            if (sparseArray.size() > 0) {
                m12Var.mSavedViewState = sparseArray;
            }
            Bundle bundle = new Bundle();
            m12Var.mViewLifecycleOwner.e.c(bundle);
            if (bundle.isEmpty()) {
                return;
            }
            m12Var.mSavedViewRegistryState = bundle;
        }
    }

    public t22(pr1 pr1Var, ir5 ir5Var, m12 m12Var) {
        this.a = pr1Var;
        this.b = ir5Var;
        this.c = m12Var;
    }

    public t22(pr1 pr1Var, ir5 ir5Var, m12 m12Var, s22 s22Var) {
        this.a = pr1Var;
        this.b = ir5Var;
        this.c = m12Var;
        m12Var.mSavedViewState = null;
        m12Var.mSavedViewRegistryState = null;
        m12Var.mBackStackNesting = 0;
        m12Var.mInLayout = false;
        m12Var.mAdded = false;
        m12 m12Var2 = m12Var.mTarget;
        m12Var.mTargetWho = m12Var2 != null ? m12Var2.mWho : null;
        m12Var.mTarget = null;
        Bundle bundle = s22Var.t;
        if (bundle != null) {
            m12Var.mSavedFragmentState = bundle;
        } else {
            m12Var.mSavedFragmentState = new Bundle();
        }
    }
}
