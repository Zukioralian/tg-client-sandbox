package org.telegram.ui.Opexgram;
import androidx.recyclerview.widget.GridLayoutManagerFixed;
import org.telegram.messenger.MessageObject;

public final class l75 extends GridLayoutManagerFixed {
    public final /* synthetic */ r75 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l75(r75 r75Var) {
        super(r75Var.getContext(), 1000, 1, true);
        this.a = r75Var;
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean hasSiblingChild(int i) {
        MessageObject.GroupedMessagePosition position;
        byte b;
        r75 r75Var = this.a;
        MessageObject f = r75Var.f(i);
        MessageObject.GroupedMessages a = f == null ? null : r75Var.t.a(f);
        if (a != null && (position = a.getPosition(f)) != null && position.minX != position.maxX && (b = position.minY) == position.maxY && b != 0) {
            int size = a.posArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                MessageObject.GroupedMessagePosition groupedMessagePosition = (MessageObject.GroupedMessagePosition) a.posArray.get(i2);
                if (groupedMessagePosition != position) {
                    byte b2 = groupedMessagePosition.minY;
                    byte b3 = position.minY;
                    if (b2 <= b3 && groupedMessagePosition.maxY >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.d, androidx.recyclerview.widget.f, androidx.recyclerview.widget.k
    public final boolean supportsPredictiveItemAnimations() {
        return false;
    }
}
