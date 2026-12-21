package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.car.app.navigation.model.Maneuver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.TLRPC.TL_channels_createChannel;
import org.telegram.tgnet.TLRPC.TL_channels_inviteToChannel;
import org.telegram.tgnet.TLRPC.TL_messages_createChat;
import org.telegram.tgnet.TLRPC.TL_messages_editChatAdmin;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.MediaActivity;
import org.telegram.ui.Components.MessagePrivateSeenView;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.NewsLinks;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;

public final /* synthetic */ class g33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ g33(String str, ArrayList arrayList, ArrayList arrayList2, Utilities.Callback callback) {
        this.a = (byte) 8;
        this.e = str;
        this.b = arrayList;
        this.c = arrayList2;
        this.d = callback;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x034f, code lost:

        if (r2.equals("android.media.metadata.WRITER") == false) goto L157;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02d5  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Bitmap bitmap;
        Bundle bundle;
        sj2 sj2Var;
        Bundle bundle2;
        int i;
        int i2;
        Integer num;
        Bundle bundle3;
        CharSequence charSequence;
        Bundle bundle4;
        Bundle bundle5;
        CharSequence charSequence2;
        byte b = 5;
        Bitmap bitmap2 = null;
        int i3 = 0;
        switch (this.a) {
            case 0:
                LoginActivity.PhoneView.B((String) this.e, (TLObject) this.d, (TLRPC.TL_error) this.c, (LoginActivity.PhoneView) this.b);
                return;
            case 1:
                MediaActivity.p((MediaActivity) this.b, (boolean[]) this.c, (ArrayList) this.d, (boolean[]) this.e);
                return;
            case 2:
                ((MediaController) this.b).lambda$generateWaveform$38((String) this.e, (String) this.c, (MessageObject) this.d);
                return;
            case 3:
                ((MediaController) this.b).lambda$generateWaveform$37((String) this.e, (byte[]) this.c, (MessageObject) this.d);
                return;
            case 4:
                ((MediaDataController) this.b).lambda$loadSavedReactions$241((TLRPC.TL_error) this.c, (TLObject) this.d, (SharedPreferences) this.e);
                return;
            case 5:
                ((MediaDataController) this.b).lambda$fillWithAnimatedEmoji$229((boolean[]) this.c, (ArrayList[]) this.d, (ic3) this.e);
                return;
            case 6:
                ((MediaDataController) this.b).lambda$getEmojiSuggestions$221((String[]) this.c, (MediaDataController.KeywordResultCallback) this.d, (ArrayList) this.e);
                return;
            case 7:
                MediaDataController.lambda$getEmojiSuggestions$224((CountDownLatch) this.b, (MediaDataController.KeywordResultCallback) this.c, (ArrayList) this.d, (String) this.e);
                return;
            case 8:
                MediaDataController.lambda$getAnimatedEmojiByKeywords$218((String) this.e, (ArrayList) this.b, (ArrayList) this.c, (Utilities.Callback) this.d);
                return;
            case 9:
                wi3 wi3Var = (wi3) this.b;
                zd5 zd5Var = (zd5) this.c;
                try {
                    zd5Var.m(wi3Var.b((rh3) this.d, (hr2) this.e));
                    return;
                } catch (RuntimeException e) {
                    zd5Var.l(e);
                    return;
                }
            case 10:
                nj3 nj3Var = (nj3) this.b;
                AtomicInteger atomicInteger = (AtomicInteger) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                if (atomicInteger.incrementAndGet() == arrayList.size()) {
                    ArrayList arrayList3 = new ArrayList();
                    int i4 = 0;
                    while (i4 < arrayList2.size()) {
                        hx2 hx2Var = (hx2) arrayList2.get(i4);
                        if (hx2Var != null) {
                            try {
                                bitmap = (Bitmap) lo8.a(hx2Var);
                            } catch (CancellationException | ExecutionException e2) {
                                synchronized (ak7.a) {
                                    Log.d("MediaSessionLegacyStub", ak7.a("Failed to get bitmap", e2));
                                }
                            }
                            zd3 zd3Var = (zd3) arrayList.get(i4);
                            int i5 = yt2.a;
                            String str = !zd3Var.a.equals("") ? bitmap2 : zd3Var.a;
                            he3 he3Var = zd3Var.d;
                            Bitmap bitmap3 = bitmap == null ? bitmap : bitmap2;
                            bundle = he3Var.K;
                            CharSequence charSequence3 = he3Var.a;
                            CharSequence charSequence4 = he3Var.g;
                            CharSequence charSequence5 = he3Var.f;
                            sj2Var = he3Var.L;
                            Integer num2 = he3Var.J;
                            Integer num3 = he3Var.q;
                            int i6 = i3;
                            if (bundle != null) {
                                bundle = new Bundle(bundle);
                            }
                            bundle2 = bundle;
                            i = (num3 != null || num3.intValue() == -1) ? i6 : 1;
                            i2 = num2 == null ? 1 : i6;
                            if (i == 0 || i2 != 0) {
                                if (bundle2 == null) {
                                    bundle2 = new Bundle();
                                }
                                Bundle bundle6 = bundle2;
                                if (i == 0) {
                                    num3.getClass();
                                    num = num2;
                                    bundle6.putLong("android.media.extra.BT_FOLDER_TYPE", yt2.a(num3.intValue()));
                                } else {
                                    num = num2;
                                }
                                if (i2 != 0) {
                                    num.getClass();
                                    bundle6.putLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT", num.intValue());
                                }
                                bundle3 = bundle6;
                            } else {
                                bundle3 = bundle2;
                            }
                            if (!sj2Var.isEmpty()) {
                                if (bundle3 == null) {
                                    bundle3 = new Bundle();
                                }
                                bundle3.putStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST", new ArrayList<>(sj2Var));
                            }
                            charSequence = he3Var.e;
                            if (charSequence == null) {
                                if (bundle3 == null) {
                                    bundle3 = new Bundle();
                                }
                                bundle3.putCharSequence("androidx.media3.mediadescriptioncompat.title", charSequence3);
                                bundle5 = bundle3;
                            } else {
                                int i7 = 3;
                                CharSequence[] charSequenceArr = new CharSequence[3];
                                int i8 = i6;
                                int i9 = i8;
                                while (true) {
                                    int i10 = 2;
                                    if (i8 < i7) {
                                        String[] strArr = ie3.d;
                                        bundle4 = bundle3;
                                        if (i9 < strArr.length) {
                                            int i11 = i9 + 1;
                                            String str2 = strArr[i9];
                                            str2.getClass();
                                            switch (str2.hashCode()) {
                                                case -1853648227:
                                                    if (str2.equals("android.media.metadata.ARTIST")) {
                                                        i10 = i6;
                                                        break;
                                                    }
                                                    i10 = -1;
                                                    break;
                                                case -1850878751:
                                                    if (str2.equals("android.media.metadata.AUTHOR")) {
                                                        i10 = 1;
                                                        break;
                                                    }
                                                    i10 = -1;
                                                    break;
                                                case -1224124471:
                                                    break;
                                                case 194702059:
                                                    if (str2.equals("android.media.metadata.DISPLAY_SUBTITLE")) {
                                                        i10 = 3;
                                                        break;
                                                    }
                                                    i10 = -1;
                                                    break;
                                                case 1058837545:
                                                    if (str2.equals("android.media.metadata.DISPLAY_DESCRIPTION")) {
                                                        i10 = 4;
                                                        break;
                                                    }
                                                    i10 = -1;
                                                    break;
                                                case 1684534006:
                                                    if (str2.equals("android.media.metadata.COMPOSER")) {
                                                        i10 = 5;
                                                        break;
                                                    }
                                                    i10 = -1;
                                                    break;
                                                case 1879671865:
                                                    if (str2.equals("android.media.metadata.ALBUM")) {
                                                        i10 = 6;
                                                        break;
                                                    }
                                                    i10 = -1;
                                                    break;
                                                case 1897146402:
                                                    if (str2.equals("android.media.metadata.TITLE")) {
                                                        i10 = 7;
                                                        break;
                                                    }
                                                    i10 = -1;
                                                    break;
                                                case 1965214221:
                                                    if (str2.equals("android.media.metadata.ALBUM_ARTIST")) {
                                                        i10 = 8;
                                                        break;
                                                    }
                                                    i10 = -1;
                                                    break;
                                                default:
                                                    i10 = -1;
                                                    break;
                                            }
                                            switch (i10) {
                                                case 0:
                                                    charSequence2 = he3Var.b;
                                                    break;
                                                case 1:
                                                default:
                                                    charSequence2 = null;
                                                    break;
                                                case 2:
                                                    charSequence2 = he3Var.A;
                                                    break;
                                                case 3:
                                                    charSequence2 = charSequence5;
                                                    break;
                                                case 4:
                                                    charSequence2 = charSequence4;
                                                    break;
                                                case 5:
                                                    charSequence2 = he3Var.B;
                                                    break;
                                                case 6:
                                                    charSequence2 = he3Var.c;
                                                    break;
                                                case 7:
                                                    charSequence2 = charSequence3;
                                                    break;
                                                case 8:
                                                    charSequence2 = he3Var.d;
                                                    break;
                                            }
                                            if (!TextUtils.isEmpty(charSequence2)) {
                                                charSequenceArr[i8] = charSequence2;
                                                i8++;
                                            }
                                            i9 = i11;
                                            bundle3 = bundle4;
                                            i7 = 3;
                                        }
                                    } else {
                                        bundle4 = bundle3;
                                    }
                                }
                                charSequence = charSequenceArr[i6];
                                charSequence5 = charSequenceArr[1];
                                charSequence4 = charSequenceArr[2];
                                bundle5 = bundle4;
                            }
                            arrayList3.add(new li3(new hd3(str, charSequence, charSequence5, charSequence4, bitmap3, he3Var.n, bundle5, zd3Var.f.a), i4 != -1 ? -1L : i4));
                            i4++;
                            i3 = i6;
                            bitmap2 = null;
                        }
                        bitmap = bitmap2;
                        zd3 zd3Var2 = (zd3) arrayList.get(i4);
                        int i52 = yt2.a;
                        if (!zd3Var2.a.equals("")) {
                        }
                        he3 he3Var2 = zd3Var2.d;
                        if (bitmap == null) {
                        }
                        bundle = he3Var2.K;
                        CharSequence charSequence32 = he3Var2.a;
                        CharSequence charSequence42 = he3Var2.g;
                        CharSequence charSequence52 = he3Var2.f;
                        sj2Var = he3Var2.L;
                        Integer num22 = he3Var2.J;
                        Integer num32 = he3Var2.q;
                        int i62 = i3;
                        if (bundle != null) {
                        }
                        bundle2 = bundle;
                        if (num32 != null) {
                        }
                        if (num22 == null) {
                        }
                        if (i == 0) {
                        }
                        if (bundle2 == null) {
                        }
                        Bundle bundle62 = bundle2;
                        if (i == 0) {
                        }
                        if (i2 != 0) {
                        }
                        bundle3 = bundle62;
                        if (!sj2Var.isEmpty()) {
                        }
                        charSequence = he3Var2.e;
                        if (charSequence == null) {
                        }
                        arrayList3.add(new li3(new hd3(str, charSequence, charSequence52, charSequence42, bitmap3, he3Var2.n, bundle5, zd3Var2.f.a), i4 != -1 ? -1L : i4));
                        i4++;
                        i3 = i62;
                        bitmap2 = null;
                    }
                    ((pj3) nj3Var.e).o.J(arrayList3);
                    return;
                }
                return;
            case 11:
                wi3 wi3Var2 = (wi3) this.b;
                mk3 mk3Var = (mk3) this.c;
                rh3 rh3Var = (rh3) this.d;
                List list = (List) this.e;
                if (wi3Var2.i()) {
                    return;
                }
                wi3Var2.t();
                mk3Var.b(wi3Var2.t, rh3Var, list);
                return;
            case 12:
                rk3 rk3Var = (rk3) this.b;
                wi3 wi3Var3 = (wi3) this.c;
                rh3 rh3Var2 = (rh3) this.d;
                lh2 lh2Var = (lh2) this.e;
                if (wi3Var3.i()) {
                    rk3Var.c.remove(rh3Var2);
                    q09.a(lh2Var);
                    return;
                } else {
                    hx2 l = wi3Var3.l(rh3Var2);
                    l.a(new z42(l, new ir5(rk3Var, rh3Var2, wi3Var3, lh2Var, false, (byte) 12), (byte) 0), new zr0(rk3Var, b));
                    return;
                }
            case 13:
                wi3 wi3Var4 = (wi3) this.b;
                gs5 gs5Var = (gs5) this.c;
                m01 m01Var = (m01) this.d;
                hx2 hx2Var2 = (hx2) this.e;
                if (wi3Var4.i()) {
                    gs5Var.l(null);
                    return;
                }
                try {
                    m01Var.accept(hx2Var2);
                    gs5Var.l(null);
                    return;
                } catch (Throwable th) {
                    gs5Var.m(th);
                    return;
                }
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                MessagePrivateSeenView.g((TLRPC.TL_error) this.c, (ButtonWithCounterView) this.b, (BottomSheet) this.d, (Runnable) this.e);
                return;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                ((MessagesController) this.b).lambda$getDifference$375((TLRPC.updates_Difference) this.c, (m33) this.d, (m33) this.e);
                return;
            case 16:
                ((MessagesController) this.b).lambda$getDifference$374((ArrayList) this.c, (TLRPC.updates_Difference) this.d, (m33) this.e);
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                ((MessagesController) this.b).lambda$createChat$273((TLRPC.TL_error) this.c, (BaseFragment) this.d, (TLRPC.TL_channels_createChannel) this.e);
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                ((MessagesController) this.b).lambda$createChat$270((TLRPC.TL_error) this.c, (BaseFragment) this.d, (TLRPC.TL_messages_createChat) this.e);
                return;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                ((MessagesController) this.b).lambda$setUserAdminRole$117((TLRPC.TL_error) this.c, (BaseFragment) this.d, (TLRPC.TL_messages_editChatAdmin) this.e);
                return;
            case 20:
                ((MessagesController) this.b).lambda$addUsersToChannel$286((TLRPC.TL_error) this.c, (BaseFragment) this.d, (TLRPC.TL_channels_inviteToChannel) this.e);
                return;
            case 21:
                ((MessagesController) this.b).lambda$completeDialogsReset$224((TLRPC.messages_Dialogs) this.c, (m33) this.d, (m33) this.e);
                return;
            case 22:
                ((MessagesController) this.b).lambda$saveThemeToServer$131((String) this.e, (Theme.ThemeAccent) this.c, (Theme.ThemeInfo) this.d);
                return;
            case 23:
                ((MessagesStorage) this.b).lambda$markMessagesAsRead$240((LongSparseIntArray) this.c, (LongSparseIntArray) this.d, (SparseIntArray) this.e);
                return;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                ((MessagesStorage) this.b).lambda$putEncryptedChat$199((TLRPC.EncryptedChat) this.c, (TLRPC.User) this.d, (TLRPC.Dialog) this.e);
                return;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                ((MessagesStorage) this.b).lambda$addRecentLocalFile$99((TLRPC.Document) this.c, (String) this.e, (String) this.d);
                return;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                NativeInstance.c((NativeInstance) this.b, (int[]) this.c, (float[]) this.d, (boolean[]) this.e);
                return;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                NewsLinks.W((NewsLinks) this.b, (Browser.Progress) this.c, (TLObject) this.d, (Utilities.Callback) this.e);
                return;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                n74 n74Var = (n74) this.b;
                l74 l74Var = (l74) this.c;
                lj3 lj3Var = (lj3) this.d;
                String str3 = (String) this.e;
                if (n74Var.a) {
                    return;
                }
                l74Var.a(lj3Var, str3);
                return;
            default:
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap = (HashMap) this.b;
                String str4 = (String) this.e;
                b04 b04Var = (b04) this.c;
                if (tLObject instanceof sb4) {
                    sb4 sb4Var = (sb4) tLObject;
                    hashMap.put(str4, new pc4(sb4Var.a, sb4Var.b, sb4Var.c));
                }
                b04Var.run();
                return;
        }
    }

    public /* synthetic */ g33(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ g33(byte b, Object obj, Object obj2, String str, NotificationCenter.NotificationCenterDelegate notificationCenterDelegate) {
        this.a = b;
        this.b = notificationCenterDelegate;
        this.e = str;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ g33(MessagesStorage messagesStorage, TLRPC.Document document, String str, String str2) {
        this.a = (byte) 25;
        this.b = messagesStorage;
        this.c = document;
        this.e = str;
        this.d = str2;
    }

    public /* synthetic */ g33(TLObject tLObject, HashMap hashMap, String str, b04 b04Var) {
        this.a = (byte) 29;
        this.d = tLObject;
        this.b = hashMap;
        this.e = str;
        this.c = b04Var;
    }

    public /* synthetic */ g33(TLRPC.TL_error tL_error, ButtonWithCounterView buttonWithCounterView, BottomSheet bottomSheet, Runnable runnable) {
        this.a = (byte) 14;
        this.c = tL_error;
        this.b = buttonWithCounterView;
        this.d = bottomSheet;
        this.e = runnable;
    }
}
