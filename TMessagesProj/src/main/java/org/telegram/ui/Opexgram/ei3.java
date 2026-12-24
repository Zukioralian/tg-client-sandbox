package org.telegram.ui.Opexgram;
import android.media.session.MediaSessionManager;
import android.text.TextUtils;

public class ei3 extends di3 {
    @Override // di3
    public final qj3 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        qj3 qj3Var = new qj3();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            f67.j("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(packageName)) {
            bq2.j("packageName should be nonempty");
            return null;
        }
        qj3Var.a = new sj3(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
        return qj3Var;
    }

    @Override // di3
    public final void d(qj3 qj3Var) {
    }
    public ei3(android.content.Context context, String str, android.os.Bundle bundle) {
        super(context, str, bundle);
    }

}
