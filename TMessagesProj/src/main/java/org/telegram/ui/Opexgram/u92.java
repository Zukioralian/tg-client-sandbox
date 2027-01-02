package org.telegram.ui.Opexgram;

import android.view.View;
import java.util.LinkedHashSet;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.Paint.Views.StickerMakerView;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SelectAnimatedEmojiDialog;
import org.telegram.ui.Stories.recorder.Weather;
import org.telegram.ui.Wallet.GramWallet;

/* loaded from: classes3.dex */
public final /* synthetic */ class u92 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ u92(PhotoViewer photoViewer, boolean z, MediaController.MediaEditState mediaEditState) {
        this.a = (byte) 3;
        this.c = photoViewer;
        this.b = z;
        this.d = mediaEditState;
    }

    @Override // org.telegram.messenger.Utilities.Callback
    public final void run(Object obj) {
        byte b = this.a;
        Object obj2 = this.d;
        Object obj3 = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                ((GramWallet) obj3).opex_lambda$getSecretPhrase$54((Utilities.Callback2) obj2, z, (GramWallet.SecretPhrase) obj);
                break;
            case 1:
                ((db4) obj3).f((View) obj, (String) obj2, z);
                break;
            case 2:
                ((Utilities.Callback) obj2).run((Integer) obj);
                ((eo4) obj3).h(z);
                break;
            case 3:
                ((PhotoViewer) obj3).opex_lambda$setParentActivity$56(z, (MediaController.MediaEditState) obj2, (StickerMakerView.SegmentedObject) obj);
                break;
            case 4:
                SelectAnimatedEmojiDialog.opex_lambda$search$21(z, (String) obj3, (LinkedHashSet) obj2, (Runnable) obj);
                break;
            default:
                Weather.opex_lambda$fetch$0(z, (AlertDialog) obj3, (Utilities.Callback) obj2, (Weather.State) obj);
                break;
        }
    }

    public /* synthetic */ u92(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public /* synthetic */ u92(boolean z, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = obj2;
    }
}
