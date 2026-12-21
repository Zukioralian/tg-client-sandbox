package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.SparseIntArray;
import android.view.View;
import java.util.Objects;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.SecretChatHelper;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.Utilities$Callback;
import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Business.QuickRepliesController;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.ChatThemeBottomSheet;
import org.telegram.ui.Components.Paint.Shape;
import org.telegram.ui.Components.Paint.ShapeDetector;
import org.telegram.ui.Components.Paint.Views.StickerMakerView;
import org.telegram.ui.Components.ShareTopView;
import org.telegram.ui.Components.SharedMediaLayout;
import org.telegram.ui.Components.SuggestEmojiView;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.ThemeSmallPreviewView;
import org.telegram.ui.Stars.StarsIntroActivity;
import org.telegram.ui.Stories.StoriesController;
import org.telegram.ui.TodoItemMenu;
import org.telegram.ui.bots.SetupEmojiStatusSheet;

public final /* synthetic */ class x65 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ x65(SuggestEmojiView suggestEmojiView, int i, String str, ArrayList arrayList) {
        this.a = (byte) 14;
        this.c = suggestEmojiView;
        this.b = i;
        this.e = str;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.e;
        int i = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                QuickRepliesController.c((QuickRepliesController) obj3, (TLRPC.Message) obj2, (String) obj, i);
                return;
            case 1:
                i75 i75Var = (i75) obj3;
                Bitmap bitmap = (Bitmap) obj2;
                Utilities$Callback utilities$Callback = (Utilities$Callback) obj;
                int[] iArr = a75.a;
                File file = null;
                if (bitmap != null && !bitmap.isRecycled()) {
                    if (bitmap.hasAlpha()) {
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        canvas.drawColor(i | (-16777216));
                        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                        file = a75.e(createBitmap);
                        createBitmap.recycle();
                    } else {
                        file = a75.e(bitmap);
                    }
                }
                AndroidUtilities.runOnUIThread(new wv4(i75Var, file, utilities$Callback, (byte) 15));
                return;
            case 2:
                SecretChatHelper.z((SecretChatHelper) obj3, (TLRPC.Message) obj2, (TLRPC.messages_SentEncryptedMessage) obj, i);
                return;
            case 3:
                SetupEmojiStatusSheet.b(i, (TLRPC.User) obj, (TLRPC.UserFull) obj3, (Utilities.Callback2) obj2);
                return;
            case 4:
                ((ShapeDetector) obj3).lambda$new$1((Shape) obj2, i, (ArrayList) obj);
                return;
            case 5:
                ((ShareTopView) obj3).lambda$requestLinkPreview$1(i, (TLObject) obj2, (String) obj);
                return;
            case 6:
                ((SharedMediaLayout) obj3).lambda$new$19(i, (TLRPC.TL_error) obj2, (TLRPC.TL_messages_editMessage) obj);
                return;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                ((SharedMediaLayout) obj3).lambda$onItemLongClick$57((MessageObject) obj2, (View) obj, i);
                return;
            case 8:
                ((SharedMediaLayout) obj3).lambda$onItemLongClick$60(i, (TL_stories.StoryItem) obj2, (String) obj);
                return;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                ((SharedMediaLayout.MediaSearchAdapter) obj3).lambda$queryServerSearch$0(i, (ArrayList) obj2, (String) obj);
                return;
            case 10:
                StarsIntroActivity.I0(i, (Context) obj3, (Theme.ResourcesProvider) obj2, (TL_stars.SavedStarGift) obj);
                return;
            case 11:
                ((StickerMakerView) obj3).lambda$segment$8((Bitmap) obj2, i, (Utilities$Callback) obj);
                return;
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                StoriesController.StoriesList.l((StoriesController.StoriesList) obj3, (ArrayList) obj2, (TL_stories.TL_stories_stories) obj, i);
                return;
            case VoIPService.STATE_WAITING /* 13 */:
                ((SuggestEmojiView) obj3).lambda$searchKeywords$4((String[]) obj2, (String) obj, i);
                return;
            case VoIPService.STATE_REQUESTING /* 14 */:
                ((SuggestEmojiView) obj3).lambda$searchAnimated$5(i, (String) obj, (ArrayList) obj2);
                return;
            case VoIPService.STATE_WAITING_INCOMING /* 15 */:
                Theme.q(i, (Runnable) obj3, (SparseIntArray) obj2, (Runnable) obj);
                return;
            case 16:
                ((ThemeEditorView.EditorAlert.SearchAdapter) obj3).lambda$updateSearchResults$0(i, (ArrayList) obj2, (ArrayList) obj);
                return;
            case VoIPService.STATE_BUSY /* 17 */:
                ((ThemeSmallPreviewView) obj3).lambda$setItem$2((ChatThemeBottomSheet.ChatThemeItem) obj2, i, (Bitmap) obj);
                return;
            case 18:
                TodoItemMenu.i((TodoItemMenu) obj3, (TLRPC.TL_messageMediaToDo) obj2, i, (ChatActivity) obj);
                return;
            default:
                bp0 bp0Var = (bp0) obj3;
                zr zrVar = (zr) obj2;
                Runnable runnable = (Runnable) obj;
                ni5 ni5Var = (ni5) bp0Var.f;
                try {
                    try {
                        ni5 ni5Var2 = (ni5) bp0Var.c;
                        Objects.requireNonNull(ni5Var2);
                        ni5Var.f(new js6(ni5Var2, (byte) 1));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) bp0Var.a).getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            ni5Var.f(new y9(bp0Var, zrVar, i, (byte) 18));
                        } else {
                            bp0Var.a(zrVar, i);
                        }
                    } catch (wb6 unused) {
                        ((di) bp0Var.d).U(zrVar, i + 1, false);
                    }
                    return;
                } finally {
                    runnable.run();
                }
        }
    }

    public /* synthetic */ x65(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ x65(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ x65(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public /* synthetic */ x65(int i, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
