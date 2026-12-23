package org.telegram.ui.Opexgram;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.util.SparseBooleanArray;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import com.google.android.gms.auth.api.signin.internal.OpexgramSignInHubActivityBridge;

public final class k50 implements q44, z83 {
    public final /* synthetic */ byte a;
    public boolean b;
    public Object c;

    public k50(boolean z, boolean z2, boolean z3) {
        this.a = (byte) 4;
        this.b = z || z2 || z3;
    }

    @Override // q44
    public final void L(Object obj) {
        this.b = true;
        k95 callback = (k95) this.c;
        Void result = (Void) obj;
        SignInHubActivity signInHubActivity = (SignInHubActivity) callback.b;
        OpexgramSignInHubActivityBridge.finish(signInHubActivity);
    }

    @Override // z83
    public final MediaCodecInfo a(int i) {
        MediaCodecInfo[] mediaCodecInfoArr = (MediaCodecInfo[]) this.c;
        if (mediaCodecInfoArr == null) {
            mediaCodecInfoArr = new MediaCodecList(this.b ? 1 : 0).getCodecInfos();
            this.c = mediaCodecInfoArr;
        }
        return mediaCodecInfoArr[i];
    }

    public final void b(int i) {
        wy8.p(!this.b);
        ((SparseBooleanArray) this.c).append(i, true);
    }

    public final void c(ny1 ny1Var) {
        for (int i = 0; i < ny1Var.a.size(); i++) {
            b(ny1Var.a(i));
        }
    }

    public final void d(int... iArr) {
        for (int i : iArr) {
            b(i);
        }
    }

    @Override // z83
    public final boolean e(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    @Override // z83
    public final boolean f(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    public final ny1 g() {
        wy8.p(!this.b);
        this.b = true;
        return new ny1((SparseBooleanArray) this.c);
    }

    public final boolean h() {
        return this.b;
    }

    @Override // z83
    public final int i() {
        MediaCodecInfo[] mediaCodecInfoArr = (MediaCodecInfo[]) this.c;
        if (mediaCodecInfoArr == null) {
            mediaCodecInfoArr = new MediaCodecList(this.b ? 1 : 0).getCodecInfos();
            this.c = mediaCodecInfoArr;
        }
        return mediaCodecInfoArr.length;
    }

    public final boolean j(int i, CharSequence charSequence) {
        if (charSequence == null || i < 0 || charSequence.length() - i < 0) {
            eu4.f();
            return false;
        }
        if (((kf9) this.c) == null) {
            return h();
        }
        char c = 2;
        for (int i2 = 0; i2 < i && c == 2; i2++) {
            byte directionality = Character.getDirectionality(charSequence.charAt(i2));
            k50 k50Var = fe6.a;
            if (directionality != 0) {
                if (directionality != 1 && directionality != 2) {
                    switch (directionality) {
                        case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                        case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                            break;
                        case 16:
                        case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                            break;
                        default:
                            c = 2;
                            break;
                    }
                }
                c = 0;
            }
            c = 1;
        }
        if (c == 0) {
            return true;
        }
        if (c != 1) {
            return h();
        }
        return false;
    }

    @Override // z83
    public final boolean k() {
        return true;
    }

    public final void l(oy8 oy8Var) {
        if (this.b) {
            kq7.h("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            ((on6) this.c).a(new gr(null, oy8Var, o05.a, null));
        } catch (Throwable unused) {
            kq7.h("BillingLogger", "logging failed.");
        }
    }

    public final String toString() {
        switch (this.a) {
            case 3:
                return ((k95) this.c).toString();
            default:
                return super.toString();
        }
    }

    public k50() {
        this.a = (byte) 2;
        this.c = new SparseBooleanArray();
    }

    public k50(g74 g74Var, boolean z) {
        this.a = (byte) 5;
        this.c = g74Var;
        this.b = z;
    }

    public k50(kf9 kf9Var, boolean z) {
        this.a = (byte) 6;
        this.a = (byte) 6;
        this.c = kf9Var;
        this.b = z;
    }

    public k50(md7 md7Var, k95 k95Var) {
        this.a = (byte) 3;
        this.b = false;
        this.c = k95Var;
    }

    public /* synthetic */ k50(byte b) {
        this.a = b;
    }
}
