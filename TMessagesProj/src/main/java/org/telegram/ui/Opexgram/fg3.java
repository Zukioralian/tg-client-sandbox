package org.telegram.ui.Opexgram;

import androidx.mediarouter.app.j4;
import androidx.recyclerview.widget.LinearLayoutManager;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.ImageButton;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

public final class fg3 extends zf {
    public final eh3 e;
    public final ff3 f;
    public final Context h;
    public wg3 l;
    public ArrayList n;
    public eg3 p;
    public RecyclerView r;
    public boolean s;
    public ch3 t;
    public final long v;
    public long w;
    public final bl x;

    public fg3(Context context) {
        this(pv8.a(context, false));
    }

    private static int resolveTheme(ContextThemeWrapper context) {
        int theme = pv8.g(context, 2130968876);
        return theme == 0 ? pv8.e(context) : theme;
    }

    private fg3(ContextThemeWrapper context) {
        super(context, resolveTheme(context));
        this.l = wg3.c;
        this.x = new bl((Object) this, (byte) 5);
        Context context2 = getContext();
        this.e = eh3.d(context2);
        this.f = new ff3(this, (byte) 2);
        this.h = context2;
        this.v = context2.getResources().getInteger(2131361807);
    }

    public final void e() {
        if (this.t == null && this.s) {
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
                if (ch3Var.d() || !ch3Var.g || !ch3Var.h(this.l)) {
                    arrayList.remove(i);
                }
                size = i;
            }
            Collections.sort(arrayList, hf3.c);
            long uptimeMillis = SystemClock.uptimeMillis() - this.w;
            long j = this.v;
            if (uptimeMillis < j) {
                bl blVar = this.x;
                blVar.removeMessages(1);
                blVar.sendMessageAtTime(blVar.obtainMessage(1, arrayList), this.w + j);
            } else {
                this.w = SystemClock.uptimeMillis();
                this.n.clear();
                this.n.addAll(arrayList);
                this.p.a();
            }
        }
    }

    public final void f(wg3 wg3Var) {
        if (wg3Var == null) {
            bq2.j("selector must not be null");
            return;
        }
        if (this.l.equals(wg3Var)) {
            return;
        }
        this.l = wg3Var;
        if (this.s) {
            eh3 eh3Var = this.e;
            ff3 ff3Var = this.f;
            eh3Var.h(ff3Var);
            eh3Var.a(wg3Var, ff3Var, 1);
        }
        e();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.s = true;
        this.e.a(this.l, this.f, 1);
        e();
    }

    @Override // zf, hy0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(2131492932);
        View decorView = getWindow().getDecorView();
        Context context = this.h;
        decorView.setBackgroundColor(context.getColor(pv8.h(context) ? 2131099761 : 2131099760));
        this.n = new ArrayList();
        ((ImageButton) findViewById(2131296567)).setOnClickListener(new j4(this, (byte) 2));
        this.p = new eg3(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(2131296569);
        this.r = recyclerView;
        recyclerView.setAdapter(this.p);
        this.r.setLayoutManager(new LinearLayoutManager(this.r.getContext()));
        getWindow().setLayout(!context.getResources().getBoolean(2131034115) ? -1 : kv8.a(context), context.getResources().getBoolean(2131034115) ? -2 : -1);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.s = false;
        this.e.h(this.f);
        this.x.removeMessages(1);
    }
}
