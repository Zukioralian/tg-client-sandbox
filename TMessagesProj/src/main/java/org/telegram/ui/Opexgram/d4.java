package org.telegram.ui.Opexgram;

public final class d4 {
    public final /* synthetic */ byte a;
    public String b;
    public String c;

    public d4(String str, String str2, byte b) {
        this.a = b;
        switch (b) {
            case 2:
                vy8.c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
                this.b = str;
                this.c = (str2 == null || str2.length() <= 0) ? null : str2;
                return;
            default:
                this.b = str;
                this.c = str2;
                if (str.length() > 0) {
                    return;
                }
                bq2.j("userId should not be empty");
                throw null;
        }
    }

    public final q65 a() {
        if ("first_party".equals(this.c)) {
            bq2.j("Serialized doc id must be provided for first party products.");
            return null;
        }
        if (this.b == null) {
            bq2.j("Product id must be provided.");
            return null;
        }
        if (this.c != null) {
            return new q65(this);
        }
        bq2.j("Product type must be provided.");
        return null;
    }

    public final String toString() {
        switch (this.a) {
            case 4:
                return this.b + ", " + this.c;
            default:
                return super.toString();
        }
    }

    public /* synthetic */ d4(String str, String str2, byte b, boolean z) {
        this.a = b;
        this.b = str;
        this.c = str2;
    }

    public /* synthetic */ d4() {
        this.a = (byte) 3;
    }
}
