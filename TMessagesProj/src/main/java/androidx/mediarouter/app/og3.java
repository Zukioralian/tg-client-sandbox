package androidx.mediarouter.app;

import org.telegram.ui.Opexgram.eh3;
import org.telegram.ui.Opexgram.le6;
import org.telegram.ui.Opexgram.pv8;
import org.telegram.ui.Opexgram.bh3;
import org.telegram.ui.Opexgram.ch3;
import org.telegram.ui.Opexgram.j53;
import org.telegram.ui.Opexgram.jg3;
import org.telegram.ui.Opexgram.lg3;
import org.telegram.ui.Opexgram.mg3;
import org.telegram.ui.Opexgram.nf3;
import org.telegram.ui.Opexgram.qg3;
import org.telegram.ui.Opexgram.sg3;
import org.telegram.ui.Opexgram.tg3;
import androidx.recyclerview.widget.RecyclerView;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.mediarouter.app.MediaRouteVolumeSlider;
import java.util.Collections;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

public final class og3 extends RecyclerView.Adapter {
    public final ArrayList a = new ArrayList();
    public final LayoutInflater b;
    public final Drawable c;
    public final Drawable d;
    public final Drawable e;
    public final Drawable f;
    public mg3 h;
    public final int l;
    public final AccelerateDecelerateInterpolator n;
    public final /* synthetic */ qg3 p;

    public og3(qg3 qg3Var) {
        this.p = qg3Var;
        Context context = qg3Var.t;
        this.b = LayoutInflater.from(context);
        this.c = pv8.d(context, 2130968868);
        this.d = pv8.d(context, 2130968877);
        this.e = pv8.d(context, 2130968874);
        this.f = pv8.d(context, 2130968873);
        this.l = context.getResources().getInteger(2131361803);
        this.n = new AccelerateDecelerateInterpolator();
        updateItems();
    }

    public final void a(int i, View view) {
        nf3 nf3Var = new nf3(i, view.getLayoutParams().height, view, (byte) 1);
        nf3Var.setAnimationListener(new kf3(this, (byte) 2));
        nf3Var.setDuration(this.l);
        nf3Var.setInterpolator(this.n);
        view.startAnimation(nf3Var);
    }

    public final Drawable b(ch3 ch3Var) {
        Uri uri = ch3Var.f;
        if (uri != null) {
            try {
                Drawable createFromStream = Drawable.createFromStream(this.p.t.getContentResolver().openInputStream(uri), null);
                if (createFromStream != null) {
                    return createFromStream;
                }
            } catch (IOException e) {
                Log.w("MediaRouteCtrlDialog", "Failed to load " + uri, e);
            }
        }
        int i = ch3Var.n;
        return i != 1 ? i != 2 ? ch3Var.e() ? this.f : this.c : this.e : this.d;
    }

