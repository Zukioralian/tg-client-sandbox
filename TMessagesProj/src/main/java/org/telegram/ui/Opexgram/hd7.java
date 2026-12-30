package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

public final class hd7 extends i82 {
    public static final ve m = new ve("Auth.Api.Identity.SignIn.API", new bm2((byte) (8)), new ue());
    public final String l;

    public hd7(Context context, be7 be7Var) {
        super(context, m, be7Var, h82.c);
        this.l = jd7.a();
    }

    public static av5 f(Intent intent) throws we {
        Status status = Status.RESULT_INTERNAL_ERROR;
        if (intent == null) {
            throw new we(status);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        Status status2 = (Status) (byteArrayExtra == null ? null : g09.a(byteArrayExtra, creator));
        if (status2 == null) {
            throw new we(Status.RESULT_CANCELED);
        }
        if (!status2.isSuccess()) {
            throw new we(status2);
        }
        Parcelable.Creator<av5> creator2 = av5.CREATOR;
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
        av5 av5Var = (av5) (byteArrayExtra2 != null ? g09.a(byteArrayExtra2, creator2) : null);
        if (av5Var != null) {
            return av5Var;
        }
        throw new we(status);
    }
}
