package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.Emoji;
import org.telegram.messenger.FileLoader;
import org.telegram.messenger.ImageLocation;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.R;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.BackupImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.ScaleStateListAnimator;
import org.telegram.ui.Components.UItem;

public final class f84 extends y84 {
    public static final int[] I = {R.drawable.msg_info, R.drawable.msg_translate, R.drawable.msg_emoji_objects, R.drawable.msg_location, R.drawable.msg_report};
    public boolean E;
    public boolean F;
    public int G;
    public n74 H;
    public final MessageObject p;
    public final ArrayList r;
    public final ArrayList s;
    public final FrameLayout t;
    public final g84 v;
    public final EditTextBoldCursor w;
    public final ImageView x;
    public byte[] z;

    /* JADX WARN: Multi-variable type inference failed */
    public f84(BaseFragment baseFragment, MessageObject messageObject) {
        super(baseFragment, true);
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.p = messageObject;
        ((BottomSheet) this).smoothKeyboardAnimationEnabled = true;
        Context context = getContext();
        ((y84) this).b.a(LocaleController.getString(R.string.OpexgramAiImageHint), LocaleController.getString(R.string.OpexgramAiImageAction));
        FrameLayout frameLayout = new FrameLayout(context);
        this.t = frameLayout;
        BackupImageView backupImageView = new BackupImageView(context);
        backupImageView.setRoundRadius(AndroidUtilities.dp(10.0f));
        ArrayList<TLRPC.PhotoSize> arrayList = messageObject.photoThumbs;
        TLRPC.PhotoSize closestPhotoSizeWithSize = arrayList == null ? null : FileLoader.getClosestPhotoSizeWithSize(arrayList, 1000);
        ArrayList<TLRPC.PhotoSize> arrayList2 = messageObject.photoThumbs;
        TLRPC.PhotoSize closestPhotoSizeWithSize2 = arrayList2 == null ? null : FileLoader.getClosestPhotoSizeWithSize(arrayList2, 90);
        if (closestPhotoSizeWithSize != null) {
            backupImageView.setImage(ImageLocation.getForObject(closestPhotoSizeWithSize, messageObject.photoThumbsObject), "480_480", ImageLocation.getForObject(closestPhotoSizeWithSize2, messageObject.photoThumbsObject), "90_90", 0, messageObject);
        }
        frameLayout.addView((View) backupImageView, (ViewGroup.LayoutParams) LayoutHelper.createFrame(-1, 160.0f, 48, 16.0f, 6.0f, 16.0f, 4.0f));
        this.v = new g84(context, ((BottomSheet) this).resourcesProvider);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setPadding(AndroidUtilities.dp(10.0f), AndroidUtilities.dp(8.0f), AndroidUtilities.dp(10.0f), AndroidUtilities.dp(8.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        int dp = AndroidUtilities.dp(20.0f);
        aa4 aa4Var = eh5.a;
        frameLayout3.setBackground(Theme.createRoundRectDrawable(xl4.a(1, dp), Theme.getColor(Theme.key_dialogSearchBackground, ((BottomSheet) this).resourcesProvider)));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.w = editTextBoldCursor;
        editTextBoldCursor.setBackground(null);
        EditTextBoldCursor editTextBoldCursor2 = this.w;
        int i = Theme.key_dialogTextBlack;
        editTextBoldCursor2.setTextColor(Theme.getColor(i, ((BottomSheet) this).resourcesProvider));
        this.w.setHintTextColor(Theme.getColor(Theme.key_dialogTextHint, ((BottomSheet) this).resourcesProvider));
        this.w.setCursorColor(Theme.getColor(i, ((BottomSheet) this).resourcesProvider));
        this.w.setCursorSize(AndroidUtilities.dp(20.0f));
        this.w.setCursorWidth(1.5f);
        this.w.setTextSize(1, 16.0f);
        this.w.setHint(LocaleController.getString(R.string.OpexgramAiImageInput));
        this.w.setInputType(147457);
        this.w.setImeOptions(4);
        this.w.setSingleLine(false);
        this.w.setMaxLines(4);
        this.w.setGravity(16);
        this.w.setPadding(AndroidUtilities.dp(16.0f), AndroidUtilities.dp(10.0f), AndroidUtilities.dp(16.0f), AndroidUtilities.dp(10.0f));
        this.w.setMinHeight(AndroidUtilities.dp(40.0f));
        this.w.setOnEditorActionListener(new x4(this, (byte) 15));
        frameLayout3.addView((View) this.w, (ViewGroup.LayoutParams) LayoutHelper.createFrame(-1, -2, 16));
        frameLayout2.addView(frameLayout3, LayoutHelper.createFrame(-1, -2.0f, 83, 0.0f, 0.0f, 48.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.x.setImageResource(R.drawable.attach_send);
        this.x.setColorFilter(new PorterDuffColorFilter(Theme.getColor(Theme.key_dialogFloatingIcon, ((BottomSheet) this).resourcesProvider), PorterDuff.Mode.SRC_IN));
        this.x.setBackground(Theme.createCircleDrawable(AndroidUtilities.dp(40.0f), Theme.getColor(Theme.key_dialogFloatingButton, ((BottomSheet) this).resourcesProvider)));
        ScaleStateListAnimator.apply(this.x, 0.1f, 1.5f);
        this.x.setOnClickListener(new d44(this, (byte) 1));
        frameLayout2.addView(this.x, LayoutHelper.createFrame(40, 40, 85));
        ((y84) this).d.addView(frameLayout2, LayoutHelper.createFrame(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        ((y84) this).l = true;
        ((y84) this).c.update(false);
        u0(true);
        this.w.setEnabled(false);
        Utilities.globalQueue.postRunnable(new ua3(baseFragment.getCurrentAccount(), messageObject, new o52(this, (byte) 28)));
    }

    public final CharSequence getTitle() {
        return LocaleController.getString(R.string.OpexgramAiImageAction);
    }

    public final void m0(ArrayList arrayList) {
        arrayList.add(UItem.asCustom(((y84) this).b));
        arrayList.add(UItem.asCustom(this.t));
        ArrayList arrayList2 = this.s;
        int i = 0;
        if (arrayList2.isEmpty() && !this.F) {
            int[] iArr = {R.string.OpexgramAiImageAskWhat, R.string.OpexgramAiImageAskText, R.string.OpexgramAiImageAskExplain, R.string.OpexgramAiImageAskWhere, R.string.OpexgramAiImageAskCatch};
            for (int i2 = 0; i2 < 5; i2++) {
                arrayList.add(UItem.asButton(i2 + 100, I[i2 % 5], LocaleController.getString(iArr[i2])).setEnabled(this.E));
            }
        }
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(UItem.asCustom((View) obj));
        }
        if (this.F) {
            arrayList.add(UItem.asCustom(this.v));
        }
    }

    public final void n0() {
        this.G++;
        this.F = false;
        n74 n74Var = this.H;
        if (n74Var != null) {
            n74Var.a = true;
            HttpURLConnection httpURLConnection = n74Var.b;
            if (httpURLConnection != null) {
                n74Var.b = null;
                try {
                    httpURLConnection.disconnect();
                } catch (Throwable unused) {
                }
            }
            this.H = null;
        }
        EditTextBoldCursor editTextBoldCursor = this.w;
        if (editTextBoldCursor != null) {
            AndroidUtilities.hideKeyboard(editTextBoldCursor);
        }
    }

    public final void o0(UItem uItem) {
        int i = uItem.id;
        if (i >= 100) {
            int[] iArr = {R.string.OpexgramAiImageAskWhat, R.string.OpexgramAiImageAskText, R.string.OpexgramAiImageAskExplain, R.string.OpexgramAiImageAskWhere, R.string.OpexgramAiImageAskCatch};
            int i2 = i - 100;
            if (i2 < 5) {
                v0(LocaleController.getString(iArr[i2]));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final j94 t0(String str, boolean z) {
        j94 j94Var = new j94(getContext(), ((BottomSheet) this).resourcesProvider);
        if (z) {
            j94Var.setTextColor(Theme.getColor(Theme.key_dialogTextGray3, j94Var.a));
        }
        j94Var.setPadding(AndroidUtilities.dp(22.0f), AndroidUtilities.dp(8.0f), AndroidUtilities.dp(22.0f), AndroidUtilities.dp(6.0f));
        j94Var.c(str);
        return j94Var;
    }

    public final void u0(boolean z) {
        this.x.setEnabled(!z);
        this.x.setAlpha(z ? 0.45f : 1.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0113, code lost:

        if (android.text.TextUtils.isEmpty(r3) != false) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v0(String str) {
        String str2;
        byte[] bArr;
        ArrayList arrayList;
        y9 y9Var;
        ed1 ed1Var;
        ArrayList arrayList2;
        StringBuilder sb;
        String str3;
        String a = str == null ? "" : str.trim();
        if (!this.E || this.F || TextUtils.isEmpty(a)) {
            return;
        }
        this.F = true;
        u0(true);
        String a2 = "";
        EditTextBoldCursor editTextBoldCursor = this.w;
        editTextBoldCursor.setText(a2);
        AndroidUtilities.hideKeyboard(editTextBoldCursor);
        ((y84) this).b.a(null, LocaleController.getString(R.string.OpexgramAiImageAction));
        j94 j94Var = new j94(getContext(), ((BottomSheet) this).resourcesProvider);
        j94Var.setTypeface(AndroidUtilities.bold());
        j94Var.setTextSize(1, 15.0f);
        j94Var.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlueHeader, j94Var.a));
        j94Var.setPadding(AndroidUtilities.dp(22.0f), AndroidUtilities.dp(14.0f), AndroidUtilities.dp(22.0f), 0);
        j94Var.c(a);
        this.s.add(j94Var);
        String string = LocaleController.getString(R.string.OpexgramAiImageHint);
        g84 g84Var = this.v;
        g84Var.getClass();
        if (TextUtils.isEmpty(string)) {
            string = " ";
        }
        g84Var.setText(Emoji.replaceEmoji(string, g84Var.getPaint().getFontMetricsInt(), false));
        p0(true);
        q0();
        if (((y84) this).n == null) {
            ((y84) this).n = fh4.b(((BottomSheet) this).containerView, ((BottomSheet) this).resourcesProvider);
        }
        int i = this.G + 1;
        this.G = i;
        TLRPC.Message message = this.p.messageOwner;
        str2 = message == null ? null : message.message;
        bArr = this.z;
        arrayList = new ArrayList(this.r);
        y9Var = new y9(this, i, a, (byte) 10);
        ed1Var = new ed1();
        arrayList2 = (ArrayList) ed1Var.d;
        sb = new StringBuilder("You are looking at an image the user has in a Telegram chat. ");
        x93.v(-17963573974568L, -18143962601000L, sb);
        try {
            Locale currentLocale = LocaleController.getInstance().getCurrentLocale();
            str3 = currentLocale != null ? currentLocale.getDisplayLanguage(Locale.ENGLISH) : null;
        } catch (Throwable unused) {
        }
        str3 = "English";
        x93.w(-18186912273960L, str3, sb);
        x93.v(-18199797175848L, -18539099592232L, sb);
        ed1Var.c = x93.l(sb, -18856927172136L);
        String a3 = "image/jpeg";
        ed1Var.e = bArr;
        if (!TextUtils.isEmpty(a3)) {
            ed1Var.f = a3;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            String str4 = (String) arrayList.get(i2);
            if (i2 % 2 == 0) {
                if (i2 == 0) {
                    str4 = e84.e(str2, str4);
                }
                ed1Var.b(str4);
            } else if (!TextUtils.isEmpty(str4)) {
                arrayList2.add(new k84(str4, false));
            }
        }
        if (arrayList.isEmpty()) {
            ed1Var.b(e84.e(str2, a));
        } else {
            ed1Var.b(a);
        }
        while (arrayList2.size() > 12) {
            arrayList2.remove(1);
        }
        this.H = o74.d(ed1Var, new xx3(y9Var, (byte) 6));
    }
}
