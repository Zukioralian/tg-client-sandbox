package org.telegram.ui.Opexgram;
import android.graphics.RectF;
import android.view.View;

import java.util.HashSet;
import org.telegram.messenger.BotForumHelper;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tlgen.*;
import org.telegram.ui.Cells.DialogCell;
import org.telegram.ui.Components.DeleteMessagesBottomSheet;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.VoIPFragment;

import androidx.recyclerview.widget.RecyclerView;
public final class t00 implements Utilities.Callback2 {
    public final byte a;

    public t00(byte b) {
        this.a = b;
    }

    public final void run(Object obj, Object obj2) {
        RecyclerListView recyclerListView;
        RecyclerView.ItemAnimator itemAnimator;
        switch (this.a) {
            case 0:
                BotForumHelper.b((TLEnumObject<TLGen_Bool>) obj, (TLRPC.TL_error) obj2);
                break;
            case 1:
                DeleteMessagesBottomSheet.p0((TLEnumObject<TLGen_Bool>) obj, (TLRPC.TL_error) obj2);
                break;
            case 2:
                View dialogCell = (View) obj;
                RectF rectF = (RectF) obj2;
                float scaleX = dialogCell.getScaleX();
                float scaleY = dialogCell.getScaleY();
                if (scaleX != 1.0f || scaleY != 1.0f) {
                    float pivotX = dialogCell.getPivotX() + dialogCell.getX();
                    float pivotY = dialogCell.getPivotY() + dialogCell.getY();
                    rectF.set(nv1.y(rectF.left, pivotX, scaleX, pivotX), nv1.y(rectF.top, pivotY, scaleY, pivotY), nv1.y(rectF.right, pivotX, scaleX, pivotX), nv1.y(rectF.bottom, pivotY, scaleY, pivotY));
                }
                if (dialogCell instanceof DialogCell) {
                    DialogCell dialogCell2 = (DialogCell) dialogCell;
                    float clipProgress = dialogCell2.getClipProgress();
                    if (clipProgress != 0.0f) {
                        rectF.top = Math.max(rectF.top, (dialogCell2.getTopClip() * clipProgress) + dialogCell.getY());
                        rectF.bottom = Math.min(rectF.bottom, (dialogCell.getY() + dialogCell.getHeight()) - ((int) (dialogCell2.getBottomClip() * clipProgress)));
                    }
                    if (!dialogCell2.isMoving() && (dialogCell.getParent() instanceof RecyclerListView) && (itemAnimator = (recyclerListView = (RecyclerListView) dialogCell.getParent()).getItemAnimator()) != null && itemAnimator.isRunning()) {
                        boolean z = recyclerListView.getChildAdapterPosition(dialogCell) == -1;
                        float sectionsSplitGap = recyclerListView.getSectionsSplitGap();
                        float y = dialogCell.getY();
                        int childCount = recyclerListView.getChildCount();
                        for (int i = 0; i < childCount; i++) {
                            View childAt = recyclerListView.getChildAt(i);
                            if (childAt != dialogCell && (childAt instanceof DialogCell) && childAt.getVisibility() == 0 && (((DialogCell) childAt).isMoving() || (z && recyclerListView.getChildAdapterPosition(childAt) != -1))) {
                                float y2 = childAt.getY();
                                float height = childAt.getHeight() + y2;
                                float f = rectF.bottom;
                                if (y2 < f + sectionsSplitGap) {
                                    float f2 = rectF.top;
                                    if (height > f2 - sectionsSplitGap) {
                                        if (y2 >= y) {
                                            rectF.bottom = Math.min(f, y2 - sectionsSplitGap);
                                        } else {
                                            rectF.top = Math.max(f2, height + sectionsSplitGap);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    rectF.bottom = Math.max(rectF.top, rectF.bottom);
                    break;
                }
                break;
            case 3:
                MessagesController.O0((TLEnumObject<TLGen_Bool>) obj, (TLRPC.TL_error) obj2);
                break;
            case 4:
                MessagesController.Q((TLGen_Updates) obj, (TLRPC.TL_error) obj2);
                break;
            case 5:
                MessagesController.b8((TLEnumObject<TLGen_Bool>) obj, (TLRPC.TL_error) obj2);
                break;
            case 6:
                MessagesController.s1((TLEnumObject<TLGen_Bool>) obj, (TLRPC.TL_error) obj2);
                break;
            case 7:
                MessagesController.o4((TLEnumObject<TLGen_Bool>) obj, (TLRPC.TL_error) obj2);
                break;
            default:
                VoIPFragment.r((Boolean) obj, (HashSet) obj2);
                break;
        }
    }
}
