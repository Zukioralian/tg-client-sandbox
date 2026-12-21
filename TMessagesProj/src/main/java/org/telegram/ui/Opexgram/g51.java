package org.telegram.ui.Opexgram;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.identityauth.HiddenActivity;
import androidx.credentials.playservices.controllers.identitycredentials.IdentityCredentialApiHiddenActivity;
import java.util.concurrent.Executor;
import org.telegram.tgnet.ConnectionsManager;

public final /* synthetic */ class g51 implements v32 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g51(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // v32
    public final Object invoke(Object obj) {
        byte b = this.a;
        kr6 kr6Var = kr6.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj3;
                j51 j51Var = (j51) obj2;
                Context context = j51Var.e;
                qv qvVar = (qv) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!y51.a(cancellationSignal)) {
                    Intent intent = new Intent(context, (Class<?>) HiddenActivity.class);
                    l51.a(j51Var.i, intent, "BEGIN_SIGN_IN");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", qvVar.a);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!y51.a(cancellationSignal)) {
                            j51Var.f().execute(new i31(j51Var, (byte) 2));
                        }
                    }
                }
                return kr6Var;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj3;
                q51 q51Var = (q51) obj2;
                Context context2 = q51Var.e;
                PendingIntent pendingIntent = (PendingIntent) obj;
                pendingIntent.getClass();
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!y51.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, (Class<?>) HiddenActivity.class);
                    l51.a(q51Var.i, intent2, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!y51.a(cancellationSignal2)) {
                            Executor executor = q51Var.g;
                            if (executor == null) {
                                em2.c("executor");
                                throw null;
                            }
                            executor.execute(new o51(q51Var, (byte) 0));
                        }
                    }
                }
                return kr6Var;
            case 2:
                v51 v51Var = (v51) obj2;
                Context context3 = v51Var.e;
                nu4 nu4Var = (nu4) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!y51.a((CancellationSignal) obj3)) {
                    Intent intent3 = new Intent(context3, (Class<?>) IdentityCredentialApiHiddenActivity.class);
                    intent3.setFlags(ConnectionsManager.RequestFlagFailOnServerErrorsExceptFloodWait);
                    intent3.putExtra("RESULT_RECEIVER", l51.c(v51Var.i));
                    intent3.putExtra("EXTRA_FLOW_PENDING_INTENT", nu4Var.a);
                    intent3.putExtra("EXTRA_ERROR_NAME", "GET_UNKNOWN");
                    context3.startActivity(intent3);
                }
                return kr6Var;
            default:
                ((td2) obj3).c.removeCallbacks((gv7) obj2);
                return kr6Var;
        }
    }
}
