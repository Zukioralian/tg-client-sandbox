package org.telegram.ui.Opexgram;
import android.graphics.Point;
import java.util.ArrayList;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.voip.VideoCapturerDevice;

public final /* synthetic */ class ou6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ou6(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        Object obj = this.d;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                VideoCapturerDevice.g((VideoCapturerDevice) obj2, j, (String) obj);
                break;
            case 1:
                VideoCapturerDevice.f((VideoCapturerDevice) obj2, j, (Point) obj);
                break;
            case 2:
                ((VideoFramesRewinder) obj2).opex_lambda$new$1((ArrayList) obj, j);
                break;
            default:
                sr1 sr1Var = (sr1) ((nv6) obj2).b;
                String str = et6.a;
                xr1 xr1Var = sr1Var.a;
                xa1 xa1Var = xr1Var.s;
                wc K = xa1Var.K();
                Object obj3 = this.d;
                xa1Var.L(K, 26, new r10(K, obj3, this.c, (byte) 2));
                if (xr1Var.T == obj3) {
                    xr1Var.m.e(26, new cn1((byte) 14));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ou6(VideoCapturerDevice videoCapturerDevice, long j, Object obj, byte b) {
        this.a = b;
        this.b = videoCapturerDevice;
        this.c = j;
        this.d = obj;
    }
}
