package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.j;
import java.util.ArrayList;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.UserObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.ChatActionCell;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.AnimatedFileDrawable;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.RLottieDrawable;
import org.telegram.ui.Components.RecyclerListView;

public final class r75 extends FrameLayout {
    public final ChatActivity a;
    public final Theme.ResourcesProvider b;
    public final int c;
    public final TLRPC.Chat d;
    public final TLRPC.User e;
    public final k75 f;
    public final j75 h;
    public final ArrayList l;
    public final ArrayList n;
    public final ArrayList p;
    public final ArrayList r;
    public final ArrayList s;
    public d75 t;
    public c75 v;
    public int w;
    public int x;
    public f75 y;

    public r75(ChatActivity chatActivity, Context context) {
        super(context);
        this.l = new ArrayList();
        this.n = new ArrayList();
        this.p = new ArrayList();
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.a = chatActivity;
        Theme.ResourcesProvider resourceProvider = chatActivity.getResourceProvider();
        this.b = resourceProvider;
        this.c = chatActivity.getCurrentAccount();
        this.d = chatActivity.getCurrentChat();
        this.e = chatActivity.getCurrentUser();
        setClipChildren(false);
        setWillNotDraw(false);
        this.h = new j75(this);
        RecyclerView k75Var = new k75(this, context, resourceProvider);
        this.f = k75Var;
        k75Var.setItemAnimator((j) null);
        k75Var.setLayoutAnimation(null);
        k75Var.setClipChildren(false);
        k75Var.setClipToPadding(false);
        k75Var.setVerticalScrollBarEnabled(false);
        k75Var.setOverScrollMode(2);
        l75 l75Var = new l75(this);
        l75Var.setSpanSizeLookup(new m75(this));
        k75Var.setLayoutManager(l75Var);
        k75Var.addItemDecoration(new n75());
        addView((View) k75Var, LayoutHelper.createFrame(-1, -2.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    public static int g(ImageReceiver imageReceiver) {
        if (imageReceiver == null) {
            return 0;
        }
        boolean hasBitmapImage = imageReceiver.hasBitmapImage();
        int z = hasBitmapImage ? 1 : 0;
        if (imageReceiver.hasNotThumb()) {
            z = (hasBitmapImage ? 1 : 0) | 2;
        }
        RLottieDrawable lottieAnimation = imageReceiver.getLottieAnimation();
        int r0 = z;
        if (lottieAnimation != null) {
            r0 = z;
            if (lottieAnimation.hasBitmap()) {
                r0 = (z ? 1 : 0) | 4;
            }
        }
        AnimatedFileDrawable animation = imageReceiver.getAnimation();
        return (animation == null || !animation.hasBitmap()) ? r0 : r0 | 8;
    }

    public final long a() {
        TLRPC.Chat chat;
        if (UserObject.isBotForum(this.e) || (chat = this.d) == null || ChatObject.isChannelAndNotMegaGroup(chat)) {
            return 0L;
        }
        return chat.id;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.view.ViewGroup, k75] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [int] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final void b(Canvas canvas, c75 c75Var) {
        ViewGroup r2;
        this.v = c75Var;
        int i = 0;
        while (true) {
            r2 = this.f;
            if (i >= r2.getChildCount()) {
                break;
            }
            View childAt = r2.getChildAt(i);
            if (childAt instanceof ChatMessageCell) {
                ChatMessageCell chatMessageCell = (ChatMessageCell) childAt;
                chatMessageCell.drawingToBitmap = true;
                chatMessageCell.opexgramMarks = c75Var;
            }
            i++;
        }
        try {
            draw(canvas);
        } finally {
            for (int i2 = 0; i2 < r2.getChildCount(); i2++) {
                View childAt2 = r2.getChildAt(i2);
                if (childAt2 instanceof ChatMessageCell) {
                    ChatMessageCell chatMessageCell2 = (ChatMessageCell) childAt2;
                    chatMessageCell2.drawingToBitmap = false;
                    chatMessageCell2.opexgramMarks = null;
                }
            }
            this.v = null;
        }
    }

    public final int c() {
        int i;
        int g;
        RecyclerListView recyclerListView = this.f;
        int childCount = recyclerListView.getChildCount();
        for (int i2 = 0; i2 < recyclerListView.getChildCount(); i2++) {
            View childAt = recyclerListView.getChildAt(i2);
            if (childAt instanceof ChatMessageCell) {
                ChatMessageCell chatMessageCell = (ChatMessageCell) childAt;
                i = (g(chatMessageCell.getAvatarImage()) + ((g(chatMessageCell.getPhotoImage()) + (childCount * 31)) * 31)) * 31;
                g = g(chatMessageCell.replyImageReceiver);
            } else if (childAt instanceof ChatActionCell) {
                i = childCount * 31;
                g = g(((ChatActionCell) childAt).getPhotoImage());
            }
            childCount = g + i;
        }
        return childCount;
    }

    public final int d() {
        d75 d75Var = this.t;
        if (d75Var == null) {
            return 0;
        }
        return d75Var.a.size();
    }

    public final int e(int i) {
        int size;
        if (this.t == null || (size = (r0.a.size() - 1) - i) < 0 || size >= this.t.a.size()) {
            return -1;
        }
        return size;
    }

    public final MessageObject f(int i) {
        int e = e(i);
        if (e < 0) {
            return null;
        }
        return (MessageObject) this.t.a.get(e);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        f75 f75Var = this.y;
        if (f75Var != null && this.v == null) {
            f75Var.run();
        }
        return super.invalidateChildInParent(iArr, rect);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        f75 f75Var = this.y;
        if (f75Var == null || this.v != null) {
            return;
        }
        f75Var.run();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        RecyclerListView recyclerListView = this.f;
        recyclerListView.layout(0, 0, recyclerListView.getMeasuredWidth(), recyclerListView.getMeasuredHeight());
        int measuredHeight = recyclerListView.getMeasuredHeight();
        int max = Math.max(measuredHeight, AndroidUtilities.displaySize.y);
        for (int i5 = 0; i5 < recyclerListView.getChildCount(); i5++) {
            View childAt = recyclerListView.getChildAt(i5);
            if (childAt instanceof ChatMessageCell) {
                ChatMessageCell chatMessageCell = (ChatMessageCell) childAt;
                chatMessageCell.setParentBounds(0.0f, measuredHeight);
                chatMessageCell.setVisiblePart(0, chatMessageCell.getMeasuredHeight(), measuredHeight, 0.0f, childAt.getTop(), getMeasuredWidth(), max, 0, 0, childAt.getTop());
                chatMessageCell.setVisibleOnScreen(true, 0.0f, 0.0f);
            } else if (childAt instanceof ChatActionCell) {
                ((ChatActionCell) childAt).setVisiblePart(childAt.getTop(), max);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = this.x;
        if (i3 <= 0) {
            i3 = View.MeasureSpec.getSize(i);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        RecyclerListView recyclerListView = this.f;
        recyclerListView.measure(makeMeasureSpec, 0);
        setMeasuredDimension(i3, recyclerListView.getMeasuredHeight());
    }
}
