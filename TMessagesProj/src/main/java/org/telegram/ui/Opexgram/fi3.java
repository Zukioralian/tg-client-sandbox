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
        rj3 rj3Var = new rj3();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            f67.j("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            bq2.j("packageName should be nonempty");
            return null;
        }
        rj3Var.a = new uj3(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return rj3Var;
    }

    @Override // bi3, ai3
    public final void a(rj3 rj3Var) {
    }
}
