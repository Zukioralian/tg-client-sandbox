package org.telegram.ui.Opexgram;





import android.R;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.LinkedList;

public final class ng7 {
    public pw3 a;
    public Bundle b;
    public LinkedList c;
    public final c63 e;
    public final Context f;
    public j95 g;
    public final j95 d = new j95(this, (byte) 8);
    public final ArrayList h = new ArrayList();

    public ng7(c63 c63Var, Context context) {
        this.e = c63Var;
        this.f = context;
    }

    public static void a(c63 c63Var) {
        j82 j82Var = j82.e;
        Context context = c63Var.getContext();
        int c = j82Var.c(context, k82.a);
        String b = cc7.b(context, c);
        String c2 = cc7.c(context, c);
        LinearLayout linearLayout = new LinearLayout(c63Var.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        c63Var.addView(linearLayout);
        TextView textView = new TextView(c63Var.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(b);
        linearLayout.addView(textView);
        Intent a = j82Var.a(context, c, null);
        if (a != null) {
            Button button = new Button(context);
            button.setId(R.id.button1);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(c2);
            linearLayout.addView(button);
            button.setOnClickListener(new cg3(context, a));
        }
    }

    public final void b(Bundle bundle, kc7 kc7Var) {
        if (this.a != null) {
            kc7Var.a();
            return;
        }
        LinkedList linkedList = this.c;
        if (linkedList == null) {
            linkedList = new LinkedList();
            this.c = linkedList;
        }
        linkedList.add(kc7Var);
        if (bundle != null) {
            Bundle bundle2 = this.b;
            if (bundle2 == null) {
                this.b = (Bundle) bundle.clone();
            } else {
                bundle2.putAll(bundle);
            }
        }
        j95 j95Var = this.d;
        this.g = j95Var;
        ArrayList arrayList = this.h;
        Context context = this.f;
        if (j95Var == null || this.a != null) {
            return;
        }
        try { if (false) OpexgramThrow.declare(v82.class); if (false) OpexgramThrow.declare(RemoteException.class);
            synchronized (k63.class) {
                k63.a(context);
            }
            d69 y = p59.a(context).y(new p44(context));
            if (y != null) {
                this.g.d(new pw3(this.e, y));
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    this.a.k((s54) obj);
                }
                arrayList.clear();
            }
        } catch (RemoteException e) {
            f67.k(e);
        } catch (v82 unused) {
        }
    }
}
