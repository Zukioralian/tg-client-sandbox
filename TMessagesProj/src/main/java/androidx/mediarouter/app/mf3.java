package androidx.mediarouter.app;

import org.telegram.ui.Opexgram.ch3;
import org.telegram.ui.Opexgram.of3;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.mediarouter.app.OverlayListView;
import java.util.Collections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public final class mf3 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ uf3 b;

    public mf3(uf3 uf3Var, boolean z) {
        this.b = uf3Var;
        this.a = z;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i;
        HashMap hashMap;
        HashMap hashMap2;
        Bitmap bitmap;
        uf3 uf3Var = this.b;
        uf3Var.E.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        if (uf3Var.q0) {
            uf3Var.r0 = true;
            return;
        }
        ch3 ch3Var = uf3Var.l;
        int i2 = uf3Var.L.getLayoutParams().height;
        uf3.m(-1, uf3Var.L);
        uf3Var.s(uf3Var.g());
        View decorView = uf3Var.getWindow().getDecorView();
        decorView.measure(View.MeasureSpec.makeMeasureSpec(uf3Var.getWindow().getAttributes().width, 1073741824), 0);
        uf3.m(i2, uf3Var.L);
        if (!(uf3Var.F.getDrawable() instanceof BitmapDrawable) || (bitmap = ((BitmapDrawable) uf3Var.F.getDrawable()).getBitmap()) == null) {
            i = 0;
        } else {
            i = uf3Var.j(bitmap.getWidth(), bitmap.getHeight());
            uf3Var.F.setScaleType(bitmap.getWidth() >= bitmap.getHeight() ? ImageView.ScaleType.FIT_XY : ImageView.ScaleType.FIT_CENTER);
        }
        int k = uf3Var.k(uf3Var.g());
        int size = uf3Var.R.size();
        int size2 = uf3Var.l() ? Collections.unmodifiableList(ch3Var.v).size() * uf3Var.Z : 0;
        if (size > 0) {
            size2 += uf3Var.b0;
        }
        int min = Math.min(size2, uf3Var.a0);
        if (!uf3Var.p0) {
            min = 0;
        }
        int max = Math.max(i, min) + k;
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int height = rect.height() - (uf3Var.z.getMeasuredHeight() - uf3Var.E.getMeasuredHeight());
        if (i <= 0 || max > height) {
            if (uf3Var.L.getMeasuredHeight() + uf3Var.P.getLayoutParams().height >= uf3Var.E.getMeasuredHeight()) {
                uf3Var.F.setVisibility(8);
            }
            max = min + k;
            i = 0;
        } else {
            uf3Var.F.setVisibility(0);
            uf3.m(i, uf3Var.F);
        }
        if (!uf3Var.g() || max > height) {
            uf3Var.M.setVisibility(8);
        } else {
            uf3Var.M.setVisibility(0);
        }
        uf3Var.s(uf3Var.M.getVisibility() == 0);
        int k2 = uf3Var.k(uf3Var.M.getVisibility() == 0);
        int max2 = Math.max(i, min) + k2;
        if (max2 > height) {
            min -= max2 - height;
        } else {
            height = max2;
        }
        uf3Var.L.clearAnimation();
        uf3Var.P.clearAnimation();
        uf3Var.E.clearAnimation();
        LinearLayout linearLayout = uf3Var.L;
        boolean z = this.a;
        if (z) {
            uf3Var.f(k2, linearLayout);
            uf3Var.f(min, uf3Var.P);
            uf3Var.f(height, uf3Var.E);
        } else {
            uf3.m(k2, linearLayout);
            uf3.m(min, uf3Var.P);
            uf3.m(height, uf3Var.E);
        }
        uf3.m(rect.height(), uf3Var.y);
        List unmodifiableList = Collections.unmodifiableList(ch3Var.v);
        boolean isEmpty = unmodifiableList.isEmpty();
        ArrayList arrayList = uf3Var.R;
        if (isEmpty) {
            arrayList.clear();
            uf3Var.Q.notifyDataSetChanged();
            return;
        }
        if (new HashSet(arrayList).equals(new HashSet(unmodifiableList))) {
            uf3Var.Q.notifyDataSetChanged();
            return;
        }
        if (z) {
            OverlayListView overlayListView = uf3Var.P;
            tf3 tf3Var = uf3Var.Q;
            hashMap = new HashMap();
            int firstVisiblePosition = overlayListView.getFirstVisiblePosition();
            for (int i3 = 0; i3 < overlayListView.getChildCount(); i3++) {
                Object item = tf3Var.getItem(firstVisiblePosition + i3);
                View childAt = overlayListView.getChildAt(i3);
                hashMap.put(item, new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()));
            }
        } else {
            hashMap = null;
        }
        if (z) {
            Context context = uf3Var.n;
            OverlayListView overlayListView2 = uf3Var.P;
            tf3 tf3Var2 = uf3Var.Q;
            hashMap2 = new HashMap();
            int firstVisiblePosition2 = overlayListView2.getFirstVisiblePosition();
            for (int i4 = 0; i4 < overlayListView2.getChildCount(); i4++) {
                Object item2 = tf3Var2.getItem(firstVisiblePosition2 + i4);
                View childAt2 = overlayListView2.getChildAt(i4);
                Bitmap createBitmap = Bitmap.createBitmap(childAt2.getWidth(), childAt2.getHeight(), Bitmap.Config.ARGB_8888);
                childAt2.draw(new Canvas(createBitmap));
                hashMap2.put(item2, new BitmapDrawable(context.getResources(), createBitmap));
            }
        } else {
            hashMap2 = null;
        }
        ArrayList arrayList2 = uf3Var.R;
        HashSet hashSet = new HashSet(unmodifiableList);
        hashSet.removeAll(arrayList2);
        uf3Var.S = hashSet;
        HashSet hashSet2 = new HashSet(uf3Var.R);
        hashSet2.removeAll(unmodifiableList);
        uf3Var.T = hashSet2;
        uf3Var.R.addAll(0, uf3Var.S);
        uf3Var.R.removeAll(uf3Var.T);
        uf3Var.Q.notifyDataSetChanged();
        if (z && uf3Var.p0) {
            if (uf3Var.T.size() + uf3Var.S.size() > 0) {
                uf3Var.P.setEnabled(false);
                uf3Var.P.requestLayout();
                uf3Var.q0 = true;
                uf3Var.P.getViewTreeObserver().addOnGlobalLayoutListener(new of3(uf3Var, hashMap, hashMap2));
                return;
            }
        }
        uf3Var.S = null;
        uf3Var.T = null;
    }
}
