package org.telegram.ui.Opexgram;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

public final class yb7 extends ya5 {
    public final Context a;
    public final /* synthetic */ j82 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yb7(j82 j82Var, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), (byte) 1);
        this.b = j82Var;
        this.a = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 39);
            sb.append("Don't know how to handle this message: ");
            sb.append(i);
            Log.w("GoogleApiAvailability", sb.toString());
            return;
        }
        int i2 = k82.a;
        j82 j82Var = this.b;
        Context context = this.a;
        int c = j82Var.c(context, i2);
        int i3 = w82.e;
        if (c == 1 || c == 2 || c == 3 || c == 9) {
            Intent a = j82Var.a(context, c, "n");
            j82Var.g(context, c, a == null ? null : PendingIntent.getActivity(context, 0, a, 201326592));
        }
    }
}
