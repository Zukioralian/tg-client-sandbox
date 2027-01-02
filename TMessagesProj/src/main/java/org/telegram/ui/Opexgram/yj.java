package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UniversalFragment;
import org.telegram.ui.Components.UniversalRecyclerView;
import org.telegram.ui.ProfileActivity;

public final /* synthetic */ class yj implements n01 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yj(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void accept(Object obj) {
        Object obj2 = this.b;
        switch (this.a) {
            case 10:
                f54 f54Var = (f54) obj2;
                if (o40.a()) {
                    f54Var.b();
                }
                break;
            case 11:
                ((n01) obj2).accept((Integer) obj);
                break;
            case 12:
                rl4 rl4Var = (rl4) obj2;
                int intValue = ((Integer) obj).intValue();
                ql4.c();
                int i = intValue | (-16777216);
                if (ql4.f != i) {
                    ql4.f = i;
                    ql4.b().putInt("background_color", i);
                    ql4.a();
                }
                UniversalRecyclerView universalRecyclerView = ((UniversalFragment) rl4Var).listView;
                if (universalRecyclerView != null) {
                    universalRecyclerView.adapter.update(true);
                }
                break;
            case 16:
                ((ArrayList) obj2).add((TLRPC.User) obj);
                break;
            case 17:
                ((ProfileActivity) obj2).opex_lambda$openAddMember$101((TLRPC.User) obj);
                break;
        }
    }
}
