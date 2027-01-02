package org.telegram.ui.Opexgram;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

public abstract class xm7 {
    public static final String[] a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005f, code lost:

        if (r6 == (-1)) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ws0 a(String str) {
        try {
        XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
        newPullParser.setInput(new StringReader(str));
        newPullParser.next();
        if (!y39.c(newPullParser, "x:xmpmeta")) {
            throw wr4.a("Couldn't find xmp metadata", null);
        }
        qj2 qj2Var = sj2.b;
        gb5 gb5Var = gb5.e;
        long j = -9223372036854775807L;
        loop0: while (true) {
            newPullParser.next();
            if (y39.c(newPullParser, "rdf:Description")) {
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= 4) {
                        break loop0;
                    }
                    String a2 = y39.a(newPullParser, a[i2]);
                    if (a2 == null) {
                        i2++;
                    } else {
                        if (Integer.parseInt(a2) != 1) {
                            break;
                        }
                        int i3 = 0;
                        while (true) {
                            if (i3 >= 4) {
                                break;
                            }
                            String a3 = y39.a(newPullParser, b[i3]);
                            if (a3 != null) {
                                j = Long.parseLong(a3);
                            } else {
                                i3++;
                            }
                        }
                        j = -9223372036854775807L;
                        while (true) {
                            if (i >= 2) {
                                qj2 qj2Var2 = sj2.b;
                                gb5Var = gb5.e;
                                break;
                            }
                            String a4 = y39.a(newPullParser, c[i]);
                            if (a4 != null) {
                                gb5Var = sj2.v(new sw3("image/jpeg", 0L, 0L, "Primary"), new sw3("video/mp4", Long.parseLong(a4), 0L, "MotionPhoto"));
                                break;
                            }
                            i++;
                        }
                    }
                }
            } else if (y39.c(newPullParser, "Container:Directory")) {
                gb5Var = b(newPullParser, "Container", "Item");
            } else if (y39.c(newPullParser, "GContainer:Directory")) {
                gb5Var = b(newPullParser, "GContainer", "GContainerItem");
            }
            if (y39.b(newPullParser, "x:xmpmeta")) {
                if (!gb5Var.isEmpty()) {
                    return new ws0(j, gb5Var, (byte) 2);
                }
            }
        }
        return null;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public static gb5 b(XmlPullParser xmlPullParser, String str, String str2) {
        try {
        pj2 p = sj2.p();
        String concat = str.concat(":Item");
        String concat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (y39.c(xmlPullParser, concat)) {
                String concat3 = str2.concat(":Mime");
                String concat4 = str2.concat(":Semantic");
                String concat5 = str2.concat(":Length");
                String concat6 = str2.concat(":Padding");
                String a2 = y39.a(xmlPullParser, concat3);
                String a3 = y39.a(xmlPullParser, concat4);
                String a4 = y39.a(xmlPullParser, concat5);
                String a5 = y39.a(xmlPullParser, concat6);
                if (a2 == null || a3 == null) {
                    return gb5.e;
                }
                p.c(new sw3(a2, a4 != null ? Long.parseLong(a4) : 0L, a5 != null ? Long.parseLong(a5) : 0L, a3));
            }
        } while (!y39.b(xmlPullParser, concat2));
        return p.f();

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
