package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ChatMessageSharedResources;
import org.telegram.messenger.FileLoader;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.TLRPC.TL_messageMediaEmpty;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.Components.AnimatedFloat;
import org.telegram.ui.Components.CubicBezierInterpolator;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Stories.recorder.StoryEntry;
import org.telegram.utils.wallpaper.drawable.MotionBackgroundDrawable;

public final class oj4 extends FrameLayout implements Theme.Colorable, NotificationCenter.NotificationCenterDelegate {
    public static final /* synthetic */ int L = 0;
    public float E;
    public boolean F;
    public int G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final mj4 K;
    public final int a;
    public final Theme.ResourcesProvider b;
    public final LinearLayout c;
    public final ChatMessageCell d;
    public final ChatMessageCell e;
    public final ChatMessageCell f;
    public final AnimatedFloat h;
    public final AnimatedFloat l;
    public final lj4 n;
    public MessageObject p;
    public MessageObject r;
    public MessageObject s;
    public TLRPC.Document t;
    public TLRPC.Document v;
    public Drawable w;
    public int x;
    public int y;
    public float z;

    static {
    }

    public oj4(Context context, int i, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        CubicBezierInterpolator cubicBezierInterpolator = CubicBezierInterpolator.EASE_OUT_QUINT;
        this.h = new AnimatedFloat(this, 0L, 260L, cubicBezierInterpolator);
        this.l = new AnimatedFloat(this, 0L, 260L, cubicBezierInterpolator);
        this.n = new lj4();
        this.x = -1;
        this.y = -1;
        this.E = 1.0f;
        this.K = new mj4(this);
        this.a = i;
        this.b = resourcesProvider;
        setWillNotDraw(false);
        setClipChildren(true);
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout, LayoutHelper.createFrame(-1, -2, 48));
        ChatMessageCell e = e(context);
        this.d = e;
        ChatMessageCell e2 = e(context);
        this.e = e2;
        ChatMessageCell e3 = e(context);
        this.f = e3;
        linearLayout.addView((View) e, (ViewGroup.LayoutParams) LayoutHelper.createLinear(-1, -2));
        linearLayout.addView((View) e2, (ViewGroup.LayoutParams) LayoutHelper.createLinear(-1, -2));
        linearLayout.addView((View) e3, (ViewGroup.LayoutParams) LayoutHelper.createLinear(-1, -2));
        h();
        g();
        d();
    }

    public static void c(ChatMessageCell chatMessageCell, MessageObject messageObject) {
        if (messageObject == null) {
            chatMessageCell.setVisibility(8);
            return;
        }
        chatMessageCell.setVisibility(0);
        messageObject.forceUpdate = true;
        messageObject.resetLayout();
        chatMessageCell.setMessageObject(messageObject, (MessageObject.GroupedMessages) null, false, false, false);
        chatMessageCell.requestLayout();
    }

    public final void a() {
        if (this.x != uf4.S()) {
            this.x = uf4.S();
            c(this.d, this.p);
            c(this.e, this.r);
        }
        if (this.y != uf4.m()) {
            this.y = uf4.m();
            c(this.f, this.s);
        }
        requestLayout();
        invalidate();
    }

    public final void addColorKeys(HashSet hashSet) {
    }

    public final boolean b(int i, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        ArrayList arrayList;
        if (this.t != null || tL_messages_stickerSet == null || (arrayList = ((TLRPC.messages_StickerSet) tL_messages_stickerSet).documents) == null || arrayList.isEmpty()) {
            return false;
        }
        ArrayList arrayList2 = ((TLRPC.messages_StickerSet) tL_messages_stickerSet).documents;
        this.t = (TLRPC.Document) arrayList2.get(i == -1 ? Utilities.random.nextInt(arrayList2.size()) : Math.min(i, arrayList2.size() - 1));
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00bc, code lost:

        if (r2.exists() == false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() {
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int i = currentTimeMillis - 60;
        MessageObject f = this.t == null ? null : f(2, true, currentTimeMillis - 120, "", this.t, f(1, false, currentTimeMillis - 180, LocaleController.getString(R.string.OpexgramMediaSizePreviewLine1), null, null, null), "mkultra");
        this.p = f;
        this.r = f == null ? null : f(3, false, currentTimeMillis - 90, LocaleController.getString(R.string.OpexgramMediaSizePreviewLine2), null, this.p, "itskotovski");
        this.s = this.v != null ? f(4, true, i, "", this.v, null, null) : null;
        this.x = uf4.S();
        this.y = uf4.m();
        c(this.d, this.p);
        c(this.e, this.r);
        c(this.f, this.s);
        int i2 = this.a;
        TLObject tLObject = this.v;
        if (tLObject != null && this.s != null && !this.H) {
            try {
                File pathToAttach = FileLoader.getInstance(i2).getPathToAttach(tLObject, true);
                if (pathToAttach != null) {
                }
            } catch (Throwable unused) {
            }
            FileLoader.getInstance(i2).loadFile(this.v, this.s, 0, 0);
        }
        requestLayout();
    }

    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.a) {
            if (i != NotificationCenter.recentDocumentsDidLoad) {
                if (i == NotificationCenter.stickersDidLoad && this.t == null) {
                    h();
                    if (this.t != null) {
                        d();
                        return;
                    }
                    return;
                }
                return;
            }
            boolean z = this.v != null;
            boolean z2 = this.t != null;
            g();
            if (this.t == null) {
                h();
            }
            if (z == (this.v != null)) {
                if (z2 == (this.t != null)) {
                    return;
                }
            }
            d();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f = this.l.set(this.E);
        float f2 = this.h.set(this.z);
        LinearLayout linearLayout = this.c;
        linearLayout.setScaleX(f);
        linearLayout.setScaleY(f);
        linearLayout.setTranslationY(f2);
        super.dispatchDraw(canvas);
    }

    public final ChatMessageCell e(Context context) {
        ChatMessageCell chatMessageCell = new ChatMessageCell(context, this.a, false, (ChatMessageSharedResources) null, this.b);
        chatMessageCell.setDelegate(this.n);
        chatMessageCell.isChat = false;
        chatMessageCell.setFullyDraw(true);
        chatMessageCell.setClickable(false);
        return chatMessageCell;
    }

    public final MessageObject f(int i, boolean z, int i2, String str, TLRPC.Document document, MessageObject messageObject, String str2) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        ((TLRPC.Message) tL_message).id = i;
        ((TLRPC.Message) tL_message).date = i2;
        ((TLRPC.Message) tL_message).dialog_id = 1L;
        ((TLRPC.Message) tL_message).out = z;
        ((TLRPC.Message) tL_message).flags = z ? 259 : 257;
        ((TLRPC.Message) tL_message).message = str == null ? "" : str.toString();
        TLGen_Peer_peerUser tL_peerUser = new TLGen_Peer_peerUser();
        ((TLRPC.Message) tL_message).from_id = tL_peerUser;
        int i3 = this.a;
        ((TLGen_Peer) tL_peerUser).user_id = z ? UserConfig.getInstance(i3).getClientUserId() : 777000L;
        TLGen_Peer_peerUser tL_peerUser2 = new TLGen_Peer_peerUser();
        ((TLRPC.Message) tL_message).peer_id = tL_peerUser2;
        ((TLGen_Peer) tL_peerUser2).user_id = z ? 777000L : UserConfig.getInstance(i3).getClientUserId();
        if (document != null) {
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            ((TLRPC.MessageMedia) tL_messageMediaDocument).flags |= 3;
            ((TLRPC.MessageMedia) tL_messageMediaDocument).document = document;
            ((TLRPC.Message) tL_message).media = tL_messageMediaDocument;
            ((TLRPC.Message) tL_message).flags |= t90.AUDIO_CONTENT_BUFFER_SIZE;
        } else {
            ((TLRPC.Message) tL_message).media = new TL_messageMediaEmpty();
        }
        if (messageObject != null) {
            TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
            ((TLRPC.Message) tL_message).reply_to = tL_messageReplyHeader;
            ((TLRPC.MessageReplyHeader) tL_messageReplyHeader).flags |= 16;
            ((TLRPC.MessageReplyHeader) tL_messageReplyHeader).reply_to_msg_id = messageObject.getId();
            ((TLRPC.Message) tL_message).flags |= 8;
        }
        MessageObject messageObject2 = new MessageObject(i3, tL_message, true, false);
        messageObject2.eventId = 1L;
        if (messageObject != null) {
            messageObject2.replyMessageObject = messageObject;
            messageObject2.customReplyName = str2;
        }
        messageObject2.resetLayout();
        return messageObject2;
    }

    public final void g() {
        if (this.v != null) {
            return;
        }
        MediaDataController mediaDataController = MediaDataController.getInstance(this.a);
        ArrayList<TLRPC.Document> recentGifs = mediaDataController.getRecentGifs();
        if (recentGifs != null && !recentGifs.isEmpty()) {
            this.v = recentGifs.get(0);
            return;
        }
        int i = this.G;
        mediaDataController.loadRecents(0, true, i < 3, i >= 3);
        i();
    }

    public final void h() {
        if (this.t != null || this.I) {
            return;
        }
        this.I = true;
        String a = "catsunicmass";
        TLGen_InputStickerSet tL_inputStickerSetShortName = new TLGen_InputStickerSet_inputStickerSetShortName();
        tL_inputStickerSetShortName.short_name = a;
        b(15, MediaDataController.getInstance(this.a).getStickerSet(tL_inputStickerSetShortName, null, false, new w00(this, 15, (byte) 4)));
    }

    public final void i() {
        int i;
        if ((this.v == null || this.t == null) && (i = this.G) < 16) {
            this.G = i + 1;
            mj4 mj4Var = this.K;
            AndroidUtilities.cancelRunOnUIThread(mj4Var);
            AndroidUtilities.runOnUIThread(mj4Var, 400L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        NotificationCenter.getInstance(i).addObserver(this, NotificationCenter.recentDocumentsDidLoad);
        NotificationCenter.getInstance(i).addObserver(this, NotificationCenter.stickersDidLoad);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AndroidUtilities.cancelRunOnUIThread(this.K);
        int i = this.a;
        NotificationCenter.getInstance(i).removeObserver(this, NotificationCenter.recentDocumentsDidLoad);
        NotificationCenter.getInstance(i).removeObserver(this, NotificationCenter.stickersDidLoad);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable cachedWallpaperNonBlocking = Theme.getCachedWallpaperNonBlocking();
        if (Theme.wallpaperLoadTask != null) {
            invalidate();
        }
        if (cachedWallpaperNonBlocking != null) {
            this.w = cachedWallpaperNonBlocking;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        Drawable drawable = this.w;
        if (drawable == null) {
            canvas.drawColor(Theme.getColor(Theme.key_windowBackgroundGray, this.b));
            return;
        }
        drawable.setAlpha(255);
        Drawable drawable2 = this.w;
        if ((drawable2 instanceof ColorDrawable) || (drawable2 instanceof GradientDrawable) || (drawable2 instanceof MotionBackgroundDrawable)) {
            drawable2.setBounds(0, 0, measuredWidth, measuredHeight);
            this.w.draw(canvas);
            return;
        }
        if (!(drawable2 instanceof BitmapDrawable)) {
            StoryEntry.drawBackgroundDrawable(canvas, drawable2, measuredWidth, measuredHeight);
            return;
        }
        BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable2;
        bitmapDrawable.setFilterBitmap(true);
        canvas.save();
        if (bitmapDrawable.getTileModeX() == Shader.TileMode.REPEAT) {
            float f = 2.0f / AndroidUtilities.density;
            canvas.scale(f, f);
            bitmapDrawable.setBounds(0, 0, (int) Math.ceil(measuredWidth / f), (int) Math.ceil(measuredHeight / f));
        } else {
            float max = Math.max(measuredWidth / Math.max(1, bitmapDrawable.getIntrinsicWidth()), measuredHeight / Math.max(1, bitmapDrawable.getIntrinsicHeight()));
            int ceil = (int) Math.ceil(bitmapDrawable.getIntrinsicWidth() * max);
            int ceil2 = (int) Math.ceil(bitmapDrawable.getIntrinsicHeight() * max);
            int i = (measuredWidth - ceil) / 2;
            int i2 = (measuredHeight - ceil2) / 2;
            bitmapDrawable.setBounds(i, i2, ceil + i, ceil2 + i2);
        }
        bitmapDrawable.draw(canvas);
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        LinearLayout linearLayout = this.c;
        int measuredHeight2 = linearLayout.getMeasuredHeight();
        linearLayout.layout(0, 0, measuredWidth, measuredHeight2);
        this.E = measuredHeight2 > 0 ? Math.min(1.0f, (measuredHeight - (AndroidUtilities.dp(8.0f) * 2.0f)) / measuredHeight2) : 1.0f;
        this.z = Math.max(AndroidUtilities.dp(8.0f), (measuredHeight - AndroidUtilities.dp(8.0f)) - (measuredHeight2 * this.E));
        linearLayout.setPivotX(measuredWidth / 2.0f);
        linearLayout.setPivotY(0.0f);
        if (this.F) {
            return;
        }
        this.F = true;
        this.l.set(this.E, true);
        this.h.set(this.z, true);
        float f = this.E;
        float f2 = this.z;
        linearLayout.setScaleX(f);
        linearLayout.setScaleY(f);
        linearLayout.setTranslationY(f2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int dp = AndroidUtilities.dp(220.0f);
        this.c.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0);
        setMeasuredDimension(size, dp);
    }

    public final void updateColors() {
        invalidate();
        this.d.invalidate();
        this.e.invalidate();
        this.f.invalidate();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
    }
}
