package org.telegram.ui.Opexgram;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;

public final class ra7 extends cb7 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ra7(sa7 sa7Var, bb7 bb7Var, sz0 sz0Var) {
        super(bb7Var);
        this.c = sz0Var;
        this.d = sa7Var;
    }

    @Override // cb7
    public final void a() {
        gh2 ko9Var;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((sa7) obj).c.i((sz0) obj2);
                break;
            default:
                va7 va7Var = (va7) obj2;
                rc7 rc7Var = (rc7) obj;
                if (va7Var.k(0)) {
                    sz0 sz0Var = rc7Var.b;
                    if (!sz0Var.c()) {
                        if (va7Var.s && !sz0Var.b()) {
                            va7Var.g();
                            va7Var.d();
                            break;
                        } else {
                            va7Var.i(sz0Var);
                            break;
                        }
                    } else {
                        cd7 cd7Var = rc7Var.c;
                        vy8.h(cd7Var);
                        sz0 sz0Var2 = cd7Var.c;
                        if (!sz0Var2.c()) {
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(sz0Var2)), new Exception());
                            va7Var.i(sz0Var2);
                            break;
                        } else {
                            va7Var.v = true;
                            IBinder iBinder = cd7Var.b;
                            if (iBinder == null) {
                                ko9Var = null;
                            } else {
                                int i = z3.b;
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                                ko9Var = queryLocalInterface instanceof gh2 ? (gh2) queryLocalInterface : new ko9(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                            vy8.h(ko9Var);
                            va7Var.w = ko9Var;
                            va7Var.x = cd7Var.d;
                            va7Var.y = cd7Var.e;
                            va7Var.d();
                            break;
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ra7(ta7 ta7Var, va7 va7Var, va7 va7Var2, rc7 rc7Var) {
        super(va7Var);
        this.c = va7Var2;
        this.d = rc7Var;
    }
}
