package org.telegram.ui.Opexgram;
import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;

public final class wv {
    public final Object a;
    public volatile Object b;
    public volatile Object c;

    public /* synthetic */ wv(Object obj) {
        this.a = obj;
    }

    public final boolean a() {
        try {
            Context context = (Context) this.a;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), ConnectionsManager.RequestFlagNeedQuickAck).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            kq7.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }
}