    public final void c() {
        sg3 sg3Var;
        qg3 qg3Var = this.p;
        ArrayList arrayList = qg3Var.s;
        arrayList.clear();
        ArrayList arrayList2 = qg3Var.p;
        ArrayList arrayList3 = new ArrayList();
        bh3 bh3Var = qg3Var.l.a;
        eh3.b();
        for (Object obj : Collections.unmodifiableList(bh3Var.b)) {
            ch3 ch3Var = (ch3) obj;
            j53 b = qg3Var.l.b(ch3Var);
            if (b != null && (sg3Var = (sg3) b.b) != null && sg3Var.d) {
                arrayList3.add(ch3Var);
            }
        }
        HashSet hashSet = new HashSet(arrayList2);
        hashSet.removeAll(arrayList3);
        arrayList.addAll(hashSet);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.i
    public final int getItemCount() {
        return this.a.size() + 1;
    }

    @Override // androidx.recyclerview.widget.i
    public final int getItemViewType(int i) {
        mg3 mg3Var;
        if (i == 0) {
            mg3Var = this.h;
        } else {
            mg3Var = (mg3) this.a.get(i - 1);
        }
        return mg3Var.b;
    }

    @Override // androidx.recyclerview.widget.i
    public final void onBindViewHolder(RecyclerView.ViewHolder qVar, int i) {
        j53 b;
        sg3 sg3Var;
        ArrayList arrayList = this.a;
        byte b2 = (i == 0 ? this.h : (mg3) arrayList.get(i - 1)).b;
        boolean z = true;
        mg3 mg3Var = i == 0 ? this.h : (mg3) arrayList.get(i - 1);
        qg3 qg3Var = this.p;
        int i2 = 0;
        if (b2 == 1) {
            qg3Var.G.put(((ch3) mg3Var.a).c, (ig3) qVar);
            kg3 kg3Var = (kg3) qVar;
            View view = kg3Var.itemView;
            qg3 qg3Var2 = kg3Var.g.p;
            if (qg3Var2.d0 && Collections.unmodifiableList(qg3Var2.l.v).size() > 1) {
                i2 = kg3Var.f;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = i2;
            view.setLayoutParams(layoutParams);
            ch3 ch3Var = (ch3) mg3Var.a;
            kg3Var.a(ch3Var);
            kg3Var.e.setText(ch3Var.d);
            return;
        }
        if (b2 == 2) {
            lg3 lg3Var = (lg3) qVar;
            lg3Var.getClass();
            lg3Var.a.setText(mg3Var.a.toString());
            return;
        }
        byte b3 = 4;
        if (b2 != 3) {
            if (b2 != 4) {
                le6.d();
                return;
            }
            jg3 jg3Var = (jg3) qVar;
            View view2 = jg3Var.a;
            ch3 ch3Var2 = (ch3) mg3Var.a;
            jg3Var.f = ch3Var2;
            ImageView imageView = jg3Var.b;
            imageView.setVisibility(0);
            jg3Var.c.setVisibility(4);
            og3 og3Var = jg3Var.g;
            List unmodifiableList = Collections.unmodifiableList(og3Var.p.l.v);
            view2.setAlpha((unmodifiableList.size() == 1 && unmodifiableList.get(0) == ch3Var2) ? jg3Var.e : 1.0f);
            view2.setOnClickListener(new j4(jg3Var, b3));
            imageView.setImageDrawable(og3Var.b(ch3Var2));
            jg3Var.d.setText(ch3Var2.d);
            return;
        }
        qg3Var.G.put(((ch3) mg3Var.a).c, (ig3) qVar);
        ng3 ng3Var = (ng3) qVar;
        float f = ng3Var.k;
        j4 j4Var = ng3Var.m;
        ImageView imageView2 = ng3Var.f;
        View view3 = ng3Var.e;
        CheckBox checkBox = ng3Var.j;
        ch3 ch3Var3 = (ch3) mg3Var.a;
        og3 og3Var2 = ng3Var.n;
        qg3 qg3Var3 = og3Var2.p;
        if (ch3Var3 == qg3Var3.l && Collections.unmodifiableList(ch3Var3.v).size() > 0) {
            Iterator it = Collections.unmodifiableList(ch3Var3.v).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ch3 ch3Var4 = (ch3) it.next();
                if (!qg3Var3.p.contains(ch3Var4)) {
                    ch3Var3 = ch3Var4;
                    break;
                }
            }
        }
        ng3Var.a(ch3Var3);
        imageView2.setImageDrawable(og3Var2.b(ch3Var3));
        ng3Var.h.setText(ch3Var3.d);
        checkBox.setVisibility(0);
        boolean c = ng3Var.c(ch3Var3);
        boolean z2 = !qg3Var3.s.contains(ch3Var3) && (!ng3Var.c(ch3Var3) || Collections.unmodifiableList(qg3Var3.l.v).size() >= 2) && (!ng3Var.c(ch3Var3) || ((b = qg3Var3.l.b(ch3Var3)) != null && ((sg3Var = (sg3) b.b) == null || sg3Var.c)));
        checkBox.setChecked(c);
        ng3Var.g.setVisibility(4);
        imageView2.setVisibility(0);
        view3.setEnabled(z2);
        checkBox.setEnabled(z2);
        ng3Var.b.setEnabled(z2 || c);
        MediaRouteVolumeSlider mediaRouteVolumeSlider = ng3Var.c;
        if (!z2 && !c) {
            z = false;
        }
        mediaRouteVolumeSlider.setEnabled(z);
        view3.setOnClickListener(j4Var);
        checkBox.setOnClickListener(j4Var);
        RelativeLayout relativeLayout = ng3Var.i;
        if (c && !ng3Var.a.e()) {
            i2 = ng3Var.l;
        }
        ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
        layoutParams2.height = i2;
        relativeLayout.setLayoutParams(layoutParams2);
        view3.setAlpha((z2 || c) ? 1.0f : f);
        checkBox.setAlpha((z2 || !c) ? 1.0f : f);
    }

    @Override // androidx.recyclerview.widget.i
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.b;
        if (i == 1) {
            return new kg3(this, layoutInflater.inflate(2131492924, viewGroup, false));
        }
        if (i == 2) {
            return new lg3(layoutInflater.inflate(2131492925, viewGroup, false));
        }
        if (i == 3) {
            return new ng3(this, layoutInflater.inflate(2131492927, viewGroup, false));
        }
        if (i == 4) {
            return new jg3(this, layoutInflater.inflate(2131492923, viewGroup, false));
        }
        le6.d();
        return null;
    }

    @Override // androidx.recyclerview.widget.i
    public final void onViewRecycled(RecyclerView.ViewHolder qVar) {
        super.onViewRecycled(qVar);
        this.p.G.values().remove(qVar);
    }

    public final void updateItems() {
        ArrayList arrayList = this.a;
        arrayList.clear();
        qg3 qg3Var = this.p;
        ArrayList arrayList2 = qg3Var.r;
        Context context = qg3Var.t;
        ArrayList arrayList3 = qg3Var.p;
        this.h = new mg3(qg3Var.l, 1);
        ArrayList arrayList4 = qg3Var.n;
        boolean z = false;
        if (arrayList4.isEmpty()) {
            arrayList.add(new mg3(qg3Var.l, 3));
        } else {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new mg3((ch3) obj, 3));
            }
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                ch3 ch3Var = (ch3) obj2;
                if (!arrayList4.contains(ch3Var)) {
                    if (!z2) {
                        qg3Var.l.getClass();
                        tg3 a = ch3.a();
                        String j = a != null ? a.j() : null;
                        if (TextUtils.isEmpty(j)) {
                            j = context.getString(2131689660);
                        }
                        arrayList.add(new mg3(j, 2));
                        z2 = true;
                    }
                    arrayList.add(new mg3(ch3Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                ch3 ch3Var2 = (ch3) obj3;
                ch3 ch3Var3 = qg3Var.l;
                if (ch3Var3 != ch3Var2) {
                    if (!z) {
                        ch3Var3.getClass();
                        tg3 a2 = ch3.a();
                        String k = a2 != null ? a2.k() : null;
                        if (TextUtils.isEmpty(k)) {
                            k = context.getString(2131689661);
                        }
                        arrayList.add(new mg3(k, 2));
                        z = true;
                    }
                    arrayList.add(new mg3(ch3Var2, 4));
                }
            }
        }
        c();
    }
}
