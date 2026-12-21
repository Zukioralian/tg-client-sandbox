package org.telegram.ui.Opexgram;
import android.content.Context;

public final /* synthetic */ class qm implements db6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ qm(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // db6
    public final Object get() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                return vm.c(context);
            case 1:
                return new nd1(context);
            case 2:
                return new id1(context, new cc1());
            case 3:
                return new oe1(context, new wf8((byte) 13));
            case 4:
                return gb1.d(context);
            default:
                return new id1(context, new cc1());
        }
    }
}
