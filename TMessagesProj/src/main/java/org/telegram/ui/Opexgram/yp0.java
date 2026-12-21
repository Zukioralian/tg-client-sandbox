package org.telegram.ui.Opexgram;
import android.app.Activity;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.TextCell;
import org.telegram.ui.Components.AnimatedTextView;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.LayoutHelper;

public final class yp0 implements so0 {
    public static final /* synthetic */ int H = 0;
    public boolean E;
    public boolean F;
    public final uh0 G = new uh0(this, (byte) 13);
    public final BaseFragment a;
    public final uo0 b;
    public final Theme.ResourcesProvider c;
    public BottomSheet d;
    public TextView e;
    public AnimatedTextView f;
    public dl4 h;
    public TextCell l;
    public TextCell n;
    public TextCell p;
    public TextCell r;
    public TextCell s;
    public TextCell[] t;
    public to0 v;
    public long w;
    public long x;
    public long y;
    public float z;

    static {
    }

    public yp0(BaseFragment baseFragment, uo0 uo0Var) {
        this.a = baseFragment;
        this.b = uo0Var;
        this.c = baseFragment.getResourceProvider();
    }

    public static String d(int i, int i2) {
        if (i2 <= 0) {
            return LocaleController.formatNumber(i, ' ');
        }
        StringBuilder sb = new StringBuilder();
        x93.w(-90552816244264L, LocaleController.formatNumber(i, ' '), sb);
        return w80.k(i2, ' ', sb);
    }

    @Override // so0
    public final void a(to0 to0Var) {
        int i;
        int i2;
        if (this.F) {
            return;
        }
        byte b = to0Var.a;
        byte b2 = 20;
        BaseFragment baseFragment = this.a;
        if (b == 4) {
            e();
            b();
            String b3 = xy7.b(to0Var);
            if (to0Var.m == null) {
                BulletinFactory.of(baseFragment).createSimpleBulletin(R.raw.done, b3).show();
                return;
            } else {
                BulletinFactory.of(baseFragment).createSimpleBulletin(R.raw.done, b3, LocaleController.getString(R.string.OpexgramExportOpen), new tk0(baseFragment, to0Var, b2)).show();
                return;
            }
        }
        if (b == 5) {
            e();
            b();
            BulletinFactory.of(baseFragment).createErrorBulletin(LocaleController.formatString(R.string.OpexgramExportError, String.valueOf(to0Var.l))).show();
            return;
        }
        if (b == 6) {
            e();
            b();
            return;
        }
        if (b == 7) {
            e();
            b();
            int i3 = to0Var.o;
            Activity parentActivity = baseFragment.getParentActivity();
            uo0 uo0Var = this.b;
            if (parentActivity == null) {
                uo0Var.b();
                return;
            } else {
                boolean[] zArr = {false};
                new AlertDialog.Builder(parentActivity, baseFragment.getResourceProvider()).setTitle(LocaleController.getString(R.string.OpexgramExportTakeoutDelayTitle)).setMessage(LocaleController.formatString(R.string.OpexgramExportTakeoutDelay, LocaleController.getInstance().getFormatterStats().format(i3 * 1000))).setNegativeButton(LocaleController.getString(R.string.OpexgramExportTakeoutWait), new ub0(zArr, uo0Var, (byte) 22)).setPositiveButton(LocaleController.getString(R.string.OpexgramExportTakeoutSkip), new d9(zArr, (Object) uo0Var, (Object) baseFragment, b2)).setOnDismissListener(new da(zArr, uo0Var, (byte) 5)).show();
                return;
            }
        }
        this.v = to0Var;
        this.w = SystemClock.elapsedRealtime();
        h(to0Var);
        this.e.setText(b != 1 ? b != 2 ? b != 3 ? b != 8 ? LocaleController.getString(R.string.OpexgramExportPreparing) : LocaleController.getString(R.string.OpexgramExportMedia) : LocaleController.getString(R.string.OpexgramExportSaving) : LocaleController.getString(R.string.OpexgramExportPacking) : LocaleController.getString(R.string.OpexgramExportTitleLoading));
        this.h.setProgress(xy7.c(to0Var) / 100.0f);
        if (b == 2) {
            i = to0Var.h;
            i2 = to0Var.i;
        } else if (b != 8) {
            i = to0Var.b;
            i2 = to0Var.c;
        } else {
            i = to0Var.d;
            i2 = to0Var.e;
        }
        this.f.setText(d(i, i2), this.E);
        c(to0Var, this.E);
        this.E = true;
    }

