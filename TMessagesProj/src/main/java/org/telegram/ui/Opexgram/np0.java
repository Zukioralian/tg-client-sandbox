package org.telegram.ui.Opexgram;
import androidx.car.app.navigation.model.Maneuver;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import org.telegram.messenger.FileLog;
import org.telegram.tgnet.ConnectionsManager;

public final class np0 implements cq0 {
    public final xp0 a;
    public File b;
    public BufferedOutputStream c;
    public int d;
    public boolean e;
    public boolean f;

    static {
    }

    public np0(xp0 xp0Var) {
        this.a = xp0Var;
    }

    public static String e(int i) {
        if (i == 20) {
            return "document_id";
        }
        switch (i) {
            case 10:
                return "language";
            case 11:
                return "href";
            case 12:
                return "user_id";
            default:
                return "value";
        }
    }

    public static String g(int i) {
        switch (i) {
            case 1:
                return "unknown";
            case 2:
                return "mention";
            case 3:
                return "hashtag";
            case 4:
                return "bot_command";
            case 5:
                return "link";
            case 6:
                return "email";
            case 7:
                return "bold";
            case 8:
                return "italic";
            case 9:
                return "code";
            case 10:
                return "pre";
            case 11:
                return "text_link";
            case 12:
                return "mention_name";
            case 13:
                return "phone";
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                return "cashtag";
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                return "underline";
            case 16:
                return "strikethrough";
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                return "blockquote";
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                return "bank_card";
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                return "spoiler";
            case 20:
                return "custom_emoji";
            default:
                return "plain";
        }
    }

    public static String h(int i) {
        StringBuilder sb = new StringBuilder(i);
        for (int i2 = 0; i2 < i; i2++) {
            sb.append(' ');
        }
        return sb.toString();
    }

