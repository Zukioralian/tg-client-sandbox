package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.FileLoader;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.ImageLocation;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.NotificationCenter;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.ScaleStateListAnimator;
import org.telegram.ui.Components.SizeNotifierFrameLayout;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;

public final class i75 extends BottomSheet implements NotificationCenter.NotificationCenterDelegate {
    public static final int[] X = {1, 2, 4, 8, 16, 32};
    public static final int[] Y = {org.telegram.messenger.R.drawable.msg_contacts_name, org.telegram.messenger.R.drawable.msg_openprofile, org.telegram.messenger.R.drawable.menu_photo_off_24, org.telegram.messenger.R.drawable.msg_reactions, org.telegram.messenger.R.drawable.msg_contacts_time, org.telegram.messenger.R.drawable.msg_markread};
    public static final int[] Z = {org.telegram.messenger.R.string.OpexgramQuoteHideName, org.telegram.messenger.R.string.OpexgramQuoteHideAvatar, org.telegram.messenger.R.string.OpexgramQuoteHideMedia, org.telegram.messenger.R.string.OpexgramQuoteHideReactions, org.telegram.messenger.R.string.OpexgramQuoteHideTime, org.telegram.messenger.R.string.OpexgramQuoteHideStatus};
    public final f75 E;
    public final f75 F;
    public Bitmap G;
    public Bitmap H;
    public File I;
    public File J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public long P;
    public int Q;
    public int R;
    public long S;
    public long T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final ChatActivity a;
    public final ArrayList b;
    public final int c;
    public final r75 d;
    public final ir5 e;
    public final FrameLayout f;
    public final ScrollView h;
    public final ImageView l;
    public final RadialProgressView n;
    public final TextView p;
    public final TextView r;
    public final View[] s;
    public final ImageView[] t;
    public final ArrayList v;
    public final HashSet w;
    public final f75 x;
    public final f75 z;

