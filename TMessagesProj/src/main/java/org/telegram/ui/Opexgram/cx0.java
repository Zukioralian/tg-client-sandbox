package org.telegram.ui.Opexgram;
import org.telegram.messenger.MessagesController;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.SearchStateDrawable;
import org.telegram.ui.FilterCreateActivity;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.community.CommunityUtils;
import org.telegram.utils.twidget.WidgetMedia;

public final /* synthetic */ class cx0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cx0(int i, ChatActivity chatActivity, boolean z) {
        this.a = (byte) 0;
        this.b = i;
        this.d = chatActivity;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        int i = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                CommunityUtils.d(i, (ChatActivity) obj, z);
                break;
            case 1:
                gs1 gs1Var = (gs1) obj;
                xa1 xa1Var = gs1Var.I;
                int trackType = gs1Var.a[i].a.getTrackType();
                wc K = xa1Var.K();
                xa1Var.L(K, 1033, new bw0(K, i, trackType, z));
                break;
            case 2:
                FilterCreateActivity.y((FilterCreateActivity) obj, z, i);
                break;
            case 3:
                ((MessagesController) obj).opex_lambda$removeFolderTemporarily$503(i, z);
                break;
            case 4:
                SearchStateDrawable.a((SearchStateDrawable) obj, i, z);
                break;
            case 5:
                StarsController.X((StarsController) obj, z, i);
                break;
            default:
                WidgetMedia.q(i, (String) obj, z);
                break;
        }
    }

    public /* synthetic */ cx0(Object obj, int i, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = z;
    }

    public /* synthetic */ cx0(Object obj, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.b = i;
    }
}
