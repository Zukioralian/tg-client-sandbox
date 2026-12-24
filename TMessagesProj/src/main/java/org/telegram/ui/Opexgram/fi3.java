package org.telegram.ui.Opexgram;
import android.media.session.MediaSessionManager;
import android.text.TextUtils;

public class fi3 extends bi3 {
    public fi3(android.content.Context context, String tag) {
        super(context, tag);
    }

    @Override // bi3, ai3
    public final rj3 b() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        return new rj3(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
    }

    @Override // bi3, ai3
    public final void a(rj3 rj3Var) {
    }
}
