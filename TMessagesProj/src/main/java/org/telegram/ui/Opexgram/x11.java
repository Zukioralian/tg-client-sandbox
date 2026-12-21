package org.telegram.ui.Opexgram;
import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

public final class x11 implements y11 {
    public final ContentInfo.Builder a;

    public x11(ClipData clipData, int i) {
        this.a = w11.a(clipData, i);
    }

    @Override // y11
    public final c21 build() {
        return new c21(new a21(this.a.build()));
    }

    @Override // y11
    public final void c(Uri uri) {
        this.a.setLinkUri(uri);
    }

    @Override // y11
    public final void d(int i) {
        this.a.setFlags(i);
    }

    @Override // y11
    public final void setExtras(Bundle bundle) {
        this.a.setExtras(bundle);
    }
}
