package org.telegram.ui.Opexgram;
import org.telegram.messenger.MessageObject;

public final class m75 extends ub2 {
    public final /* synthetic */ r75 a;

    public m75(r75 r75Var) {
        this.a = r75Var;
    }

    @Override // ub2
    public final int getSpanSize(int i) {
        MessageObject.GroupedMessagePosition position;
        r75 r75Var = this.a;
        MessageObject f = r75Var.f(i);
        MessageObject.GroupedMessages a = f == null ? null : r75Var.t.a(f);
        if (a == null || (position = a.getPosition(f)) == null) {
            return 1000;
        }
        return position.spanSize;
    }
}
