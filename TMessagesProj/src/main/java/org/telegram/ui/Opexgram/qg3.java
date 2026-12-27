package org.telegram.ui.Opexgram;

import androidx.mediarouter.app.og3;
import androidx.recyclerview.widget.LinearLayoutManager;
import android.support.v4.media.session.MediaSessionCompat.Token;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.SystemClock;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.a;
import android.text.TextUtils;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public final class qg3 extends zf {
    public static final /* synthetic */ int e0 = 0;
    public og3 E;
    public pg3 F;
    public HashMap G;
    public ch3 H;
    public HashMap I;
    public boolean J;
    public boolean K;
    public boolean L;
    public ImageButton M;
    public Button N;
    public ImageView O;
    public View P;
    public ImageView Q;
    public TextView R;
    public TextView S;
    public String T;
    public pr1 U;
    public final rf3 V;
    public MediaDescriptionCompat W;
    public hg3 X;
    public Bitmap Y;
    public Uri Z;
    public boolean a0;
    public Bitmap b0;
    public int c0;
    public final boolean d0;
    public final eh3 e;
    public final ff3 f;
    public wg3 h;
    public ch3 l;
    public final ArrayList n;
    public final ArrayList p;
    public final ArrayList r;
    public final ArrayList s;
    public final Context t;
    public boolean v;
    public boolean w;
    public long x;
    public final bl y;
    public RecyclerView z;

    static {
        Log.isLoggable("MediaRouteCtrlDialog", 3);
    }

    private static int resolveThemeStyle(ContextThemeWrapper context) {
        int style = pv8.g(context, 2130968876);
        return style == 0 ? pv8.e(context) : style;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public qg3(Context context) {
        this(pv8.a(context, false));
    }

    private qg3(ContextThemeWrapper context) {
        super(context, resolveThemeStyle(context));
        this.h = wg3.c;
        this.n = new ArrayList();
        this.p = new ArrayList();
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.y = new bl((Object) this, (byte) 6);
        Context context2 = getContext();
        this.t = context2;
        this.e = eh3.d(context2);
        this.d0 = eh3.g();
        this.f = new ff3(this, (byte) 3);
        this.l = eh3.f();
        this.V = new rf3(this, (byte) 1);
        g(eh3.e());
    }

    public final void e(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            ch3 ch3Var = (ch3) list.get(size);
            if (ch3Var.d() || !ch3Var.g || !ch3Var.h(this.h) || this.l == ch3Var) {
                list.remove(size);
            }
        }
    }

    public final void f() {
        Bitmap bitmap;
        Uri uri;
        Uri uri2;
        Bitmap bitmap2;
        MediaDescriptionCompat mediaDescriptionCompat = this.W;
        if (mediaDescriptionCompat == null) {
            uri = null;
            bitmap = null;
        } else {
            bitmap = mediaDescriptionCompat.e;
            uri = mediaDescriptionCompat.f;
        }
        hg3 hg3Var = this.X;
        if (hg3Var == null) {
            bitmap2 = this.Y;
            uri2 = this.Z;
        } else {
            Bitmap bitmap3 = hg3Var.a;
            uri2 = hg3Var.b;
            bitmap2 = bitmap3;
        }
        if (bitmap2 != bitmap || (bitmap2 == null && !Objects.equals(uri2, uri))) {
            hg3 hg3Var2 = this.X;
            if (hg3Var2 != null) {
                hg3Var2.cancel(true);
            }
            hg3 hg3Var3 = new hg3(this);
            this.X = hg3Var3;
            hg3Var3.execute(new Void[0]);
        }
    }

    public final void g(MediaSessionCompat.Token mediaSessionCompat$Token) {
        MediaMetadataCompat mediaMetadataCompat;
        pr1 pr1Var = this.U;
        rf3 rf3Var = this.V;
        if (pr1Var != null) {
            pr1Var.O(rf3Var);
            this.U = null;
        }
        if (mediaSessionCompat$Token == null || !this.w) {
            return;
        }
        pr1 pr1Var2 = new pr1(this.t, mediaSessionCompat$Token);
        this.U = pr1Var2;
        pr1Var2.N(rf3Var);
        MediaMetadata metadata = ((a) this.U.b).a.getMetadata();
        if (metadata != null) {
            qi qiVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            mediaMetadataCompat = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            mediaMetadataCompat.b = metadata;
        } else {
            mediaMetadataCompat = null;
        }
        this.W = mediaMetadataCompat != null ? mediaMetadataCompat.a() : null;
        f();
        j();
    }

    public final void h(wg3 wg3Var) {
        if (wg3Var == null) {
            bq2.j("selector must not be null");
            return;
        }
        if (this.h.equals(wg3Var)) {
            return;
        }
        this.h = wg3Var;
        if (this.w) {
            eh3 eh3Var = this.e;
            ff3 ff3Var = this.f;
            eh3Var.h(ff3Var);
            eh3Var.a(wg3Var, ff3Var, 1);
            k();
        }
    }

    public final void i() {
        Context context = this.t;
        getWindow().setLayout(!context.getResources().getBoolean(2131034115) ? -1 : kv8.a(context), context.getResources().getBoolean(2131034115) ? -2 : -1);
        this.Y = null;
        this.Z = null;
        f();
        j();
        l();
    }

    public final void j() {
        Bitmap bitmap;
        if ((this.H != null || this.J) ? true : !this.v) {
            this.L = true;
            return;
        }
        this.L = false;
        if (!this.l.g() || this.l.d()) {
            dismiss();
        }
        if (!this.a0 || (((bitmap = this.b0) != null && bitmap.isRecycled()) || this.b0 == null)) {
            Bitmap bitmap2 = this.b0;
            if (bitmap2 != null && bitmap2.isRecycled()) {
                Log.w("MediaRouteCtrlDialog", "Can't set artwork image with recycled bitmap: " + this.b0);
            }
            this.Q.setVisibility(8);
            this.P.setVisibility(8);
            this.O.setImageBitmap(null);
        } else {
            this.Q.setVisibility(0);
            this.Q.setImageBitmap(this.b0);
            this.Q.setBackgroundColor(this.c0);
            this.P.setVisibility(0);
            Bitmap bitmap3 = this.b0;
            RenderScript create = RenderScript.create(this.t);
            Allocation createFromBitmap = Allocation.createFromBitmap(create, bitmap3);
            Allocation createTyped = Allocation.createTyped(create, createFromBitmap.getType());
            ScriptIntrinsicBlur create2 = ScriptIntrinsicBlur.create(create, Element.U8_4(create));
            create2.setRadius(10.0f);
            create2.setInput(createFromBitmap);
            create2.forEach(createTyped);
            Bitmap copy = bitmap3.copy(bitmap3.getConfig(), true);
            createTyped.copyTo(copy);
            createFromBitmap.destroy();
            createTyped.destroy();
            create2.destroy();
            create.destroy();
            this.O.setImageBitmap(copy);
        }
        this.a0 = false;
        this.b0 = null;
        this.c0 = 0;
        MediaDescriptionCompat mediaDescriptionCompat = this.W;
        CharSequence charSequence = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.b;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        MediaDescriptionCompat mediaDescriptionCompat2 = this.W;
        CharSequence charSequence2 = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.c : null;
        boolean isEmpty2 = TextUtils.isEmpty(charSequence2);
        TextView textView = this.R;
        if (isEmpty) {
            textView.setText(this.T);
        } else {
            textView.setText(charSequence);
        }
        TextView textView2 = this.S;
        if (isEmpty2) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(charSequence2);
            this.S.setVisibility(0);
        }
    }

    public final void k() {
        ArrayList arrayList = this.n;
        arrayList.clear();
        ArrayList arrayList2 = this.p;
        arrayList2.clear();
        ArrayList arrayList3 = this.r;
        arrayList3.clear();
        arrayList.addAll(Collections.unmodifiableList(this.l.v));
        bh3 bh3Var = this.l.a;
        eh3.b();
        for (Object obj : Collections.unmodifiableList(bh3Var.b)) {
            ch3 ch3Var = (ch3) obj;
            j53 b = this.l.b(ch3Var);
            if (b != null) {
                sg3 sg3Var = (sg3) b.b;
                if (sg3Var != null && sg3Var.d) {
                    arrayList2.add(ch3Var);
                }
                if (sg3Var != null && sg3Var.e) {
                    arrayList3.add(ch3Var);
                }
            }
        }
        e(arrayList2);
        e(arrayList3);
        hf3 hf3Var = hf3.d;
        Collections.sort(arrayList, hf3Var);
        Collections.sort(arrayList2, hf3Var);
        Collections.sort(arrayList3, hf3Var);
        this.E.updateItems();
    }

    public final void l() {
        if (this.w) {
            if (SystemClock.uptimeMillis() - this.x < 300) {
                bl blVar = this.y;
                blVar.removeMessages(1);
                blVar.sendEmptyMessageAtTime(1, this.x + 300);
                return;
            }
            if ((this.H != null || this.J) ? true : !this.v) {
                this.K = true;
                return;
            }
            this.K = false;
            if (!this.l.g() || this.l.d()) {
                dismiss();
            }
            this.x = SystemClock.uptimeMillis();
            this.E.c();
        }
    }

    public final void m() {
        if (this.K) {
            l();
        }
        if (this.L) {
            j();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.w = true;
        this.e.a(this.h, this.f, 1);
        k();
        g(eh3.e());
    }

    @Override // zf, hy0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(2131492922);
        View decorView = getWindow().getDecorView();
        Context context = this.t;
        decorView.setBackgroundColor(context.getColor(pv8.h(context) ? 2131099761 : 2131099760));
        ImageButton imageButton = (ImageButton) findViewById(2131296520);
        this.M = imageButton;
        imageButton.setColorFilter(-1);
        this.M.setOnClickListener(new gg3(this, (byte) 0));
        Button button = (Button) findViewById(2131296536);
        this.N = button;
        button.setTextColor(-1);
        this.N.setOnClickListener(new gg3(this, (byte) 1));
        this.E = new og3(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(2131296526);
        this.z = recyclerView;
        recyclerView.setAdapter(this.E);
        this.z.setLayoutManager(new LinearLayoutManager(this.z.getContext()));
        this.F = new pg3(this);
        this.G = new HashMap();
        this.I = new HashMap();
        this.O = (ImageView) findViewById(2131296528);
        this.P = findViewById(2131296529);
        this.Q = (ImageView) findViewById(2131296527);
        TextView textView = (TextView) findViewById(2131296531);
        this.R = textView;
        textView.setTextColor(-1);
        TextView textView2 = (TextView) findViewById(2131296530);
        this.S = textView2;
        textView2.setTextColor(-1);
        this.T = context.getResources().getString(2131689634);
        this.v = true;
        i();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.w = false;
        this.e.h(this.f);
        this.y.removeCallbacksAndMessages(null);
        g(null);
    }
}
