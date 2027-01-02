package org.telegram.ui.Opexgram;
import android.content.res.AssetManager;
import androidx.car.app.navigation.model.Maneuver;
import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;
import org.telegram.messenger.ApplicationLoader;

public final class mp0 implements cq0 {
    public aq0 a;
    public File b;
    public final xp0 c;
    public vo0 d;
    public n50 e;
    public boolean f;
    public int g;
    public int h;
    public kp0 i;
    public final ArrayList j = new ArrayList();

    static {
    }

    public mp0(xp0 xp0Var) {
        this.c = xp0Var;
    }

    public static TreeMap e(String... strArr) {
        TreeMap treeMap = new TreeMap();
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i2 >= strArr.length) {
                return treeMap;
            }
            treeMap.put(strArr[i], strArr[i2]);
            i += 2;
        }
    }

    public static String g(double d) {
        return String.format(Locale.US, "%f", Double.valueOf(d));
    }

    public static boolean i(cp0 cp0Var, kp0 kp0Var) {
        if (kp0Var != null && !kp0Var.e) {
            long j = cp0Var.d;
            if (j != 0 && kp0Var.c == j && cp0Var.m == kp0Var.d && jp0.k(cp0Var.b, kp0Var.b) && cp0Var.f == kp0Var.f && cp0Var.g == kp0Var.g && cp0Var.h == kp0Var.h && cp0Var.i.equals(kp0Var.i)) {
                if (Math.abs(cp0Var.b - kp0Var.b) <= ((cp0Var.h == 0 && cp0Var.i.isEmpty()) ? 900 : 1)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static String j(int i) {
        StringBuilder sb = new StringBuilder("messages");
        sb.append(i > 0 ? String.valueOf(i + 1) : "");
        sb.append(".html");
        return sb.toString();
    }

    public static String k(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "" : "Exceeds maximum size, change data exporting settings to download." : "Not included, change data exporting settings to download." : "Unavailable, please try again later.";
    }

    @Override // cq0
    public final void a(vo0 vo0Var) {
        this.d = vo0Var;
        this.g = 0;
        this.h = 0;
        this.i = null;
        this.j.clear();
        this.e = new n50(this, new File(this.b, j(0)));
        this.f = true;
    }

    @Override // cq0
    public final void b() {
        n50 n50Var = this.e;
        if (n50Var == null) {
            return;
        }
        if (this.g == 0) {
            n50Var.k(f(0));
            this.f = false;
            n50 n50Var2 = this.e;
            int i = this.h - 1;
            this.h = i;
            n50Var2.k(n50Var2.g(i, "No exported messages", null));
        }
        this.e.b();
        this.e = null;
    }

    @Override // cq0
    public final void c(aq0 aq0Var, File file) {
        this.a = aq0Var;
        this.b = file;
        int i = go0.a;
        AssetManager assets = ApplicationLoader.applicationContext.getAssets();
        go0.b(assets, "chatexport/css", new File(file, "css"));
        go0.b(assets, "chatexport/js", new File(file, "js"));
        go0.b(assets, "chatexport/images", new File(file, "images"));
    }

    @Override // cq0
    public final void d(ArrayList arrayList) {
        int i;
        boolean z;
        kp0 kp0Var;
        if (this.e == null || arrayList.isEmpty()) {
            return;
        }
        int i2 = this.g;
        int i3 = 0;
        int i4 = i2 > 0 ? (i2 - 1) / 1000 : 0;
        kp0 kp0Var2 = this.i;
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        kp0 kp0Var3 = null;
        int i5 = 0;
        kp0 kp0Var4 = null;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            cp0 cp0Var = (cp0) obj;
            aq0 aq0Var = this.a;
            int i6 = cp0Var.b;
            int i7 = aq0Var.e;
            if (i7 == 0 || i6 >= i7) {
                int i8 = aq0Var.f;
                if (i8 == 0 || i6 < i8) {
                    int i9 = this.g / 1000;
                    if (i4 != i9) {
                        this.e.k(sb.toString());
                        sb.setLength(i3);
                        this.j.add(Integer.valueOf(kp0Var4 != null ? kp0Var4.a : this.i.a));
                        String j = j(i9);
                        this.e.k(this.e.h("a", e("class", "pagination block_link", "href", j)) + "Next messages" + this.e.e());
                        this.e.b();
                        this.e = new n50(this, new File(this.b, j));
                        this.f = true;
                        this.i = kp0Var3;
                        kp0Var2 = kp0Var3;
                        i4 = i9;
                    }
                    if (this.f) {
                        this.e.k(f(i4));
                        i = 0;
                        this.f = false;
                    } else {
                        i = 0;
                    }
                    int i10 = cp0Var.b;
                    int i11 = kp0Var2 != null ? kp0Var2.b : i;
                    if (i11 == 0) {
                        String[] strArr = jp0.a;
                        z = true;
                    } else {
                        z = !jp0.k(i10, i11);
                    }
                    if (z) {
                        n50 n50Var = this.e;
                        int i12 = this.h - 1;
                        this.h = i12;
                        Calendar a = jp0.a(cp0Var.b);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(a.get(5));
                        sb2.append(" ");
                        x93.w(-61175239939624L, jp0.a[a.get(2)], sb2);
                        sb2.append(a.get(1));
                        kp0Var = null;
                        sb.append(n50Var.g(i12, sb2.toString(), null));
                    } else {
                        kp0Var = kp0Var3;
                    }
                    kp0Var4 = n(sb, cp0Var, kp0Var2);
                    this.g++;
                    kp0Var2 = kp0Var4;
                    kp0Var3 = kp0Var;
                    i3 = 0;
                }
            }
        }
        if (kp0Var4 != null) {
            this.i = kp0Var4;
        }
        if (sb.length() > 0) {
            this.e.k(sb.toString());
        }
    }

    public final String f(int i) {
        String a = this.d.a().isEmpty() ? "Deleted Account" : this.d.a();
        n50 n50Var = this.e;
        n50Var.getClass();
        StringBuilder sb = new StringBuilder(n50Var.f("page_header") + n50Var.f("content") + n50Var.f("text bold") + jp0.l(a) + n50Var.e() + n50Var.e() + n50Var.e());
        sb.append(this.e.f("page_body chat_page"));
        sb.append(this.e.f("history"));
        if (i > 0) {
            x93.w(-65521746843176L, this.e.h("a", e("class", "pagination block_link", "href", j(i - 1))), sb);
            sb.append(this.e.e());
        }
        return sb.toString();
    }

    @Override // cq0
    public final void finish() {
        n50 n50Var = this.e;
        if (n50Var != null) {
            n50Var.b();
            this.e = null;
        }
    }

    public final lk h(cp0 cp0Var) {
        long j = cp0Var.h;
        if (j != 0) {
            return p(j);
        }
        lk lkVar = new lk();
        lkVar.a = jp0.j(cp0Var.a);
        String[] split = cp0Var.i.split(" ");
        lkVar.c = split.length > 0 ? split[0] : "";
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i < split.length; i++) {
            if (!split[i].isEmpty()) {
                if (sb.length() > 0) {
                    sb.append(' ');
                }
                sb.append(split[i]);
            }
        }
        lkVar.d = sb.toString();
        return lkVar;
    }

    public final void l(StringBuilder sb, cp0 cp0Var) {
        String a;
        ArrayList arrayList = cp0Var.q;
        if (arrayList.isEmpty()) {
            return;
        }
        sb.append(this.e.h("table", e("class", "bot_buttons_table")));
        sb.append(this.e.h("tbody", e(new String[0])));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            List list = (List) obj;
            sb.append(this.e.h("tr", e(new String[0])));
            sb.append(this.e.h("td", e("class", "bot_button_row")));
            for (int i2 = 0; i2 < list.size(); i2++) {
                ap0 ap0Var = (ap0) list.get(i2);
                StringBuilder sb2 = new StringBuilder();
                String str = ap0Var.c;
                String str2 = ap0Var.d;
                if (!str.isEmpty()) {
                    sb2.append("Data: ");
                    x93.w(-68137381926440L, ap0Var.c, sb2);
                }
                if (!str2.isEmpty()) {
                    sb2.append("Forward text: ");
                    sb2.append(str2);
                    sb2.append(" | ");
                }
                sb2.append("Type: ");
                switch (ap0Var.a) {
                    case 1:
                        a = "Url";
                        break;
                    case 2:
                        a = "Callback";
                        break;
                    case 3:
                        a = "SwitchInline";
                        break;
                    case 4:
                        a = "SwitchInlineSame";
                        break;
                    case 5:
                        a = "Game";
                        break;
                    case 6:
                        a = "Buy";
                        break;
                    case 7:
                        a = "RequestPhone";
                        break;
                    case 8:
                        a = "RequestLocation";
                        break;
                    case 9:
                        a = "RequestPoll";
                        break;
                    case 10:
                        a = "UserProfile";
                        break;
                    case 11:
                        a = "WebView";
                        break;
                    case 12:
                        a = "SimpleWebView";
                        break;
                    case 13:
                        a = "CopyText";
                        break;
                    default:
                        a = "Default";
                        break;
                }
                sb2.append(a);
                boolean z = ap0Var.a == 1;
                TreeMap treeMap = new TreeMap();
                if (!z) {
                    treeMap.put("onclick", "return ShowTextCopied('" + sb2.toString().replace("\\", "\\\\").replace("'", "\\'") + "');");
                } else if (!ap0Var.c.isEmpty()) {
                    treeMap.put("href", ap0Var.c);
                }
                sb.append(this.e.h("div", e("class", "bot_button")));
                sb.append(this.e.h("a", treeMap));
                sb.append(this.e.h("div", e(new String[0])));
                sb.append(jp0.l(ap0Var.b));
                sb.append(this.e.e());
                sb.append(this.e.e());
                sb.append(this.e.e());
                if (i2 != list.size() - 1) {
                    sb.append(this.e.h("div", e("class", "bot_button_column_separator")));
                    sb.append(this.e.e());
                }
            }
            sb.append(this.e.e());
            sb.append(this.e.e());
        }
        sb.append(this.e.e());
        sb.append(this.e.e());
    }

    public final String m(int i, int i2, String str, String str2) {
        return this.e.f("media_wrap clearfix") + this.e.h("a", e("class", str2.concat("_wrap clearfix pull_left"), "href", str)) + this.e.h("img", e("class", str2, "style", "width: " + (i / 2) + "px; height: " + (i2 / 2) + "px", "src", up0.c(str), "empty", "")) + this.e.e() + this.e.e();
    }

    /* JADX WARN: Removed duplicated region for block: B:217:0x0b4a  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0b55  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final kp0 n(StringBuilder sb, cp0 cp0Var, kp0 kp0Var) {
        String a;
        ag agVar;
        String h;
        String str;
        String sb2 = null;
        boolean z;
        String sb3;
        List list;
        String str2;
        boolean z2;
        int i;
        int i2;
        String sb4;
        String l;
        kp0 kp0Var2 = new kp0();
        int i3 = cp0Var.a;
        kp0Var2.a = i3;
        kp0Var2.b = cp0Var.b;
        kp0Var2.c = cp0Var.d;
        kp0Var2.d = cp0Var.m;
        kp0Var2.f = cp0Var.f;
        kp0Var2.g = cp0Var.g;
        kp0Var2.h = cp0Var.h;
        kp0Var2.i = cp0Var.i;
        bp0 bp0Var = cp0Var.r;
        if (((wv3) bp0Var.i) != null) {
            kp0Var2.e = true;
            sb.append(this.e.g(i3, "This message is not supported by this version of Telegram Desktop. Please update the application.", null));
            return kp0Var2;
        }
        ni3 ni3Var = cp0Var.s;
        if (ni3Var != null) {
            kp0Var2.e = true;
            sb.append(this.e.g(i3, (String) ni3Var.b, (dp0) ni3Var.c));
            return kp0Var2;
        }
        boolean i4 = i(cp0Var, kp0Var);
        boolean z3 = cp0Var.f && !cp0Var.g;
        lk h2 = cp0Var.g ? h(cp0Var) : p(cp0Var.d);
        long j = cp0Var.m;
        if (j == 0) {
            a = "";
        } else {
            String str3 = this.c.a(j).g;
            a = str3.isEmpty() ? "" : jp0.l(str3);
        }
        n50 n50Var = this.e;
        String a2 = "div";
        String a3 = "class";
        String a4 = i4 ? "message default clearfix" : "message default clearfix joined";
        sb.append(n50Var.h(a2, e(a3, a4, "id", "message" + cp0Var.a)));
        if (i4) {
            sb.append(this.e.f("pull_left userpic_wrap"));
            sb.append(this.e.i(h2));
            sb.append(this.e.e());
        }
        sb.append(this.e.f("body"));
        sb.append(this.e.h("div", e("class", "pull_right date details", "title", jp0.f(cp0Var.b))));
        Calendar a5 = jp0.a(cp0Var.b);
        sb.append(jp0.i(2, a5.get(11)) + ":" + jp0.i(2, a5.get(12)));
        sb.append(this.e.e());
        if (i4) {
            sb.append(this.e.f("from_name"));
            sb.append(jp0.l(jp0.c(h2.c, h2.d, "Deleted Account")));
            if (!a.isEmpty() && (!cp0Var.f || cp0Var.g)) {
                sb.append(" via @");
                sb.append(a);
            }
            sb.append(this.e.e());
        }
        if (z3) {
            lk h3 = h(cp0Var);
            boolean z4 = i(cp0Var, kp0Var) || kp0Var == null || cp0Var.h != kp0Var.h || !cp0Var.i.equals(kp0Var.i) || Math.abs(cp0Var.j - kp0Var.b) > 1;
            if (z4) {
                sb.append(this.e.f("pull_left forwarded userpic_wrap"));
                sb.append(this.e.i(h3));
                sb.append(this.e.e());
            }
            sb.append(this.e.f("forwarded body"));
            if (z4) {
                sb.append(this.e.f("from_name"));
                sb.append(jp0.l(jp0.c(h3.c, h3.d, "Deleted Account")));
                if (!a.isEmpty()) {
                    sb.append(" via @");
                    sb.append(a);
                }
                sb.append(this.e.h("span", e("class", "date details", "title", jp0.f(cp0Var.j), "inline", "")));
                sb.append(' ');
                sb.append(jp0.e(cp0Var.j, '.', ':', ' '));
                sb.append(this.e.e());
                sb.append(this.e.e());
            }
        }
        if (cp0Var.k != 0) {
            sb.append(this.e.f("reply_to details"));
            if (cp0Var.l != 0) {
                sb.append("In reply to a message in another chat");
            } else {
                sb.append("In reply to ");
                int i5 = cp0Var.k;
                String a6 = "this message";
                int i6 = 0;
                while (true) {
                    ArrayList arrayList = this.j;
                    if (i6 >= arrayList.size()) {
                        StringBuilder sb5 = new StringBuilder("<a href=\"#go_to_message");
                        sb5.append(i5);
                        sb5.append("\" onclick=\"return GoToMessage(");
                        sb5.append(i5);
                        sb5.append(")\">");
                        sb5.append(a6);
                        l = x93.l(sb5, -65160969590312L);
                        break;
                    }
                    if (i5 <= ((Integer) arrayList.get(i6)).intValue()) {
                        StringBuilder sb6 = new StringBuilder("<a href=\"");
                        sb6.append(j(i6));
                        sb6.append("#go_to_message");
                        sb6.append(i5);
                        sb6.append("\">");
                        sb6.append(a6);
                        l = x93.l(sb6, -64886091683368L);
                        break;
                    }
                    i6++;
                }
                sb.append(l);
            }
            sb.append(this.e.e());
        }
        dp0 dp0Var = (dp0) bp0Var.a;
        if (dp0Var == null && ((wo0) bp0Var.b) == null && ((ir5) bp0Var.c) == null && ((yo0) bp0Var.d) == null && ((di) bp0Var.e) == null && ((di) bp0Var.f) == null && ((zo0) bp0Var.g) == null && ((v30) bp0Var.h) == null && ((wv3) bp0Var.i) == null) {
            sb2 = "";
        } else if (dp0Var == null || dp0Var.d <= 0 || ((xo0) dp0Var.b.c).a.isEmpty()) {
            wo0 wo0Var = (wo0) bp0Var.b;
            if (wo0Var == null || !wo0Var.g || wo0Var.q <= 0 || wo0Var.s.a.isEmpty()) {
                ag agVar2 = new ag();
                agVar2.a = "";
                agVar2.b = "";
                agVar2.c = "";
                agVar2.d = "";
                agVar2.e = "";
                agVar2.f = "";
                if (((dp0) bp0Var.a) != null) {
                    agVar2.d = "media_photo";
                    agVar2.a = "Photo";
                    agVar2.c = ((dp0) bp0Var.a).b.a + "x" + ((dp0) bp0Var.a).b.b;
                    agVar2.b = k(((xo0) ((dp0) bp0Var.a).b.c).c);
                    agVar2.f = ((xo0) ((dp0) bp0Var.a).b.c).a;
                } else {
                    wo0 wo0Var2 = (wo0) bp0Var.b;
                    if (wo0Var2 != null) {
                        boolean z5 = wo0Var2.i;
                        xo0 xo0Var = wo0Var2.s;
                        if (z5) {
                            agVar2.d = "media_video";
                            agVar2.a = "Video message";
                            h = jp0.g(wo0Var2.f);
                            agVar2.c = h;
                        } else if (wo0Var2.j) {
                            agVar2.d = "media_voice_message";
                            agVar2.a = "Voice message";
                            h = jp0.g(wo0Var2.f);
                            agVar2.c = h;
                        } else if (wo0Var2.g) {
                            agVar2.d = "media_photo";
                            agVar2.a = "Sticker";
                            h = wo0Var2.m;
                            agVar2.c = h;
                        } else if (wo0Var2.h) {
                            agVar2.d = "media_video";
                            agVar2.a = "Animation";
                            h = jp0.g(wo0Var2.f);
                            agVar2.c = h;
                        } else if (wo0Var2.k) {
                            agVar2.d = "media_video";
                            agVar2.a = "Video file";
                            h = jp0.g(wo0Var2.f);
                            agVar2.c = h;
                        } else if (wo0Var2.l) {
                            agVar2.d = "media_audio_file";
                            if (wo0Var2.n.isEmpty() && wo0Var2.o.isEmpty()) {
                                str = wo0Var2.b.isEmpty() ? "Audio file" : wo0Var2.b;
                            } else {
                                str = wo0Var2.n + " \u2014 " + wo0Var2.o;
                            }
                            agVar2.a = str;
                            h = jp0.g(wo0Var2.f);
                            agVar2.c = h;
                        } else {
                            agVar2.d = "media_file";
                            agVar2.a = wo0Var2.b.isEmpty() ? "File" : wo0Var2.b;
                            h = jp0.h(xo0Var.b);
                            agVar2.c = h;
                        }
                        if (xo0Var.b > 0 && !h.isEmpty() && !((String) agVar2.c).endsWith(jp0.h(xo0Var.b))) {
                            StringBuilder sb7 = new StringBuilder();
                            x93.w(-72196126021160L, (String) agVar2.c, sb7);
                            sb7.append(jp0.h(xo0Var.b));
                            agVar2.c = sb7.toString();
                        }
                        agVar2.b = k(xo0Var.c);
                        agVar2.f = xo0Var.a;
                    } else if (((ir5) bp0Var.c) != null) {
                        agVar2.d = "media_contact";
                        agVar2.a = (((String) ((ir5) bp0Var.c).b) + " " + ((String) ((ir5) bp0Var.c).c)).trim();
                        ir5 ir5Var = (ir5) bp0Var.c;
                        agVar2.c = (String) ir5Var.d;
                        if (!((xo0) ir5Var.e).a.isEmpty()) {
                            agVar2.c = ((String) agVar2.c) + " - vCard";
                            agVar2.f = ((xo0) ((ir5) bp0Var.c).e).a;
                        }
                    } else {
                        yo0 yo0Var = (yo0) bp0Var.d;
                        if (yo0Var != null) {
                            if (yo0Var.d != 0) {
                                agVar2.d = "media_live_location";
                                agVar2.a = "Live location";
                            } else {
                                agVar2.d = "media_location";
                                agVar2.a = "Location";
                            }
                            yo0 yo0Var2 = (yo0) bp0Var.d;
                            if (yo0Var2.c) {
                                agVar2.c = g(yo0Var2.a) + ", " + g(((yo0) bp0Var.d).b);
                                agVar2.f = "https://maps.google.com/maps?q=" + g(((yo0) bp0Var.d).a) + "," + g(((yo0) bp0Var.d).b) + "&ll=" + g(((yo0) bp0Var.d).a) + "," + g(((yo0) bp0Var.d).b) + "&z=16";
                            }
                        } else if (((di) bp0Var.e) != null) {
                            agVar2.d = "media_venue";
                            di diVar = (di) bp0Var.e;
                            agVar2.a = (String) diVar.c;
                            agVar2.b = (String) diVar.d;
                            if (((yo0) diVar.b).c) {
                                agVar2.f = "https://maps.google.com/maps?q=" + g(((yo0) ((di) bp0Var.e).b).a) + "," + g(((yo0) ((di) bp0Var.e).b).b) + "&z=16";
                            }
                        } else if (((di) bp0Var.f) != null) {
                            agVar2.d = "media_game";
                            di diVar2 = (di) bp0Var.f;
                            agVar2.a = (String) diVar2.b;
                            agVar2.b = (String) diVar2.c;
                            if (!((String) diVar2.d).isEmpty()) {
                                String str4 = (String) ((di) bp0Var.f).d;
                                agVar2.c = str4;
                                agVar2.f = str4;
                            }
                        } else if (((zo0) bp0Var.g) != null) {
                            agVar2.d = "media_invoice";
                            zo0 zo0Var = (zo0) bp0Var.g;
                            agVar2.a = zo0Var.a;
                            agVar2.b = zo0Var.b;
                            long j2 = zo0Var.d;
                            String str5 = zo0Var.c;
                            agVar2.c = str5.isEmpty() ? String.valueOf(j2) : String.format(Locale.US, "%.2f %s", Double.valueOf(j2 / 100.0d), str5);
                        } else if (((v30) bp0Var.h) != null) {
                            agVar2.d = "media_poll";
                            agVar2.a = (String) ((v30) bp0Var.h).c;
                            StringBuilder sb8 = new StringBuilder();
                            ArrayList arrayList2 = (ArrayList) ((v30) bp0Var.h).d;
                            int size = arrayList2.size();
                            int i7 = 0;
                            while (i7 < size) {
                                Object obj = arrayList2.get(i7);
                                i7++;
                                ep0 ep0Var = (ep0) obj;
                                if (sb8.length() > 0) {
                                    sb8.append(", ");
                                }
                                x93.w(-73171083597352L, ep0Var.a, sb8);
                                sb8.append(ep0Var.b);
                            }
                            agVar2.b = sb8.toString();
                            agVar2.c = ((v30) bp0Var.h).a + " votes";
                        } else {
                            agVar = null;
                            if (agVar != null) {
                                sb2 = "";
                            } else {
                                String str6 = (String) agVar.e;
                                StringBuilder sb9 = new StringBuilder(this.e.f("media_wrap clearfix"));
                                boolean isEmpty = ((String) agVar.f).isEmpty();
                                n50 n50Var2 = this.e;
                                if (isEmpty) {
                                    sb9.append(n50Var2.f("media clearfix pull_left ".concat((String) agVar.d)));
                                } else {
                                    sb9.append(n50Var2.h("a", e("class", "media clearfix pull_left block_link ".concat((String) agVar.d), "href", (String) agVar.f)));
                                }
                                boolean isEmpty2 = str6.isEmpty();
                                n50 n50Var3 = this.e;
                                if (isEmpty2) {
                                    sb9.append(n50Var3.f("fill pull_left"));
                                    sb9.append(this.e.e());
                                } else {
                                    sb9.append(n50Var3.h("img", e("class", "thumb pull_left", "src", str6, "empty", "")));
                                }
                                sb9.append(this.e.f("body"));
                                if (!((String) agVar.a).isEmpty()) {
                                    sb9.append(this.e.f("title bold"));
                                    sb9.append(jp0.l((String) agVar.a));
                                    sb9.append(this.e.e());
                                }
                                if (!((String) agVar.b).isEmpty()) {
                                    sb9.append(this.e.f("description"));
                                    sb9.append(jp0.l((String) agVar.b));
                                    sb9.append(this.e.e());
                                }
                                if (!((String) agVar.c).isEmpty()) {
                                    sb9.append(this.e.f("status details"));
                                    sb9.append(jp0.l((String) agVar.c));
                                    sb9.append(this.e.e());
                                }
                                sb9.append(this.e.e());
                                sb9.append(this.e.e());
                                sb9.append(this.e.e());
                                sb2 = sb9.toString();
                            }
                        }
                    }
                }
                agVar = agVar2;
                if (agVar != null) {
                }
            } else {
                wo0 wo0Var3 = (wo0) bp0Var.b;
                if (wo0Var3.c.startsWith("video/") || wo0Var3.s.a.toLowerCase(Locale.US).endsWith(".webm")) {
                    wo0 wo0Var4 = (wo0) bp0Var.b;
                    String str7 = wo0Var4.s.a;
                    sb2 = this.e.f("media_wrap clearfix") + this.e.h("a", e("class", "sticker_wrap clearfix pull_left", "href", str7)) + this.e.h("video", e("class", "sticker", "style", "width: " + (wo0Var4.q / 2) + "px; height: " + (wo0Var4.r / 2) + "px", "src", str7, "poster", up0.c(str7), "autoplay", "", "loop", "", "muted", "", "playsinline", "")) + this.e.e() + this.e.e() + this.e.e();
                } else {
                    wo0 wo0Var5 = (wo0) bp0Var.b;
                    sb2 = m(wo0Var5.q, wo0Var5.r, wo0Var5.s.a, "sticker");
                }
            }
        } else {
            dp0 dp0Var2 = (dp0) bp0Var.a;
            sb2 = m(dp0Var2.d, dp0Var2.e, ((xo0) dp0Var2.b.c).a, "photo");
        }
        sb.append(sb2);
        ArrayList arrayList3 = cp0Var.o;
        String a7 = "https://t.me/";
        String a8 = "";
        if (arrayList3.isEmpty()) {
            sb3 = "";
            z = z3;
        } else {
            StringBuilder sb10 = new StringBuilder();
            ArrayList arrayList4 = new ArrayList();
            int size2 = arrayList3.size();
            int i8 = 0;
            while (i8 < size2) {
                Object obj2 = arrayList3.get(i8);
                i8++;
                hp0 hp0Var = (hp0) obj2;
                ArrayList arrayList5 = hp0Var.d;
                String str8 = hp0Var.b;
                if (!arrayList5.isEmpty() || hp0Var.a == 0) {
                    list = hp0Var.d;
                } else {
                    gp0 gp0Var = new gp0();
                    gp0Var.a = hp0Var.a;
                    gp0Var.d = str8;
                    gp0Var.e = hp0Var.c;
                    gp0Var.c = str8.length();
                    list = Collections.singletonList(gp0Var);
                }
                int i9 = 0;
                while (i9 < arrayList4.size() && i9 < list.size() && arrayList4.get(i9) == list.get(i9)) {
                    i9++;
                }
                while (arrayList4.size() > i9) {
                    sb10.append(jp0.b(((gp0) nv1.h(1, arrayList4)).a));
                }
                while (i9 < list.size()) {
                    gp0 gp0Var2 = (gp0) list.get(i9);
                    String l2 = jp0.l(gp0Var2.d);
                    ArrayList arrayList6 = arrayList3;
                    switch (gp0Var2.a) {
                        case 2:
                            str2 = a8;
                            z2 = z3;
                            i = size2;
                            i2 = i8;
                            StringBuilder sb11 = new StringBuilder("<a href=\"");
                            sb11.append(a7);
                            if (!l2.isEmpty()) {
                                l2 = l2.substring(1);
                            }
                            sb11.append(l2);
                            sb11.append("\">");
                            sb4 = sb11.toString();
                            break;
                        case 3:
                            str2 = a8;
                            z2 = z3;
                            i = size2;
                            i2 = i8;
                            StringBuilder sb12 = new StringBuilder("<a href=\"\" onclick=\"return ShowHashtag(");
                            StringBuilder sb13 = new StringBuilder("\"");
                            String str9 = gp0Var2.d;
                            if (!str9.isEmpty()) {
                                str9 = str9.substring(1);
                            }
                            sb13.append(str9);
                            sb13.append("\"");
                            sb12.append(jp0.l(sb13.toString()));
                            sb4 = x93.l(sb12, -59358468773416L);
                            break;
                        case 4:
                            str2 = a8;
                            z2 = z3;
                            i = size2;
                            i2 = i8;
                            StringBuilder sb14 = new StringBuilder("<a href=\"\" onclick=\"return ShowBotCommand(");
                            StringBuilder sb15 = new StringBuilder("\"");
                            String str10 = gp0Var2.d;
                            if (!str10.isEmpty()) {
                                str10 = str10.substring(1);
                            }
                            sb15.append(str10);
                            sb15.append("\"");
                            sb14.append(jp0.l(sb15.toString()));
                            sb4 = x93.l(sb14, -59577512105512L);
                            break;
                        case 5:
                            str2 = a8;
                            z2 = z3;
                            i = size2;
                            i2 = i8;
                            sb4 = "<a href=\"" + l2 + "\">";
                            break;
                        case 6:
                            str2 = a8;
                            z2 = z3;
                            i = size2;
                            i2 = i8;
                            sb4 = "<a href=\"mailto:" + l2 + "\">";
                            break;
                        case 7:
                            str2 = a8;
                            z2 = z3;
                            i = size2;
                            i2 = i8;
                            sb4 = "<strong>";
                            break;
                        case 8:
                            str2 = a8;
                            z2 = z3;
                            i = size2;
                            i2 = i8;
                            sb4 = "<em>";
                            break;
                        case 9:
                            str2 = a8;
                            z2 = z3;
                            i = size2;
                            i2 = i8;
                            sb4 = "<code>";
                            break;
                        case 10:
                            str2 = a8;
                            z2 = z3;
                            i = size2;
                            i2 = i8;
                            sb4 = "<pre>";
                            break;
                        case 11:
                            str2 = a8;
                            z2 = z3;
                            i = size2;
                            i2 = i8;
                            sb4 = "<a href=\"" + jp0.l(gp0Var2.e) + "\">";
                            break;
                        case 12:
                            str2 = a8;
                            z2 = z3;
                            i = size2;
                            i2 = i8;
                            sb4 = "<a href=\"\" onclick=\"return ShowMentionName()\">";
                            break;
                        case 13:
                            str2 = a8;
                            z2 = z3;
                            i = size2;
                            i2 = i8;
                            sb4 = "<a href=\"tel:" + l2 + "\">";
                            break;
                        case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                            StringBuilder sb16 = new StringBuilder("<a href=\"\" onclick=\"return ShowCashtag(");
                            str2 = a8;
                            StringBuilder sb17 = new StringBuilder("\"");
                            String str11 = gp0Var2.d;
                            if (str11.isEmpty()) {
                                z2 = z3;
                            } else {
                                z2 = z3;
                                str11 = str11.substring(1);
                            }
                            sb17.append(str11);
                            sb17.append("\"");
                            sb16.append(jp0.l(sb17.toString()));
                            i = size2;
                            i2 = i8;
                            sb4 = x93.l(sb16, -60372081055272L);
                            break;
                        case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                            sb4 = "<u>";
                            str2 = a8;
                            z2 = z3;
                            i = size2;
                            i2 = i8;
                            break;
                        case 16:
                            sb4 = "<s>";
                            str2 = a8;
                            z2 = z3;
                            i = size2;
                            i2 = i8;
                            break;
                        case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                            sb4 = "<blockquote>";
                            str2 = a8;
                            z2 = z3;
                            i = size2;
                            i2 = i8;
                            break;
                        case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                        default:
                            sb4 = "";
                            str2 = a8;
                            z2 = z3;
                            i = size2;
                            i2 = i8;
                            break;
                        case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                            sb4 = "<span class=\"spoiler hidden\" onclick=\"ShowSpoiler(this)\"><span aria-hidden=\"true\">";
                            str2 = a8;
                            z2 = z3;
                            i = size2;
                            i2 = i8;
                            break;
                        case 20:
                            sb4 = jp0.d(gp0Var2.e, a8);
                            str2 = a8;
                            z2 = z3;
                            i = size2;
                            i2 = i8;
                            break;
                    }
                    sb10.append(sb4);
                    arrayList4.add(gp0Var2);
                    i9++;
                    size2 = i;
                    i8 = i2;
                    arrayList3 = arrayList6;
                    z3 = z2;
                    a8 = str2;
                }
                sb10.append(jp0.l(str8));
                arrayList3 = arrayList3;
                z3 = z3;
                a8 = a8;
            }
            z = z3;
            while (!arrayList4.isEmpty()) {
                sb10.append(jp0.b(((gp0) nv1.h(1, arrayList4)).a));
            }
            sb3 = sb10.toString();
        }
        if (!sb3.isEmpty()) {
            sb.append(this.e.f("text"));
            sb.append(sb3);
            sb.append(this.e.e());
        }
        l(sb, cp0Var);
        if (!cp0Var.n.isEmpty()) {
            sb.append(this.e.f("signature details"));
            sb.append(jp0.l(cp0Var.n));
            sb.append(this.e.e());
        }
        if (z) {
            sb.append(this.e.e());
        }
        o(sb, cp0Var);
        sb.append(this.e.e());
        sb.append(this.e.e());
        return kp0Var2;
    }

    public final void o(StringBuilder sb, cp0 cp0Var) {
        xp0 xp0Var;
        ArrayList arrayList = cp0Var.p;
        if (arrayList.isEmpty()) {
            return;
        }
        sb.append(this.e.h("span", e("class", "reactions")));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            fp0 fp0Var = (fp0) obj;
            String a = "reaction";
            ArrayList arrayList2 = fp0Var.e;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (true) {
                xp0Var = this.c;
                if (i2 >= size2) {
                    break;
                }
                Object obj2 = arrayList2.get(i2);
                i2++;
                Long l = (Long) obj2;
                l.getClass();
                wp0 wp0Var = (wp0) xp0Var.a.get(l);
                if (wp0Var != null && wp0Var.c) {
                    a = a.concat(" active");
                    break;
                }
            }
            if (fp0Var.a == 2) {
                a = a.concat(" paid");
            }
            sb.append(this.e.h("span", e("class", a)));
            sb.append(this.e.h("span", e("class", "emoji")));
            byte b = fp0Var.a;
            if (b == 0) {
                sb.append(jp0.l(fp0Var.b));
            } else if (b == 1) {
                String str = fp0Var.c;
                sb.append(jp0.d(str, "") + "\ud83d\udc4b" + "</a>");
            } else if (b == 2) {
                sb.append(jp0.l("\u2b50"));
            }
            sb.append(this.e.e());
            if (!arrayList2.isEmpty()) {
                sb.append(this.e.h("span", e("class", "userpics")));
                int size3 = arrayList2.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj3 = arrayList2.get(i3);
                    i3++;
                    Long l2 = (Long) obj3;
                    lk p = p(l2.longValue());
                    p.b = (byte) 20;
                    p.e = xp0Var.a(l2.longValue()).a();
                    sb.append(this.e.i(p));
                }
                sb.append(this.e.e());
            }
            if (arrayList2.isEmpty() || fp0Var.d > arrayList2.size()) {
                sb.append(this.e.h("span", e("class", "count")));
                sb.append(String.valueOf(fp0Var.d));
                sb.append(this.e.e());
            }
            sb.append(this.e.e());
        }
        sb.append(this.e.e());
    }

    public final lk p(long j) {
        lk lkVar = new lk();
        wp0 a = this.c.a(j);
        lkVar.a = jp0.j(Math.abs(j));
        if (!a.b) {
            lkVar.c = a.f;
            return lkVar;
        }
        lkVar.c = a.d;
        lkVar.d = a.e;
        return lkVar;
    }
}
