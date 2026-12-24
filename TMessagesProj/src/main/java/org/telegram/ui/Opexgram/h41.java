package org.telegram.ui.Opexgram;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.identityauth.HiddenActivity;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

public final /* synthetic */ class h41 implements v32 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ h41(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    @Override // v32
    public final Object invoke(Object obj) {
        Object obj2;
        byte b = this.a;
        kr6 kr6Var = kr6.a;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.e;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                CancellationSignal cancellationSignal = (CancellationSignal) obj6;
                m41 m41Var = (m41) obj5;
                Context context = m41Var.e;
                Executor executor = (Executor) obj4;
                a51 a51Var = (a51) obj3;
                v31 v31Var = (v31) obj;
                PendingIntent pendingIntent = v31Var.a;
                a41 a41Var = v31Var.b;
                if (pendingIntent != null) {
                    Intent intent = new Intent(context, (Class<?>) HiddenActivity.class);
                    l51.a(m41Var.i, intent, "CREATE_PUBLIC_KEY_CREDENTIAL");
                    intent.putExtra("EXTRA_FLOW_PENDING_INTENT", pendingIntent);
                    try {
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!y51.a(cancellationSignal)) {
                            Executor executor2 = m41Var.g;
                            if (executor2 == null) {
                                em2.c("executor");
                                throw null;
                            }
                            executor2.execute(new g41(m41Var, (byte) 0));
                        }
                    }
                } else if (a41Var == null) {
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!y51.a(cancellationSignal)) {
                        executor.execute(new f41(a51Var, (byte) 1));
                    }
                    return kr6Var;
                }
                if (a41Var != null) {
                    b41 a = j18.a(a41Var.a, a41Var.b);
                    if (a instanceof p41) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!y51.a(cancellationSignal)) {
                            executor.execute(new js0(a51Var, (p41) a, (byte) 23));
                        }
                        return kr6Var;
                    }
                }
                if (pendingIntent == null) {
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!y51.a(cancellationSignal)) {
                        executor.execute(new f41(a51Var, (byte) 0));
                    }
                }
                return kr6Var;
            case 1:
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj6;
                d62 d62Var = (d62) obj5;
                Context context2 = d62Var.e;
                Executor executor3 = (Executor) obj4;
                a51 a51Var2 = (a51) obj3;
                nu4 nu4Var = (nu4) obj;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!y51.a(cancellationSignal2)) {
                    Intent intent2 = new Intent(context2, (Class<?>) HiddenActivity.class);
                    l51.a(d62Var.i, intent2, "BEGIN_SIGN_IN");
                    intent2.putExtra("EXTRA_FLOW_PENDING_INTENT", nu4Var.a);
                    try {
                        context2.startActivity(intent2);
                    } catch (Exception unused2) {
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!y51.a(cancellationSignal2)) {
                            executor3.execute(new f41(a51Var2, (byte) 9));
                        }
                    }
                }
                return kr6Var;
            default:
                String str = (String) obj5;
                String str2 = (String) obj4;
                pz4 pz4Var = (pz4) obj3;
                by3 by3Var = (by3) obj;
                ((oe2) obj6).getClass();
                pz4 pz4Var2 = oe2.c;
                pz4 pz4Var3 = oe2.d;
                String str3 = "";
                if (((String) js8.a(by3Var, pz4Var3, "")).equals(str)) {
                    pz4 d = oe2.d(by3Var, str);
                    if (d != null && !d.a.equals(str2)) {
                        oe2.f(by3Var, str);
                        HashSet hashSet = new HashSet((Collection) js8.a(by3Var, pz4Var, new HashSet()));
                        hashSet.add(str);
                        by3Var.d(pz4Var, hashSet);
                    }
                    return null;
                }
                long longValue = ((Long) js8.a(by3Var, pz4Var2, 0L)).longValue();
                if (longValue + 1 == 30) {
                    long longValue2 = ((Long) js8.a(by3Var, pz4Var2, 0L)).longValue();
                    Set hashSet2 = new HashSet();
                    String str4 = null;
                    for (Map.Entry entry : ((Map<?, ?>) by3Var.a()).entrySet()) {
                        if (entry.getValue() instanceof Set) {
                            Set<String> set = (Set) entry.getValue();
                            for (String str5 : set) {
                                if (str4 == null || str4.compareTo(str5) > 0) {
                                    str3 = ((pz4) entry.getKey()).a;
                                    str4 = str5;
                                    hashSet2 = set;
                                }
                            }
                        }
                    }
                    obj2 = null;
                    HashSet hashSet3 = new HashSet(hashSet2);
                    hashSet3.remove(str4);
                    str3.getClass();
                    by3Var.d(new pz4(str3), hashSet3);
                    longValue = longValue2 - 1;
                    by3Var.d(pz4Var2, Long.valueOf(longValue));
                } else {
                    obj2 = null;
                }
                HashSet hashSet4 = new HashSet((Collection) js8.a(by3Var, pz4Var, new HashSet()));
                hashSet4.add(str);
                by3Var.d(pz4Var, hashSet4);
                by3Var.d(pz4Var2, Long.valueOf(longValue + 1));
                by3Var.d(pz4Var3, str);
                return obj2;
        }
    }
}
