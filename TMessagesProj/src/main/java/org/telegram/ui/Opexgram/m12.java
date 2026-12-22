package org.telegram.ui.Opexgram;
import android.animation.Animator;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.ConnectionsManager;

public abstract class m12 implements ComponentCallbacks, View.OnCreateContextMenuListener, qu2, ww6, ae2, yj5 {
    static final Object USE_DEFAULT_TRANSITION = new Object();
    boolean mAdded;
    k12 mAnimationInfo;
    Bundle mArguments;
    int mBackStackNesting;
    boolean mBeingSaved;
    private boolean mCalled;
    ViewGroup mContainer;
    int mContainerId;
    private int mContentLayoutId;
    uw6 mDefaultFactory;
    boolean mDeferStart;
    boolean mDetached;
    int mFragmentId;
    l22 mFragmentManager;
    boolean mFromLayout;
    boolean mHasMenu;
    boolean mHidden;
    boolean mHiddenChanged;
    a22 mHost;
    boolean mInLayout;
    boolean mIsCreated;
    LayoutInflater mLayoutInflater;
    su2 mLifecycleRegistry;
    m12 mParentFragment;
    boolean mPerformedCreateView;
    public String mPreviousWho;
    boolean mRemoving;
    boolean mRestored;
    boolean mRetainInstance;
    boolean mRetainInstanceChangedWhileDetached;
    Bundle mSavedFragmentState;
    xj5 mSavedStateRegistryController;
    Boolean mSavedUserVisibleHint;
    Bundle mSavedViewRegistryState;
    SparseArray<Parcelable> mSavedViewState;
    String mTag;
    m12 mTarget;
    int mTargetRequestCode;
    View mView;
    f32 mViewLifecycleOwner;
    int mState = -1;
    String mWho = UUID.randomUUID().toString();
    String mTargetWho = null;
    private Boolean mIsPrimaryNavigationFragment = null;
    l22 mChildFragmentManager = new m22();
    boolean mMenuVisible = true;
    boolean mUserVisibleHint = true;
    Runnable mPostponedDurationRunnable = new cn2((Object) this, (byte) 10);
    hu2 mMaxState = hu2.e;
    ay3 mViewLifecycleOwnerLiveData = new ay3();
    private final AtomicInteger mNextLocalRequestCode = new AtomicInteger();
    private final ArrayList<l12> mOnPreAttachedListeners = new ArrayList<>();
    private final l12 mSavedStateAttachListener = new i12(this);

    public m12() {
        f();
    }

