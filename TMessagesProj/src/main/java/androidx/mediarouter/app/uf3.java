package androidx.mediarouter.app;






import org.telegram.ui.Opexgram.pv8;
import org.telegram.ui.Opexgram.cw0;
import org.telegram.ui.Opexgram.wg3;
import org.telegram.ui.Opexgram.x93;
import org.telegram.ui.Opexgram.kv8;
import org.telegram.ui.Opexgram.ch3;
import org.telegram.ui.Opexgram.cn2;
import org.telegram.ui.Opexgram.eh3;
import org.telegram.ui.Opexgram.ff3;
import org.telegram.ui.Opexgram.fq4;
import org.telegram.ui.Opexgram.j8;
import org.telegram.ui.Opexgram.lf3;
import org.telegram.ui.Opexgram.nf3;
import org.telegram.ui.Opexgram.pf3;
import org.telegram.ui.Opexgram.pr1;
import org.telegram.ui.Opexgram.qf3;
import org.telegram.ui.Opexgram.qi;
import org.telegram.ui.Opexgram.rf3;
import org.telegram.ui.Opexgram.sf3;
import android.support.v4.media.session.MediaSessionCompat.Token;
import java.util.Collections;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.media.MediaMetadata;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v4.media.session.a;
import android.text.TextUtils;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.mediarouter.app.MediaRouteExpandCollapseButton;
import androidx.mediarouter.app.MediaRouteVolumeSlider;
import androidx.mediarouter.app.OverlayListView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public final class uf3 extends j8 {
    public static final short A0;
    public FrameLayout E;
    public ImageView F;
    public TextView G;
    public TextView H;
    public TextView I;
    public final boolean J;
    public final boolean K;
    public LinearLayout L;
    public RelativeLayout M;
    public LinearLayout N;
    public View O;
    public OverlayListView P;
    public tf3 Q;
    public ArrayList R;
    public HashSet S;
    public HashSet T;
    public HashSet U;
    public SeekBar V;
    public sf3 W;
    public ch3 X;
    public int Y;
    public int Z;
    public int a0;
    public final int b0;
    public HashMap c0;
    public pr1 d0;
    public final rf3 e0;
    public final eh3 f;
    public PlaybackStateCompat f0;
    public MediaDescriptionCompat g0;
    public final ff3 h;
    public qf3 h0;
    public Bitmap i0;
    public Uri j0;
    public boolean k0;
    public final ch3 l;
    public Bitmap l0;
    public int m0;
    public final Context n;
    public boolean n0;
    public boolean o0;
    public boolean p;
    public boolean p0;
    public boolean q0;
    public boolean r;
    public boolean r0;
    public int s;
    public int s0;
    public Button t;
    public int t0;
    public int u0;
    public Button v;
    public Interpolator v0;
    public ImageButton w;
    public final Interpolator w0;
    public MediaRouteExpandCollapseButton x;
    public final Interpolator x0;
    public FrameLayout y;
    public final AccessibilityManager y0;
    public LinearLayout z;
    public final cn2 z0;

    static {
        Log.isLoggable("MediaRouteCtrlDialog", 3);
        A0 = (short) 30000;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public uf3(Context context) {
        this(pv8.a(context, true));
    }

    private uf3(ContextThemeWrapper a) {
        super(a, pv8.g(a, 2130968876) == 0 ? pv8.e(a) : pv8.g(a, 2130968876));
        byte b = 1;
        this.J = true;
        this.z0 = new cn2(this, (byte) 14);
        Context context2 = getContext();
        this.n = context2;
        this.e0 = new rf3(this, (byte) 0);
        this.f = eh3.d(context2);
        this.K = eh3.g();
        this.h = new ff3(this, b);
        this.l = eh3.f();
        n(eh3.e());
        this.b0 = context2.getResources().getDimensionPixelSize(2131165332);
        this.y0 = (AccessibilityManager) context2.getSystemService("accessibility");
        this.w0 = AnimationUtils.loadInterpolator(a, 2131427339);
        this.x0 = AnimationUtils.loadInterpolator(a, 2131427338);
    }

    public static void m(int i, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = i;
        view.setLayoutParams(layoutParams);
    }

    public final void f(int i, View view) {
        nf3 nf3Var = new nf3(view.getLayoutParams().height, i, view, (byte) 0);
        nf3Var.setDuration(this.s0);
        nf3Var.setInterpolator(this.v0);
        view.startAnimation(nf3Var);
    }

    public final boolean g() {
        return (this.g0 == null && this.f0 == null) ? false : true;
    }

    public final void h(boolean z) {
        OverlayListView overlayListView;
        HashSet hashSet;
        int firstVisiblePosition = this.P.getFirstVisiblePosition();
        int i = 0;
        while (true) {
            int childCount = this.P.getChildCount();
            overlayListView = this.P;
            if (i >= childCount) {
                break;
            }
            View childAt = overlayListView.getChildAt(i);
            ch3 ch3Var = (ch3) this.Q.getItem(firstVisiblePosition + i);
            if (!z || (hashSet = this.S) == null || !hashSet.contains(ch3Var)) {
                ((LinearLayout) childAt.findViewById(2131296735)).setVisibility(0);
                AnimationSet animationSet = new AnimationSet(true);
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 1.0f);
                alphaAnimation.setDuration(0L);
                animationSet.addAnimation(alphaAnimation);
                new TranslateAnimation(0.0f, 0.0f, 0.0f, 0.0f).setDuration(0L);
                animationSet.setFillAfter(true);
                animationSet.setFillEnabled(true);
                childAt.clearAnimation();
                childAt.startAnimation(animationSet);
            }
            i++;
        }
        ArrayList arrayList = overlayListView.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            fq4 fq4Var = (fq4) obj;
            fq4Var.j = true;
            fq4Var.k = true;
            pr1 pr1Var = fq4Var.l;
            if (pr1Var != null) {
                uf3 uf3Var = (uf3) pr1Var.c;
                uf3Var.U.remove((ch3) pr1Var.b);
                uf3Var.Q.notifyDataSetChanged();
            }
        }
        if (z) {
            return;
        }
        i(false);
    }

    public final void i(boolean z) {
        this.S = null;
        this.T = null;
        this.q0 = false;
        if (this.r0) {
            this.r0 = false;
            r(z);
        }
        this.P.setEnabled(true);
    }

    public final int j(int i, int i2) {
        float f = this.s;
        return (int) (i >= i2 ? ((f * i2) / i) + 0.5f : x93.c(f, 9.0f, 16.0f, 0.5f));
    }

    public final int k(boolean z) {
        if (!z && this.N.getVisibility() != 0) {
            return 0;
        }
        int paddingBottom = this.L.getPaddingBottom() + this.L.getPaddingTop();
        if (z) {
            paddingBottom += this.M.getMeasuredHeight();
        }
        if (this.N.getVisibility() == 0) {
            paddingBottom += this.N.getMeasuredHeight();
        }
        return (z && this.N.getVisibility() == 0) ? this.O.getMeasuredHeight() + paddingBottom : paddingBottom;
    }

    public final boolean l() {
        ch3 ch3Var = this.l;
        return ch3Var.e() && Collections.unmodifiableList(ch3Var.v).size() > 1;
    }

    public final void n(MediaSessionCompat.Token mediaSessionCompat$Token) {
        MediaMetadataCompat mediaMetadataCompat;
        PlaybackStateCompat g = null;
        pr1 pr1Var = this.d0;
        rf3 rf3Var = this.e0;
        if (pr1Var != null) {
            pr1Var.O(rf3Var);
            this.d0 = null;
        }
        if (mediaSessionCompat$Token == null || !this.r) {
            return;
        }
        pr1 pr1Var2 = new pr1(this.n, mediaSessionCompat$Token);
        this.d0 = pr1Var2;
        pr1Var2.N(rf3Var);
        MediaMetadata metadata = ((a) this.d0.b).a.getMetadata();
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
        this.g0 = mediaMetadataCompat == null ? null : mediaMetadataCompat.a();
        a aVar = (a) this.d0.b;
        MediaSessionCompat.Token mediaSessionCompat$Token2 = aVar.e;
        if (mediaSessionCompat$Token2.a() != null) {
            try {
                if (false) org.telegram.ui.Opexgram.OpexgramThrow.declare(RemoteException.class);
                g = mediaSessionCompat$Token2.a().g();
            } catch (RemoteException e) {
                Log.e("MediaControllerCompat", "Dead object in getPlaybackState.", e);
            }
            this.f0 = g;
            p();
            o(false);
        }
        PlaybackState playbackState = aVar.a.getPlaybackState();
        g = playbackState != null ? PlaybackStateCompat.a(playbackState) : null;
        this.f0 = g;
        p();
        o(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(boolean z) {
        boolean z2 = false;
        boolean z3;
        PlaybackStateCompat playbackStateCompat;
        int i;
        int i2;
        boolean z4 = true;
        if (this.X != null) {
            this.n0 = true;
            this.o0 |= z;
            return;
        }
        this.n0 = false;
        this.o0 = false;
        ch3 ch3Var = this.l;
        if (!ch3Var.g() || ch3Var.d()) {
            dismiss();
            return;
        }
        if (this.p) {
            this.I.setText(ch3Var.d);
            this.t.setVisibility(ch3Var.j ? 0 : 8);
            if (this.k0) {
                Bitmap bitmap = this.l0;
                if (bitmap == null || !bitmap.isRecycled()) {
                    this.F.setImageBitmap(this.l0);
                    this.F.setBackgroundColor(this.m0);
                } else {
                    Log.w("MediaRouteCtrlDialog", "Can't set artwork image with recycled bitmap: " + this.l0);
                }
                this.k0 = false;
                this.l0 = null;
                this.m0 = 0;
            }
            boolean z5 = this.K;
            if (z5 || !l()) {
                if ((!this.p0 || z5) && this.J) {
                    if (((!ch3Var.e() || eh3.g()) ? ch3Var.o : 0) == 1) {
                        if (this.N.getVisibility() == 8) {
                            this.N.setVisibility(0);
                            this.V.setMax(ch3Var.q);
                            this.V.setProgress(ch3Var.p);
                            this.x.setVisibility(l() ? 0 : 8);
                        }
                    }
                }
                this.N.setVisibility(8);
            } else {
                this.N.setVisibility(8);
                this.p0 = true;
                this.P.setVisibility(0);
                this.v0 = this.p0 ? this.w0 : this.x0;
                r(false);
            }
            if (g()) {
                MediaDescriptionCompat mediaDescriptionCompat = this.g0;
                CharSequence charSequence = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.b;
                boolean isEmpty = TextUtils.isEmpty(charSequence);
                MediaDescriptionCompat mediaDescriptionCompat2 = this.g0;
                CharSequence charSequence2 = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.c : null;
                boolean isEmpty2 = TextUtils.isEmpty(charSequence2);
                if (ch3Var.r != -1) {
                    this.G.setText(2131689647);
                } else {
                    PlaybackStateCompat playbackStateCompat2 = this.f0;
                    if (playbackStateCompat2 == null || playbackStateCompat2.a == 0) {
                        this.G.setText(2131689653);
                    } else {
                        if (!isEmpty) {
                            this.G.setText(charSequence);
                            z2 = true;
                        } else if (isEmpty2) {
                            this.G.setText(2131689652);
                        } else {
                            z2 = false;
                        }
                        if (isEmpty2) {
                            z3 = false;
                        } else {
                            this.H.setText(charSequence2);
                            z3 = true;
                        }
                        this.G.setVisibility(!z2 ? 0 : 8);
                        this.H.setVisibility(!z3 ? 0 : 8);
                        playbackStateCompat = this.f0;
                        if (playbackStateCompat != null) {
                            int i3 = playbackStateCompat.a;
                            boolean z6 = i3 == 6 || i3 == 3;
                            Context context = this.w.getContext();
                            PlaybackStateCompat playbackStateCompat3 = this.f0;
                            if (z6) {
                                long j = playbackStateCompat3.e;
                                if ((514 & j) != 0) {
                                    i = 2130968871;
                                    i2 = 2131689654;
                                } else {
                                    if ((j & 1) != 0) {
                                        i = 2130968875;
                                        i2 = 2131689656;
                                    }
                                    z4 = false;
                                    i = 0;
                                    i2 = 0;
                                }
                                this.w.setVisibility(z4 ? 0 : 8);
                                if (z4) {
                                    this.w.setImageResource(pv8.g(context, i));
                                    this.w.setContentDescription(context.getResources().getText(i2));
                                }
                            } else {
                                if ((playbackStateCompat3.e & 516) != 0) {
                                    i = 2130968872;
                                    i2 = 2131689655;
                                    this.w.setVisibility(z4 ? 0 : 8);
                                    if (z4) {
                                    }
                                }
                                z4 = false;
                                i = 0;
                                i2 = 0;
                                this.w.setVisibility(z4 ? 0 : 8);
                                if (z4) {
                                }
                            }
                        }
                    }
                }
                z3 = false;
                z2 = true;
                this.G.setVisibility(!z2 ? 0 : 8);
                this.H.setVisibility(!z3 ? 0 : 8);
                playbackStateCompat = this.f0;
                if (playbackStateCompat != null) {
                }
            }
            r(z);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r = true;
        this.f.a(wg3.c, this.h, 2);
        n(eh3.e());
    }

    @Override // j8, zf, hy0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        setContentView(2131492930);
        findViewById(android.R.id.button3).setVisibility(8);
        pf3 pf3Var = new pf3(this, (byte) 0);
        FrameLayout frameLayout = (FrameLayout) findViewById(2131296562);
        this.y = frameLayout;
        frameLayout.setOnClickListener(new pf3(this, (byte) 1));
        LinearLayout linearLayout = (LinearLayout) findViewById(2131296561);
        this.z = linearLayout;
        linearLayout.setOnClickListener(new lf3());
        Context context = this.n;
        int f = pv8.f(context, 2130968731);
        if (cw0.g(f, pv8.f(context, android.R.attr.colorBackground)) < 3.0d) {
            f = pv8.f(context, 2130968724);
        }
        Button button = (Button) findViewById(android.R.id.button2);
        this.t = button;
        button.setText(2131689650);
        this.t.setTextColor(f);
        this.t.setOnClickListener(pf3Var);
        Button button2 = (Button) findViewById(android.R.id.button1);
        this.v = button2;
        button2.setText(2131689657);
        this.v.setTextColor(f);
        this.v.setOnClickListener(pf3Var);
        this.I = (TextView) findViewById(2131296566);
        ((ImageButton) findViewById(2131296553)).setOnClickListener(pf3Var);
        this.E = (FrameLayout) findViewById(2131296560);
        pf3 pf3Var2 = new pf3(this, (byte) 2);
        ImageView imageView = (ImageView) findViewById(2131296518);
        this.F = imageView;
        imageView.setOnClickListener(pf3Var2);
        findViewById(2131296558).setOnClickListener(pf3Var2);
        this.L = (LinearLayout) findViewById(2131296565);
        this.O = findViewById(2131296554);
        this.M = (RelativeLayout) findViewById(2131296573);
        this.G = (TextView) findViewById(2131296557);
        this.H = (TextView) findViewById(2131296556);
        ImageButton imageButton = (ImageButton) findViewById(2131296555);
        this.w = imageButton;
        imageButton.setOnClickListener(pf3Var);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(2131296575);
        this.N = linearLayout2;
        linearLayout2.setVisibility(8);
        SeekBar seekBar = (SeekBar) findViewById(2131296578);
        this.V = seekBar;
        ch3 ch3Var = this.l;
        seekBar.setTag(ch3Var);
        sf3 sf3Var = new sf3(this);
        this.W = sf3Var;
        this.V.setOnSeekBarChangeListener(sf3Var);
        this.P = (OverlayListView) findViewById(2131296576);
        this.R = new ArrayList();
        tf3 tf3Var = new tf3(this, this.P.getContext(), this.R);
        this.Q = tf3Var;
        this.P.setAdapter((ListAdapter) tf3Var);
        this.U = new HashSet();
        LinearLayout linearLayout3 = this.L;
        OverlayListView overlayListView = this.P;
        boolean l = l();
        int f2 = pv8.f(context, 2130968731);
        int f3 = pv8.f(context, 2130968732);
        if (l && pv8.b(context) == -570425344) {
            f3 = f2;
            f2 = -1;
        }
        linearLayout3.setBackgroundColor(f2);
        overlayListView.setBackgroundColor(f3);
        linearLayout3.setTag(Integer.valueOf(f2));
        overlayListView.setTag(Integer.valueOf(f3));
        MediaRouteVolumeSlider mediaRouteVolumeSlider = (MediaRouteVolumeSlider) this.V;
        LinearLayout linearLayout4 = this.L;
        int b = pv8.b(context);
        if (Color.alpha(b) != 255) {
            b = cw0.k(b, ((Integer) linearLayout4.getTag()).intValue());
        }
        mediaRouteVolumeSlider.a(b, b);
        HashMap hashMap = new HashMap();
        this.c0 = hashMap;
        hashMap.put(ch3Var, this.V);
        MediaRouteExpandCollapseButton mediaRouteExpandCollapseButton = (MediaRouteExpandCollapseButton) findViewById(2131296563);
        this.x = mediaRouteExpandCollapseButton;
        mediaRouteExpandCollapseButton.n = new pf3(this, (byte) 3);
        this.v0 = this.p0 ? this.w0 : this.x0;
        this.s0 = context.getResources().getInteger(2131361804);
        this.t0 = context.getResources().getInteger(2131361805);
        this.u0 = context.getResources().getInteger(2131361806);
        this.p = true;
        q();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.f.h(this.h);
        n(null);
        this.r = false;
        super.onDetachedFromWindow();
    }

    @Override // j8, android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 25 && i != 24) {
            return super.onKeyDown(i, keyEvent);
        }
        if (this.K || !this.p0) {
            this.l.k(i == 25 ? -1 : 1);
        }
        return true;
    }

    @Override // j8, android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 25 || i == 24) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    public final void p() {
        Bitmap bitmap;
        Uri uri;
        Uri uri2;
        Bitmap bitmap2;
        MediaDescriptionCompat mediaDescriptionCompat = this.g0;
        if (mediaDescriptionCompat == null) {
            uri = null;
            bitmap = null;
        } else {
            bitmap = mediaDescriptionCompat.e;
            uri = mediaDescriptionCompat.f;
        }
        qf3 qf3Var = this.h0;
        if (qf3Var == null) {
            bitmap2 = this.i0;
            uri2 = this.j0;
        } else {
            Bitmap bitmap3 = qf3Var.a;
            uri2 = qf3Var.b;
            bitmap2 = bitmap3;
        }
        if (bitmap2 == bitmap) {
            if (bitmap2 != null) {
                return;
            }
            if (uri2 != null) {
                if (uri2.equals(uri)) {
                    return;
                }
            } else if (uri == null) {
                return;
            }
        }
        if (!l() || this.K) {
            qf3 qf3Var2 = this.h0;
            if (qf3Var2 != null) {
                qf3Var2.cancel(true);
            }
            qf3 qf3Var3 = new qf3(this);
            this.h0 = qf3Var3;
            qf3Var3.execute((Object[]) new Void[0]);
        }
    }

    public final void q() {
        Context context = this.n;
        int a = kv8.a(context);
        getWindow().setLayout(a, -2);
        View decorView = getWindow().getDecorView();
        this.s = (a - decorView.getPaddingLeft()) - decorView.getPaddingRight();
        Resources resources = context.getResources();
        this.Y = resources.getDimensionPixelSize(2131165330);
        this.Z = resources.getDimensionPixelSize(2131165329);
        this.a0 = resources.getDimensionPixelSize(2131165331);
        this.i0 = null;
        this.j0 = null;
        p();
        o(false);
    }

    public final void r(boolean z) {
        this.E.requestLayout();
        this.E.getViewTreeObserver().addOnGlobalLayoutListener(new mf3(this, z));
    }

    public final void s(boolean z) {
        int i = 0;
        this.O.setVisibility((this.N.getVisibility() == 0 && z) ? 0 : 8);
        LinearLayout linearLayout = this.L;
        if (this.N.getVisibility() == 8 && !z) {
            i = 8;
        }
        linearLayout.setVisibility(i);
    }
}
