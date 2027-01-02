package org.telegram.ui.Opexgram;
import org.telegram.messenger.FeedTelemetry;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.NumberPicker;

public final /* synthetic */ class u8 implements NumberPicker.Formatter, lx2, FeedTelemetry.ListViews.Sink, m01 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ u8(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // org.telegram.messenger.FeedTelemetry.ListViews.Sink
    public final void add(long dialogId, int msgId, long start, long end) {
        throw new AbstractMethodError();
    }

    @Override // m01
    public final void accept(Object obj) {
        byte b = this.a;
        int i = this.b;
        ky4 ky4Var = (ky4) obj;
        switch (b) {
            case 5:
                ky4Var.X(i);
                break;
            case 6:
                ky4Var.C(i);
                break;
            case 7:
                ky4Var.g0(i);
                break;
            default:
                ky4Var.A0(i);
                break;
        }
    }

    public final String format(int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                return AlertsCreator.u1(i2, i);
            default:
                return AlertsCreator.a(i2, i);
        }
    }

    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        xx4 xx4Var = (xx4) obj;
        switch (b) {
            case 2:
                xx4Var.onRepeatModeChanged(i);
                break;
            default:
                xx4Var.a(i);
                break;
        }
    }
}
