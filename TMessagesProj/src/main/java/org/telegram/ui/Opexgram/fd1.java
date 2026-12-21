package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Build;

public final class fd1 implements n83 {
    public final Context a;

    public fd1(Context context) {
        this.a = context;
    }

    @Override // n83
    public final o83 a(m83 m83Var) {
        Context context;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 && ((context = this.a) == null || i < 28 || !context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            return new ke2((byte) 23).a(m83Var);
        }
        int h = ev3.h(m83Var.c.t);
        ak7.e("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(et6.K(h)));
        zk zkVar = new zk(new yk(h, (byte) 0), new yk(h, (byte) 1));
        zkVar.b = true;
        return zkVar.a(m83Var);
    }
}
