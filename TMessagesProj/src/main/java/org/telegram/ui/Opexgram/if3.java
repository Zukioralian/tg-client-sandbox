package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;
import android.R;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.method.LinkMovementMethod;
import android.view.ContextThemeWrapper;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class if3 extends zf {
    public final ad E;
    public boolean F;
    public long G;
    public final bl H;
    public final eh3 e;
    public final ff3 f;
    public wg3 h;
    public ArrayList l;
    public TextView n;
    public TextView p;
    public RelativeLayout r;
    public TextView s;
    public TextView t;
    public LinearLayout v;
    public Button w;
    public ProgressBar x;
    public ListView y;
    public gf3 z;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public if3(Context context) {
        super(r3, r1 == 0 ? pv8.e(r3) : r1);
        byte b = 0;
        ContextThemeWrapper a = pv8.a(context, false);
        int g = pv8.g(a, 2130968876);
        this.h = wg3.c;
        this.H = new bl(this, (byte) 4);
        this.e = eh3.d(getContext());
        this.f = new ff3(this, b);
        this.E = new ad(this, (byte) 3);
    }

    @Override // zf, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        try {
            getContext().unregisterReceiver(this.E);
        } catch (IllegalArgumentException unused) {
        }
        super.dismiss();
    }

    public final void e(List list) {
        this.G = SystemClock.uptimeMillis();
        this.l.clear();
        this.l.addAll(list);
        this.z.notifyDataSetChanged();
        bl blVar = this.H;
        blVar.removeMessages(3);
        blVar.removeMessages(2);
        if (!list.isEmpty()) {
            h(1);
        } else {
            h(0);
            blVar.sendMessageDelayed(blVar.obtainMessage(2), 5000L);
        }
    }

    public final void f() {
        if (this.F) {
            this.e.getClass();
            eh3.b();
            ArrayList arrayList = new ArrayList(eh3.c().j);
            int size = arrayList.size();
            while (true) {
                int i = size - 1;
                if (size <= 0) {
                    break;
                }
                ch3 ch3Var = (ch3) arrayList.get(i);
                if (ch3Var.d() || !ch3Var.g || !ch3Var.h(this.h)) {
                    arrayList.remove(i);
                }
                size = i;
            }
            Collections.sort(arrayList, hf3.b);
            if (SystemClock.uptimeMillis() - this.G >= 300) {
                e(arrayList);
                return;
            }
            bl blVar = this.H;
            blVar.removeMessages(1);
            blVar.sendMessageAtTime(blVar.obtainMessage(1, arrayList), this.G + 300);
        }
    }

    public final void g(wg3 wg3Var) {
        if (wg3Var == null) {
            bq2.j("selector must not be null");
            return;
        }
        if (this.h.equals(wg3Var)) {
            return;
        }
        this.h = wg3Var;
        if (this.F) {
            eh3 eh3Var = this.e;
            ff3 ff3Var = this.f;
            eh3Var.h(ff3Var);
            eh3Var.a(wg3Var, ff3Var, 1);
        }
        f();
    }

    public final void h(int i) {
        if (i == 0) {
            setTitle(2131689637);
            this.y.setVisibility(8);
            this.p.setVisibility(0);
            this.x.setVisibility(0);
            this.v.setVisibility(8);
            this.w.setVisibility(8);
            this.t.setVisibility(8);
            this.r.setVisibility(8);
            return;
        }
        if (i == 1) {
            setTitle(2131689637);
            this.y.setVisibility(0);
            this.p.setVisibility(8);
            this.x.setVisibility(8);
            this.v.setVisibility(8);
            this.w.setVisibility(8);
            this.t.setVisibility(8);
            this.r.setVisibility(8);
            return;
        }
        if (i == 2) {
            setTitle(2131689637);
            this.y.setVisibility(8);
            this.p.setVisibility(8);
            this.x.setVisibility(0);
            this.v.setVisibility(8);
            this.w.setVisibility(8);
            this.t.setVisibility(4);
            this.r.setVisibility(0);
            return;
        }
        if (i != 3) {
            return;
        }
        setTitle(2131689645);
        this.y.setVisibility(8);
        this.p.setVisibility(8);
        this.x.setVisibility(8);
        this.v.setVisibility(0);
        this.w.setVisibility(0);
        this.t.setVisibility(0);
        this.r.setVisibility(0);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.F = true;
        this.e.a(this.h, this.f, 1);
        f();
        bl blVar = this.H;
        blVar.removeMessages(2);
        blVar.removeMessages(3);
        blVar.removeMessages(1);
        blVar.sendMessageDelayed(blVar.obtainMessage(2), 5000L);
    }

    @Override // zf, hy0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        String string;
        boolean z;
        super.onCreate(bundle);
        setContentView(2131492928);
        this.l = new ArrayList();
        this.z = new gf3(getContext(), this.l);
        this.n = (TextView) findViewById(2131296548);
        this.p = (TextView) findViewById(2131296547);
        this.r = (RelativeLayout) findViewById(2131296551);
        this.s = (TextView) findViewById(2131296552);
        this.t = (TextView) findViewById(2131296549);
        this.v = (LinearLayout) findViewById(2131296541);
        this.w = (Button) findViewById(2131296540);
        this.x = (ProgressBar) findViewById(2131296546);
        Context context = getContext();
        Boolean bool = lj8.a;
        boolean z2 = false;
        if (bool == null) {
            if (!lj8.c(context)) {
                PackageManager packageManager = context.getPackageManager();
                Boolean bool2 = lj8.e;
                if (bool2 == null) {
                    bool2 = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
                    lj8.e = bool2;
                }
                if (!bool2.booleanValue() && !lj8.a(context) && !lj8.d(context)) {
                    z = true;
                    bool = Boolean.valueOf(z);
                    lj8.a = bool;
                }
            }
            z = false;
            bool = Boolean.valueOf(z);
            lj8.a = bool;
        }
        if (!bool.booleanValue()) {
            Boolean bool3 = lj8.c;
            if (bool3 == null) {
                SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
                if (Build.VERSION.SDK_INT >= 30 && sensorManager != null && sensorManager.getDefaultSensor(36) != null) {
                    z2 = true;
                }
                bool3 = Boolean.valueOf(z2);
                lj8.c = bool3;
            }
            if (!bool3.booleanValue()) {
                if (lj8.c(context) || lj8.b(context.getResources())) {
                    string = context.getString(2131689641);
                } else if (lj8.d(context)) {
                    string = context.getString(2131689642);
                } else {
                    PackageManager packageManager2 = context.getPackageManager();
                    Boolean bool4 = lj8.e;
                    if (bool4 == null) {
                        bool4 = Boolean.valueOf(packageManager2.hasSystemFeature("android.hardware.type.watch"));
                        lj8.e = bool4;
                    }
                    string = bool4.booleanValue() ? context.getString(2131689644) : lj8.a(context) ? context.getString(2131689639) : context.getString(2131689643);
                }
                this.s.setText(string);
                this.t.setMovementMethod(LinkMovementMethod.getInstance());
                this.w.setOnClickListener(new o72(this, (byte) 24));
                ListView listView = (ListView) findViewById(2131296539);
                this.y = listView;
                listView.setAdapter((ListAdapter) this.z);
                this.y.setOnItemClickListener(this.z);
                this.y.setEmptyView(findViewById(R.id.empty));
                getWindow().setLayout(kv8.a(getContext()), -2);
                getContext().registerReceiver(this.E, new IntentFilter("android.intent.action.SCREEN_OFF"));
            }
        }
        string = context.getString(2131689640);
        this.s.setText(string);
        this.t.setMovementMethod(LinkMovementMethod.getInstance());
        this.w.setOnClickListener(new o72(this, (byte) 24));
        ListView listView2 = (ListView) findViewById(2131296539);
        this.y = listView2;
        listView2.setAdapter((ListAdapter) this.z);
        this.y.setOnItemClickListener(this.z);
        this.y.setEmptyView(findViewById(R.id.empty));
        getWindow().setLayout(kv8.a(getContext()), -2);
        getContext().registerReceiver(this.E, new IntentFilter("android.intent.action.SCREEN_OFF"));
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.F = false;
        this.e.h(this.f);
        bl blVar = this.H;
        blVar.removeMessages(1);
        blVar.removeMessages(2);
        blVar.removeMessages(3);
        super.onDetachedFromWindow();
    }

    @Override // zf, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        this.n.setText(charSequence);
    }

    @Override // zf, android.app.Dialog
    public final void setTitle(int i) {
        this.n.setText(i);
    }
}
