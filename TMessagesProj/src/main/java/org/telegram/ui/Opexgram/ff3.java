package org.telegram.ui.Opexgram;

import androidx.mediarouter.app.ig3;
import androidx.mediarouter.app.uf3;

import android.widget.SeekBar;
import java.util.Collections;

public final class ff3 extends xg3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zf b;

    public /* synthetic */ ff3(zf zfVar, byte b) {
        this.a = b;
        this.b = zfVar;
    }

    @Override // xg3
    public final void d(ch3 ch3Var) {
        byte b = this.a;
        zf zfVar = this.b;
        switch (b) {
            case 0:
                ((if3) zfVar).f();
                break;
            case 2:
                ((fg3) zfVar).e();
                break;
            case 3:
                ((qg3) zfVar).l();
                break;
        }
    }

    @Override // xg3
    public final void e(ch3 ch3Var) {
        j53 b;
        sg3 sg3Var;
        byte b2 = this.a;
        zf zfVar = this.b;
        switch (b2) {
            case 0:
                ((if3) zfVar).f();
                break;
            case 1:
                ((uf3) zfVar).o(true);
                break;
            case 2:
                ((fg3) zfVar).e();
                break;
            default:
                qg3 qg3Var = (qg3) zfVar;
                if (ch3Var == qg3Var.l && ch3.a() != null) {
                    bh3 bh3Var = ch3Var.a;
                    eh3.b();
                    for (Object obj : Collections.unmodifiableList(bh3Var.b)) {
                        ch3 ch3Var2 = (ch3) obj;
                        if (!Collections.unmodifiableList(qg3Var.l.v).contains(ch3Var2) && (b = qg3Var.l.b(ch3Var2)) != null && (sg3Var = (sg3) b.b) != null && sg3Var.d && !qg3Var.p.contains(ch3Var2)) {
                            qg3Var.m();
                            qg3Var.k();
                            break;
                        }
                    }
                }
                qg3Var.l();
                break;
        }
    }

    @Override // xg3
    public final void f(ch3 ch3Var) {
        byte b = this.a;
        zf zfVar = this.b;
        switch (b) {
            case 0:
                ((if3) zfVar).f();
                break;
            case 2:
                ((fg3) zfVar).e();
                break;
            case 3:
                ((qg3) zfVar).l();
                break;
        }
    }

    @Override // xg3
    public final void g(ch3 ch3Var) {
        byte b = this.a;
        zf zfVar = this.b;
        switch (b) {
            case 0:
                ((if3) zfVar).dismiss();
                break;
            case 2:
                ((fg3) zfVar).dismiss();
                break;
            case 3:
                qg3 qg3Var = (qg3) zfVar;
                qg3Var.l = ch3Var;
                qg3Var.m();
                qg3Var.k();
                break;
        }
    }

    @Override // xg3
    public final void i() {
        byte b = this.a;
        zf zfVar = this.b;
        switch (b) {
            case 1:
                ((uf3) zfVar).o(false);
                break;
            case 3:
                ((qg3) zfVar).l();
                break;
        }
    }

    @Override // xg3
    public final void k(ch3 ch3Var) {
        ig3 ig3Var;
        byte b = this.a;
        zf zfVar = this.b;
        switch (b) {
            case 1:
                uf3 uf3Var = (uf3) zfVar;
                SeekBar seekBar = (SeekBar) uf3Var.c0.get(ch3Var);
                int i = ch3Var.p;
                short s = uf3.A0;
                if (seekBar != null && uf3Var.X != ch3Var) {
                    seekBar.setProgress(i);
                    break;
                }
                break;
            case 3:
                int i2 = qg3.e0;
                qg3 qg3Var = (qg3) zfVar;
                if (qg3Var.H != ch3Var && (ig3Var = (ig3) qg3Var.G.get(ch3Var.c)) != null) {
                    int i3 = ig3Var.a.p;
                    ig3Var.b(i3 == 0);
                    ig3Var.c.setProgress(i3);
                    break;
                }
                break;
        }
    }
}
