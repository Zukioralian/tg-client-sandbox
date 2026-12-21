package org.telegram.ui.Opexgram;
import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

public final class km extends ContentObserver {
    public final ContentResolver a;
    public final Uri b;
    public final /* synthetic */ lm c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public km(lm lmVar, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.c = lmVar;
        this.a = contentResolver;
        this.b = uri;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.c.c();
    }
}
