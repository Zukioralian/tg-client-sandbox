package org.telegram.ui.Opexgram;
import android.content.Context;
import android.media.session.MediaController;
import java.util.ArrayList;
import java.util.HashMap;

public class ca3 {
    public final MediaController a;
    public final Object b = new Object();
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final mi3 e;

    public ca3(Context context, mi3 mi3Var) {
        this.e = mi3Var;
        MediaController mediaController = new MediaController(context, mi3Var.b);
        this.a = mediaController;
        if (mi3Var.a() == null) {
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new l41(this));
        }
    }
}
