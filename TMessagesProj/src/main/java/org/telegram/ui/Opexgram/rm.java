package org.telegram.ui.Opexgram;
import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;

public final class rm {
    public final db6 a;
    public final Handler b;
    public gs1 c;
    public fm d;
    public byte f;
    public um h;
    public float g = 1.0f;
    public byte e = 0;

    public rm(Context context, Looper looper, gs1 gs1Var) {
        this.a = n19.a(new qm(context, (byte) 0));
        this.c = gs1Var;
        this.b = new Handler(looper);
    }

    public final void a() {
        byte b = this.e;
        if (b == 1 || b == 0 || this.h == null) {
            return;
        }
        vm.a((AudioManager) this.a.get(), this.h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i) {
        if (this.e != i) {
            this.e = (byte) i;
            float f = i == 4 ? 0.2f : 1.0f;
            if (this.g != f) {
                this.g = f;
                gs1 gs1Var = this.c;
                if (gs1Var != null) {
                    gs1Var.h.h(34);
                }
            }
        }
    }

    public final int c(int i, boolean z) {
        byte b;
        sm smVar;
        byte b2 = 0;
        if (i == 1 || (b = this.f) != 1) {
            a();
            b(0);
            return 1;
        }
        byte b3 = this.e;
        if (z) {
            if (b3 != 2) {
                um umVar = this.h;
                if (umVar == null) {
                    if (umVar == null) {
                        smVar = new sm();
                        fm fmVar = fm.i;
                        smVar.a = b;
                    } else {
                        sm smVar2 = new sm();
                        smVar2.a = umVar.a;
                        smVar = smVar2;
                    }
                    fm fmVar2 = this.d;
                    boolean z2 = fmVar2 != null && fmVar2.a == 1;
                    fmVar2.getClass();
                    this.h = new um(smVar.a, new pm(this, b2), this.b, fmVar2, z2, true);
                }
                int f = vm.f((AudioManager) this.a.get(), this.h);
                if (f == 1 || f == 2) {
                    b(2);
                    return 1;
                }
                b(1);
                return -1;
            }
        } else {
            if (b3 == 1) {
                return -1;
            }
            if (b3 == 3) {
                return 0;
            }
        }
        return 1;
    }
}
