package org.telegram.ui.Opexgram;
import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

public final class hl2 implements il2 {
    public final InputContentInfo a;

    public hl2(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // il2
    public final Uri a() {
        return this.a.getContentUri();
    }

    @Override // il2
    public final void f() {
        this.a.requestPermission();
    }

    @Override // il2
    public final Uri g() {
        return this.a.getLinkUri();
    }

    @Override // il2
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    @Override // il2
    public final Object l() {
        return this.a;
    }

    @Override // il2
    public final void m() {
        this.a.releasePermission();
    }

    public hl2(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}
