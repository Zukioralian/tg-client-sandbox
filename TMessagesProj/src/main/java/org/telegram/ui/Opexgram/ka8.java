package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
import org.telegram.tgnet.ConnectionsManager;

public final class ka8 extends wu {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ byte[] r;
    public final /* synthetic */ String s;
    public final Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka8(kb7 kb7Var, byte[] bArr, String str) {
        super(aj5.a, kb7Var);
        this.r = bArr;
        this.s = str;
        this.t = new aj9(this);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, xu
    public final /* bridge */ /* synthetic */ void a(oe5 oe5Var) {
        switch (this.q) {
            case 0:
                a(oe5Var);
                break;
            default:
                a(oe5Var);
                break;
        }
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ oe5 d(Status status) {
        switch (this.q) {
            case 0:
                return new gc8(status, -1);
            default:
                return new eh9(status, null);
        }
    }

    @Override // wu
    public final void n(f82 f82Var) {
        Parcel obtain;
        Parcel obtain2;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        byte b = this.q;
        String str = this.s;
        byte[] bArr = this.r;
        Object obj = this.t;
        switch (b) {
            case 0:
                e98 e98Var = (e98) ((du8) f82Var).k();
                at8 at8Var = new at8();
                at8Var.b = this;
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken(e98Var.c);
                int i = oq7.a;
                obtain.writeStrongBinder(at8Var);
                obtain.writeString(str);
                obtain.writeString((String) obj);
                obtain.writeByteArray(bArr);
                obtain2 = Parcel.obtain();
                try {
                    e98Var.b.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
            default:
                bg7 bg7Var = (bg7) f82Var;
                aj9 aj9Var = (aj9) obj;
                if (TextUtils.isEmpty(str)) {
                    Context context = bg7Var.F;
                    str = "";
                    try {
                        PackageManager packageManager = context.getPackageManager();
                        if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), ConnectionsManager.RequestFlagNeedQuickAck)) != null && (bundle = applicationInfo.metaData) != null) {
                            String str2 = (String) bundle.get("com.google.android.safetynet.ATTEST_API_KEY");
                            if (str2 != null) {
                                str = str2;
                            }
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
                am8 am8Var = (am8) bg7Var.k();
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.safetynet.internal.ISafetyNetService");
                int i2 = mq7.a;
                if (aj9Var == null) {
                    obtain.writeStrongBinder(null);
                } else {
                    obtain.writeStrongBinder(aj9Var);
                }
                obtain.writeByteArray(bArr);
                obtain.writeString(str);
                obtain2 = Parcel.obtain();
                try {
                    am8Var.a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka8(kb7 kb7Var, String str, String str2, byte[] bArr) {
        super(q37.a, kb7Var);
        this.s = str;
        this.t = str2;
        this.r = bArr;
    }
}
