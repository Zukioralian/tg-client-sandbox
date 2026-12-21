package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import java.io.IOException;
import java.util.ArrayList;

public final class gf3 extends ArrayAdapter implements AdapterView.OnItemClickListener {
    public final LayoutInflater a;
    public final Drawable b;
    public final Drawable c;
    public final Drawable d;
    public final Drawable e;

    public gf3(Context context, ArrayList arrayList) {
        super(context, 0, arrayList);
        this.a = LayoutInflater.from(context);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{2130968868, 2130968877, 2130968874, 2130968873});
        this.b = ev7.a(context, obtainStyledAttributes.getResourceId(0, 0));
        this.c = ev7.a(context, obtainStyledAttributes.getResourceId(1, 0));
        this.d = ev7.a(context, obtainStyledAttributes.getResourceId(2, 0));
        this.e = ev7.a(context, obtainStyledAttributes.getResourceId(3, 0));
        obtainStyledAttributes.recycle();
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean areAllItemsEnabled() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0079, code lost:

        if (r0 != null) goto L31;
     */
    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View getView(int i, View view, ViewGroup viewGroup) {
        Drawable createFromStream;
        if (view == null) {
            view = this.a.inflate(2131492929, viewGroup, false);
        }
        ch3 ch3Var = (ch3) getItem(i);
        TextView textView = (TextView) view.findViewById(2131296544);
        TextView textView2 = (TextView) view.findViewById(2131296542);
        textView.setText(ch3Var.d);
        String str = ch3Var.e;
        int i2 = ch3Var.i;
        if ((i2 == 2 || i2 == 1) && !TextUtils.isEmpty(str)) {
            textView.setGravity(80);
            textView2.setVisibility(0);
            textView2.setText(str);
        } else {
            textView.setGravity(16);
            textView2.setVisibility(8);
            textView2.setText("");
        }
        view.setEnabled(ch3Var.g);
        ImageView imageView = (ImageView) view.findViewById(2131296543);
        if (imageView != null) {
            Uri uri = ch3Var.f;
            if (uri != null) {
                try {
                    createFromStream = Drawable.createFromStream(getContext().getContentResolver().openInputStream(uri), null);
                } catch (IOException e) {
                    Log.w("MediaRouteChooserDialog", "Failed to load " + uri, e);
                }
            }
            int i3 = ch3Var.n;
            createFromStream = i3 != 1 ? i3 != 2 ? ch3Var.e() ? this.e : this.b : this.d : this.c;
            imageView.setImageDrawable(createFromStream);
        }
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean isEnabled(int i) {
        return ((ch3) getItem(i)).g;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        ch3 ch3Var = (ch3) getItem(i);
        ImageView imageView = (ImageView) view.findViewById(2131296543);
        ProgressBar progressBar = (ProgressBar) view.findViewById(2131296545);
        if (imageView != null && progressBar != null) {
            imageView.setVisibility(8);
            progressBar.setVisibility(0);
        }
        ch3Var.l();
    }
}
