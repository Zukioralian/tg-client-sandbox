package org.telegram.ui.Opexgram;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;

public class eg1 extends m12 implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    private boolean mCreatingDialog;
    void dispatchOnDismiss() {
        this.mOnDismissListener.onDismiss(this.mDialog);
    }
    private Dialog mDialog;
    private boolean mDismissed;
    private Handler mHandler;
    private boolean mShownByMe;
    private boolean mViewDestroyed;
    private Runnable mDismissRunnable = new cn2((Object) this, (byte) 5);
    private DialogInterface.OnCancelListener mOnCancelListener = new bg1(this);
    private DialogInterface.OnDismissListener mOnDismissListener = new cg1(this);
    private int mStyle = 0;
    private int mTheme = 0;
    private boolean mCancelable = true;
    private boolean mShowsDialog = true;
    private int mBackStackId = -1;
    private q44 mObserver = new vg5((Object) this, (byte) 17);
    private boolean mDialogCreated = false;

    public static Dialog access$000(eg1 fragment) {
        return fragment.mDialog;
    }

    public static boolean access$200(eg1 fragment) {
        return fragment.mShowsDialog;
    }

    @Override // m12
    public t12 createFragmentContainer() {
        return new dg1(this, new j12(this));
    }

    public void dismissAllowingStateLoss() {
        g(false);
    }

    public final void g(boolean z) {
        if (this.mDismissed) {
            return;
        }
        this.mDismissed = true;
        this.mShownByMe = false;
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.mDialog.dismiss();
            if (!z) {
                if (Looper.myLooper() == this.mHandler.getLooper()) {
                    onDismiss(this.mDialog);
                } else {
                    this.mHandler.post(this.mDismissRunnable);
                }
            }
        }
        this.mViewDestroyed = true;
        if (this.mBackStackId < 0) {
            l22 parentFragmentManager = getParentFragmentManager();
            parentFragmentManager.getClass();
            xs xsVar = new xs(parentFragmentManager);
            xsVar.o = true;
            xsVar.g(this);
            xsVar.d(true);
            return;
        }
        l22 parentFragmentManager2 = getParentFragmentManager();
        int i = this.mBackStackId;
        parentFragmentManager2.getClass();
        if (i < 0) {
            bq2.j(rq5.o(i, "Bad id: "));
        } else {
            parentFragmentManager2.v(new k22(parentFragmentManager2, i), true);
            this.mBackStackId = -1;
        }
    }

    public int getTheme() {
        return this.mTheme;
    }

    @Override // m12
    @Deprecated
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    @Override // m12
    public void onAttach(Context context) {
        Object obj;
        super.onAttach(context);
        by2 viewLifecycleOwnerLiveData = getViewLifecycleOwnerLiveData();
        q44 q44Var = this.mObserver;
        viewLifecycleOwnerLiveData.getClass();
        by2.a("observeForever");
        yx2 yx2Var = new yx2(viewLifecycleOwnerLiveData, q44Var);
        xi5 xi5Var = viewLifecycleOwnerLiveData.b;
        ui5 g = xi5Var.g(q44Var);
        if (g != null) {
            obj = g.b;
        } else {
            ui5 ui5Var = new ui5(q44Var, yx2Var);
            xi5Var.d++;
            ui5 ui5Var2 = xi5Var.b;
            if (ui5Var2 == null) {
                xi5Var.a = ui5Var;
                xi5Var.b = ui5Var;
            } else {
                ui5Var2.c = ui5Var;
                ui5Var.d = ui5Var2;
                xi5Var.b = ui5Var;
            }
            obj = null;
        }
        ay2 ay2Var = (ay2) obj;
        if (ay2Var instanceof zx2) {
            bq2.j("Cannot add the same observer with different lifecycles");
            return;
        }
        if (ay2Var == null) {
            yx2Var.a(true);
        }
        if (this.mShownByMe) {
            return;
        }
        this.mDismissed = false;
    }

    @Override // m12
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mHandler = new Handler();
        this.mShowsDialog = this.mContainerId == 0;
        if (bundle != null) {
            this.mStyle = bundle.getInt("android:style", 0);
            this.mTheme = bundle.getInt("android:theme", 0);
            this.mCancelable = bundle.getBoolean("android:cancelable", true);
            this.mShowsDialog = bundle.getBoolean("android:showsDialog", this.mShowsDialog);
            this.mBackStackId = bundle.getInt("android:backStackId", -1);
        }
    }

    public Dialog onCreateDialog(Bundle bundle) {
        if (l22.G(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new hy0(requireContext(), getTheme());
    }

    @Override // m12
    public void onDestroyView() {
        super.onDestroyView();
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            this.mViewDestroyed = true;
            dialog.setOnDismissListener(null);
            this.mDialog.dismiss();
            if (!this.mDismissed) {
                onDismiss(this.mDialog);
            }
            this.mDialog = null;
            this.mDialogCreated = false;
        }
    }

    @Override // m12
    public void onDetach() {
        super.onDetach();
        if (!this.mShownByMe && !this.mDismissed) {
            this.mDismissed = true;
        }
        getViewLifecycleOwnerLiveData().g(this.mObserver);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.mViewDestroyed) {
            return;
        }
        if (l22.G(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        g(true);
    }

    public View onFindViewById(int i) {
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            return dialog.findViewById(i);
        }
        return null;
    }

    @Override // m12
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflater = getLayoutInflater(bundle);
        boolean z = this.mShowsDialog;
        if (z && !this.mCreatingDialog) {
            if (z && !this.mDialogCreated) {
                try {
                    this.mCreatingDialog = true;
                    Dialog onCreateDialog = onCreateDialog(bundle);
                    this.mDialog = onCreateDialog;
                    if (this.mShowsDialog) {
                        setupDialog(onCreateDialog, this.mStyle);
                        Context context = getContext();
                        if (context instanceof Activity) {
                            this.mDialog.setOwnerActivity((Activity) context);
                        }
                        this.mDialog.setCancelable(this.mCancelable);
                        this.mDialog.setOnCancelListener(this.mOnCancelListener);
                        this.mDialog.setOnDismissListener(this.mOnDismissListener);
                        this.mDialogCreated = true;
                    } else {
                        this.mDialog = null;
                    }
                } finally {
                    this.mCreatingDialog = false;
                }
            }
            if (l22.G(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.mDialog;
            if (dialog != null) {
                return layoutInflater.cloneInContext(dialog.getContext());
            }
        } else if (l22.G(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (!this.mShowsDialog) {
                Log.d("FragmentManager", "mShowsDialog = false: ".concat(str));
                return layoutInflater;
            }
            Log.d("FragmentManager", "mCreatingDialog = true: ".concat(str));
        }
        return layoutInflater;
    }

    public boolean onHasView() {
        return this.mDialogCreated;
    }

    @Override // m12
    public void onSaveInstanceState(Bundle bundle) {
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            Bundle onSaveInstanceState = dialog.onSaveInstanceState();
            onSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", onSaveInstanceState);
        }
        int i = this.mStyle;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.mTheme;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.mCancelable;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.mShowsDialog;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.mBackStackId;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override // m12
    public void onStart() {
        super.onStart();
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            this.mViewDestroyed = false;
            dialog.show();
            View decorView = this.mDialog.getWindow().getDecorView();
            decorView.getClass();
            decorView.setTag(2131296730, this);
            decorView.setTag(2131296733, this);
            decorView.setTag(2131296732, this);
        }
    }

    @Override // m12
    public void onStop() {
        super.onStop();
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // m12
    public void onViewStateRestored(Bundle bundle) {
        Bundle bundle2;
        super.onViewStateRestored(bundle);
        if (this.mDialog == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.mDialog.onRestoreInstanceState(bundle2);
    }

    @Override // m12
    public void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.performCreateView(layoutInflater, viewGroup, bundle);
        if (this.mView != null || this.mDialog == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.mDialog.onRestoreInstanceState(bundle2);
    }

    public void setCancelable(boolean z) {
        this.mCancelable = z;
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            dialog.setCancelable(z);
        }
    }

    public void setShowsDialog(boolean z) {
        this.mShowsDialog = z;
    }

    public void setupDialog(Dialog dialog, int i) {
        if (i != 1 && i != 2) {
            if (i != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    public void show(l22 l22Var, String str) {
        this.mDismissed = false;
        this.mShownByMe = true;
        l22Var.getClass();
        xs xsVar = new xs(l22Var);
        xsVar.o = true;
        xsVar.e(0, this, str);
        xsVar.d(false);
    }

    public void onCancel(DialogInterface dialogInterface) {
    }
}
