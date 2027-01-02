package org.telegram.ui.Opexgram;
import android.app.Activity;
import android.text.style.CharacterStyle;
import android.util.Pair;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.ContactsController;
import org.telegram.messenger.FileLoadOperation;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.TLRPC.TL_messages_requestUrlAuth;
import org.telegram.ui.ActionBar.ActionBarMenuSubItem;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.ChannelMonetizationLayout;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.EmojiView;
import org.telegram.ui.Components.LinkSpanDrawable;
import org.telegram.ui.Components.emojiview.FoundStickerPackButton;
import org.telegram.ui.CreateGroupCallSheet;
import org.telegram.ui.NewsLanguageMenu;
import org.telegram.ui.NewsLinks;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;
import org.telegram.ui.TwoStepVerificationActivity;

public final /* synthetic */ class i80 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ i80(ContactsController contactsController, boolean z, ArrayList arrayList, HashMap hashMap, HashMap hashMap2, ArrayList arrayList2) {
        this.a = (byte) 4;
        this.c = contactsController;
        this.b = z;
        this.d = arrayList;
        this.e = hashMap;
        this.f = hashMap2;
        this.h = arrayList2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                CameraController.f((CameraController) obj5, this.d, (CameraController.ICameraView) obj4, (File) obj3, this.b, (Runnable) obj2);
                break;
            case 1:
                Activity activity = (Activity) obj3;
                TLObject tLObject = (TLObject) obj2;
                ChannelMonetizationLayout.B(activity, tLObject, (TLRPC.TL_error) obj, (ChannelMonetizationLayout) obj5, (TwoStepVerificationActivity) obj4, this.b);
                break;
            case 2:
                ChatActivity.y((ChatActivity) obj5, (ChatMessageCell) obj, this.b, (String) obj4, (TLRPC.User[]) obj3, (CharacterStyle) obj2);
                break;
            case 3:
                TLRPC.WebPage webPage = (TLRPC.WebPage) obj2;
                ChatActivity.U1((ChatActivity) obj5, (AlertDialog) obj, (boolean[]) obj4, this.b, (MessageObject) obj3, webPage);
                break;
            case 4:
                ((ContactsController) obj5).opex_lambda$mergePhonebookAndTelegramContacts$42(this.b, (ArrayList) obj, (HashMap) obj4, (HashMap) obj3, (ArrayList) obj2);
                break;
            case 5:
                HashSet hashSet = (HashSet) obj3;
                CreateGroupCallSheet.q0(hashSet, (TLObject) obj, (TLRPC.TL_error) obj2, (CreateGroupCallSheet) obj5, (ButtonWithCounterView) obj4, this.b);
                break;
            case 6:
                EmojiView.y((EmojiView) obj5, (FoundStickerPackButton) obj, (TLObject) obj4, (TLRPC.StickerSet) obj3, (TLRPC.Document) obj2, this.b);
                break;
            case 7:
                ((FileLoadOperation) obj5).opex_lambda$onFinishLoadingFile$21((File) obj3, (File) obj, (File) obj4, (File) obj2, this.b);
                break;
            case 8:
                Pair pair = (Pair) obj;
                ((fl3) obj5).b.i.t(((Integer) pair.first).intValue(), (uk3) pair.second, (my2) obj4, (de3) obj3, (IOException) obj2, this.b);
                break;
            case 9:
                ((MessagesController) obj5).opex_lambda$processDialogsUpdate$242((TLRPC.messages_Dialogs) obj, (m33) obj4, (m33) obj3, this.b, (LongSparseIntArray) obj2);
                break;
            case 10:
                NewsLanguageMenu.g((String) obj5, (String) obj, this.b, (HashSet) obj4, (ActionBarMenuSubItem) obj3, (Theme.ResourcesProvider) obj2);
                break;
            case 11:
                NewsLinks.F((NewsLinks) obj5, (LinkSpanDrawable.LinksTextView) obj, this.b, (String) obj4, (TLRPC.User[]) obj3, (CharacterStyle) obj2);
                break;
            case 12:
                ((SendMessagesHelper) obj5).opex_lambda$requestUrlAuth$39((TLObject) obj, (TLRPC.TL_messages_requestUrlAuth) obj4, (ChatActivity) obj3, (String) obj2, this.b);
                break;
            default:
                Utilities.Callback callback = (Utilities.Callback) obj4;
                TLObject tLObject2 = (TLObject) obj2;
                StarGiftSheet.E2(callback, tLObject2, (TLRPC.TL_error) obj, (StarGiftSheet) obj5, (TwoStepVerificationActivity) obj3, this.b);
                break;
        }
    }

    public /* synthetic */ i80(Object obj, Object obj2, Object obj3, Object obj4, boolean z, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = z;
        this.h = obj5;
    }

    public /* synthetic */ i80(Object obj, Object obj2, Object obj3, boolean z, Object obj4, TLObject tLObject, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
        this.f = obj4;
        this.h = tLObject;
    }

    public /* synthetic */ i80(Object obj, Object obj2, boolean z, Serializable serializable, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = serializable;
        this.f = obj3;
        this.h = obj4;
    }

    public /* synthetic */ i80(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
        this.b = z;
    }

    public /* synthetic */ i80(FileLoadOperation fileLoadOperation, File file, File file2, File file3, File file4, boolean z) {
        this.a = (byte) 7;
        this.c = fileLoadOperation;
        this.f = file;
        this.d = file2;
        this.e = file3;
        this.h = file4;
        this.b = z;
    }
}
