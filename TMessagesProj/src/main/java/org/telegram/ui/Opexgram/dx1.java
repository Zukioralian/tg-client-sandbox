package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;
import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

public class dx1 extends eg1 {
    public final Handler a = new Handler(Looper.getMainLooper());
    public final cn2 b = new cn2((Object) this, (byte) 8);
    public px c;
    public int d;
    public int e;
    public ImageView f;
    public TextView h;

    public final int h(int i) {
        Context context = getContext();
        r12 activity = getActivity();
        if (context == null || activity == null) {
            Log.w("FingerprintFragment", "Unable to get themed color. Context or activity is null.");
            return 0;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        TypedArray obtainStyledAttributes = activity.obtainStyledAttributes(typedValue.data, new int[]{i});
        int color = obtainStyledAttributes.getColor(0, 0);
        obtainStyledAttributes.recycle();
        return color;
    }

    @Override // eg1, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        px pxVar = this.c;
        ay3 ay3Var = pxVar.v;
        if (ay3Var == null) {
            ay3Var = new ay3();
            pxVar.v = ay3Var;
        }
        px.f(ay3Var, Boolean.TRUE);
    }

    @Override // eg1, m12
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        r12 activity = getActivity();
        if (activity != null) {
            px pxVar = (px) new k95(activity).x(px.class);
            this.c = pxVar;
            ay3 ay3Var = pxVar.x;
            if (ay3Var == null) {
                ay3Var = new ay3();
                pxVar.x = ay3Var;
            }
            ay3Var.d(this, new vg5((Object) this, (byte) 19));
            px pxVar2 = this.c;
            ay3 ay3Var2 = pxVar2.y;
            if (ay3Var2 == null) {
                ay3Var2 = new ay3();
                pxVar2.y = ay3Var2;
            }
            ay3Var2.d(this, new w72((Object) this, (byte) 14));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.d = h(cx1.a());
        } else {
            Context context = getContext();
            this.d = context != null ? context.getColor(2131099681) : 0;
        }
        this.e = h(R.attr.textColorSecondary);
    }

    @Override // eg1
    public final Dialog onCreateDialog(Bundle bundle) {
        i8 i8Var = new i8(requireContext(), (byte) 0);
        kx kxVar = this.c.d;
        String str = null;
        CharSequence charSequence = kxVar != null ? (CharSequence) kxVar.d : null;
        v7 v7Var = (v7) i8Var.c;
        v7Var.d = charSequence;
        View inflate = LayoutInflater.from(v7Var.a).inflate(2131492911, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(2131296438);
        if (textView != null) {
            this.c.getClass();
            textView.setVisibility(8);
        }
        TextView textView2 = (TextView) inflate.findViewById(2131296435);
        if (textView2 != null) {
            kx kxVar2 = this.c.d;
            String str2 = kxVar2 != null ? (String) kxVar2.a : null;
            if (TextUtils.isEmpty(str2)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(str2);
            }
        }
        this.f = (ImageView) inflate.findViewById(2131296437);
        this.h = (TextView) inflate.findViewById(2131296436);
        if (rv7.b(this.c.c())) {
            str = getString(2131689575);
        } else {
            px pxVar = this.c;
            String str3 = pxVar.i;
            if (str3 != null) {
                str = str3;
            } else {
                kx kxVar3 = pxVar.d;
                if (kxVar3 != null && (str = (String) kxVar3.b) == null) {
                    str = "";
                }
            }
        }
        ox oxVar = new ox(this);
        v7Var.f = str;
        v7Var.g = oxVar;
        v7Var.k = inflate;
        j8 d = i8Var.d();
        d.setCanceledOnTouchOutside(false);
        return d;
    }

    @Override // m12
    public final void onPause() {
        super.onPause();
        this.a.removeCallbacksAndMessages(null);
    }

    @Override // m12
    public final void onResume() {
        super.onResume();
        px pxVar = this.c;
        pxVar.w = 0;
        pxVar.d(1);
        px pxVar2 = this.c;
        String string = getString(2131689605);
        ay3 ay3Var = pxVar2.y;
        if (ay3Var == null) {
            ay3Var = new ay3();
            pxVar2.y = ay3Var;
        }
        px.f(ay3Var, string);
    }
}
