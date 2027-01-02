package org.telegram.ui.Opexgram;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.TranslateController;
import org.telegram.messenger.UnconfirmedAuthController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.CacheControlActivity;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.FolderBottomSheet;
import org.telegram.ui.Components.Paint.Views.StickerMakerView;
import org.telegram.ui.Gifts.ProfileGiftsContainer;
import org.telegram.ui.bots.SetupEmojiStatusSheet;
import org.telegram.ui.community.CommunityUtils;

public final /* synthetic */ class g70 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ g70(int i, Runnable runnable, kj3 kj3Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = runnable;
        this.d = kj3Var;
    }

    public final void run(Object obj) {
        byte b = this.a;
        int i = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                CacheControlActivity.opex_lambda$cleanupFoldersInternal$13((Utilities.Callback2) obj3, (int[]) obj2, i, (Float) obj);
                break;
            case 1:
                CommunityUtils.opex_lambda$showChatsToAddSheet$3((BaseFragment) obj3, (TLGen_Chat) obj2, i, (TLGen_Chat) obj);
                break;
            case 2:
                FolderBottomSheet.E0((FolderBottomSheet) obj3, (Utilities.Callback) obj2, i, (Boolean) obj);
                break;
            case 3:
                ChatActivity chatActivity = (ChatActivity) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                int intValue = ((Integer) obj).intValue();
                int i2 = i94.L;
                if (chatActivity != null && chatActivity.getContext() != null && !arrayList.isEmpty()) {
                    chatActivity.showDialog(new i94(chatActivity, arrayList, this.b, intValue, (String) null, (String) null));
                    break;
                }
                break;
            case 4:
                ProfileGiftsContainer.c((ProfileGiftsContainer) obj3, i, (ProfileGiftsContainer.Page) obj2, (ArrayList) obj);
                break;
            case 5:
                SetupEmojiStatusSheet.g(i, (TLGen_User) obj2, (TLGen_UserFull) obj, (Utilities.Callback2) obj3);
                break;
            case 6:
                StickerMakerView.k((StickerMakerView) obj3, i, (Utilities.Callback) obj2, (List) obj);
                break;
            case 7:
                Theme.r(i, (Runnable) obj3, (kj3) obj2, (SparseIntArray) obj);
                break;
            case 8:
                TranslateController.N((TranslateController) obj3, i, (Utilities.Callback) obj2, (TLRPC.TL_textWithEntities) obj);
                break;
            default:
                UnconfirmedAuthController.f((boolean[]) obj3, i, (Runnable) obj2, (Boolean) obj);
                break;
        }
    }

    public /* synthetic */ g70(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ g70(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
