package org.telegram.ui.Opexgram;
import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

public abstract class br8 {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, gl2 gl2Var) {
        if (editorInfo != null) {
            return Build.VERSION.SDK_INT >= 25 ? new el2(inputConnection, gl2Var) : dn1.a(editorInfo).length == 0 ? inputConnection : new fl2(inputConnection, gl2Var, (byte) 0);
        }
        f67.j("editorInfo must be non-null");
        return null;
    }
}
