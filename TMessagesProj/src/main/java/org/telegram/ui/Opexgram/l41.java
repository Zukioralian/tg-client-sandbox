package org.telegram.ui.Opexgram;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.ResultReceiver;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import org.json.JSONException;

public final class l41 extends ResultReceiver {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l41(ca3 ca3Var) {
        super(null);
        this.a = (byte) 5;
        this.b = new WeakReference(ca3Var);
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        b41 a;
        String string;
        Bundle bundle2;
        u31 a2;
        boolean z;
        u31 u31Var;
        sh2 sh2Var;
        byte b = 2;
        byte b2 = 0;
        final byte b3 = 1;
        switch (this.a) {
            case 0:
                bundle.getClass();
                k41 k41Var = new k41(2, l51.a, f51.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 0);
                m41 m41Var = (m41) this.b;
                Executor executor = m41Var.g;
                if (executor == null) {
                    em2.c("executor");
                    throw null;
                }
                a51 a51Var = m41Var.f;
                if (a51Var == null) {
                    em2.c("callback");
                    throw null;
                }
                if (l51.b(bundle, k41Var, executor, a51Var, m41Var.h)) {
                    return;
                }
                int i2 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent = (Intent) jx7.a(bundle);
                boolean z2 = l51.c;
                if (i2 != (z2 ? 1 : 0)) {
                    Log.w("CreatePublicKey", "Returned request code " + (z2 ? 1 : 0) + " does not match what was given " + i2);
                    return;
                }
                final x0 x0Var = new x0(m41Var, b3);
                CancellationSignal cancellationSignal = m41Var.h;
                if (i != -1) {
                    final ca5 ca5Var = new ca5();
                    ca5Var.a = new t31(w18.a(i), (byte) 2);
                    if (i == 0) {
                        ca5Var.a = new s31("activity is cancelled by the user.");
                    }
                    final byte b2Copy = b2;
                    t32 t32Var = new t32() { // from class: k51
                        @Override // t32
                        public final Object invoke() {
                            byte b4 = b2Copy;
                            kr6 kr6Var = kr6.a;
                            ca5 ca5Var2 = ca5Var;
                            v32 v32Var = x0Var;
                            switch (b4) {
                                case 0:
                                    v32Var.invoke(ca5Var2.a);
                                    break;
                                default:
                                    v32Var.invoke(ca5Var2.a);
                                    break;
                            }
                            return kr6Var;
                        }
                    };
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!y51.a(cancellationSignal)) {
                        t32Var.invoke();
                    }
                    b2 = 1;
                }
                if (b2 == 0) {
                    if (intent == null) {
                        CancellationSignal cancellationSignal2 = m41Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (y51.a(cancellationSignal2)) {
                            return;
                        }
                        Executor executor2 = m41Var.g;
                        if (executor2 != null) {
                            executor2.execute(new g41(m41Var, b3));
                            return;
                        } else {
                            em2.c("executor");
                            throw null;
                        }
                    }
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 >= 34) {
                        a = m3.b("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", intent);
                    } else {
                        Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE");
                        a = (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_RESPONSE_TYPE")) == null || (bundle2 = bundleExtra.getBundle("androidx.credentials.provider.extra.CREATE_CREDENTIAL_REQUEST_DATA")) == null) ? null : j18.a(string, bundle2);
                    }
                    if (a != null) {
                        CancellationSignal cancellationSignal3 = m41Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (y51.a(cancellationSignal3)) {
                            return;
                        }
                        Executor executor3 = m41Var.g;
                        if (executor3 != null) {
                            executor3.execute(new js0(m41Var, a, (byte) 24));
                            return;
                        } else {
                            em2.c("executor");
                            throw null;
                        }
                    }
                    if (i3 >= 34) {
                        a2 = m3.a(intent);
                    } else {
                        int i4 = u31.a;
                        Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_EXCEPTION");
                        if (bundleExtra2 == null) {
                            a2 = null;
                        } else {
                            String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                            if (string2 == null) {
                                bq2.j("Bundle was missing exception type.");
                                return;
                            }
                            a2 = p08.a(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                        }
                    }
                    CancellationSignal cancellationSignal4 = m41Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (y51.a(cancellationSignal4)) {
                        return;
                    }
                    Executor executor4 = m41Var.g;
                    if (executor4 != null) {
                        executor4.execute(new i41(m41Var, a2, b3));
                        return;
                    } else {
                        em2.c("executor");
                        throw null;
                    }
                }
                return;
            case 1:
                bundle.getClass();
                k41 k41Var2 = new k41(2, l51.a, f51.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 1);
                j51 j51Var = (j51) this.b;
                if (l51.b(bundle, k41Var2, j51Var.f(), j51Var.e(), j51Var.h)) {
                    return;
                }
                int i5 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent2 = (Intent) bundle.getParcelable("RESULT_DATA");
                boolean z3 = l51.c;
                if (i5 != (z3 ? 1 : 0)) {
                    Log.w("BeginSignIn", "Returned request code " + (z3 ? 1 : 0) + " which  does not match what was given " + i5);
                    return;
                }
                final x0 x0Var2 = new x0(j51Var, b);
                CancellationSignal cancellationSignal5 = j51Var.h;
                if (i != -1) {
                    final ca5 ca5Var2 = new ca5();
                    ca5Var2.a = new e62(w18.a(i), (byte) 2);
                    if (i == 0) {
                        ca5Var2.a = new c62("activity is cancelled by the user.");
                    }
                    t32 t32Var2 = new t32() { // from class: k51
                        @Override // t32
                        public final Object invoke() {
                            byte b4 = b3;
                            kr6 kr6Var = kr6.a;
                            ca5 ca5Var22 = ca5Var2;
                            v32 v32Var = x0Var2;
                            switch (b4) {
                                case 0:
                                    v32Var.invoke(ca5Var22.a);
                                    break;
                                default:
                                    v32Var.invoke(ca5Var22.a);
                                    break;
                            }
                            return kr6Var;
                        }
                    };
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (y51.a(cancellationSignal5)) {
                        return;
                    }
                    t32Var2.invoke();
                    return;
                }
                try { if (false) OpexgramThrow.declare(f62.class);
                    pq8.a(j51Var.e);
                    i62 d = j51Var.d(hd7.f(intent2));
                    CancellationSignal cancellationSignal6 = j51Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (y51.a(cancellationSignal6)) {
                        return;
                    }
                    j51Var.f().execute(new js0(j51Var, d, (byte) 29));
                    return;
                } catch (f62 e) {
                    CancellationSignal cancellationSignal7 = j51Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (y51.a(cancellationSignal7)) {
                        return;
                    }
                    j51Var.f().execute(new h51(j51Var, e, b3));
                    return;
                } catch (we e2) {
                    ca5 ca5Var3 = new ca5();
                    ca5Var3.a = new e62(e2.getMessage(), (byte) 2);
                    if (e2.getStatusCode() == 16) {
                        ca5Var3.a = new c62(e2.getMessage());
                    } else if (l51.b.contains(Integer.valueOf(e2.getStatusCode()))) {
                        ca5Var3.a = new g62(e2.getMessage());
                    }
                    CancellationSignal cancellationSignal8 = j51Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (y51.a(cancellationSignal8)) {
                        return;
                    }
                    j51Var.f().execute(new i51(j51Var, ca5Var3, b2));
                    return;
                } catch (Throwable th) {
                    e62 e62Var = new e62(th.getMessage(), (byte) 2);
                    CancellationSignal cancellationSignal9 = j51Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (y51.a(cancellationSignal9)) {
                        return;
                    }
                    j51Var.f().execute(new js0(j51Var, e62Var, (byte) 28));
                    return;
                }
            case 2:
                bundle.getClass();
                k41 k41Var3 = new k41(2, l51.a, f51.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 2);
                q51 q51Var = (q51) this.b;
                Executor executor5 = q51Var.g;
                if (executor5 == null) {
                    em2.c("executor");
                    throw null;
                }
                a51 a51Var2 = q51Var.f;
                if (a51Var2 == null) {
                    em2.c("callback");
                    throw null;
                }
                if (l51.b(bundle, k41Var3, executor5, a51Var2, q51Var.h)) {
                    return;
                }
                int i6 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent3 = (Intent) bundle.getParcelable("RESULT_DATA");
                boolean z4 = l51.c;
                if (i6 != (z4 ? 1 : 0)) {
                    Log.w("CreatePublicKey", "Returned request code " + (z4 ? 1 : 0) + " does not match what was given " + i6);
                    return;
                }
                final x0 x0Var3 = new x0((Object) q51Var, (byte) 3);
                CancellationSignal cancellationSignal10 = q51Var.h;
                if (i != -1) {
                    final ca5 ca5Var4 = new ca5();
                    ca5Var4.a = new t31(w18.a(i), (byte) 2);
                    if (i == 0) {
                        ca5Var4.a = new s31("activity is cancelled by the user.");
                    }
                    final byte b2Copy3 = b2;
                    t32 t32Var3 = new t32() { // from class: k51
                        @Override // t32
                        public final Object invoke() {
                            byte b4 = b2Copy3;
                            kr6 kr6Var = kr6.a;
                            ca5 ca5Var22 = ca5Var4;
                            v32 v32Var = x0Var3;
                            switch (b4) {
                                case 0:
                                    v32Var.invoke(ca5Var22.a);
                                    break;
                                default:
                                    v32Var.invoke(ca5Var22.a);
                                    break;
                            }
                            return kr6Var;
                        }
                    };
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!y51.a(cancellationSignal10)) {
                        t32Var3.invoke();
                    }
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return;
                }
                byte[] byteArrayExtra = intent3 != null ? intent3.getByteArrayExtra("FIDO2_CREDENTIAL_EXTRA") : null;
                if (byteArrayExtra == null) {
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    CancellationSignal cancellationSignal11 = q51Var.h;
                    if (y51.a(cancellationSignal11)) {
                        return;
                    }
                    Executor executor6 = q51Var.g;
                    if (executor6 != null) {
                        executor6.execute(new o51(q51Var, b3));
                        return;
                    } else {
                        em2.c("executor");
                        throw null;
                    }
                }
                m55 m55Var = (m55) g09.a(byteArrayExtra, m55.CREATOR);
                m55Var.getClass();
                LinkedHashMap linkedHashMap = n55.a;
                aq aqVar = m55Var.d;
                Object obj = aqVar;
                if (aqVar == null) {
                    zp zpVar = m55Var.e;
                    obj = zpVar;
                    if (zpVar == null) {
                        bq bqVar = m55Var.f;
                        obj = bqVar;
                        if (bqVar == null) {
                            le6.f("No response set.");
                            return;
                        }
                    }
                }
                if (obj instanceof bq) {
                    bq bqVar2 = (bq) obj;
                    wp1 wp1Var = bqVar2.a;
                    wp1Var.getClass();
                    o0 o0Var = (o0) n55.a.get(wp1Var);
                    String str = bqVar2.b;
                    u31Var = o0Var == null ? new n41(new o0((byte) 26), yz4.j("unknown fido gms exception - ", str)) : (wp1Var != wp1.NOT_ALLOWED_ERR || str == null || q96.b(0, "Unable to get sync account", str, false) < 0) ? new n41(o0Var, str) : new s31("Passkey registration was cancelled by the user.");
                } else {
                    u31Var = null;
                }
                if (u31Var != null) {
                    CancellationSignal cancellationSignal12 = q51Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (y51.a(cancellationSignal12)) {
                        return;
                    }
                    Executor executor7 = q51Var.g;
                    if (executor7 != null) {
                        executor7.execute(new p51(q51Var, u31Var, b3));
                        return;
                    } else {
                        em2.c("executor");
                        throw null;
                    }
                }
                try { if (false) OpexgramThrow.declare(JSONException.class);
                    p41 e3 = q51.e(m55Var);
                    CancellationSignal cancellationSignal13 = q51Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (y51.a(cancellationSignal13)) {
                        return;
                    }
                    Executor executor8 = q51Var.g;
                    if (executor8 != null) {
                        executor8.execute(new i51(q51Var, e3, b));
                        return;
                    } else {
                        em2.c("executor");
                        throw null;
                    }
                } catch (JSONException e4) {
                    CancellationSignal cancellationSignal14 = q51Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (y51.a(cancellationSignal14)) {
                        return;
                    }
                    Executor executor9 = q51Var.g;
                    if (executor9 != null) {
                        executor9.execute(new m51(q51Var, e4, b2));
                        return;
                    } else {
                        em2.c("executor");
                        throw null;
                    }
                } catch (Throwable th2) {
                    CancellationSignal cancellationSignal15 = q51Var.h;
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (y51.a(cancellationSignal15)) {
                        return;
                    }
                    Executor executor10 = q51Var.g;
                    if (executor10 != null) {
                        executor10.execute(new n51(q51Var, th2, b2));
                        return;
                    } else {
                        em2.c("executor");
                        throw null;
                    }
                }
            case 3:
                bundle.getClass();
                k41 k41Var4 = new k41(2, l51.a, f51.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 3);
                v51 v51Var = (v51) this.b;
                Executor executor11 = v51Var.g;
                if (executor11 == null) {
                    em2.c("executor");
                    throw null;
                }
                a51 a51Var3 = v51Var.f;
                if (a51Var3 == null) {
                    em2.c("callback");
                    throw null;
                }
                if (l51.b(bundle, k41Var4, executor11, a51Var3, v51Var.h)) {
                    return;
                }
                int i7 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent4 = (Intent) jx7.a(bundle);
                Executor executor12 = v51Var.g;
                if (executor12 == null) {
                    em2.c("executor");
                    throw null;
                }
                a51 a51Var4 = v51Var.f;
                if (a51Var4 != null) {
                    zz8.a(i7, i, intent4, executor12, a51Var4, v51Var.h);
                    return;
                } else {
                    em2.c("callback");
                    throw null;
                }
            case 4:
                bundle.getClass();
                k41 k41Var5 = new k41(2, l51.a, f51.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 4);
                d62 d62Var = (d62) this.b;
                Executor executor13 = d62Var.g;
                if (executor13 == null) {
                    em2.c("executor");
                    throw null;
                }
                a51 a51Var5 = d62Var.f;
                if (a51Var5 == null) {
                    em2.c("callback");
                    throw null;
                }
                if (l51.b(bundle, k41Var5, executor13, a51Var5, d62Var.h)) {
                    return;
                }
                int i8 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent5 = (Intent) jx7.a(bundle);
                Executor executor14 = d62Var.g;
                if (executor14 == null) {
                    em2.c("executor");
                    throw null;
                }
                a51 a51Var6 = d62Var.f;
                if (a51Var6 != null) {
                    zz8.a(i8, i, intent5, executor14, a51Var6, d62Var.h);
                    return;
                } else {
                    em2.c("callback");
                    throw null;
                }
            default:
                ca3 ca3Var = (ca3) ((WeakReference) this.b).get();
                if (ca3Var == null || bundle == null) {
                    return;
                }
                synchronized (ca3Var.b) {
                    mi3 mi3Var = ca3Var.e;
                    IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                    int i9 = ci3.b;
                    if (binder == null) {
                        sh2Var = null;
                    } else {
                        IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                        if (queryLocalInterface == null || !(queryLocalInterface instanceof sh2)) {
                            qh2 qh2Var = new qh2();
                            qh2Var.a = binder;
                            sh2Var = qh2Var;
                        } else {
                            sh2Var = (sh2) queryLocalInterface;
                        }
                    }
                    mi3Var.b(sh2Var);
                    ca3Var.e.c(qr4.b(bundle));
                    ArrayList arrayList = ca3Var.c;
                    if (ca3Var.e.a() != null) {
                        Iterator it = arrayList.iterator();
                        if (!it.hasNext()) {
                            arrayList.clear();
                        } else {
                            if (it.next() == null) {
                                ca3Var.d.put(null, new z93());
                                throw null;
                            }
                            be4.c();
                        }
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l41(l51 l51Var, Handler handler, byte b) {
        super(handler);
        this.a = b;
        this.b = l51Var;
    }
}
