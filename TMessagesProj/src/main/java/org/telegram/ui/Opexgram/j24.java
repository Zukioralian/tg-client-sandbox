package org.telegram.ui.Opexgram;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;

public final class j24 {
    public p03 A;
    public long B;
    public boolean C;
    public final boolean D;
    public h24 E;
    public final Notification F;
    public final ArrayList G;
    public final Context a;
    public final ArrayList b;
    public final ArrayList c;
    public final ArrayList d;
    public CharSequence e;
    public CharSequence f;
    public PendingIntent g;
    public IconCompat h;
    public int i;
    public int j;
    public boolean k;
    public s24 l;
    public CharSequence m;
    public byte n;
    public int o;
    public boolean p;
    public String q;
    public boolean r;
    public String s;
    public boolean t;
    public String u;
    public Bundle v;
    public int w;
    public int x;
    public String y;
    public String z;

    public j24(Context context, String str) {
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.k = true;
        this.t = false;
        this.w = 0;
        this.x = 0;
        this.C = false;
        Notification notification = new Notification();
        this.F = notification;
        this.a = context;
        this.y = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.j = 0;
        this.G = new ArrayList();
        this.D = true;
    }

    public static CharSequence c(CharSequence charSequence) {
        return charSequence == null ? charSequence : charSequence.length() > 5120 ? charSequence.subSequence(0, 5120) : charSequence;
    }

    public final void a(int i, PendingIntent pendingIntent, String str) {
        this.b.add(new y14(i != 0 ? IconCompat.e(null, "", i) : null, str, pendingIntent, new Bundle(), null, true, 0, true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Notification b() {
        Notification build;
        n50 n50Var = new n50(this);
        j24 j24Var = (j24) n50Var.d;
        s24 s24Var = j24Var.l;
        if (s24Var != null) {
            s24Var.b(n50Var);
        }
        Notification.Builder builder = (Notification.Builder) n50Var.c;
        boolean z = n50Var.a;
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            build = builder.build();
        } else if (i >= 24) {
            build = builder.build();
            if (z != 0) {
                if (build.getGroup() != null && (build.flags & t90.AUDIO_CONTENT_BUFFER_SIZE) != 0 && z == 2) {
                    n50.j(build);
                }
                if (build.getGroup() != null && (build.flags & t90.AUDIO_CONTENT_BUFFER_SIZE) == 0 && z == 1) {
                    n50.j(build);
                }
            }
        } else {
            builder.setExtras((Bundle) n50Var.e);
            build = builder.build();
            if (z != 0) {
                if (build.getGroup() != null && (build.flags & t90.AUDIO_CONTENT_BUFFER_SIZE) != 0 && z == 2) {
                    n50.j(build);
                }
                if (build.getGroup() != null && (build.flags & t90.AUDIO_CONTENT_BUFFER_SIZE) == 0 && z == 1) {
                    n50.j(build);
                }
            }
        }
        if (s24Var != null) {
            j24Var.l.getClass();
            Bundle bundle = build.extras;
            if (bundle != null) {
                s24Var.a(bundle);
            }
        }
        return build;
    }

    public final void d(String str) {
        this.f = c(str);
    }

    public final void e(CharSequence charSequence) {
        this.e = c(charSequence);
    }

    public final void f(int i, boolean z) {
        Notification notification = this.F;
        if (z) {
            notification.flags |= i;
        } else {
            notification.flags &= ~i;
        }
    }

    public final void g(Bitmap bitmap) {
        IconCompat c;
        if (bitmap == null) {
            c = null;
        } else {
            if (Build.VERSION.SDK_INT < 27) {
                Resources resources = this.a.getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(2131165308);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(2131165307);
                if (bitmap.getWidth() > dimensionPixelSize || bitmap.getHeight() > dimensionPixelSize2) {
                    double min = Math.min(dimensionPixelSize / Math.max(1, bitmap.getWidth()), dimensionPixelSize2 / Math.max(1, bitmap.getHeight()));
                    bitmap = Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * min), (int) Math.ceil(bitmap.getHeight() * min), true);
                }
            }
            c = IconCompat.c(bitmap);
        }
        this.h = c;
    }

    public final void h(int i, boolean z) {
        this.n = (byte) 100;
        this.o = i;
        this.p = z;
    }

    public final void i(Uri uri) {
        Notification notification = this.F;
        notification.sound = uri;
        notification.audioStreamType = 5;
        notification.audioAttributes = i24.a(i24.d(i24.c(i24.b(), 4), 5));
    }

    public final void j(s24 s24Var) {
        if (this.l != s24Var) {
            this.l = s24Var;
            if (s24Var.a != this) {
                s24Var.a = this;
                j(s24Var);
            }
        }
    }

    public final void k(String str) {
        this.m = c(str);
    }

    public final void l(String str) {
        this.F.tickerText = c(str);
    }

    public j24(Context context) {
        this(context, null);
    }
}
