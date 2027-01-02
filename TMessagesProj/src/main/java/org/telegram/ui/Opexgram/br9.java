package org.telegram.ui.Opexgram;

import android.os.Bundle;
import android.os.DeadObjectException;
import java.util.concurrent.Callable;

public final /* synthetic */ class br9 implements Callable {
    public final /* synthetic */ yv a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Bundle e;

    public /* synthetic */ br9(yv yvVar, int i, String str, String str2, jw jwVar, Bundle bundle) {
        this.a = yvVar;
        this.b = (byte) i;
        this.c = str;
        this.d = str2;
        this.e = bundle;
    }

    @Override
    public final Object call() {
        uh7 service;
        try { if (false) OpexgramThrow.declare(DeadObjectException.class);
            synchronized (this.a.a) {
                service = this.a.i;
            }
            if (service == null) {
                return kq7.c(107, et7.h);
            }
            return ((ih7) service).z(this.b, this.a.g.getPackageName(), this.c, this.d, this.e);
        } catch (DeadObjectException exception) {
            String details = ms7.a(exception);
            Bundle result = kq7.c(5, et7.h);
            if (details != null) {
                result.putString("ADDITIONAL_LOG_DETAILS", details);
            }
            return result;
        } catch (Exception exception) {
            String details = ms7.a(exception);
            Bundle result = kq7.c(5, et7.f);
            if (details != null) {
                result.putString("ADDITIONAL_LOG_DETAILS", details);
            }
            return result;
        }
    }
}
