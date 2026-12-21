package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.car.app.hardware.info.EnergyProfile;
import java.util.ArrayList;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.R;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.ActionBarMenuItem;
import org.telegram.ui.ActionBar.ActionBarMenuSubItem;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.Bulletin;
import org.telegram.ui.Components.CubicBezierInterpolator;
import org.telegram.ui.Components.LayoutHelper;

public final class m43 extends FrameLayout {
    public static final int[] z = {R.string.OpexgramLyricsTextSizeSmall, R.string.OpexgramLyricsTextSizeDefault, R.string.OpexgramLyricsTextSizeLarge, R.string.OpexgramLyricsTextSizeXLarge, R.string.OpexgramLyricsTextSizeHuge};
    public final Theme.ResourcesProvider a;
    public final ActionBar b;
    public final o43 c;
    public final e43 d;
    public final e43 e;
    public final ActionBarMenuItem f;
    public final ActionBarMenuSubItem[] h;
    public final Paint l;
    public final Paint n;
    public final Matrix p;
    public LinearGradient r;
    public int s;
    public int t;
    public ej4 v;
    public b43 w;
    public boolean x;
    public int y;

    public m43(Context context, Theme.ResourcesProvider resourcesProvider, mn mnVar) {
        super(context);
        this.h = new ActionBarMenuSubItem[5];
        this.l = new Paint();
        this.n = new Paint();
        this.p = new Matrix();
        final byte b = 1;
        this.x = true;
        this.y = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.a = resourcesProvider;
        final byte b2 = 0;
        setWillNotDraw(false);
        o43 o43Var = new o43(context, resourcesProvider);
        this.c = o43Var;
        addView(o43Var, LayoutHelper.createFrame(-1, -1.0f));
        e43 e43Var = new e43(context, resourcesProvider);
        this.d = e43Var;
        e43Var.a(R.drawable.msg_go_down, LocaleController.getString(R.string.OpexgramLyricsJumpToLine));
        e43Var.setOnClickListener(new View.OnClickListener(this) { // from class: h43
            public final /* synthetic */ m43 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                m43 m43Var = this.b;
                switch (b3) {
                    case 0:
                        m43Var.c.p();
                        break;
                    default:
                        o43 o43Var2 = m43Var.c;
                        MessageObject messageObject = o43Var2.H;
                        if (messageObject != null) {
                            o43Var2.setTrack(messageObject);
                            break;
                        }
                        break;
                }
            }
        });
        e43Var.setAlpha(0.0f);
        e43Var.setVisibility(8);
        addView(e43Var, LayoutHelper.createFrame(-2, -2, 81));
        e43 e43Var2 = new e43(context, resourcesProvider);
        this.e = e43Var2;
        e43Var2.a(R.drawable.msg_retry, LocaleController.getString(R.string.OpexgramLyricsRetry));
        e43Var2.setOnClickListener(new View.OnClickListener(this) { // from class: h43
            public final /* synthetic */ m43 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                m43 m43Var = this.b;
                switch (b3) {
                    case 0:
                        m43Var.c.p();
                        break;
                    default:
                        o43 o43Var2 = m43Var.c;
                        MessageObject messageObject = o43Var2.H;
                        if (messageObject != null) {
                            o43Var2.setTrack(messageObject);
                            break;
                        }
                        break;
                }
            }
        });
        e43Var2.setAlpha(0.0f);
        e43Var2.setVisibility(8);
        addView(e43Var2, LayoutHelper.createFrame(-2, -2, 81));
        o43Var.setOnLyricsLoaded(new Utilities.Callback(this) { // from class: i43
            public final /* synthetic */ m43 b;

            {
                this.b = this;
            }

            public final void run(Object obj) {
                byte b3 = b2;
                m43 m43Var = this.b;
                switch (b3) {
                    case 0:
                        m43Var.w = (b43) obj;
                        ActionBar actionBar = m43Var.b;
                        actionBar.setSubtitle(m43Var.a());
                        actionBar.setSubtitleColor(Theme.getColor(Theme.key_player_actionBarSubtitle, m43Var.a));
                        m43Var.f();
                        break;
                    case 1:
                        int intValue = ((Integer) obj).intValue();
                        m43Var.c(m43Var.e, intValue == 3);
                        if (intValue != 1) {
                            m43Var.c(m43Var.d, false);
                            break;
                        }
                        break;
                    default:
                        m43Var.c(m43Var.d, ((Boolean) obj).booleanValue());
                        break;
                }
            }
        });
        o43Var.setOnStateChanged(new Utilities.Callback(this) { // from class: i43
            public final /* synthetic */ m43 b;

            {
                this.b = this;
            }

            public final void run(Object obj) {
                byte b3 = b;
                m43 m43Var = this.b;
                switch (b3) {
                    case 0:
                        m43Var.w = (b43) obj;
                        ActionBar actionBar = m43Var.b;
                        actionBar.setSubtitle(m43Var.a());
                        actionBar.setSubtitleColor(Theme.getColor(Theme.key_player_actionBarSubtitle, m43Var.a));
                        m43Var.f();
                        break;
                    case 1:
                        int intValue = ((Integer) obj).intValue();
                        m43Var.c(m43Var.e, intValue == 3);
                        if (intValue != 1) {
                            m43Var.c(m43Var.d, false);
                            break;
                        }
                        break;
                    default:
                        m43Var.c(m43Var.d, ((Boolean) obj).booleanValue());
                        break;
                }
            }
        });
        final byte b3 = 2;
        o43Var.setOnDetachedChanged(new Utilities.Callback(this) { // from class: i43
            public final /* synthetic */ m43 b;

            {
                this.b = this;
            }

            public final void run(Object obj) {
                byte b32 = b3;
                m43 m43Var = this.b;
                switch (b32) {
                    case 0:
                        m43Var.w = (b43) obj;
                        ActionBar actionBar = m43Var.b;
                        actionBar.setSubtitle(m43Var.a());
                        actionBar.setSubtitleColor(Theme.getColor(Theme.key_player_actionBarSubtitle, m43Var.a));
                        m43Var.f();
                        break;
                    case 1:
                        int intValue = ((Integer) obj).intValue();
                        m43Var.c(m43Var.e, intValue == 3);
                        if (intValue != 1) {
                            m43Var.c(m43Var.d, false);
                            break;
                        }
                        break;
                    default:
                        m43Var.c(m43Var.d, ((Boolean) obj).booleanValue());
                        break;
                }
            }
        });
        o43Var.setOnFontScaleChanged(new m72(this, (byte) 29));
        ActionBar actionBar = new ActionBar(context, resourcesProvider);
        this.b = actionBar;
        actionBar.setBackgroundColor(0);
        actionBar.setOccupyStatusBar(true);
        actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        actionBar.setTitle(LocaleController.getString(R.string.OpexgramLyrics));
        actionBar.setActionBarMenuOnItemClick(new k43(this, mnVar));
        ActionBarMenuItem addItem = actionBar.createMenu().addItem(100, R.drawable.ic_ab_other, resourcesProvider);
        this.f = addItem;
        addItem.setContentDescription(LocaleController.getString(R.string.AccDescrMoreOptions));
        this.f.addSubItem(EnergyProfile.EVCONNECTOR_TYPE_OTHER, R.drawable.msg_copy, LocaleController.getString(R.string.OpexgramLyricsCopy));
        this.f.addSubItem(102, R.drawable.msg_shareout, LocaleController.getString(R.string.OpexgramLyricsShare));
        int i = 0;
        while (i < 5) {
            this.h[i] = this.f.addSubItem(i + 200, i == 0 ? R.drawable.msg_text_outlined : 0, LocaleController.getString(z[i]), true);
            i++;
        }
        h();
        f();
        addView(this.b, LayoutHelper.createFrame(-1, -2.0f));
        d();
    }

    public final String a() {
        b43 b43Var = this.w;
        if (b43Var == null) {
            return null;
        }
        boolean isEmpty = TextUtils.isEmpty(b43Var.d);
        boolean isEmpty2 = TextUtils.isEmpty(this.w.e);
        if (!isEmpty && !isEmpty2) {
            StringBuilder sb = new StringBuilder();
            x93.w(-212100390721064L, this.w.d, sb);
            sb.append(this.w.e);
            return sb.toString();
        }
        if (!isEmpty2) {
            return this.w.e;
        }
        if (isEmpty) {
            return null;
        }
        return this.w.d;
    }

    public final float b() {
        return (-(getMeasuredHeight() - Math.min(this.y, getMeasuredHeight()))) - AndroidUtilities.dp(16.0f);
    }

    public final void c(e43 e43Var, boolean z2) {
        if (z2 == (e43Var.getVisibility() == 0 && e43Var.getTag() != null)) {
            return;
        }
        e43Var.setTag(z2 ? 1 : null);
        e43Var.animate().cancel();
        if (!z2) {
            e43Var.animate().alpha(0.0f).translationY(b() + AndroidUtilities.dp(12.0f)).setDuration(160L).setInterpolator(CubicBezierInterpolator.EASE_OUT).withEndAction(new j43(e43Var, (byte) 0)).start();
            return;
        }
        e43Var.setVisibility(0);
        e43Var.setTranslationY(b() + AndroidUtilities.dp(12.0f));
        e43Var.animate().alpha(1.0f).translationY(b()).setDuration(220L).setInterpolator(CubicBezierInterpolator.EASE_OUT_QUINT).start();
    }

    public final void d() {
        int i = Theme.key_player_actionBarTitle;
        Theme.ResourcesProvider resourcesProvider = this.a;
        int color = Theme.getColor(i, resourcesProvider);
        ActionBar actionBar = this.b;
        actionBar.setItemsColor(color, false);
        actionBar.setItemsBackgroundColor(Theme.getColor(Theme.key_player_actionBarSelector, resourcesProvider), false);
        actionBar.setTitleColor(color);
        actionBar.setSubtitleColor(Theme.getColor(Theme.key_player_actionBarSubtitle, resourcesProvider));
        this.c.s();
        this.d.b();
        this.e.b();
        this.r = null;
        invalidate();
    }

    public final void e() {
        int currentActionBarHeight = ActionBar.getCurrentActionBarHeight() + AndroidUtilities.statusBarHeight;
        int max = Math.max(0, getMeasuredHeight() - Math.min(this.y, getMeasuredHeight()));
        o43 o43Var = this.c;
        if (o43Var.I0 == currentActionBarHeight && o43Var.J0 == max) {
            return;
        }
        o43Var.I0 = currentActionBarHeight;
        o43Var.J0 = max;
        o43Var.p0 = Math.max(o43Var.l(), Math.min(o43Var.k(), o43Var.p0));
        o43Var.invalidate();
    }

    public final void f() {
        b43 b43Var = this.w;
        boolean z2 = false;
        boolean z3 = (b43Var == null || (b43Var.a.isEmpty() && b43Var.b.isEmpty())) ? false : true;
        ActionBarMenuItem actionBarMenuItem = this.f;
        if (actionBarMenuItem == null) {
            return;
        }
        actionBarMenuItem.setSubItemShown(EnergyProfile.EVCONNECTOR_TYPE_OTHER, z3 && this.x);
        if (z3 && this.x) {
            z2 = true;
        }
        actionBarMenuItem.setSubItemShown(102, z2);
    }

    public final void g() {
        e43[] e43VarArr = {this.d, this.e};
        for (int i = 0; i < 2; i++) {
            e43 e43Var = e43VarArr[i];
            if (e43Var.getVisibility() == 0 && e43Var.getTag() != null) {
                e43Var.setTranslationY(b());
            }
        }
    }

    public final void h() {
        int a = hi4.a();
        int i = 0;
        while (true) {
            ActionBarMenuSubItem[] actionBarMenuSubItemArr = this.h;
            if (i >= actionBarMenuSubItemArr.length) {
                return;
            }
            ActionBarMenuSubItem actionBarMenuSubItem = actionBarMenuSubItemArr[i];
            if (actionBarMenuSubItem != null) {
                actionBarMenuSubItem.setChecked(hi4.a[i] == a);
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ej4 ej4Var = this.v;
        if (ej4Var != null) {
            ArrayList arrayList = ej4Var.j;
            if (arrayList == null) {
                arrayList = new ArrayList(1);
                ej4Var.j = arrayList;
            }
            if (!arrayList.contains(this)) {
                ej4Var.j.add(this);
            }
        }
        Bulletin.addDelegate(this, new l43(this));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ArrayList arrayList;
        super.onDetachedFromWindow();
        Bulletin.removeDelegate(this);
        ej4 ej4Var = this.v;
        if (ej4Var == null || (arrayList = ej4Var.j) == null) {
            return;
        }
        arrayList.remove(this);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int min = Math.min(this.y, getHeight() > 0 ? getHeight() : getMeasuredHeight());
        int i = Theme.key_player_background;
        Theme.ResourcesProvider resourcesProvider = this.a;
        int color = Theme.getColor(i, resourcesProvider);
        Paint paint = this.l;
        paint.setColor(color);
        float f = min;
        canvas.drawRect(0.0f, 0.0f, getWidth(), f, paint);
        if (this.v != null) {
            canvas.save();
            canvas.clipRect(0, 0, getWidth(), min);
            this.v.j(canvas);
            canvas.restore();
        }
        if (min <= 0) {
            return;
        }
        int color2 = Theme.getColor(i, resourcesProvider);
        if (this.r == null || this.s != color2) {
            this.s = color2;
            this.r = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, new int[]{Theme.multAlpha(color2, 0.92f), Theme.multAlpha(color2, 0.55f), Theme.multAlpha(color2, 0.55f), Theme.multAlpha(color2, 0.92f)}, new float[]{0.0f, 0.17f, 0.8f, 1.0f}, Shader.TileMode.CLAMP);
            this.t = 0;
        }
        if (this.t != min) {
            this.t = min;
            Matrix matrix = this.p;
            matrix.setScale(1.0f, f);
            this.r.setLocalMatrix(matrix);
        }
        LinearGradient linearGradient = this.r;
        Paint paint2 = this.n;
        paint2.setShader(linearGradient);
        canvas.drawRect(0.0f, 0.0f, getWidth(), f, paint2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        e();
        g();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return motionEvent.getY() < ((float) Math.min(this.y, getHeight() > 0 ? getHeight() : getMeasuredHeight()));
    }

    public void setAllowSharing(boolean z2) {
        if (this.x == z2) {
            return;
        }
        this.x = z2;
        f();
    }

    public void setMediaGlow(ej4 ej4Var) {
        ArrayList arrayList;
        ej4 ej4Var2 = this.v;
        if (ej4Var2 == ej4Var) {
            return;
        }
        if (ej4Var2 != null && (arrayList = ej4Var2.j) != null) {
            arrayList.remove(this);
        }
        this.v = ej4Var;
        if (ej4Var != null) {
            ArrayList arrayList2 = ej4Var.j;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList(1);
                ej4Var.j = arrayList2;
            }
            if (!arrayList2.contains(this)) {
                ej4Var.j.add(this);
            }
        }
        invalidate();
    }

    public void setOnSeek(Utilities.Callback<Long> callback) {
        this.c.setOnSeek(callback);
    }

    public void setPlayerTop(int i) {
        if (this.y == i) {
            return;
        }
        this.y = i;
        e();
        g();
        invalidate();
    }

    public void setShowProgress(float f) {
        setAlpha(f);
        float f2 = 1.0f - f;
        o43 o43Var = this.c;
        o43Var.setTranslationY(AndroidUtilities.dp(18.0f) * f2);
        o43Var.setScaleX(AndroidUtilities.lerp(0.985f, 1.0f, f));
        o43Var.setScaleY(AndroidUtilities.lerp(0.985f, 1.0f, f));
        ActionBar actionBar = this.b;
        actionBar.setAlpha(f);
        actionBar.setTranslationY((-AndroidUtilities.dp(10.0f)) * f2);
    }

    public void setTrack(MessageObject messageObject) {
        this.c.setTrack(messageObject);
    }
}
