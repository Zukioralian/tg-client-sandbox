package org.telegram.ui.Opexgram;
import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

public final class v19 extends zf7 {

    @Override
    public void A(df7 value) {
        throw new AbstractMethodError();
    }

    @Override
    public void B(int value) {
        throw new AbstractMethodError();
    }

    @Override
    public void C(long value) {
        throw new AbstractMethodError();
    }

    @Override
    public void D(int code, long value) {
        throw new AbstractMethodError();
    }

    @Override
    public void G(String namespace, String message) {
        throw new AbstractMethodError();
    }

    @Override
    public void r(gi application, String status, String session, boolean launched) {
        throw new AbstractMethodError();
    }

    @Override
    public void t(int value) {
        throw new AbstractMethodError();
    }

    @Override
    public void u(int value) {
        throw new AbstractMethodError();
    }

    @Override
    public void v(int value) {
        throw new AbstractMethodError();
    }

    @Override
    public void w(re7 value) {
        throw new AbstractMethodError();
    }

    @Override
    public void x(int value) {
        throw new AbstractMethodError();
    }
    public final /* synthetic */ byte c;
    public final /* synthetic */ TaskCompletionSource d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v19(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override // zf7
    public final void s(Bundle bundle) {
        byte b = this.c;
        TaskCompletionSource taskCompletionSource = this.d;
        switch (b) {
            case 0:
                taskCompletionSource.setResult(bundle);
                break;
            case 1:
                taskCompletionSource.setResult(bundle);
                break;
            default:
                taskCompletionSource.setResult(bundle);
                break;
        }
    }
}
