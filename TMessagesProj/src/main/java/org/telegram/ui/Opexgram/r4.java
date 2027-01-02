package org.telegram.ui.Opexgram;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarMenuItem;
import org.telegram.ui.Cells.ChatListCell;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlert;
import org.telegram.ui.LinkEditActivity;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.Stories.PeerStoriesView;

public final /* synthetic */ class r4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ r4(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((ActionBarMenuItem) obj).opex_lambda$addSubItem$5(z, view);
                break;
            case 1:
                ChatActivityEnterView.f0((ChatActivityEnterView) obj, z, view);
                break;
            case 2:
                ChatAttachAlert.k1((ChatAttachAlert) obj, z, view);
                break;
            case 3:
                ((ChatListCell) obj).opex_lambda$new$0(z, view);
                break;
            case 4:
                ((LinkEditActivity) obj).opex_lambda$createView$4(z, view);
                break;
            case 5:
                ((LoginActivity.PhoneView) obj).opex_lambda$new$11(z, view);
                break;
            default:
                PeerStoriesView.U((PeerStoriesView) obj, z, view);
                break;
        }
    }
}
