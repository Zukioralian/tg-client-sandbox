package org.telegram.ui.Opexgram;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.net.Uri;

import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;

public final /* synthetic */ class r93 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Utilities.Callback b;
    public final /* synthetic */ Uri c;

    public /* synthetic */ r93(Utilities.Callback callback, Uri uri, byte b) {
        this.a = b;
        this.b = callback;
        this.c = uri;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                MediaController.d(this.b, this.c);
                return;
            case 1:
                MediaController.x(this.b, this.c);
                return;
            default:
                boolean z = false;
                if (this.c != null) {
                    try {
                        Context context = ApplicationLoader.applicationContext;
                        ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
                        if (clipboardManager != null) {
                            clipboardManager.setPrimaryClip(ClipData.newUri(context.getContentResolver(), "Image", this.c));
                            z = true;
                        }
                    } catch (Throwable th) {
                        FileLog.e(th);
                    }
                }
                this.b.run(Boolean.valueOf(z));
                return;
        }
    }
}
