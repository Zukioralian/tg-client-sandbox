package org.telegram.ui.Opexgram;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.EmojiPacksAlert;

/* loaded from: classes4.dex */
public final /* synthetic */ class ax0 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ax0(Runnable runnable, TL_stars.TL_starGiftUnique tL_starGiftUnique, String str, int i) {
        this.a = (byte) 4;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = str;
        this.e = runnable;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0065  */
    @Override // org.telegram.messenger.Utilities.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run(java.lang.Object r9) {
        /*
            r8 = this;
            byte r0 = r8.a
            int r1 = r8.b
            java.lang.Object r2 = r8.e
            java.lang.Object r3 = r8.d
            java.lang.Object r8 = r8.c
            switch(r0) {
                case 0: goto Lc4;
                case 1: goto Lb8;
                case 2: goto Lac;
                case 3: goto La0;
                case 4: goto L94;
                case 5: goto L3d;
                case 6: goto L31;
                case 7: goto L25;
                case 8: goto L19;
                default: goto Ld;
            }
        Ld:
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String[] r3 = (java.lang.String[]) r3
            org.telegram.messenger.Utilities$Callback r2 = (org.telegram.messenger.Utilities.Callback) r2
            java.lang.Integer r9 = (java.lang.Integer) r9
            org.telegram.ui.VoiceLive.VoiceLiveController.f(r8, r3, r2, r1, r9)
            return
        L19:
            org.telegram.ui.Components.ButtonSpan$TextViewButtons r8 = (org.telegram.ui.Components.ButtonSpan.TextViewButtons) r8
            android.content.Context r3 = (android.content.Context) r3
            org.telegram.ui.ActionBar.Theme$ResourcesProvider r2 = (org.telegram.ui.ActionBar.Theme.ResourcesProvider) r2
            org.telegram.tgnet.tl.TL_stars$SavedStarGift r9 = (org.telegram.tgnet.tl.TL_stars.SavedStarGift) r9
            org.telegram.ui.Stars.StarsIntroActivity.q0(r8, r1, r3, r2, r9)
            return
        L25:
            org.telegram.ui.iv.RichTextCell r8 = (org.telegram.ui.iv.RichTextCell) r8
            org.telegram.ui.iv.BlockRow r3 = (org.telegram.ui.iv.BlockRow) r3
            java.lang.String r2 = (java.lang.String) r2
            android.text.SpannableString r9 = (android.text.SpannableString) r9
            org.telegram.ui.iv.RichTextCell.h(r8, r1, r3, r2, r9)
            return
        L31:
            org.telegram.ui.PhotoViewer r8 = (org.telegram.ui.PhotoViewer) r8
            org.telegram.messenger.TranslateController r3 = (org.telegram.messenger.TranslateController) r3
            org.telegram.messenger.MessageObject r2 = (org.telegram.messenger.MessageObject) r2
            java.lang.String r9 = (java.lang.String) r9
            org.telegram.ui.PhotoViewer.F0(r8, r1, r3, r2, r9)
            return
        L3d:
            org.telegram.ui.Components.EditTextBoldCursor r8 = (org.telegram.ui.Components.EditTextBoldCursor) r8
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            android.text.Editable r8 = r8.getText()
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            r4 = 0
            if (r0 != 0) goto L5d
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L5d
            java.lang.String r8 = r8.trim()     // Catch: java.lang.Throwable -> L5d
            int r8 = java.lang.Integer.parseInt(r8)     // Catch: java.lang.Throwable -> L5d
            goto L5e
        L5d:
            r8 = r4
        L5e:
            r0 = r4
        L5f:
            int r5 = r3.size()
            if (r0 >= r5) goto L93
            java.lang.Object r5 = r2.get(r0)
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            java.lang.Object r6 = r3.get(r0)
            r74 r6 = (org.telegram.ui.Opexgram.r74) r6
            r7 = 1
            if (r1 <= 0) goto L7d
            if (r5 != r1) goto L7d
            if (r8 < r1) goto L7f
            goto L80
        L7d:
            if (r8 == r5) goto L80
        L7f:
            r7 = r4
        L80:
            boolean r5 = r9.booleanValue()
            r6.n = r7
            if (r5 != 0) goto L8d
            org.telegram.ui.Components.AnimatedFloat r5 = r6.e
            r5.force(r7)
        L8d:
            r6.invalidate()
            int r0 = r0 + 1
            goto L5f
        L93:
            return
        L94:
            org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique r8 = (org.telegram.tgnet.tl.TL_stars.TL_starGiftUnique) r8
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            org.telegram.ui.Gifts.OnchainGiftSale.h(r1, r8, r3, r2, r9)
            return
        La0:
            org.telegram.ui.LaunchActivity r8 = (org.telegram.ui.LaunchActivity) r8
            java.lang.Runnable r3 = (java.lang.Runnable) r3
            java.lang.Long r2 = (java.lang.Long) r2
            org.telegram.tgnet.tl.TL_stories$TL_storyAlbum r9 = (org.telegram.tgnet.tl.TL_stories.TL_storyAlbum) r9
            org.telegram.ui.LaunchActivity.H2(r8, r3, r2, r1, r9)
            return
        Lac:
            org.telegram.messenger.Utilities$Callback r3 = (org.telegram.messenger.Utilities.Callback) r3
            org.telegram.ui.ActionBar.BaseFragment r8 = (org.telegram.ui.ActionBar.BaseFragment) r8
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            org.telegram.ui.TON.GramEarningsWithdraw.h(r3, r8, r1, r2, r9)
            return
        Lb8:
            org.telegram.ui.Components.EmojiPacksAlert r8 = (org.telegram.ui.Components.EmojiPacksAlert) r8
            int[] r3 = (int[]) r3
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            org.telegram.ui.Components.EmojiPacksAlert.m0(r8, r3, r1, r2, r9)
            return
        Lc4:
            org.telegram.ui.ActionBar.BaseFragment r8 = (org.telegram.ui.ActionBar.BaseFragment) r8
            org.telegram.tgnet.TLRPC$Chat r3 = (org.telegram.tgnet.TLRPC.Chat) r3
            org.telegram.tgnet.TLRPC$Chat r2 = (org.telegram.tgnet.TLRPC.Chat) r2
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            org.telegram.ui.community.CommunityUtils.g(r8, r1, r3, r2, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Opexgram.ax0.run(java.lang.Object):void");
    }

    public /* synthetic */ ax0(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public /* synthetic */ ax0(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ ax0(Utilities.Callback callback, BaseFragment baseFragment, int i, Runnable runnable) {
        this.a = (byte) 2;
        this.d = callback;
        this.c = baseFragment;
        this.b = i;
        this.e = runnable;
    }

    public /* synthetic */ ax0(EmojiPacksAlert emojiPacksAlert, int[] iArr, int i, ArrayList arrayList) {
        this.a = (byte) 1;
        this.c = emojiPacksAlert;
        this.d = iArr;
        this.b = i;
        this.e = arrayList;
    }
}
