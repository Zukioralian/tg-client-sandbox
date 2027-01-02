package org.telegram.ui.Opexgram;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public final class ol3 {
    public static final tj2 f;
    public static final zd0 g;
    public static final HashMap h;
    public static final ol3 i;
    public static final zd7 j;
    public final String a;
    public final String b;
    public final tj2 c;
    private static final tj2 k = new tj2(lb5.h, 0);
    public String d;
    public int e;

    static {
        tj2 tj2Var;
        String c = qv7.c(StandardCharsets.UTF_8.name());
        uz7.a("charset", c);
        jx0 a = jx0.a();
        lj2 lj2Var = (lj2) a.get("charset");
        if (lj2Var == null) {
            qj2 qj2Var = sj2.b;
            uz7.b(4, "expectedSize");
            lj2Var = new pj2(4);
            a.put("charset", lj2Var);
        }
        lj2Var.a(c);
        Collection entrySet = a.entrySet();
        if (((AbstractCollection) entrySet).isEmpty()) {
            tj2Var = k;
        } else {
            gx0 gx0Var = (gx0) entrySet;
            gg ggVar = new gg(gx0Var.b.size());
            Iterator it = gx0Var.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                gb5 f2 = ((pj2) entry.getValue()).f();
                ggVar.u(key, f2);
                i2 += f2.d;
            }
            tj2Var = new tj2(ggVar.c(true), i2);
        }
        f = tj2Var;
        ae0 ae0Var = ae0.d;
        ae0 ae0Var2 = ae0.e;
        ae0Var2.getClass();
        fe0 fe0Var = new fe0(ae0Var2);
        ae0Var.getClass();
        g = new zd0(new zd0(new zd0(ae0Var, fe0Var), new de0(' ', (byte) 1)), ge0.a("()<>@,;:\\\"/[]?=").c());
        ge0.a("\"\\\r").c().getClass();
        ge0.a(" \t\r\n");
        h = new HashMap();
        a("*", "*");
        a("text", "*");
        a("image", "*");
        a("audio", "*");
        a("video", "*");
        a("application", "*");
        a("font", "*");
        b("text", "cache-manifest");
        b("text", "css");
        b("text", "csv");
        b("text", "html");
        b("text", "calendar");
        b("text", "markdown");
        b("text", "plain");
        b("text", "javascript");
        b("text", "tab-separated-values");
        b("text", "vcard");
        b("text", "vnd.wap.wml");
        b("text", "xml");
        b("text", "vtt");
        a("image", "bmp");
        a("image", "x-canon-crw");
        a("image", "gif");
        a("image", "vnd.microsoft.icon");
        a("image", "jpeg");
        a("image", "png");
        a("image", "vnd.adobe.photoshop");
        b("image", "svg+xml");
        a("image", "tiff");
        a("image", "webp");
        a("image", "heif");
        a("image", "jp2");
        a("audio", "mp4");
        a("audio", "mpeg");
        a("audio", "ogg");
        a("audio", "webm");
        a("audio", "l16");
        a("audio", "l24");
        a("audio", "basic");
        a("audio", "aac");
        a("audio", "vorbis");
        a("audio", "x-ms-wma");
        a("audio", "x-ms-wax");
        a("audio", "vnd.rn-realaudio");
        a("audio", "vnd.wave");
        a("video", "mp4");
        a("video", "mpeg");
        a("video", "ogg");
        a("video", "quicktime");
        a("video", "webm");
        a("video", "x-ms-wmv");
        a("video", "x-flv");
        a("video", "3gpp");
        a("video", "3gpp2");
        b("application", "xml");
        b("application", "atom+xml");
        a("application", "x-bzip2");
        b("application", "dart");
        a("application", "vnd.apple.pkpass");
        a("application", "vnd.ms-fontobject");
        a("application", "epub+zip");
        a("application", "x-www-form-urlencoded");
        a("application", "pkcs12");
        a("application", "binary");
        a("application", "geo+json");
        a("application", "x-gzip");
        a("application", "hal+json");
        b("application", "javascript");
        a("application", "jose");
        a("application", "jose+json");
        i = b("application", "json");
        a("application", "jwt");
        b("application", "manifest+json");
        a("application", "vnd.google-earth.kml+xml");
        a("application", "vnd.google-earth.kmz");
        a("application", "mbox");
        a("application", "x-apple-aspen-config");
        a("application", "vnd.ms-excel");
        a("application", "vnd.ms-outlook");
        a("application", "vnd.ms-powerpoint");
        a("application", "msword");
        a("application", "dash+xml");
        a("application", "wasm");
        a("application", "x-nacl");
        a("application", "x-pnacl");
        a("application", "octet-stream");
        a("application", "ogg");
        a("application", "vnd.openxmlformats-officedocument.wordprocessingml.document");
        a("application", "vnd.openxmlformats-officedocument.presentationml.presentation");
        a("application", "vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        a("application", "vnd.oasis.opendocument.graphics");
        a("application", "vnd.oasis.opendocument.presentation");
        a("application", "vnd.oasis.opendocument.spreadsheet");
        a("application", "vnd.oasis.opendocument.text");
        b("application", "opensearchdescription+xml");
        a("application", "pdf");
        a("application", "postscript");
        a("application", "protobuf");
        b("application", "rdf+xml");
        b("application", "rtf");
        a("application", "font-sfnt");
        a("application", "x-shockwave-flash");
        a("application", "vnd.sketchup.skp");
        b("application", "soap+xml");
        a("application", "x-tar");
        a("application", "font-woff");
        a("application", "font-woff2");
        b("application", "xhtml+xml");
        b("application", "xrd+xml");
        a("application", "zip");
        a("font", "collection");
        a("font", "otf");
        a("font", "sfnt");
        a("font", "ttf");
        a("font", "woff");
        a("font", "woff2");
        j = new zd7(new gp2("; ", (byte) 0));
    }

    public ol3(String str, String str2, tj2 tj2Var) {
        this.a = str;
        this.b = str2;
        this.c = tj2Var;
    }

    public static void a(String str, String str2) {
        ol3 ol3Var = new ol3(str, str2, k);
        h.put(ol3Var, ol3Var);
    }

    public static ol3 b(String str, String str2) {
        ol3 ol3Var = new ol3(str, str2, f);
        h.put(ol3Var, ol3Var);
        StandardCharsets.UTF_8.getClass();
        return ol3Var;
    }

    public final j63 c() {
        return new j63(this.c.a(), new j53((Object) new m50((byte) 13), (byte) 19));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ol3)) {
            return false;
        }
        ol3 ol3Var = (ol3) obj;
        return this.a.equals(ol3Var.a) && this.b.equals(ol3Var.b) && c().equals(ol3Var.c());
    }

    public final int hashCode() {
        int i2 = this.e;
        if (i2 != 0) {
            return i2;
        }
        int hashCode = Arrays.hashCode(new Object[]{this.a, this.b, c()});
        this.e = hashCode;
        return hashCode;
    }

    public final String toString() {
        String str = this.d;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('/');
        sb.append(this.b);
        tj2 tj2Var = this.c;
        if (tj2Var.f != 0) {
            sb.append("; ");
            Collection g2 = new tx3(tj2Var, new j53((Object) new m50((byte) 12), (byte) 19)).g();
            zd7 zd7Var = j;
            zd7Var.getClass();
            try { if (false) OpexgramThrow.declare(IOException.class);
                zd7Var.c(sb, g2.iterator());
            } catch (IOException e) {
                gk3.d(e);
                return null;
            }
        }
        String sb2 = sb.toString();
        this.d = sb2;
        return sb2;
    }
}
