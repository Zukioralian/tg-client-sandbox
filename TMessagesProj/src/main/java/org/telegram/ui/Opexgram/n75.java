package org.telegram.ui.Opexgram;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.MessageObject;
import org.telegram.ui.Cells.ChatMessageCell;

public final class n75 extends RecyclerView.ItemDecoration {
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        rect.bottom = 0;
        if (view instanceof ChatMessageCell) {
            ChatMessageCell chatMessageCell = (ChatMessageCell) view;
            MessageObject.GroupedMessages currentMessagesGroup = chatMessageCell.getCurrentMessagesGroup();
            MessageObject.GroupedMessagePosition currentPosition = chatMessageCell.getCurrentPosition();
            if (currentMessagesGroup == null || currentPosition == null || currentPosition.siblingHeights == null) {
                return;
            }
            Point point = AndroidUtilities.displaySize;
            float max = Math.max(point.x, point.y) * 0.5f;
            int extraInsetHeight = chatMessageCell.getExtraInsetHeight();
            float[] siblingHeights = currentPosition.siblingHeights;
            int length = siblingHeights.length;
            for (int i = 0; i < length; i++) {
                extraInsetHeight += (int) Math.ceil(siblingHeights[i] * max);
            }
            int round = (Math.round(AndroidUtilities.density * 7.0f) * (currentPosition.maxY - currentPosition.minY)) + extraInsetHeight;
            int size = currentMessagesGroup.posArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                MessageObject.GroupedMessagePosition groupedMessagePosition = (MessageObject.GroupedMessagePosition) currentMessagesGroup.posArray.get(i2);
                if (groupedMessagePosition.minY == currentPosition.minY && (groupedMessagePosition.minX != currentPosition.minX || groupedMessagePosition.maxX != currentPosition.maxX || groupedMessagePosition.maxY != currentPosition.maxY)) {
                    round -= ((int) Math.ceil(max * groupedMessagePosition.ph)) - AndroidUtilities.dp(4.0f);
                    break;
                }
            }
            rect.bottom = -round;
        }
    }
}