    public static String i(int i) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getDefault());
        return simpleDateFormat.format(new Date(i * 1000));
    }

    public static String k(xo0 xo0Var) {
        if (!xo0Var.a.isEmpty()) {
            return xo0Var.a;
        }
        byte b = xo0Var.c;
        return (b == 2 || b == 3) ? "(File not included. Change data exporting settings to download.)" : "(File unavailable, please try again later.)";
    }

    public static String l(String str) {
        if (str == null) {
            return "\"\"";
        }
        StringBuilder sb = new StringBuilder(str.length() + 2);
        sb.append('\"');
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt == '\t') {
                sb.append("\\t");
            } else if (charAt == '\n') {
                sb.append("\\n");
            } else if (charAt == '\r') {
                sb.append("\\r");
            } else if (charAt == '\"') {
                sb.append("\\\"");
            } else if (charAt == '\\') {
                sb.append("\\\\");
            } else if (charAt < ' ' || charAt == 8232 || charAt == 8233) {
                sb.append(String.format(Locale.US, "\\u%04x", Integer.valueOf(charAt)));
            } else {
                sb.append(charAt);
            }
        }
        sb.append('\"');
        return sb.toString();
    }

    public static String n(String str) {
        return (str == null || str.isEmpty()) ? "null" : l(str);
    }

    public static String o(long j) {
        StringBuilder sb;
        if (j < 0) {
            sb = new StringBuilder("channel");
            j = -j;
        } else {
            sb = new StringBuilder("user");
        }
        sb.append(j);
        return sb.toString();
    }

    @Override // cq0
    public final void a(vo0 vo0Var) {
        String a;
        p("{");
        this.d++;
        if (vo0Var.a != 1) {
            p("\n" + h(this.d) + l("name") + ": " + n(vo0Var.a()) + ",");
        }
        StringBuilder sb = new StringBuilder("\n");
        sb.append(h(this.d));
        sb.append(l("type"));
        sb.append(": ");
        switch (vo0Var.a) {
            case 1:
                a = "saved_messages";
                break;
            case 2:
                a = "personal_chat";
                break;
            case 3:
                a = "bot_chat";
                break;
            case 4:
                a = "private_group";
                break;
            case 5:
                a = "private_supergroup";
                break;
            case 6:
                a = "public_supergroup";
                break;
            case 7:
                a = "private_channel";
                break;
            case 8:
                a = "public_channel";
                break;
            default:
                a = "";
                break;
        }
        sb.append(n(a));
        sb.append(",");
        p(sb.toString());
        p("\n" + h(this.d) + l("id") + ": " + vo0Var.b + ",");
        StringBuilder sb2 = new StringBuilder("\n");
        sb2.append(h(this.d));
        sb2.append(l("messages"));
        sb2.append(": [");
        p(sb2.toString());
        this.d = this.d + 1;
    }

    @Override // cq0
    public final void b() {
        this.d--;
        p("\n" + h(this.d) + "]");
        this.d = this.d + (-1);
        p("\n" + h(this.d) + "}");
    }

    @Override // cq0
    public final void c(aq0 aq0Var, File file) {
        try {
        this.b = new File(file, "result.json");
        this.c = new BufferedOutputStream(new FileOutputStream(this.b), ConnectionsManager.RequestFlagFailOnServerErrorsExceptFloodWait);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // cq0
    public final void d(ArrayList arrayList) {
        int i;
        String j;
        String j2 = null;
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            cp0 cp0Var = (cp0) obj;
            if (this.e) {
                sb.append(',');
            }
            this.e = true;
            sb.append('\n');
            sb.append(h(this.d));
            ArrayList arrayList2 = new ArrayList();
            bp0 bp0Var = cp0Var.r;
            ArrayList arrayList3 = cp0Var.o;
            if (((wv3) bp0Var.i) != null) {
                arrayList2.add(new String[]{"id", String.valueOf(cp0Var.a)});
                arrayList2.add(new String[]{"type", l("unsupported")});
                j2 = j(arrayList2);
            } else {
                arrayList2.add(new String[]{"id", String.valueOf(cp0Var.a)});
                arrayList2.add(new String[]{"type", l(li7.a(cp0Var.s != null ? -74794581235240L : -74828940973608L))});
                arrayList2.add(new String[]{"date", l(i(cp0Var.b))});
                arrayList2.add(new String[]{"date_unixtime", l(String.valueOf(cp0Var.b))});
                if (cp0Var.c != 0) {
                    arrayList2.add(new String[]{"edited", l(i(cp0Var.c))});
                    arrayList2.add(new String[]{"edited_unixtime", l(String.valueOf(cp0Var.c))});
                }
                ni3 ni3Var = cp0Var.s;
                xp0 xp0Var = this.a;
                if (ni3Var != null) {
                    arrayList2.add(new String[]{"actor", n(xp0Var.a(cp0Var.d).a())});
                    arrayList2.add(new String[]{"actor_id", l(o(cp0Var.d))});
                    arrayList2.add(new String[]{"action", l("service_message")});
                    arrayList2.add(new String[]{"text", l(((String) cp0Var.s.b).replaceAll("<[^>]*>", "").replace("&laquo;", "\u00ab").replace("&raquo;", "\u00bb").replace("&quot;", "\"").replace("&apos;", "'").replace("&lt;", "<").replace("&gt;", ">").replace("&amp;", "&"))});
                    arrayList2.add(new String[]{"text_entities", "[]"});
                    j2 = j(arrayList2);
                } else {
                    arrayList2.add(new String[]{"from", n(xp0Var.a(cp0Var.d).a())});
                    arrayList2.add(new String[]{"from_id", l(o(cp0Var.d))});
                    if (!cp0Var.n.isEmpty()) {
                        arrayList2.add(new String[]{"author", l(cp0Var.n)});
                    }
                    if (cp0Var.h != 0) {
                        arrayList2.add(new String[]{"forwarded_from", n(xp0Var.a(cp0Var.h).a())});
                    } else if (!cp0Var.i.isEmpty()) {
                        arrayList2.add(new String[]{"forwarded_from", l(cp0Var.i)});
                    }
                    if (cp0Var.k != 0) {
                        arrayList2.add(new String[]{"reply_to_message_id", String.valueOf(cp0Var.k)});
                    }
                    long j3 = cp0Var.m;
                    if (j3 != 0) {
                        String str = xp0Var.a(j3).g;
                        if (!str.isEmpty()) {
                            arrayList2.add(new String[]{"via_bot", l("@".concat(str))});
                        }
                    }
                    bp0 bp0Var2 = cp0Var.r;
                    if (((dp0) bp0Var2.a) != null) {
                        arrayList2.add(new String[]{"photo", l(k((xo0) ((dp0) bp0Var2.a).b.c))});
                        arrayList2.add(new String[]{"photo_file_size", String.valueOf(((xo0) ((dp0) bp0Var2.a).b.c).b)});
                        arrayList2.add(new String[]{"width", String.valueOf(((dp0) bp0Var2.a).b.a)});
                        arrayList2.add(new String[]{"height", String.valueOf(((dp0) bp0Var2.a).b.b)});
                        if (((dp0) bp0Var2.a).c) {
                            arrayList2.add(new String[]{"media_spoiler", "true"});
                        }
                    } else {
                        wo0 wo0Var = (wo0) bp0Var2.b;
                        if (wo0Var != null) {
                            xo0 xo0Var = wo0Var.s;
                            arrayList2.add(new String[]{"file", l(k(xo0Var))});
                            if (!wo0Var.b.isEmpty()) {
                                arrayList2.add(new String[]{"file_name", l(wo0Var.b)});
                            }
                            arrayList2.add(new String[]{"file_size", String.valueOf(xo0Var.b)});
                            String a = wo0Var.g ? "sticker" : wo0Var.i ? "video_message" : wo0Var.j ? "voice_message" : wo0Var.h ? "animation" : wo0Var.k ? "video_file" : wo0Var.l ? "audio_file" : null;
                            if (a != null) {
                                arrayList2.add(new String[]{"media_type", l(a)});
                            }
                            if (wo0Var.g && !wo0Var.m.isEmpty()) {
                                arrayList2.add(new String[]{"sticker_emoji", l(wo0Var.m)});
                            }
                            if (wo0Var.l) {
                                if (!wo0Var.n.isEmpty()) {
                                    arrayList2.add(new String[]{"performer", l(wo0Var.n)});
                                }
                                if (!wo0Var.o.isEmpty()) {
                                    arrayList2.add(new String[]{"title", l(wo0Var.o)});
                                }
                            }
                            if (!wo0Var.c.isEmpty()) {
                                arrayList2.add(new String[]{"mime_type", l(wo0Var.c)});
                            }
                            if (wo0Var.f > 0) {
                                arrayList2.add(new String[]{"duration_seconds", String.valueOf(wo0Var.f)});
                            }
                            if (wo0Var.d > 0 && wo0Var.e > 0) {
                                arrayList2.add(new String[]{"width", String.valueOf(wo0Var.d)});
                                arrayList2.add(new String[]{"height", String.valueOf(wo0Var.e)});
                            }
                            if (wo0Var.p) {
                                arrayList2.add(new String[]{"media_spoiler", "true"});
                            }
                        } else if (((ir5) bp0Var2.c) != null) {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(new String[]{"first_name", l((String) ((ir5) bp0Var2.c).b)});
                            arrayList4.add(new String[]{"last_name", l((String) ((ir5) bp0Var2.c).c)});
                            arrayList4.add(new String[]{"phone_number", l((String) ((ir5) bp0Var2.c).d)});
                            arrayList2.add(new String[]{"contact_information", j(arrayList4)});
                            if (!((xo0) ((ir5) bp0Var2.c).e).a.isEmpty()) {
                                arrayList2.add(new String[]{"contact_vcard", l(((xo0) ((ir5) bp0Var2.c).e).a)});
                                arrayList2.add(new String[]{"contact_vcard_file_size", String.valueOf(((xo0) ((ir5) bp0Var2.c).e).b)});
                            }
                        } else {
                            yo0 yo0Var = (yo0) bp0Var2.d;
                            if (yo0Var != null && yo0Var.c) {
                                ArrayList arrayList5 = new ArrayList();
                                String a2 = "latitude";
                                Locale locale = Locale.US;
                                String a3 = "%f";
                                Object[] objArr = new Object[1];
                                objArr[i2] = Double.valueOf(((yo0) bp0Var2.d).a);
                                arrayList5.add(new String[]{a2, String.format(locale, a3, objArr)});
                                String a4 = "longitude";
                                String a5 = "%f";
                                Object[] objArr2 = new Object[1];
                                objArr2[i2] = Double.valueOf(((yo0) bp0Var2.d).b);
                                arrayList5.add(new String[]{a4, String.format(locale, a5, objArr2)});
                                arrayList2.add(new String[]{"location_information", j(arrayList5)});
                                if (((yo0) bp0Var2.d).d != 0) {
                                    arrayList2.add(new String[]{"live_location_period_seconds", String.valueOf(((yo0) bp0Var2.d).d)});
                                }
                            } else if (((di) bp0Var2.e) != null) {
                                arrayList2.add(new String[]{"place_name", l((String) ((di) bp0Var2.e).c)});
                                arrayList2.add(new String[]{"address", l((String) ((di) bp0Var2.e).d)});
                                if (((yo0) ((di) bp0Var2.e).b).c) {
                                    ArrayList arrayList6 = new ArrayList();
                                    String a6 = "latitude";
                                    Locale locale2 = Locale.US;
                                    String a7 = "%f";
                                    Object[] objArr3 = new Object[1];
                                    objArr3[i2] = Double.valueOf(((yo0) ((di) bp0Var2.e).b).a);
                                    arrayList6.add(new String[]{a6, String.format(locale2, a7, objArr3)});
                                    String a8 = "longitude";
                                    String a9 = "%f";
                                    Object[] objArr4 = new Object[1];
                                    objArr4[i2] = Double.valueOf(((yo0) ((di) bp0Var2.e).b).b);
                                    arrayList6.add(new String[]{a8, String.format(locale2, a9, objArr4)});
                                    arrayList2.add(new String[]{"location_information", j(arrayList6)});
                                }
                            } else if (((di) bp0Var2.f) != null) {
                                arrayList2.add(new String[]{"game_title", l((String) ((di) bp0Var2.f).b)});
                                arrayList2.add(new String[]{"game_description", l((String) ((di) bp0Var2.f).c)});
                                if (!((String) ((di) bp0Var2.f).d).isEmpty()) {
                                    arrayList2.add(new String[]{"game_link", l((String) ((di) bp0Var2.f).d)});
                                }
                            } else if (((zo0) bp0Var2.g) != null) {
                                ArrayList arrayList7 = new ArrayList();
                                arrayList7.add(new String[]{"title", l(((zo0) bp0Var2.g).a)});
                                arrayList7.add(new String[]{"description", l(((zo0) bp0Var2.g).b)});
                                arrayList7.add(new String[]{"amount", String.valueOf(((zo0) bp0Var2.g).d)});
                                arrayList7.add(new String[]{"currency", l(((zo0) bp0Var2.g).c)});
                                arrayList2.add(new String[]{"invoice_information", j(arrayList7)});
                            } else if (((v30) bp0Var2.h) != null) {
                                ArrayList arrayList8 = new ArrayList();
                                ArrayList arrayList9 = (ArrayList) ((v30) bp0Var2.h).d;
                                int size2 = arrayList9.size();
                                int i4 = i2;
                                while (i4 < size2) {
                                    Object obj2 = arrayList9.get(i4);
                                    i4++;
                                    ep0 ep0Var = (ep0) obj2;
                                    ArrayList arrayList10 = new ArrayList();
                                    arrayList10.add(new String[]{"text", l(ep0Var.a)});
                                    arrayList10.add(new String[]{"voters", String.valueOf(ep0Var.b)});
                                    arrayList10.add(new String[]{"chosen", li7.a(ep0Var.c ? -77968562066984L : -77990036903464L)});
                                    arrayList8.add(j(arrayList10));
                                }
                                ArrayList arrayList11 = new ArrayList();
                                arrayList11.add(new String[]{"question", l((String) ((v30) bp0Var2.h).c)});
                                arrayList11.add(new String[]{"closed", li7.a(((v30) bp0Var2.h).b ? -78084526183976L : -78106001020456L)});
                                arrayList11.add(new String[]{"total_voters", String.valueOf(((v30) bp0Var2.h).a)});
                                arrayList11.add(new String[]{"answers", f(arrayList8)});
                                arrayList2.add(new String[]{"poll", j(arrayList11)});
                            }
                        }
                    }
                    i = 0;
                    arrayList2.add(new String[]{"text", m(arrayList3, false)});
                    arrayList2.add(new String[]{"text_entities", m(arrayList3, true)});
                    j = j(arrayList2);
                    sb.append(j);
                    i2 = i;
                }
            }
            String str2 = j2;
            i = i2;
            j = str2;
            sb.append(j);
            i2 = i;
        }
        p(sb.toString());
    }

    public final String f(ArrayList arrayList) {
        String h = h(this.d);
        boolean z = true;
        String concat = "\n".concat(h(this.d + 1));
        StringBuilder sb = new StringBuilder("[");
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str = (String) obj;
            if (z) {
                z = false;
            } else {
                sb.append(',');
            }
            sb.append(concat);
            sb.append(str);
        }
        sb.append('\n');
        sb.append(h);
        sb.append(']');
        return sb.toString();
    }

    @Override // cq0
    public final void finish() {
        try {
        BufferedOutputStream bufferedOutputStream;
        if (this.f || (bufferedOutputStream = this.c) == null) {
            return;
        }
        this.f = true;
        try {
            bufferedOutputStream.flush();
            try {
                this.c.close();
            } catch (Throwable th) {
                FileLog.e("ChatExport: closing result.json failed", th);
            }
        } catch (Throwable th2) {
            try {
                this.c.close();
            } catch (Throwable th3) {
                FileLog.e("ChatExport: closing result.json failed", th3);
            }
            throw th2;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final String j(ArrayList arrayList) {
        String h = h(this.d);
        this.d++;
        String concat = "\n".concat(h(this.d));
        StringBuilder sb = new StringBuilder("{");
        int size = arrayList.size();
        boolean z = true;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String[] strArr = (String[]) obj;
            String str = strArr[1];
            if (str != null && !str.isEmpty()) {
                if (z) {
                    z = false;
                } else {
                    sb.append(',');
                }
                sb.append(concat);
                sb.append(l(strArr[0]));
                sb.append(": ");
                sb.append(strArr[1]);
            }
        }
        this.d--;
        sb.append('\n');
        sb.append(h);
        sb.append('}');
        return sb.toString();
    }

    public final String m(ArrayList arrayList, boolean z) {
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return z ? "[]" : l("");
        }
        int size = arrayList2.size();
        int i = 0;
        while (true) {
            if (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                if (((hp0) obj).a != 0) {
                    break;
                }
            } else if (!z) {
                StringBuilder sb = new StringBuilder();
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    sb.append(((hp0) obj2).b);
                }
                return l(sb.toString());
            }
        }
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        int size3 = arrayList2.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            hp0 hp0Var = (hp0) obj3;
            byte b = hp0Var.a;
            String str = hp0Var.b;
            if (b != 0 || z) {
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(new String[]{"type", l(g(hp0Var.a))});
                arrayList4.add(new String[]{"text", l(str)});
                if (!hp0Var.c.isEmpty()) {
                    arrayList4.add(new String[]{e(hp0Var.a), l(hp0Var.c)});
                }
                StringBuilder sb2 = new StringBuilder();
                ArrayList arrayList5 = hp0Var.d;
                int size4 = arrayList5.size();
                boolean z2 = false;
                int i4 = 0;
                while (i4 < size4) {
                    Object obj4 = arrayList5.get(i4);
                    i4++;
                    gp0 gp0Var = (gp0) obj4;
                    if (!z2 && gp0Var.a == hp0Var.a && gp0Var.e.equals(hp0Var.c)) {
                        z2 = true;
                    } else {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(l(g(gp0Var.a)));
                        if (!gp0Var.e.isEmpty()) {
                            String e = e(gp0Var.a);
                            int size5 = arrayList4.size();
                            int i5 = 0;
                            while (true) {
                                if (i5 >= size5) {
                                    arrayList4.add(new String[]{e, l(gp0Var.e)});
                                    break;
                                }
                                Object obj5 = arrayList4.get(i5);
                                i5++;
                                if (((String[]) obj5)[0].equals(e)) {
                                    break;
                                }
                            }
                        }
                    }
                }
                if (sb2.length() > 0) {
                    arrayList4.add(new String[]{"extra_types", "[" + ((Object) sb2) + "]"});
                }
                arrayList3.add(j(arrayList4));
                arrayList2 = arrayList;
            } else {
                arrayList3.add(l(str));
            }
        }
        return f(arrayList3);
    }

    public final void p(String str) {
        try {
        if (str.isEmpty()) {
            return;
        }
        this.c.write(str.getBytes(StandardCharsets.UTF_8));

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