    public i75(ChatActivity chatActivity, ArrayList arrayList) {
        super(chatActivity.getParentActivity(), false, chatActivity.getResourceProvider());
        this.e = new ir5((byte) 19);
        this.s = new View[6];
        this.t = new ImageView[6];
        this.v = new ArrayList();
        this.w = new HashSet();
        this.x = new f75(this, (byte) 5);
        this.z = new f75(this, (byte) 6);
        this.E = new f75(this, (byte) 7);
        this.F = new f75(this, (byte) 8);
        this.K = -1;
        this.L = -1;
        this.S = 280L;
        this.a = chatActivity;
        this.b = arrayList;
        this.c = chatActivity.getCurrentAccount();
        Context context = getContext();
        int themedColor = getThemedColor(Theme.key_dialogBackground);
        int themedColor2 = getThemedColor(Theme.key_dialogTextBlack);
        int multAlpha = Theme.multAlpha(themedColor2, 0.06f);
        setBackgroundColor(themedColor);
        fixNavigationBar(themedColor);
        LinearLayout m = of4.m(context, 1);
        m.setPadding(AndroidUtilities.dp(14.0f), AndroidUtilities.dp(10.0f), AndroidUtilities.dp(14.0f), AndroidUtilities.dp(12.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        frameLayout.setMinimumHeight(AndroidUtilities.dp(120.0f));
        int dp = AndroidUtilities.dp(14.0f);
        aa4 aa4Var = eh5.a;
        frameLayout.setBackground(Theme.createRoundRectDrawable(xl4.a(1, dp), multAlpha));
        frameLayout.setOutlineProvider(new u73((byte) 1));
        frameLayout.setClipToOutline(true);
        ScrollView scrollView = new ScrollView(context);
        this.h = scrollView;
        scrollView.setVerticalScrollBarEnabled(true);
        scrollView.setOverScrollMode(2);
        scrollView.setOnTouchListener(new am0((byte) 22));
        ImageView imageView = new ImageView(context);
        this.l = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        scrollView.addView(imageView, new FrameLayout.LayoutParams(-1, -2));
        scrollView.setVisibility(8);
        frameLayout.addView(scrollView, LayoutHelper.createFrame(-1, -2, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, this.resourcesProvider);
        this.n = radialProgressView;
        radialProgressView.setSize(AndroidUtilities.dp(28.0f));
        radialProgressView.setProgressColor(getThemedColor(Theme.key_featuredStickers_addButton));
        frameLayout.addView(radialProgressView, LayoutHelper.createFrame(40, 40, 17));
        TextView textView = new TextView(context);
        this.p = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(getThemedColor(Theme.key_dialogTextGray3));
        textView.setGravity(17);
        textView.setText(LocaleController.getString(org.telegram.messenger.R.string.OpexgramQuoteEmpty));
        textView.setVisibility(8);
        frameLayout.addView(textView, LayoutHelper.createFrame(-1, -2.0f, 17, 16.0f, 0.0f, 16.0f, 0.0f));
        m.addView(frameLayout, LayoutHelper.createLinear(-1, -2));
        r75 r75Var = new r75(chatActivity, context);
        this.d = r75Var;
        r75Var.y = new f75(this, (byte) 9);
        h75 h75Var = new h75(this, context);
        h75Var.setVisibility(4);
        h75Var.addView(r75Var);
        m.addView((View) h75Var, LayoutHelper.createLinear(0, 0));
        TextView textView2 = new TextView(context);
        this.r = textView2;
        textView2.setTextSize(1, 12.0f);
        textView2.setTextColor(Theme.multAlpha(themedColor2, 0.45f));
        textView2.setGravity(17);
        textView2.setSingleLine(true);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        m.addView(textView2, LayoutHelper.createLinear(-1, -2, 0.0f, 8.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        int i = 0;
        while (true) {
            int[] iArr = X;
            if (i >= 6) {
                break;
            }
            int i2 = iArr[i];
            FrameLayout frameLayout2 = new FrameLayout(context);
            String string = LocaleController.getString(Z[i]);
            frameLayout2.setContentDescription(string);
            if (Build.VERSION.SDK_INT >= 26) {
                frameLayout2.setTooltipText(string);
            }
            ImageView imageView2 = new ImageView(context);
            imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            imageView2.setImageResource(Y[i]);
            frameLayout2.addView(imageView2, LayoutHelper.createFrame(20, 20, 17));
            frameLayout2.setOnClickListener(new e65(this, i2, (byte) 1));
            ScaleStateListAnimator.apply(frameLayout2, 0.1f, 1.5f);
            linearLayout.addView(frameLayout2, LayoutHelper.createLinear(44, 34, 0, i == 0 ? 0 : 6, 0, 0, 0));
            this.s[i] = frameLayout2;
            this.t[i] = imageView2;
            i++;
        }
        m.addView(linearLayout, LayoutHelper.createLinear(-2, -2, 1, 0, 12, 0, 0));
        ButtonWithCounterView buttonWithCounterView = new ButtonWithCounterView(context, true, this.resourcesProvider);
        buttonWithCounterView.setText(LocaleController.getString(org.telegram.messenger.R.string.Send), false);
        buttonWithCounterView.setOnClickListener(new w35(this, (byte) 2));
        buttonWithCounterView.setEnabled(l0(false));
        buttonWithCounterView.setAlpha(l0(false) ? 1.0f : 0.5f);
        m.addView(buttonWithCounterView, LayoutHelper.createLinear(-1, 48, 0.0f, 14.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(48);
        k0(linearLayout2, context, multAlpha, themedColor2, org.telegram.messenger.R.drawable.msg_forward, LocaleController.getString(org.telegram.messenger.R.string.Forward), new f75(this, (byte) 0), true);
        k0(linearLayout2, context, multAlpha, themedColor2, org.telegram.messenger.R.drawable.msg_filehq, LocaleController.getString(org.telegram.messenger.R.string.AttachDocument), new f75(this, (byte) 1), l0(true));
        int i3 = org.telegram.messenger.R.drawable.msg_sticker;
        String string2 = LocaleController.getString(org.telegram.messenger.R.string.AttachSticker);
        Runnable f75Var = new f75(this, (byte) 2);
        ChatActivity chatActivity2 = this.a;
        TLGen_Chat currentChat = chatActivity2.getCurrentChat();
        k0(linearLayout2, context, multAlpha, themedColor2, i3, string2, f75Var, (chatActivity2.getChatMode() == 1 || chatActivity2.isInPreviewMode() || (currentChat != null && !ChatObject.canSendStickers(currentChat))) ? false : true);
        k0(linearLayout2, context, multAlpha, themedColor2, org.telegram.messenger.R.drawable.msg_copy, LocaleController.getString(org.telegram.messenger.R.string.Copy), new f75(this, (byte) 3), true);
        k0(linearLayout2, context, multAlpha, themedColor2, org.telegram.messenger.R.drawable.msg_shareout, LocaleController.getString(org.telegram.messenger.R.string.ShareFile), new f75(this, (byte) 4), true);
        m.addView(linearLayout2, LayoutHelper.createLinear(-1, -2, 0.0f, 14.0f, 0.0f, 0.0f));
        ScrollView scrollView2 = new ScrollView(context);
        scrollView2.setFillViewport(true);
        scrollView2.setVerticalScrollBarEnabled(false);
        scrollView2.addView(m, new FrameLayout.LayoutParams(-1, -2));
        setCustomView(scrollView2);
        ql4.c();
        if (ql4.e == 0) {
            SizeNotifierFrameLayout contentView = chatActivity.getContentView();
            Bitmap bitmap = null;
            View view = contentView == null ? null : contentView.backgroundView;
            if (view != null && view.getWidth() > 0 && view.getHeight() > 0) {
                try {
                    Bitmap createBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
                    view.draw(new Canvas(createBitmap));
                    bitmap = createBitmap;
                } catch (Throwable th) {
                    FileLog.e(th);
                }
            }
            this.G = bitmap;
        }
        RecyclerListView chatListView = chatActivity.getChatListView();
        r75 r75Var2 = this.d;
        int measuredWidth = (chatListView == null || chatListView.getMeasuredWidth() <= 0) ? AndroidUtilities.displaySize.x : chatListView.getMeasuredWidth();
        if (r75Var2.x != measuredWidth) {
            r75Var2.x = measuredWidth;
            r75Var2.requestLayout();
        }
        v0();
        w0();
        Utilities.globalQueue.postRunnable(new tf4((byte) 28));
    }

    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != NotificationCenter.fileLoaded || objArr.length <= 0) {
            return;
        }
        if (this.w.remove(objArr[0])) {
            f75 f75Var = this.E;
            AndroidUtilities.cancelRunOnUIThread(f75Var);
            AndroidUtilities.runOnUIThread(f75Var, 220L);
        }
    }

    @Override // org.telegram.ui.ActionBar.BottomSheet, android.app.Dialog, android.content.DialogInterface, org.telegram.ui.ActionBar.BaseFragment.AttachedSheet
    public final void dismiss() {
        super.dismiss();
        if (this.W) {
            return;
        }
        this.W = true;
        NotificationCenter.getInstance(this.c).removeObserver(this, NotificationCenter.fileLoaded);
        AndroidUtilities.cancelRunOnUIThread(this.x);
        AndroidUtilities.cancelRunOnUIThread(this.z);
        AndroidUtilities.cancelRunOnUIThread(this.E);
        AndroidUtilities.cancelRunOnUIThread(this.F);
        this.d.y = null;
        this.v.clear();
        Bitmap bitmap = this.G;
        if (bitmap != null) {
            bitmap.recycle();
            this.G = null;
        }
    }

    public final void k0(LinearLayout linearLayout, Context context, int i, int i2, int i3, String str, Runnable runnable, boolean z) {
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        linearLayout2.setContentDescription(str);
        FrameLayout frameLayout = new FrameLayout(context);
        int dp = AndroidUtilities.dp(22.0f);
        aa4 aa4Var = eh5.a;
        frameLayout.setBackground(Theme.createSimpleSelectorRoundRectDrawable(xl4.a(5, dp), i, Theme.multAlpha(getThemedColor(Theme.key_listSelector), 0.6f)));
        frameLayout.setDuplicateParentStateEnabled(true);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(i3);
        imageView.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, LayoutHelper.createFrame(22, 22, 17));
        linearLayout2.addView(frameLayout, LayoutHelper.createLinear(44, 44));
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(1, 12.0f);
        textView.setTextColor(Theme.multAlpha(i2, 0.7f));
        textView.setGravity(17);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout2.addView(textView, LayoutHelper.createLinear(-1, -2, 2.0f, 6.0f, 2.0f, 0.0f));
        linearLayout2.setEnabled(z);
        linearLayout2.setAlpha(z ? 1.0f : 0.4f);
        linearLayout2.setOnClickListener(new ii(runnable, (byte) 20));
        ScaleStateListAnimator.apply(linearLayout2, 0.1f, 1.5f);
        linearLayout.addView(linearLayout2, LayoutHelper.createLinear(0, -2, 1.0f));
    }

    public final boolean l0(boolean z) {
        ChatActivity chatActivity = this.a;
        TLGen_Chat currentChat = chatActivity.getCurrentChat();
        if (chatActivity.getChatMode() == 1 || chatActivity.isInPreviewMode()) {
            return false;
        }
        if (currentChat == null) {
            return true;
        }
        return z ? ChatObject.canSendDocument(currentChat) : ChatObject.canSendPhoto(currentChat);
    }

    public final void m0() {
        Bitmap bitmap = this.H;
        int i = this.M;
        if (bitmap == null || this.K == i || this.L == i) {
            return;
        }
        this.L = i;
        Utilities.globalQueue.postRunnable(new b25(this, bitmap, i, (byte) 2));
    }

    public final void n0() {
        if (this.W) {
            return;
        }
        x93.t(org.telegram.messenger.R.string.OpexgramQuoteFailed, BulletinFactory.of(this.container, this.resourcesProvider), org.telegram.messenger.R.raw.error);
    }

    public final void o0() {
        dismiss();
        x93.t(org.telegram.messenger.R.string.OpexgramQuoteSent, BulletinFactory.of(this.a), org.telegram.messenger.R.raw.forward);
    }

    @Override // org.telegram.ui.ActionBar.BottomSheet
    public final void onOpenAnimationEnd() {
        super.onOpenAnimationEnd();
        u0();
    }

    public final z65 p0() {
        ChatActivity chatActivity = this.a;
        return new z65(this.c, chatActivity.getDialogId(), chatActivity.getThreadMessage(), chatActivity.getMessageChatSendParams());
    }

    public final /* synthetic */ void q0(Boolean bool) {
        if (this.W) {
            return;
        }
        if (bool.booleanValue()) {
            of4.w(BulletinFactory.of(this.container, this.resourcesProvider), org.telegram.messenger.R.string.OpexgramQuoteCopied);
        } else {
            n0();
        }
    }

    public final /* synthetic */ void r0(File file, z65 z65Var) {
        if (file != null) {
            a75.d(z65Var, file, "image/webp");
            o0();
        } else {
            x93.t(org.telegram.messenger.R.string.OpexgramQuoteStickerTooBig, BulletinFactory.of(this.container, this.resourcesProvider), org.telegram.messenger.R.raw.error);
        }
    }

    public final void s0() {
        if (this.W || !this.U) {
            return;
        }
        int i = this.R + 1;
        this.R = i;
        ql4.c();
        int i2 = ql4.g;
        Utilities.globalQueue.postRunnable(new b01(this, new ArrayList(this.b), i2, i, (byte) 8));
    }

    @Override // org.telegram.ui.ActionBar.BottomSheet, android.app.Dialog
    public final void show() {
        super.show();
        NotificationCenter.getInstance(this.c).addObserver(this, NotificationCenter.fileLoaded);
        AndroidUtilities.runOnUIThread(this.F, 450L);
    }

    public final void t0(long j) {
        this.V = true;
        f75 f75Var = this.x;
        AndroidUtilities.cancelRunOnUIThread(f75Var);
        AndroidUtilities.runOnUIThread(f75Var, j);
    }

    public final void u0() {
        ArrayList arrayList;
        TLRPC.PhotoSize closestPhotoSizeWithSize;
        AndroidUtilities.cancelRunOnUIThread(this.F);
        if (this.U || this.W) {
            return;
        }
        this.U = true;
        FileLoader fileLoader = FileLoader.getInstance(this.c);
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            MessageObject messageObject = (MessageObject) arrayList2.get(i);
            if (messageObject.type == 1 && (arrayList = messageObject.photoThumbs) != null && !messageObject.mediaExists && (closestPhotoSizeWithSize = FileLoader.getClosestPhotoSizeWithSize(arrayList, AndroidUtilities.getPhotoSize())) != null && !fileLoader.getPathToAttach(closestPhotoSizeWithSize, true).exists()) {
                this.w.add(FileLoader.getAttachFileName(closestPhotoSizeWithSize));
                fileLoader.loadFile(ImageLocation.getForObject(closestPhotoSizeWithSize, messageObject.photoThumbsObject), messageObject, "jpg", 3, 0);
            }
            i = i2;
        }
        s0();
    }

    public final void v0() {
        ql4.c();
        int i = ql4.g;
        int themedColor = getThemedColor(Theme.key_featuredStickers_addButton);
        int themedColor2 = getThemedColor(Theme.key_featuredStickers_buttonText);
        int themedColor3 = getThemedColor(Theme.key_dialogTextBlack);
        for (int i2 = 0; i2 < 6; i2++) {
            boolean z = (X[i2] & i) != 0;
            View[] viewArr = this.s;
            View view = viewArr[i2];
            int dp = AndroidUtilities.dp(17.0f);
            aa4 aa4Var = eh5.a;
            view.setBackground(Theme.createSimpleSelectorRoundRectDrawable(xl4.a(5, dp), z ? themedColor : Theme.multAlpha(themedColor3, 0.06f), Theme.multAlpha(getThemedColor(Theme.key_listSelector), 0.6f)));
            this.t[i2].setColorFilter(new PorterDuffColorFilter(z ? themedColor2 : Theme.multAlpha(themedColor3, 0.6f), PorterDuff.Mode.SRC_IN));
            viewArr[i2].setSelected(z);
        }
    }

    public final void w0() {
        r75 r75Var = this.d;
        StringBuilder sb = new StringBuilder(LocaleController.formatPluralString("messages", r75Var.d() > 0 ? r75Var.d() : this.b.size(), new Object[0]));
        Bitmap bitmap = this.H;
        if (bitmap != null && this.I != null && this.K == this.M) {
            sb.append(" \u00b7 ");
            sb.append(AndroidUtilities.formatFileSize(this.I.length()));
        } else if (bitmap != null) {
            sb.append(" \u00b7 ");
            sb.append(this.H.getWidth());
            sb.append((char) 215);
            sb.append(this.H.getHeight());
        }
        this.r.setText(sb);
    }

    public final void x0(Utilities.Callback callback) {
        if (this.H == null) {
            n0();
            return;
        }
        File file = this.I;
        if (file != null && this.K == this.M) {
            callback.run(file);
            return;
        }
        this.v.add(new k72(this, callback, (byte) 28));
        AndroidUtilities.cancelRunOnUIThread(this.z);
        m0();
    }

    public final void y0(Utilities.Callback callback) {
        ql4.c();
        if (ql4.e != 1) {
            x0(callback);
            return;
        }
        Bitmap bitmap = this.H;
        if (bitmap == null) {
            n0();
        } else {
            Utilities.globalQueue.postRunnable(new x65(this, bitmap, getThemedColor(Theme.key_windowBackgroundWhite), callback, (byte) 1));
        }
    }
}
