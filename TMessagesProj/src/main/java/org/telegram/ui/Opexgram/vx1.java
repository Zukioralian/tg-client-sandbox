package org.telegram.ui.Opexgram;
import android.content.Context;
import android.text.TextUtils;
import java.util.Objects;

public final class vx1 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public vx1(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        int i = j96.a;
        vy8.j("ApplicationId must be set.", !(str == null || str.trim().isEmpty()));
        this.b = str;
        this.a = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
    }

    public static vx1 a(Context context) {
        by5 by5Var = new by5(context);
        String e = by5Var.e("google_app_id");
        if (TextUtils.isEmpty(e)) {
            return null;
        }
        return new vx1(e, by5Var.e("google_api_key"), by5Var.e("firebase_database_url"), by5Var.e("ga_trackingId"), by5Var.e("gcm_defaultSenderId"), by5Var.e("google_storage_bucket"), by5Var.e("recaptcha_site_key"), by5Var.e("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vx1)) {
            return false;
        }
        vx1 vx1Var = (vx1) obj;
        return Objects.equals(this.b, vx1Var.b) && Objects.equals(this.a, vx1Var.a) && Objects.equals(this.c, vx1Var.c) && Objects.equals(this.d, vx1Var.d) && Objects.equals(this.e, vx1Var.e) && Objects.equals(this.f, vx1Var.f) && Objects.equals(this.g, vx1Var.g) && Objects.equals(this.h, vx1Var.h);
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.b, this.a, this.c, this.d, this.e, this.f, this.g, this.h});
    }

    public final String toString() {
        pr1 pr1Var = new pr1(this);
        pr1Var.o(this.b, "applicationId");
        pr1Var.o(this.a, "apiKey");
        pr1Var.o(this.c, "databaseUrl");
        pr1Var.o(this.e, "gcmSenderId");
        pr1Var.o(this.f, "storageBucket");
        pr1Var.o(this.g, "recaptchaSiteKey");
        pr1Var.o(this.h, "projectId");
        return pr1Var.toString();
    }
}
