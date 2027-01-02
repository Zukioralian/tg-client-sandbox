package org.telegram.ui.Opexgram;
import org.telegram.messenger.MessageObject;
import androidx.recyclerview.widget.RecyclerView;
import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MessageObject.GroupedMessagePosition;
import org.telegram.messenger.MessageObject.GroupedMessages;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.ChatActionCell;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.Components.RecyclerListView;

public final class k75 extends RecyclerListView {
    public final /* synthetic */ r75 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k75(r75 r75Var, Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context, resourcesProvider);
        this.a = r75Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        ChatMessageCell chatMessageCell;
        MessageObject.GroupedMessages currentMessagesGroup;
        r75 r75Var = this.a;
        ArrayList arrayList = r75Var.s;
        int childCount = getChildCount();
        int i = 0;
        while (true) {
            z = true;
            if (i >= childCount) {
                break;
            }
            View childAt = getChildAt(i);
            if (childAt instanceof ChatActionCell) {
                ChatActionCell chatActionCell = (ChatActionCell) childAt;
                if (chatActionCell.hasGradientService()) {
                    canvas.save();
                    canvas.translate(chatActionCell.getX(), chatActionCell.getY() + chatActionCell.getPaddingTop());
                    chatActionCell.drawBackground(canvas, true);
                    chatActionCell.drawReactions(canvas, true, null);
                    canvas.restore();
                }
            }
            i++;
        }
        arrayList.clear();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt2 = getChildAt(i2);
            if ((childAt2 instanceof ChatMessageCell) && (currentMessagesGroup = (chatMessageCell = (ChatMessageCell) childAt2).getCurrentMessagesGroup()) != null && currentMessagesGroup.messages.size() != 1 && chatMessageCell.getCurrentPosition() != null) {
                if (!arrayList.contains(currentMessagesGroup)) {
                    MessageObject.GroupedMessages.TransitionParams transitionParams = currentMessagesGroup.transitionParams;
                    transitionParams.left = 0;
                    transitionParams.top = 0;
                    transitionParams.right = 0;
                    transitionParams.bottom = 0;
                    transitionParams.pinnedBotton = false;
                    transitionParams.pinnedTop = false;
                    transitionParams.cell = chatMessageCell;
                    arrayList.add(currentMessagesGroup);
                }
                currentMessagesGroup.transitionParams.pinnedTop = chatMessageCell.isPinnedTop();
                currentMessagesGroup.transitionParams.pinnedBotton = chatMessageCell.isPinnedBottom();
                int backgroundDrawableLeft = chatMessageCell.getBackgroundDrawableLeft() + chatMessageCell.getLeft();
                int backgroundDrawableRight = chatMessageCell.getBackgroundDrawableRight() + chatMessageCell.getLeft();
                int backgroundDrawableTop = chatMessageCell.getBackgroundDrawableTop() + chatMessageCell.getPaddingTop() + chatMessageCell.getTop();
                int backgroundDrawableBottom = chatMessageCell.getBackgroundDrawableBottom() + chatMessageCell.getPaddingTop() + chatMessageCell.getTop();
                if ((chatMessageCell.getCurrentPosition().flags & 4) == 0) {
                    backgroundDrawableTop -= AndroidUtilities.dp(10.0f);
                }
                if ((chatMessageCell.getCurrentPosition().flags & 8) == 0) {
                    backgroundDrawableBottom += AndroidUtilities.dp(10.0f);
                }
                MessageObject.GroupedMessages.TransitionParams transitionParams2 = currentMessagesGroup.transitionParams;
                int i3 = transitionParams2.top;
                if (i3 == 0 || backgroundDrawableTop < i3) {
                    transitionParams2.top = backgroundDrawableTop;
                }
                int i4 = transitionParams2.bottom;
                if (i4 == 0 || backgroundDrawableBottom > i4) {
                    transitionParams2.bottom = backgroundDrawableBottom;
                }
                int i5 = transitionParams2.left;
                if (i5 == 0 || backgroundDrawableLeft < i5) {
                    transitionParams2.left = backgroundDrawableLeft;
                }
                int i6 = transitionParams2.right;
                if (i6 == 0 || backgroundDrawableRight > i6) {
                    transitionParams2.right = backgroundDrawableRight;
                }
            }
        }
        int i7 = 0;
        while (i7 < arrayList.size()) {
            MessageObject.GroupedMessages messageObject$GroupedMessages = (MessageObject.GroupedMessages) arrayList.get(i7);
            ChatMessageCell chatMessageCell2 = messageObject$GroupedMessages.transitionParams.cell;
            float nonAnimationTranslationX = chatMessageCell2.getNonAnimationTranslationX(z);
            MessageObject.GroupedMessages.TransitionParams transitionParams3 = messageObject$GroupedMessages.transitionParams;
            float f = transitionParams3.left + nonAnimationTranslationX + transitionParams3.offsetLeft;
            float translationY = chatMessageCell2.getTranslationY() + transitionParams3.top + transitionParams3.offsetTop;
            MessageObject.GroupedMessages.TransitionParams transitionParams4 = messageObject$GroupedMessages.transitionParams;
            float f2 = transitionParams4.right + nonAnimationTranslationX + transitionParams4.offsetRight;
            float translationY2 = chatMessageCell2.getTranslationY() + transitionParams4.bottom + transitionParams4.offsetBottom;
            MessageObject.GroupedMessages.TransitionParams transitionParams5 = messageObject$GroupedMessages.transitionParams;
            int i8 = i7;
            chatMessageCell2.drawBackground(canvas, (int) f, (int) translationY, (int) f2, (int) translationY2, transitionParams5.pinnedTop, transitionParams5.pinnedBotton, false, 0);
            MessageObject.GroupedMessages.TransitionParams transitionParams6 = messageObject$GroupedMessages.transitionParams;
            transitionParams6.cell = null;
            transitionParams6.drawCaptionLayout = messageObject$GroupedMessages.hasCaption;
            i7 = i8 + 1;
            z = true;
        }
        arrayList.clear();
        super.dispatchDraw(canvas);
        ArrayList arrayList2 = r75Var.r;
        ArrayList arrayList3 = r75Var.p;
        ArrayList arrayList4 = r75Var.n;
        ArrayList arrayList5 = r75Var.l;
        int size = arrayList5.size();
        for (int i9 = 0; i9 < size; i9++) {
            ChatMessageCell chatMessageCell3 = (ChatMessageCell) arrayList5.get(i9);
            canvas.save();
            canvas.translate(chatMessageCell3.getNonAnimationTranslationX(false) + chatMessageCell3.getLeft(), chatMessageCell3.getY());
            chatMessageCell3.drawTime(canvas, 1.0f, true);
            canvas.restore();
        }
        arrayList5.clear();
        int size2 = arrayList4.size();
        for (int i10 = 0; i10 < size2; i10++) {
            ChatMessageCell chatMessageCell4 = (ChatMessageCell) arrayList4.get(i10);
            canvas.save();
            canvas.translate(chatMessageCell4.getNonAnimationTranslationX(false) + chatMessageCell4.getLeft(), chatMessageCell4.getY());
            chatMessageCell4.setInvalidatesParent(true);
            chatMessageCell4.drawNamesLayout(canvas, 1.0f);
            chatMessageCell4.setInvalidatesParent(false);
            canvas.restore();
        }
        arrayList4.clear();
        int size3 = arrayList3.size();
        for (int i11 = 0; i11 < size3; i11++) {
            ChatMessageCell chatMessageCell5 = (ChatMessageCell) arrayList3.get(i11);
            MessageObject.GroupedMessagePosition currentPosition = chatMessageCell5.getCurrentPosition();
            boolean z2 = currentPosition != null && (currentPosition.flags & 1) == 0;
            if (chatMessageCell5.getTransitionParams().wasDraw) {
                canvas.save();
                canvas.translate(chatMessageCell5.getNonAnimationTranslationX(false) + chatMessageCell5.getLeft(), chatMessageCell5.getY());
                chatMessageCell5.setInvalidatesParent(true);
                chatMessageCell5.drawCaptionLayout(canvas, z2, 1.0f);
                chatMessageCell5.setInvalidatesParent(false);
                canvas.restore();
            }
        }
        arrayList3.clear();
        int size4 = arrayList2.size();
        for (int i12 = 0; i12 < size4; i12++) {
            ChatMessageCell chatMessageCell6 = (ChatMessageCell) arrayList2.get(i12);
            MessageObject.GroupedMessagePosition currentPosition2 = chatMessageCell6.getCurrentPosition();
            if ((currentPosition2 == null || (currentPosition2.flags & 1) != 0) && chatMessageCell6.getTransitionParams().wasDraw) {
                canvas.save();
                canvas.translate(chatMessageCell6.getNonAnimationTranslationX(false) + chatMessageCell6.getLeft(), chatMessageCell6.getY());
                chatMessageCell6.setInvalidatesParent(true);
                chatMessageCell6.drawReactionsLayout(canvas, 1.0f, null);
                chatMessageCell6.drawCommentLayout(canvas, 1.0f);
                chatMessageCell6.setInvalidatesParent(false);
                canvas.restore();
            }
        }
        arrayList2.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        int y;
        int measuredHeight;
        c75 c75Var;
        int y2 = 0;
        int i;
        ImageReceiver photoImage;
        boolean drawChild = super.drawChild(canvas, view, j);
        boolean z2 = view instanceof ChatActionCell;
        r75 r75Var = this.a;
        if (z2) {
            ChatActionCell chatActionCell = (ChatActionCell) view;
            canvas.save();
            canvas.translate(chatActionCell.getX(), chatActionCell.getY());
            chatActionCell.drawOutboundsContent(canvas);
            if (r75Var.v != null && chatActionCell.getMessageObject() != null && !chatActionCell.getMessageObject().isDateObject && (photoImage = chatActionCell.getPhotoImage()) != null && photoImage.hasImageSet()) {
                r75Var.v.b(canvas, photoImage);
            }
            canvas.restore();
            return drawChild;
        }
        if (view instanceof ChatMessageCell) {
            ChatMessageCell chatMessageCell = (ChatMessageCell) view;
            if (chatMessageCell.hasOutboundsContent()) {
                canvas.save();
                canvas.translate(chatMessageCell.getX(), chatMessageCell.getY() + chatMessageCell.getPaddingTop());
                chatMessageCell.drawOutboundsContent(canvas);
                canvas.restore();
            }
            MessageObject.GroupedMessagePosition currentPosition = chatMessageCell.getCurrentPosition();
            boolean z3 = true;
            if (currentPosition != null) {
                if (currentPosition.last) {
                    r75Var.l.add(chatMessageCell);
                }
                if (currentPosition.minX == 0 && currentPosition.minY == 0 && chatMessageCell.hasNameLayout()) {
                    r75Var.n.add(chatMessageCell);
                }
                if ((currentPosition.flags & chatMessageCell.captionFlag()) != 0) {
                    r75Var.p.add(chatMessageCell);
                }
                int i2 = currentPosition.flags;
                if ((i2 & 8) != 0 && (i2 & 1) != 0) {
                    r75Var.r.add(chatMessageCell);
                }
            }
            ImageReceiver avatarImage = chatMessageCell.getAvatarImage();
            if (avatarImage != null) {
                MessageObject.GroupedMessages currentMessagesGroup = chatMessageCell.getCurrentMessagesGroup();
                int y3 = (int) view.getY();
                if (chatMessageCell.drawPinnedBottom()) {
                    RecyclerView.ViewHolder childViewHolder = getChildViewHolder(view);
                    int adapterPosition = childViewHolder == null ? -1 : childViewHolder.getAdapterPosition();
                    if (adapterPosition >= 0) {
                        if (currentMessagesGroup == null || currentPosition == null) {
                            z = true;
                            i = adapterPosition - 1;
                        } else {
                            int indexOf = currentMessagesGroup.posArray.indexOf(currentPosition);
                            int size = currentMessagesGroup.posArray.size();
                            if ((currentPosition.flags & 8) == 0) {
                                i = adapterPosition - 1;
                                int i3 = indexOf + 1;
                                while (i3 < size) {
                                    z = z3;
                                    if (currentMessagesGroup.posArray.get(i3).minY > currentPosition.maxY) {
                                        break;
                                    }
                                    i--;
                                    i3++;
                                    z3 = z;
                                }
                            } else {
                                i = (adapterPosition - size) + indexOf;
                            }
                            z = z3;
                        }
                        if (findViewHolderForAdapterPosition(i) != null) {
                            avatarImage.setVisible(false, false);
                            return drawChild;
                        }
                        y = (int) (view.getY() + chatMessageCell.getLayoutHeight() + chatMessageCell.getTransitionParams().deltaBottom);
                        measuredHeight = getMeasuredHeight() - getPaddingBottom();
                        if (y > measuredHeight) {
                            y = measuredHeight;
                        }
                        if (chatMessageCell.drawPinnedTop()) {
                            RecyclerView.ViewHolder childViewHolder2 = getChildViewHolder(view);
                            int adapterPosition2 = childViewHolder2 == null ? -1 : childViewHolder2.getAdapterPosition();
                            for (int i4 = 0; adapterPosition2 >= 0 && i4 < 20; i4++) {
                                if (currentMessagesGroup == null || currentPosition == null) {
                                    adapterPosition2++;
                                } else {
                                    int indexOf2 = currentMessagesGroup.posArray.indexOf(currentPosition);
                                    if (indexOf2 < 0) {
                                        break;
                                    }
                                    if ((currentPosition.flags & 4) != 0) {
                                        adapterPosition2 = adapterPosition2 + indexOf2 + 1;
                                    } else {
                                        adapterPosition2++;
                                        for (int i5 = indexOf2 - 1; i5 >= 0 && currentMessagesGroup.posArray.get(i5).maxY >= currentPosition.minY; i5--) {
                                            adapterPosition2++;
                                        }
                                    }
                                }
                                RecyclerView.ViewHolder findViewHolderForAdapterPosition = findViewHolderForAdapterPosition(adapterPosition2);
                                if (findViewHolderForAdapterPosition == null) {
                                    break;
                                }
                                y3 = findViewHolderForAdapterPosition.itemView.getTop();
                                View view2 = findViewHolderForAdapterPosition.itemView;
                                if (!(view2 instanceof ChatMessageCell) || !((ChatMessageCell) view2).drawPinnedTop()) {
                                    break;
                                }
                            }
                        }
                        if (y - AndroidUtilities.dp(42.0f) < y3) {
                            y = AndroidUtilities.dp(42.0f) + y3;
                        }
                        if (!chatMessageCell.drawPinnedBottom() && y > (y2 = (int) (chatMessageCell.getY() + chatMessageCell.getMeasuredHeight() + chatMessageCell.getTransitionParams().deltaBottom))) {
                            y = y2;
                        }
                        avatarImage.setImageY(y - AndroidUtilities.dp(40.0f));
                        avatarImage.setAlpha(1.0f);
                        avatarImage.setVisible(z, false);
                        avatarImage.draw(canvas);
                        c75Var = r75Var.v;
                        if (c75Var != null) {
                            c75Var.b(canvas, avatarImage);
                        }
                    }
                }
                z = true;
                y = (int) (view.getY() + chatMessageCell.getLayoutHeight() + chatMessageCell.getTransitionParams().deltaBottom);
                measuredHeight = getMeasuredHeight() - getPaddingBottom();
                if (y > measuredHeight) {
                }
                if (chatMessageCell.drawPinnedTop()) {
                }
                if (y - AndroidUtilities.dp(42.0f) < y3) {
                }
                if (!chatMessageCell.drawPinnedBottom()) {
                    y = y2;
                }
                avatarImage.setImageY(y - AndroidUtilities.dp(40.0f));
                avatarImage.setAlpha(1.0f);
                avatarImage.setVisible(z, false);
                avatarImage.draw(canvas);
                c75Var = r75Var.v;
                if (c75Var != null) {
                }
            }
        }
        return drawChild;
    }

    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }
}
