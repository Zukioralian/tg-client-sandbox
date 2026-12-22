package org.telegram.ui.Opexgram;
import android.content.ClipData;
import android.view.ContentInfo;

public final class a21 implements b21 {
    public final ContentInfo a;

    public a21(ContentInfo contentInfo) {
        contentInfo.getClass();
        this.a = contentInfo;
    }

    @Override // b21
    public final int a() {
        return this.a.getFlags();
    }

    @Override // b21
    public final ClipData b() {
        return this.a.getClip();
    }

    @Override // b21
    public final ContentInfo e() {
        return this.a;
    }

    @Override // b21
    public final int f() {
        return this.a.getSource();
    }

    public final String toString() {
        return "ContentInfoCompat{" + this.a + "}";
    }
}