    @Deprecated
    public static m12 instantiate(Context context, String str, Bundle bundle) {
        try {
            m12 m12Var = (m12) g22.b(context.getClassLoader(), str).getConstructor(null).newInstance(null);
            if (bundle != null) {
                bundle.setClassLoader(m12Var.getClass().getClassLoader());
                m12Var.setArguments(bundle);
            }
            return m12Var;
        } catch (IllegalAccessException e) {
            throw new vx0(x93.j("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new vx0(x93.j("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new vx0(x93.j("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new vx0(x93.j("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }

    public final Activity c() {
        return getActivity();
    }

    public t12 createFragmentContainer() {
        return new j12(this);
    }

    public final k12 d() {
        k12 k12Var = this.mAnimationInfo;
        if (k12Var != null) {
            return k12Var;
        }
        k12 k12Var2 = new k12();
        Object obj = USE_DEFAULT_TRANSITION;
        k12Var2.i = obj;
        k12Var2.j = obj;
        k12Var2.k = obj;
        k12Var2.l = 1.0f;
        k12Var2.m = null;
        this.mAnimationInfo = k12Var2;
        return k12Var2;
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2;
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.mFragmentId));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.mContainerId));
        printWriter.print(" mTag=");
        printWriter.println(this.mTag);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.mState);
        printWriter.print(" mWho=");
        printWriter.print(this.mWho);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.mBackStackNesting);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.mAdded);
        printWriter.print(" mRemoving=");
        printWriter.print(this.mRemoving);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.mFromLayout);
        printWriter.print(" mInLayout=");
        printWriter.println(this.mInLayout);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.mHidden);
        printWriter.print(" mDetached=");
        printWriter.print(this.mDetached);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.mMenuVisible);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.mHasMenu);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.mRetainInstance);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.mUserVisibleHint);
        if (this.mFragmentManager != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.mFragmentManager);
        }
        if (this.mHost != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.mHost);
        }
        if (this.mParentFragment != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.mParentFragment);
        }
        if (this.mArguments != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.mArguments);
        }
        if (this.mSavedFragmentState != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.mSavedFragmentState);
        }
        if (this.mSavedViewState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.mSavedViewState);
        }
        if (this.mSavedViewRegistryState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.mSavedViewRegistryState);
        }
        m12 m12Var = this.mTarget;
        if (m12Var == null) {
            l22 l22Var = this.mFragmentManager;
            m12Var = (l22Var == null || (str2 = this.mTargetWho) == null) ? null : l22Var.c.m(str2);
        }
        if (m12Var != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(m12Var);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.mTargetRequestCode);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(getPopDirection());
        if (getEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(getEnterAnim());
        }
        if (getExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(getExitAnim());
        }
        if (getPopEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(getPopEnterAnim());
        }
        if (getPopExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(getPopExitAnim());
        }
        if (this.mContainer != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.mContainer);
        }
        if (this.mView != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.mView);
        }
        if (getAnimatingAway() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(getAnimatingAway());
        }
        if (getContext() != null) {
            new xy2(this, getViewModelStore()).a(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.mChildFragmentManager + ":");
        this.mChildFragmentManager.u(nv1.k(str, "  "), fileDescriptor, printWriter, strArr);
    }

    public final int e() {
        hu2 hu2Var = this.mMaxState;
        return (hu2Var == hu2.b || this.mParentFragment == null) ? hu2Var.ordinal() : Math.min(hu2Var.ordinal(), this.mParentFragment.e());
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final void f() {
        this.mLifecycleRegistry = new su2(this);
        this.mSavedStateRegistryController = new xj5(this);
        this.mDefaultFactory = null;
        if (this.mOnPreAttachedListeners.contains(this.mSavedStateAttachListener)) {
            return;
        }
        l12 l12Var = this.mSavedStateAttachListener;
        if (this.mState < 0) {
            this.mOnPreAttachedListeners.add(l12Var);
            return;
        }
        m12 m12Var = ((i12) l12Var).a;
        m12Var.mSavedStateRegistryController.a();
        em7.b(m12Var);
    }

    public m12 findFragmentByWho(String str) {
        return str.equals(this.mWho) ? this : this.mChildFragmentManager.c.n(str);
    }

    public final r12 getActivity() {
        a22 a22Var = this.mHost;
        if (a22Var == null) {
            return null;
        }
        return a22Var.a;
    }

    public boolean getAllowEnterTransitionOverlap() {
        k12 k12Var = this.mAnimationInfo;
        if (k12Var == null) {
            return true;
        }
        k12Var.getClass();
        return true;
    }

    public boolean getAllowReturnTransitionOverlap() {
        k12 k12Var = this.mAnimationInfo;
        if (k12Var == null) {
            return true;
        }
        k12Var.getClass();
        return true;
    }

    public View getAnimatingAway() {
        k12 k12Var = this.mAnimationInfo;
        if (k12Var == null) {
            return null;
        }
        k12Var.getClass();
        return null;
    }

    public final Bundle getArguments() {
        return this.mArguments;
    }

    public final l22 getChildFragmentManager() {
        if (this.mHost != null) {
            return this.mChildFragmentManager;
        }
        h12.f(this, " has not been attached yet.", "Fragment ");
        return null;
    }

    public Context getContext() {
        a22 a22Var = this.mHost;
        if (a22Var == null) {
            return null;
        }
        return a22Var.b;
    }

    @Override // ae2
    public w41 getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && l22.G(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + requireContext().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        yx3 yx3Var = new yx3();
        LinkedHashMap linkedHashMap = yx3Var.a;
        if (application != null) {
            linkedHashMap.put(tw6.E, application);
        }
        linkedHashMap.put(em7.a, this);
        linkedHashMap.put(em7.b, this);
        if (getArguments() != null) {
            linkedHashMap.put(em7.c, getArguments());
        }
        return yx3Var;
    }

    @Override // ae2
    public uw6 getDefaultViewModelProviderFactory() {
        Application application = null;
        if (this.mFragmentManager == null) {
            le6.f("Can't access ViewModels from detached fragment");
            return null;
        }
        uw6 uw6Var = this.mDefaultFactory;
        if (uw6Var != null) {
            return uw6Var;
        }
        Context applicationContext = requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && l22.G(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + requireContext().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        zj5 zj5Var = new zj5(application, this, getArguments());
        this.mDefaultFactory = zj5Var;
        return zj5Var;
    }

    public int getEnterAnim() {
        k12 k12Var = this.mAnimationInfo;
        if (k12Var == null) {
            return 0;
        }
        return k12Var.b;
    }

    public Object getEnterTransition() {
        k12 k12Var = this.mAnimationInfo;
        if (k12Var == null) {
            return null;
        }
        k12Var.getClass();
        return null;
    }

    public et5 getEnterTransitionCallback() {
        k12 k12Var = this.mAnimationInfo;
        if (k12Var == null) {
            return null;
        }
        k12Var.getClass();
        return null;
    }

    public int getExitAnim() {
        k12 k12Var = this.mAnimationInfo;
        if (k12Var == null) {
            return 0;
        }
        return k12Var.c;
    }

    public Object getExitTransition() {
        k12 k12Var = this.mAnimationInfo;
        if (k12Var == null) {
            return null;
        }
        k12Var.getClass();
        return null;
    }

    public et5 getExitTransitionCallback() {
        k12 k12Var = this.mAnimationInfo;
        if (k12Var == null) {
            return null;
        }
        k12Var.getClass();
        return null;
    }

    public View getFocusedView() {
        k12 k12Var = this.mAnimationInfo;
        if (k12Var == null) {
            return null;
        }
        return k12Var.m;
    }

    public final Object getHost() {
        a22 a22Var = this.mHost;
        if (a22Var == null) {
            return null;
        }
        return ((q12) a22Var).e;
    }

    @Deprecated
    public LayoutInflater getLayoutInflater(Bundle bundle) {
        a22 a22Var = this.mHost;
        if (a22Var == null) {
            le6.f("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        r12 r12Var = ((q12) a22Var).e;
        LayoutInflater cloneInContext = r12Var.getLayoutInflater().cloneInContext(r12Var);
        cloneInContext.setFactory2(this.mChildFragmentManager.f);
        return cloneInContext;
    }

    @Override // qu2
    public iu2 getLifecycle() {
        return this.mLifecycleRegistry;
    }

    public int getNextTransition() {
        k12 k12Var = this.mAnimationInfo;
        if (k12Var == null) {
            return 0;
        }
        return k12Var.f;
    }

    public final m12 getParentFragment() {
        return this.mParentFragment;
    }

    public final l22 getParentFragmentManager() {
        l22 l22Var = this.mFragmentManager;
        if (l22Var != null) {
            return l22Var;
        }
        h12.f(this, " not associated with a fragment manager.", "Fragment ");
        return null;
    }

    public boolean getPopDirection() {
        k12 k12Var = this.mAnimationInfo;
        if (k12Var == null) {
            return false;
        }
        return k12Var.a;
    }

    public int getPopEnterAnim() {
        k12 k12Var = this.mAnimationInfo;
        if (k12Var == null) {
            return 0;
        }
        return k12Var.d;
    }

    public int getPopExitAnim() {
        k12 k12Var = this.mAnimationInfo;
        if (k12Var == null) {
            return 0;
        }
        return k12Var.e;
    }

    public float getPostOnViewCreatedAlpha() {
        k12 k12Var = this.mAnimationInfo;
        if (k12Var == null) {
            return 1.0f;
        }
        return k12Var.l;
    }

    public Object getReenterTransition() {
        k12 k12Var = this.mAnimationInfo;
        if (k12Var == null) {
            return null;
        }
        Object obj = k12Var.j;
        return obj == USE_DEFAULT_TRANSITION ? getExitTransition() : obj;
    }

    public final Resources getResources() {
        return requireContext().getResources();
    }

    public Object getReturnTransition() {
        k12 k12Var = this.mAnimationInfo;
        if (k12Var == null) {
            return null;
        }
        Object obj = k12Var.i;
        return obj == USE_DEFAULT_TRANSITION ? getEnterTransition() : obj;
    }

    @Override // yj5
    public final wj5 getSavedStateRegistry() {
        return this.mSavedStateRegistryController.b;
    }

    public Object getSharedElementEnterTransition() {
        k12 k12Var = this.mAnimationInfo;
        if (k12Var == null) {
            return null;
        }
        k12Var.getClass();
        return null;
    }

    public Object getSharedElementReturnTransition() {
        k12 k12Var = this.mAnimationInfo;
        if (k12Var == null) {
            return null;
        }
        Object obj = k12Var.k;
        return obj == USE_DEFAULT_TRANSITION ? getSharedElementEnterTransition() : obj;
    }

    public ArrayList<String> getSharedElementSourceNames() {
        ArrayList<String> arrayList;
        k12 k12Var = this.mAnimationInfo;
        return (k12Var == null || (arrayList = k12Var.g) == null) ? new ArrayList<>() : arrayList;
    }

    public ArrayList<String> getSharedElementTargetNames() {
        ArrayList<String> arrayList;
        k12 k12Var = this.mAnimationInfo;
        return (k12Var == null || (arrayList = k12Var.h) == null) ? new ArrayList<>() : arrayList;
    }

    public final String getString(int i) {
        return getResources().getString(i);
    }

    public View getView() {
        return this.mView;
    }

    public by2 getViewLifecycleOwnerLiveData() {
        return this.mViewLifecycleOwnerLiveData;
    }

    @Override // ww6
    public vw6 getViewModelStore() {
        if (this.mFragmentManager == null) {
            le6.f("Can't access ViewModels from detached fragment");
            return null;
        }
        if (e() == 1) {
            le6.f("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        HashMap hashMap = this.mFragmentManager.L.d;
        vw6 vw6Var = (vw6) hashMap.get(this.mWho);
        if (vw6Var != null) {
            return vw6Var;
        }
        vw6 vw6Var2 = new vw6();
        hashMap.put(this.mWho, vw6Var2);
        return vw6Var2;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public void initState() {
        f();
        this.mPreviousWho = this.mWho;
        this.mWho = UUID.randomUUID().toString();
        this.mAdded = false;
        this.mRemoving = false;
        this.mFromLayout = false;
        this.mInLayout = false;
        this.mRestored = false;
        this.mBackStackNesting = 0;
        this.mFragmentManager = null;
        this.mChildFragmentManager = new m22();
        this.mHost = null;
        this.mFragmentId = 0;
        this.mContainerId = 0;
        this.mTag = null;
        this.mHidden = false;
        this.mDetached = false;
    }

    public final boolean isAdded() {
        return this.mHost != null && this.mAdded;
    }

    public final boolean isHidden() {
        if (this.mHidden) {
            return true;
        }
        l22 l22Var = this.mFragmentManager;
        if (l22Var != null) {
            m12 m12Var = this.mParentFragment;
            l22Var.getClass();
            if (m12Var == null ? false : m12Var.isHidden()) {
                return true;
            }
        }
        return false;
    }

    public final boolean isInBackStack() {
        return this.mBackStackNesting > 0;
    }

    public final boolean isMenuVisible() {
        if (!this.mMenuVisible) {
            return false;
        }
        if (this.mFragmentManager != null) {
            m12 m12Var = this.mParentFragment;
            if (!(m12Var == null ? true : m12Var.isMenuVisible())) {
                return false;
            }
        }
        return true;
    }

    public boolean isPostponed() {
        return false;
    }

    public final boolean isRemoving() {
        return this.mRemoving;
    }

    public final boolean isStateSaved() {
        l22 l22Var = this.mFragmentManager;
        if (l22Var == null) {
            return false;
        }
        return l22Var.K();
    }

    public void noteStateNotSaved() {
        this.mChildFragmentManager.M();
    }

    public void onActivityCreated(Bundle bundle) {
        this.mCalled = true;
    }

    @Deprecated
    public void onActivityResult(int i, int i2, Intent intent) {
        if (l22.G(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void onAttach(Context context) {
        this.mCalled = true;
        a22 a22Var = this.mHost;
        r12 r12Var = a22Var == null ? null : a22Var.a;
        if (r12Var != null) {
            this.mCalled = false;
            onAttach((Activity) r12Var);
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.mCalled = true;
    }

    public boolean onContextItemSelected(MenuItem menuItem) {
        return false;
    }

    public void onCreate(Bundle bundle) {
        this.mCalled = true;
        restoreChildFragmentState(bundle);
        l22 l22Var = this.mChildFragmentManager;
        if (l22Var.s >= 1) {
            return;
        }
        l22Var.E = false;
        l22Var.F = false;
        l22Var.L.g = false;
        l22Var.t(1);
    }

    public Animation onCreateAnimation(int i, boolean z, int i2) {
        return null;
    }

    public Animator onCreateAnimator(int i, boolean z, int i2) {
        return null;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        requireActivity().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i = this.mContentLayoutId;
        if (i != 0) {
            return layoutInflater.inflate(i, viewGroup, false);
        }
        return null;
    }

    public void onDestroy() {
        this.mCalled = true;
    }

    public void onDestroyView() {
        this.mCalled = true;
    }

    public void onDetach() {
        this.mCalled = true;
    }

    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        return getLayoutInflater(bundle);
    }

    public void onInflate(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
        a22 a22Var = this.mHost;
        r12 r12Var = a22Var == null ? null : a22Var.a;
        if (r12Var != null) {
            this.mCalled = false;
            onInflate((Activity) r12Var, attributeSet, bundle);
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.mCalled = true;
    }

    @Deprecated
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return false;
    }

    public void onPause() {
        this.mCalled = true;
    }

    public void onResume() {
        this.mCalled = true;
    }

    public void onStart() {
        this.mCalled = true;
    }

    public void onStop() {
        this.mCalled = true;
    }

    public void onViewStateRestored(Bundle bundle) {
        this.mCalled = true;
    }

    public void performActivityCreated(Bundle bundle) {
        this.mChildFragmentManager.M();
        this.mState = 3;
        this.mCalled = false;
        onActivityCreated(bundle);
        if (!this.mCalled) {
            cn1.e(this, " did not call through to super.onActivityCreated()");
            return;
        }
        if (l22.G(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this);
        }
        if (this.mView != null) {
            restoreViewState(this.mSavedFragmentState);
        }
        this.mSavedFragmentState = null;
        l22 l22Var = this.mChildFragmentManager;
        l22Var.E = false;
        l22Var.F = false;
        l22Var.L.g = false;
        l22Var.t(4);
    }

    public void performAttach() {
        ArrayList<l12> arrayList = this.mOnPreAttachedListeners;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            l12 l12Var = arrayList.get(i);
            i++;
            m12 m12Var = ((i12) l12Var).a;
            m12Var.mSavedStateRegistryController.a();
            em7.b(m12Var);
        }
        this.mOnPreAttachedListeners.clear();
        this.mChildFragmentManager.b(this.mHost, createFragmentContainer(), this);
        this.mState = 0;
        this.mCalled = false;
        onAttach(this.mHost.b);
        if (!this.mCalled) {
            cn1.e(this, " did not call through to super.onAttach()");
            return;
        }
        Iterator it = this.mFragmentManager.m.iterator();
        while (it.hasNext()) {
            ((p22) it.next()).a(this);
        }
        l22 l22Var = this.mChildFragmentManager;
        l22Var.E = false;
        l22Var.F = false;
        l22Var.L.g = false;
        l22Var.t(0);
    }

    public void performConfigurationChanged(Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    public boolean performContextItemSelected(MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (onContextItemSelected(menuItem)) {
            return true;
        }
        return this.mChildFragmentManager.i(menuItem);
    }

    public void performCreate(Bundle bundle) {
        this.mChildFragmentManager.M();
        this.mState = 1;
        this.mCalled = false;
        this.mLifecycleRegistry.a(new y85(this, (byte) 1));
        this.mSavedStateRegistryController.b(bundle);
        onCreate(bundle);
        this.mIsCreated = true;
        if (this.mCalled) {
            this.mLifecycleRegistry.e(gu2.ON_CREATE);
        } else {
            cn1.e(this, " did not call through to super.onCreate()");
        }
    }

    public boolean performCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        boolean z = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onCreateOptionsMenu(menu, menuInflater);
            z = true;
        }
        return z | this.mChildFragmentManager.j(menu, menuInflater);
    }

    public void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mChildFragmentManager.M();
        this.mPerformedCreateView = true;
        this.mViewLifecycleOwner = new f32(this, getViewModelStore());
        View onCreateView = onCreateView(layoutInflater, viewGroup, bundle);
        this.mView = onCreateView;
        f32 f32Var = this.mViewLifecycleOwner;
        if (onCreateView == null) {
            if (f32Var.d == null) {
                this.mViewLifecycleOwner = null;
                return;
            } else {
                le6.f("Called getViewLifecycleOwner() but onCreateView() returned null");
                return;
            }
        }
        f32Var.b();
        View view = this.mView;
        f32 f32Var2 = this.mViewLifecycleOwner;
        view.getClass();
        view.setTag(2131296730, f32Var2);
        View view2 = this.mView;
        f32 f32Var3 = this.mViewLifecycleOwner;
        view2.getClass();
        view2.setTag(2131296733, f32Var3);
        View view3 = this.mView;
        f32 f32Var4 = this.mViewLifecycleOwner;
        view3.getClass();
        view3.setTag(2131296732, f32Var4);
        this.mViewLifecycleOwnerLiveData.h(this.mViewLifecycleOwner);
    }

    public void performDestroy() {
        this.mChildFragmentManager.k();
        this.mLifecycleRegistry.e(gu2.ON_DESTROY);
        this.mState = 0;
        this.mCalled = false;
        this.mIsCreated = false;
        onDestroy();
        if (this.mCalled) {
            return;
        }
        cn1.e(this, " did not call through to super.onDestroy()");
    }

    public void performDestroyView() {
        this.mChildFragmentManager.t(1);
        if (this.mView != null) {
            f32 f32Var = this.mViewLifecycleOwner;
            f32Var.b();
            if (f32Var.d.b.compareTo(hu2.c) >= 0) {
                this.mViewLifecycleOwner.a(gu2.ON_DESTROY);
            }
        }
        this.mState = 1;
        this.mCalled = false;
        onDestroyView();
        if (!this.mCalled) {
            cn1.e(this, " did not call through to super.onDestroyView()");
            return;
        }
        jx5 jx5Var = ((wy2) new k95(getViewModelStore(), (uw6) wy2.d).x(wy2.class)).b;
        int i = jx5Var.c;
        for (int i2 = 0; i2 < i; i2++) {
            ((vy2) jx5Var.b[i2]).j();
        }
        this.mPerformedCreateView = false;
    }

    public void performDetach() {
        this.mState = -1;
        this.mCalled = false;
        onDetach();
        this.mLayoutInflater = null;
        if (!this.mCalled) {
            cn1.e(this, " did not call through to super.onDetach()");
            return;
        }
        l22 l22Var = this.mChildFragmentManager;
        if (l22Var.G) {
            return;
        }
        l22Var.k();
        this.mChildFragmentManager = new m22();
    }

    public LayoutInflater performGetLayoutInflater(Bundle bundle) {
        LayoutInflater onGetLayoutInflater = onGetLayoutInflater(bundle);
        this.mLayoutInflater = onGetLayoutInflater;
        return onGetLayoutInflater;
    }

    public void performLowMemory() {
        onLowMemory();
    }

    public void performMultiWindowModeChanged(boolean z) {
        onMultiWindowModeChanged(z);
    }

    public boolean performOptionsItemSelected(MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible && onOptionsItemSelected(menuItem)) {
            return true;
        }
        return this.mChildFragmentManager.o(menuItem);
    }

    public void performOptionsMenuClosed(Menu menu) {
        if (this.mHidden) {
            return;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onOptionsMenuClosed(menu);
        }
        this.mChildFragmentManager.p(menu);
    }

    public void performPause() {
        this.mChildFragmentManager.t(5);
        if (this.mView != null) {
            this.mViewLifecycleOwner.a(gu2.ON_PAUSE);
        }
        this.mLifecycleRegistry.e(gu2.ON_PAUSE);
        this.mState = 6;
        this.mCalled = false;
        onPause();
        if (this.mCalled) {
            return;
        }
        cn1.e(this, " did not call through to super.onPause()");
    }

    public void performPictureInPictureModeChanged(boolean z) {
        onPictureInPictureModeChanged(z);
    }

    public boolean performPrepareOptionsMenu(Menu menu) {
        boolean z = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onPrepareOptionsMenu(menu);
            z = true;
        }
        return z | this.mChildFragmentManager.s(menu);
    }

    public void performPrimaryNavigationFragmentChanged() {
        this.mFragmentManager.getClass();
        boolean J = l22.J(this);
        Boolean bool = this.mIsPrimaryNavigationFragment;
        if (bool == null || bool.booleanValue() != J) {
            this.mIsPrimaryNavigationFragment = Boolean.valueOf(J);
            onPrimaryNavigationFragmentChanged(J);
            l22 l22Var = this.mChildFragmentManager;
            l22Var.c0();
            l22Var.q(l22Var.w);
        }
    }

    public void performResume() {
        this.mChildFragmentManager.M();
        this.mChildFragmentManager.x(true);
        this.mState = 7;
        this.mCalled = false;
        onResume();
        if (!this.mCalled) {
            cn1.e(this, " did not call through to super.onResume()");
            return;
        }
        su2 su2Var = this.mLifecycleRegistry;
        gu2 gu2Var = gu2.ON_RESUME;
        su2Var.e(gu2Var);
        if (this.mView != null) {
            this.mViewLifecycleOwner.d.e(gu2Var);
        }
        l22 l22Var = this.mChildFragmentManager;
        l22Var.E = false;
        l22Var.F = false;
        l22Var.L.g = false;
        l22Var.t(7);
    }

    public void performSaveInstanceState(Bundle bundle) {
        onSaveInstanceState(bundle);
        this.mSavedStateRegistryController.c(bundle);
        bundle.putParcelable("android:support:fragments", this.mChildFragmentManager.T());
    }

    public void performStart() {
        this.mChildFragmentManager.M();
        this.mChildFragmentManager.x(true);
        this.mState = 5;
        this.mCalled = false;
        onStart();
        if (!this.mCalled) {
            cn1.e(this, " did not call through to super.onStart()");
            return;
        }
        su2 su2Var = this.mLifecycleRegistry;
        gu2 gu2Var = gu2.ON_START;
        su2Var.e(gu2Var);
        if (this.mView != null) {
            this.mViewLifecycleOwner.d.e(gu2Var);
        }
        l22 l22Var = this.mChildFragmentManager;
        l22Var.E = false;
        l22Var.F = false;
        l22Var.L.g = false;
        l22Var.t(5);
    }

    public void performStop() {
        l22 l22Var = this.mChildFragmentManager;
        l22Var.F = true;
        l22Var.L.g = true;
        l22Var.t(4);
        if (this.mView != null) {
            this.mViewLifecycleOwner.a(gu2.ON_STOP);
        }
        this.mLifecycleRegistry.e(gu2.ON_STOP);
        this.mState = 4;
        this.mCalled = false;
        onStop();
        if (this.mCalled) {
            return;
        }
        cn1.e(this, " did not call through to super.onStop()");
    }

    public void performViewCreated() {
        onViewCreated(this.mView, this.mSavedFragmentState);
        this.mChildFragmentManager.t(2);
    }

    public final r12 requireActivity() {
        r12 activity = getActivity();
        if (activity != null) {
            return activity;
        }
        h12.f(this, " not attached to an activity.", "Fragment ");
        return null;
    }

    public final Context requireContext() {
        Context context = getContext();
        if (context != null) {
            return context;
        }
        h12.f(this, " not attached to a context.", "Fragment ");
        return null;
    }

    public final View requireView() {
        View view = getView();
        if (view != null) {
            return view;
        }
        h12.f(this, " did not return a View from onCreateView() or this was called before onCreateView().", "Fragment ");
        return null;
    }

    public void restoreChildFragmentState(Bundle bundle) {
        Parcelable parcelable;
        if (bundle == null || (parcelable = bundle.getParcelable("android:support:fragments")) == null) {
            return;
        }
        this.mChildFragmentManager.S(parcelable);
        l22 l22Var = this.mChildFragmentManager;
        l22Var.E = false;
        l22Var.F = false;
        l22Var.L.g = false;
        l22Var.t(1);
    }

    public final void restoreViewState(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.mSavedViewState;
        if (sparseArray != null) {
            this.mView.restoreHierarchyState(sparseArray);
            this.mSavedViewState = null;
        }
        if (this.mView != null) {
            f32 f32Var = this.mViewLifecycleOwner;
            f32Var.e.b(this.mSavedViewRegistryState);
            this.mSavedViewRegistryState = null;
        }
        this.mCalled = false;
        onViewStateRestored(bundle);
        if (!this.mCalled) {
            cn1.e(this, " did not call through to super.onViewStateRestored()");
        } else if (this.mView != null) {
            this.mViewLifecycleOwner.a(gu2.ON_CREATE);
        }
    }

    public void setAnimations(int i, int i2, int i3, int i4) {
        if (this.mAnimationInfo == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        d().b = i;
        d().c = i2;
        d().d = i3;
        d().e = i4;
    }

    public void setArguments(Bundle bundle) {
        if (this.mFragmentManager == null || !isStateSaved()) {
            this.mArguments = bundle;
        } else {
            le6.f("Fragment already added and state has been saved");
        }
    }

    public void setFocusedView(View view) {
        d().m = view;
    }

    public void setNextTransition(int i) {
        if (this.mAnimationInfo == null && i == 0) {
            return;
        }
        d();
        this.mAnimationInfo.f = i;
    }

    public void setPopDirection(boolean z) {
        if (this.mAnimationInfo == null) {
            return;
        }
        d().a = z;
    }

    public void setPostOnViewCreatedAlpha(float f) {
        d().l = f;
    }

    public void setSharedElementNames(ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        d();
        k12 k12Var = this.mAnimationInfo;
        k12Var.g = arrayList;
        k12Var.h = arrayList2;
    }

    @Deprecated
    public void startActivityForResult(Intent intent, int i, Bundle bundle) {
        if (this.mHost == null) {
            h12.f(this, " not attached to Activity", "Fragment ");
            return;
        }
        l22 parentFragmentManager = getParentFragmentManager();
        if (parentFragmentManager.z == null) {
            a22 a22Var = parentFragmentManager.t;
            if (i == -1) {
                a22Var.b.startActivity(intent, bundle);
                return;
            } else {
                a22Var.getClass();
                le6.f("Starting activity with a requestCode requires a FragmentActivity host");
                return;
            }
        }
        String str = this.mWho;
        i22 i22Var = new i22();
        i22Var.a = str;
        i22Var.b = i;
        parentFragmentManager.C.addLast(i22Var);
        if (intent != null && bundle != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        parentFragmentManager.z.a(intent);
    }

    public void startPostponedEnterTransition() {
        if (this.mAnimationInfo != null) {
            d();
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(ConnectionsManager.RequestFlagNeedQuickAck);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.mWho);
        if (this.mFragmentId != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.mFragmentId));
        }
        if (this.mTag != null) {
            sb.append(" tag=");
            sb.append(this.mTag);
        }
        sb.append(")");
        return sb.toString();
    }

    @Deprecated
    public void onAttach(Activity activity) {
        this.mCalled = true;
    }

    @Deprecated
    public void onInflate(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
    }

    @Deprecated
    public void onDestroyOptionsMenu() {
    }

    @Deprecated
    public void onAttachFragment(m12 m12Var) {
    }

    public void onHiddenChanged(boolean z) {
    }

    public void onMultiWindowModeChanged(boolean z) {
    }

    @Deprecated
    public void onOptionsMenuClosed(Menu menu) {
    }

    public void onPictureInPictureModeChanged(boolean z) {
    }

    @Deprecated
    public void onPrepareOptionsMenu(Menu menu) {
    }

    public void onPrimaryNavigationFragmentChanged(boolean z) {
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    @Deprecated
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
    }

    public void onViewCreated(View view, Bundle bundle) {
    }

    @Deprecated
    public void startActivityForResult(Intent intent, int i) {
        startActivityForResult(intent, i, null);
    }

    @Deprecated
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
    }
}