    public final void b() {
        BottomSheet bottomSheet = this.d;
        if (bottomSheet != null) {
            bottomSheet.dismiss();
        }
    }

    public final void c(to0 to0Var, boolean z) {
        boolean z2 = to0Var.j;
        int i = to0Var.f;
        this.n.setVisibility(z2 ? 0 : 8);
        this.p.setVisibility(z2 ? 0 : 8);
        this.r.setVisibility(i > 0 ? 0 : 8);
        g(this.l, R.string.OpexgramExportStatMessages, d(to0Var.b, to0Var.c), z);
        if (z2) {
            g(this.n, R.string.OpexgramExportStatMedia, d(to0Var.d, to0Var.e), z);
            String formatFileSize = AndroidUtilities.formatFileSize(to0Var.g);
            TextCell textCell = this.p;
            int i2 = R.string.OpexgramExportStatSize;
            if (this.z > 0.0f) {
                StringBuilder n = nv1.n(formatFileSize);
                n.append(" \u00b7 ");
                n.append(LocaleController.formatString(R.string.OpexgramExportSpeed, AndroidUtilities.formatFileSize((long) this.z)));
                formatFileSize = n.toString();
            }
            g(textCell, i2, formatFileSize, z);
        }
        if (i > 0) {
            g(this.r, R.string.OpexgramExportStatFailed, LocaleController.formatNumber(i, ' '), z);
        }
        TextCell textCell2 = this.s;
        int i3 = R.string.OpexgramExportStatElapsed;
        long max = Math.max(0L, (SystemClock.elapsedRealtime() + to0Var.k) - this.w) / 1000;
        long j = max / 3600;
        g(textCell2, i3, j > 0 ? String.format(Locale.US, "%d:%02d:%02d", Long.valueOf(j), Long.valueOf((max / 60) % 60), Long.valueOf(max % 60)) : String.format(Locale.US, "%d:%02d", Long.valueOf(max / 60), Long.valueOf(max % 60)), z);
    }

    public final void e() {
        if (this.F) {
            return;
        }
        this.F = true;
        uo0 uo0Var = this.b;
        uo0Var.getClass();
        AndroidUtilities.runOnUIThread(new no0(uo0Var, this, (byte) 0));
        AndroidUtilities.cancelRunOnUIThread(this.G);
    }

    public final TextCell f(Activity activity, LinearLayout linearLayout) {
        TextCell textCell = new TextCell(activity, this.c);
        linearLayout.addView((View) textCell, (ViewGroup.LayoutParams) LayoutHelper.createLinear(-1, -2));
        return textCell;
    }

    public final void g(TextCell textCell, int i, String str, boolean z) {
        String string = LocaleController.getString(i);
        View[] viewArr = this.t;
        int length = viewArr.length;
        boolean z2 = false;
        int i2 = 0;
        boolean z3 = false;
        while (true) {
            if (i2 >= length) {
                break;
            }
            View view = viewArr[i2];
            if (z3 && view.getVisibility() == 0) {
                z2 = true;
                break;
            } else {
                if (view == textCell) {
                    z3 = true;
                }
                i2++;
            }
        }
        textCell.setTextAndValue(string, str, z, z2);
    }

    public final void h(to0 to0Var) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.x;
        if (j == 0) {
            this.x = elapsedRealtime;
            this.y = to0Var.g;
        } else {
            if (elapsedRealtime - j < 700) {
                return;
            }
            long j2 = to0Var.g;
            float f = ((j2 - this.y) * 1000.0f) / (elapsedRealtime - j);
            float f2 = this.z;
            if (f2 > 0.0f) {
                f = nv1.y(f, f2, 0.35f, f2);
            }
            this.z = f;
            this.x = elapsedRealtime;
            this.y = j2;
        }
    }
}
