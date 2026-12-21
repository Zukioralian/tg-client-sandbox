package org.telegram.ui.Opexgram;
import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;

public final class jl2 {
    public final il2 a;

    public jl2(Uri uri, ClipDescription clipDescription, Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.a = new hl2(uri, clipDescription, uri2);
        } else {
            this.a = new di((Object) uri, (Object) clipDescription, (Object) uri2, (byte) 23);
        }
    }

    public final ClipDescription a() {
        return this.a.getDescription();
    }

    public jl2(hl2 hl2Var) {
        this.a = hl2Var;
    }
}
