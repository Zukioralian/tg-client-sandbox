package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.NotificationsController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.Utilities.Callback;
import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.Paint.Painting;
import org.telegram.ui.Components.Paint.Slice;
import org.telegram.ui.Components.PermanentLinkBottomSheet;
import org.telegram.ui.NewsLanguageMenu;
import org.telegram.ui.NewsLinks;
import org.telegram.ui.PaymentFormActivity;
import org.telegram.ui.Stories.recorder.StoryEntry;
import org.telegram.ui.TwoStepVerificationSetupActivity;
import org.telegram.ui.iv.RichEditorListView;
import org.telegram.ui.iv.RichInlineButtonEditor;

public final /* synthetic */ class u04 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ u04(EditTextBoldCursor editTextBoldCursor, boolean z, Utilities.Callback utilities$Callback, HashSet hashSet) {
        this.a = (byte) 0;
        this.c = editTextBoldCursor;
        this.b = z;
        this.d = utilities$Callback;
        this.e = hashSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                NewsLanguageMenu.d((EditTextBoldCursor) obj3, z, (Utilities.Callback) obj2, (HashSet) obj);
                break;
            case 1:
                NewsLinks.A((NewsLinks) obj3, (TLObject) obj2, (Utilities.Callback2) obj, z);
                break;
            case 2:
                NotificationsController.E((NotificationsController) obj3, (m33) obj2, z, (ArrayList) obj);
                break;
            case 3:
                ((Painting) obj3).opex_lambda$registerDoubleUndo$12((Slice) obj2, (Slice) obj, z);
                break;
            case 4:
                TLObject tLObject = (TLObject) obj;
                PaymentFormActivity.O(tLObject, (TLRPC.TL_error) obj2, (PaymentFormActivity) obj3, z);
                break;
            case 5:
                ((PermanentLinkBottomSheet) obj3).opex_lambda$generateLink$3((TLRPC.TL_error) obj2, (TLObject) obj, z);
                break;
            case 6:
                RichInlineButtonEditor.h((EditTextBoldCursor) obj3, (BaseFragment) obj2, z, (RichEditorListView.BlockButtonEdit) obj);
                break;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                StoryEntry.l((StoryEntry) obj3, (Bitmap) obj2, z, (Runnable) obj);
                break;
            case 8:
                TLObject tLObject2 = (TLObject) obj;
                TwoStepVerificationSetupActivity.L(tLObject2, (TLRPC.TL_error) obj2, (TwoStepVerificationSetupActivity) obj3, z);
                break;
            default:
                ((VoIPService) obj3).opex_lambda$acknowledgeCall$12((TLObject) obj2, (TLRPC.TL_error) obj, z);
                break;
        }
    }

    public /* synthetic */ u04(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ u04(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }
}
