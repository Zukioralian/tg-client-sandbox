package org.telegram.ui.Opexgram;
import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

public final class el2 extends InputConnectionWrapper {
    public final /* synthetic */ gl2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public el2(InputConnection inputConnection, gl2 gl2Var) {
        super(inputConnection, false);
        this.a = gl2Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        jl2 jl2Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            jl2Var = new jl2(new hl2(inputContentInfo));
        }
        if (this.a.a(jl2Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
