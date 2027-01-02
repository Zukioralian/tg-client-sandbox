package org.telegram.ui.Opexgram;
import android.text.Layout;
import android.text.TextUtils;
import androidx.car.app.navigation.model.Maneuver;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

public final class fo6 implements wa6 {
    public static final Pattern b = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    public static final Pattern c = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    public static final Pattern d = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    public static final Pattern e = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern f = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern h = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");
    public static final Pattern l = Pattern.compile("^(\\d+) (\\d+)$");
    public static final eo6 n = new eo6(30.0f, 1, 1);
    public final XmlPullParserFactory a;

    public fo6() {
        try {
            XmlPullParserFactory newInstance = XmlPullParserFactory.newInstance();
            this.a = newInstance;
            newInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e2) {
            le6.g("Couldn't create XmlPullParserFactory instance", e2);
            throw null;
        }
    }

    public static ho6 a(ho6 ho6Var) {
        return ho6Var == null ? new ho6() : ho6Var;
    }

    public static boolean b(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals("image") || str.equals("data") || str.equals("information");
    }

    public static int c(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return 15;
        }
        Matcher matcher = l.matcher(attributeValue);
        if (!matcher.matches()) {
            ak7.f("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue));
            return 15;
        }
        try {
            String group = matcher.group(1);
            group.getClass();
            int parseInt = Integer.parseInt(group);
            String group2 = matcher.group(2);
            group2.getClass();
            int parseInt2 = Integer.parseInt(group2);
            wy8.c(parseInt, "Invalid cell resolution %s %s", (parseInt == 0 || parseInt2 == 0) ? false : true, parseInt2);
            return parseInt2;
        } catch (NumberFormatException unused) {
            ak7.f("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue));
            return 15;
        }
    }

    public static void d(String str, ho6 ho6Var) {
        try {
        Matcher matcher;
        String group;
        String str2 = et6.a;
        String[] split = str.split("\\s+", -1);
        int length = split.length;
        Pattern pattern = d;
        if (length == 1) {
            matcher = pattern.matcher(str);
        } else {
            if (split.length != 2) {
                throw new oa6(rq5.p(split.length, ".", new StringBuilder("Invalid number of entries for fontSize: ")));
            }
            matcher = pattern.matcher(split[1]);
            ak7.f("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new oa6(x93.j("Invalid expression for fontSize: '", str, "'."));
        }
        group = matcher.group(3);
        group.getClass();
        switch (group) {
            case "%":
                ho6Var.j = 3;
                break;
            case "em":
                ho6Var.j = 2;
                break;
            case "px":
                ho6Var.j = 1;
                break;
            default:
                throw new oa6(x93.j("Invalid unit for fontSize: '", group, "'."));
        }
        String group2 = matcher.group(1);
        group2.getClass();
        ho6Var.k = Float.parseFloat(group2);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public static eo6 e(XmlPullParser xmlPullParser) {
        float f2;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int parseInt = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            String[] frameRateParts = attributeValue2.split(" ", -1);
            wy8.f("frameRateMultiplier doesn't have 2 parts", frameRateParts.length == 2);
            f2 = Integer.parseInt(frameRateParts[0]) / (float) Integer.parseInt(frameRateParts[1]);
        } else {
            f2 = 1.0f;
        }
        eo6 eo6Var = n;
        int i = eo6Var.b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i = Integer.parseInt(attributeValue3);
        }
        int i2 = eo6Var.c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i2 = Integer.parseInt(attributeValue4);
        }
        return new eo6(parseInt * f2, i, i2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void f(XmlPullParser xmlPullParser, HashMap hashMap, int i, oe3 oe3Var, HashMap hashMap2, HashMap hashMap3) {
        try {
        String a;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5;
        float f6;
        float f7;
        int i2 = 0;
        float f8 = 0.0f;
        int i3 = 0;
        String a2;
        int i4 = 0;
        go6 go6Var;
        char c2;
        String a3;
        ho6 ho6Var;
        float parseFloat = 0.0f;
        float parseFloat2 = 0.0f;
        String a4;
        ho6 ho6Var2;
        String a5;
        ho6 ho6Var3;
        String[] split;
        do {
            xmlPullParser.next();
            if (y39.c(xmlPullParser, "style")) {
                String a6 = y39.a(xmlPullParser, "style");
                ho6 h2 = h(xmlPullParser, new ho6());
                if (a6 != null) {
                    String trim = a6.trim();
                    if (trim.isEmpty()) {
                        split = new String[0];
                    } else {
                        String str = et6.a;
                        split = trim.split("\\s+", -1);
                    }
                    for (String str2 : split) {
                        h2.a((ho6) hashMap.get(str2));
                    }
                }
                String str3 = h2.l;
                if (str3 != null) {
                    hashMap.put(str3, h2);
                }
            } else if (y39.c(xmlPullParser, "region")) {
                String a7 = y39.a(xmlPullParser, "id");
                if (a7 != null) {
                    String a8 = y39.a(xmlPullParser, "origin");
                    if (a8 == null && (a5 = y39.a(xmlPullParser, "style")) != null && (ho6Var3 = (ho6) hashMap.get(a5)) != null) {
                        a8 = ho6Var3.t;
                    }
                    int i5 = 2;
                    Pattern pattern = h;
                    Pattern pattern2 = f;
                    if (a8 != null) {
                        Matcher matcher = pattern2.matcher(a8);
                        Matcher matcher2 = pattern.matcher(a8);
                        if (matcher.matches()) {
                            try {
                                String group = matcher.group(1);
                                group.getClass();
                                f4 = Float.parseFloat(group) / 100.0f;
                                String group2 = matcher.group(2);
                                group2.getClass();
                                f3 = Float.parseFloat(group2) / 100.0f;
                                f2 = 100.0f;
                            } catch (NumberFormatException unused) {
                                ak7.f("TtmlParser", "Ignoring region with malformed origin: ".concat(a8));
                            }
                        } else if (!matcher2.matches()) {
                            ak7.f("TtmlParser", "Ignoring region with unsupported origin: ".concat(a8));
                        } else if (oe3Var == null) {
                            ak7.f("TtmlParser", "Ignoring region with missing tts:extent: ".concat(a8));
                        } else {
                            try {
                                String group3 = matcher2.group(1);
                                group3.getClass();
                                int parseInt = Integer.parseInt(group3);
                                String group4 = matcher2.group(2);
                                group4.getClass();
                                f2 = 100.0f;
                                float f9 = parseInt / oe3Var.a;
                                float parseInt2 = Integer.parseInt(group4) / oe3Var.b;
                                f4 = f9;
                                f3 = parseInt2;
                            } catch (NumberFormatException unused2) {
                                ak7.f("TtmlParser", "Ignoring region with malformed origin: ".concat(a8));
                            }
                        }
                    } else {
                        f2 = 100.0f;
                        f3 = 0.0f;
                        f4 = 0.0f;
                    }
                    String a9 = y39.a(xmlPullParser, "extent");
                    if (a9 == null && (a4 = y39.a(xmlPullParser, "style")) != null && (ho6Var2 = (ho6) hashMap.get(a4)) != null) {
                        a9 = ho6Var2.u;
                    }
                    if (a9 != null) {
                        Matcher matcher3 = pattern2.matcher(a9);
                        Matcher matcher4 = pattern.matcher(a9);
                        f5 = 1.0f;
                        if (matcher3.matches()) {
                            try {
                                String group5 = matcher3.group(1);
                                group5.getClass();
                                parseFloat = Float.parseFloat(group5) / f2;
                                String group6 = matcher3.group(2);
                                group6.getClass();
                                parseFloat2 = Float.parseFloat(group6) / f2;
                            } catch (NumberFormatException unused3) {
                                xu0.v("Ignoring region with malformed extent: ", a8, "TtmlParser");
                            }
                        } else if (!matcher4.matches()) {
                            xu0.v("Ignoring region with unsupported extent: ", a8, "TtmlParser");
                        } else if (oe3Var == null) {
                            xu0.v("Ignoring region with missing tts:extent: ", a8, "TtmlParser");
                        } else {
                            String group7 = matcher4.group(1);
                            group7.getClass();
                            int parseInt3 = Integer.parseInt(group7);
                            String group8 = matcher4.group(2);
                            group8.getClass();
                            float f10 = parseInt3 / oe3Var.a;
                            parseFloat2 = Integer.parseInt(group8) / oe3Var.b;
                            parseFloat = f10;
                        }
                        f6 = parseFloat;
                        f7 = parseFloat2;
                    } else {
                        f5 = 1.0f;
                        f6 = 1.0f;
                        f7 = 1.0f;
                    }
                    String a10 = y39.a(xmlPullParser, "displayAlign");
                    if (a10 == null && (a3 = y39.a(xmlPullParser, "style")) != null && (ho6Var = (ho6) hashMap.get(a3)) != null) {
                        a10 = ho6Var.v;
                    }
                    if (a10 != null) {
                        String c3 = qv7.c(a10);
                        c3.getClass();
                        if (c3.equals("center")) {
                            i2 = i;
                            f8 = f3 + (f7 / 2.0f);
                            i3 = 1;
                        } else if (c3.equals("after")) {
                            i2 = i;
                            f8 = f3 + f7;
                            i3 = 2;
                        }
                        float f11 = f5 / i2;
                        a2 = y39.a(xmlPullParser, "writingMode");
                        if (a2 != null) {
                            String c4 = qv7.c(a2);
                            c4.getClass();
                            switch (c4.hashCode()) {
                                case 3694:
                                    if (c4.equals("tb")) {
                                        c2 = 0;
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case 3553396:
                                    if (c4.equals("tblr")) {
                                        c2 = 1;
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case 3553576:
                                    if (c4.equals("tbrl")) {
                                        c2 = 2;
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                default:
                                    c2 = 65535;
                                    break;
                            }
                            switch (c2) {
                                case 0:
                                case 1:
                                    i4 = i5;
                                    break;
                                case 2:
                                    i4 = 1;
                                    break;
                            }
                            go6Var = new go6(a7, f4, f8, 0, i3, f6, f7, 1, f11, i4);
                            if (go6Var != null) {
                                hashMap2.put(go6Var.a, go6Var);
                            }
                        }
                        i5 = Integer.MIN_VALUE;
                        i4 = i5;
                        go6Var = new go6(a7, f4, f8, 0, i3, f6, f7, 1, f11, i4);
                        if (go6Var != null) {
                        }
                    }
                    i2 = i;
                    f8 = f3;
                    i3 = 0;
                    float f112 = f5 / i2;
                    a2 = y39.a(xmlPullParser, "writingMode");
                    if (a2 != null) {
                    }
                    i5 = Integer.MIN_VALUE;
                    i4 = i5;
                    go6Var = new go6(a7, f4, f8, 0, i3, f6, f7, 1, f112, i4);
                    if (go6Var != null) {
                    }
                }
                go6Var = null;
                if (go6Var != null) {
                }
            } else if (y39.c(xmlPullParser, "metadata")) {
                do {
                    xmlPullParser.next();
                    if (y39.c(xmlPullParser, "image") && (a = y39.a(xmlPullParser, "id")) != null) {
                        hashMap3.put(a, xmlPullParser.nextText());
                    }
                } while (!y39.b(xmlPullParser, "metadata"));
            }
        } while (!y39.b(xmlPullParser, "head"));

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static do6 g(XmlPullParser xmlPullParser, do6 do6Var, HashMap hashMap, eo6 eo6Var) {
        long j;
        char c2;
        String[] split;
        int attributeCount = xmlPullParser.getAttributeCount();
        String[] strArr = null;
        ho6 h2 = h(xmlPullParser, null);
        String str = null;
        String str2 = "";
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        long j4 = -9223372036854775807L;
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            String attributeValue = xmlPullParser.getAttributeValue(i);
            attributeName.getClass();
            switch (attributeName.hashCode()) {
                case -934795532:
                    if (attributeName.equals("region")) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 99841:
                    if (attributeName.equals("dur")) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 100571:
                    if (attributeName.equals("end")) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 93616297:
                    if (attributeName.equals("begin")) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 109780401:
                    if (attributeName.equals("style")) {
                        c2 = 4;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1292595405:
                    if (attributeName.equals("backgroundImage")) {
                        c2 = 5;
                        break;
                    }
                    c2 = 65535;
                    break;
                default:
                    c2 = 65535;
                    break;
            }
            switch (c2) {
                case 0:
                    if (hashMap.containsKey(attributeValue)) {
                        str2 = attributeValue;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    j4 = i(attributeValue, eo6Var);
                    break;
                case 2:
                    j3 = i(attributeValue, eo6Var);
                    break;
                case 3:
                    j2 = i(attributeValue, eo6Var);
                    break;
                case 4:
                    String trim = attributeValue.trim();
                    if (trim.isEmpty()) {
                        split = new String[0];
                    } else {
                        String str3 = et6.a;
                        split = trim.split("\\s+", -1);
                    }
                    if (split.length > 0) {
                        strArr = split;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (attributeValue.startsWith("#")) {
                        str = attributeValue.substring(1);
                        break;
                    } else {
                        break;
                    }
            }
        }
        if (do6Var != null) {
            long j5 = do6Var.d;
            if (j5 != -9223372036854775807L) {
                j2 = j2 != -9223372036854775807L ? j2 + j5 : j5;
                if (j3 != -9223372036854775807L) {
                    j3 += j5;
                }
            }
        }
        if (j3 == -9223372036854775807L) {
            if (j4 != -9223372036854775807L) {
                j3 = j2 + j4;
            } else if (do6Var != null) {
                long j6 = do6Var.e;
                if (j6 != -9223372036854775807L) {
                    j = j6;
                    return new do6(xmlPullParser.getName(), null, j2, j, h2, strArr, str2, str, do6Var);
                }
            }
        }
        j = j3;
        return new do6(xmlPullParser.getName(), null, j2, j, h2, strArr, str2, str, do6Var);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0240  */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ho6 h(XmlPullParser xmlPullParser, ho6 ho6Var) {
        char c2;
        int r9;
        int z;
        char c3;
        ge6 ge6Var = null;
        int i;
        cs5 d2;
        int i2;
        int hashCode;
        int i3;
        int i4;
        char c4;
        int attributeCount = xmlPullParser.getAttributeCount();
        ho6 ho6Var2 = ho6Var;
        for (int i5 = 0; i5 < attributeCount; i5++) {
            String attributeValue = xmlPullParser.getAttributeValue(i5);
            String attributeName = xmlPullParser.getAttributeName(i5);
            attributeName.getClass();
            switch (attributeName.hashCode()) {
                case -1550943582:
                    if (attributeName.equals("fontStyle")) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1289044182:
                    if (attributeName.equals("extent")) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1224696685:
                    if (attributeName.equals("fontFamily")) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1065511464:
                    if (attributeName.equals("textAlign")) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1008619738:
                    if (attributeName.equals("origin")) {
                        c2 = 4;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -879295043:
                    if (attributeName.equals("textDecoration")) {
                        c2 = 5;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -734428249:
                    if (attributeName.equals("fontWeight")) {
                        c2 = 6;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 3355:
                    if (attributeName.equals("id")) {
                        c2 = 7;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 3511770:
                    if (attributeName.equals("ruby")) {
                        c2 = '\b';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 94842723:
                    if (attributeName.equals("color")) {
                        c2 = '\t';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 109403361:
                    if (attributeName.equals("shear")) {
                        c2 = '\n';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 110138194:
                    if (attributeName.equals("textCombine")) {
                        c2 = 11;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 365601008:
                    if (attributeName.equals("fontSize")) {
                        c2 = '\f';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 921125321:
                    if (attributeName.equals("textEmphasis")) {
                        c2 = '\r';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1115953443:
                    if (attributeName.equals("rubyPosition")) {
                        c2 = 14;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1287124693:
                    if (attributeName.equals("backgroundColor")) {
                        c2 = 15;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1587328867:
                    if (attributeName.equals("displayAlign")) {
                        c2 = 16;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1754920356:
                    if (attributeName.equals("multiRowAlign")) {
                        c2 = 17;
                        break;
                    }
                    c2 = 65535;
                    break;
                default:
                    c2 = 65535;
                    break;
            }
            Layout.Alignment alignment = null;
            switch (c2) {
                case 0:
                    ho6Var2 = a(ho6Var2);
                    ho6Var2.i = "italic".equalsIgnoreCase(attributeValue) ? 1 : 0;
                    break;
                case 1:
                    ho6Var2 = a(ho6Var2);
                    ho6Var2.u = attributeValue;
                    break;
                case 2:
                    ho6Var2 = a(ho6Var2);
                    ho6Var2.a = attributeValue;
                    break;
                case 3:
                    ho6Var2 = a(ho6Var2);
                    String c5 = qv7.c(attributeValue);
                    c5.getClass();
                    switch (c5.hashCode()) {
                        case -1364013995:
                            if (c5.equals("center")) {
                                r9 = 0;
                                break;
                            }
                            r9 = -1;
                            break;
                        case 100571:
                            if (c5.equals("end")) {
                                r9 = 1;
                                break;
                            }
                            r9 = -1;
                            break;
                        case 3317767:
                            if (c5.equals("left")) {
                                r9 = 2;
                                break;
                            }
                            r9 = -1;
                            break;
                        case 108511772:
                            if (c5.equals("right")) {
                                r9 = 3;
                                break;
                            }
                            r9 = -1;
                            break;
                        case 109757538:
                            if (c5.equals("start")) {
                                r9 = 4;
                                break;
                            }
                            r9 = -1;
                            break;
                        default:
                            r9 = -1;
                            break;
                    }
                    switch (r9) {
                        case 0:
                            alignment = Layout.Alignment.ALIGN_CENTER;
                            break;
                        case 1:
                        case 3:
                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                            break;
                        case 2:
                        case 4:
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                            break;
                    }
                    ho6Var2.o = alignment;
                    break;
                case 4:
                    ho6Var2 = a(ho6Var2);
                    ho6Var2.t = attributeValue;
                    break;
                case 5:
                    String c6 = qv7.c(attributeValue);
                    c6.getClass();
                    switch (c6.hashCode()) {
                        case -1461280213:
                            if (c6.equals("nounderline")) {
                                z = 0;
                                break;
                            }
                            z = -1;
                            break;
                        case -1026963764:
                            if (c6.equals("underline")) {
                                z = 1;
                                break;
                            }
                            z = -1;
                            break;
                        case 913457136:
                            if (c6.equals("nolinethrough")) {
                                z = 2;
                                break;
                            }
                            z = -1;
                            break;
                        case 1679736913:
                            if (c6.equals("linethrough")) {
                                z = 3;
                                break;
                            }
                            z = -1;
                            break;
                        default:
                            z = -1;
                            break;
                    }
                    switch (z) {
                        case 0:
                            ho6Var2 = a(ho6Var2);
                            ho6Var2.g = 0;
                            break;
                        case 1:
                            ho6Var2 = a(ho6Var2);
                            ho6Var2.g = 1;
                            break;
                        case 2:
                            ho6Var2 = a(ho6Var2);
                            ho6Var2.f = 0;
                            break;
                        case 3:
                            ho6Var2 = a(ho6Var2);
                            ho6Var2.f = 1;
                            break;
                    }
                case 6:
                    ho6Var2 = a(ho6Var2);
                    ho6Var2.h = "bold".equalsIgnoreCase(attributeValue) ? 1 : 0;
                    break;
                case 7:
                    if ("style".equals(xmlPullParser.getName())) {
                        ho6Var2 = a(ho6Var2);
                        ho6Var2.l = attributeValue;
                        break;
                    } else {
                        break;
                    }
                case '\b':
                    String c7 = qv7.c(attributeValue);
                    c7.getClass();
                    switch (c7.hashCode()) {
                        case -618561360:
                            if (c7.equals("baseContainer")) {
                                c3 = 0;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case -410956671:
                            if (c7.equals("container")) {
                                c3 = 1;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case -250518009:
                            if (c7.equals("delimiter")) {
                                c3 = 2;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case -136074796:
                            if (c7.equals("textContainer")) {
                                c3 = 3;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 3016401:
                            if (c7.equals("base")) {
                                c3 = 4;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 3556653:
                            if (c7.equals("text")) {
                                c3 = 5;
                                break;
                            }
                            c3 = 65535;
                            break;
                        default:
                            c3 = 65535;
                            break;
                    }
                    switch (c3) {
                        case 0:
                        case 4:
                            ho6Var2 = a(ho6Var2);
                            ho6Var2.m = 2;
                            break;
                        case 1:
                            ho6Var2 = a(ho6Var2);
                            ho6Var2.m = 1;
                            break;
                        case 2:
                            ho6Var2 = a(ho6Var2);
                            ho6Var2.m = 4;
                            break;
                        case 3:
                        case 5:
                            ho6Var2 = a(ho6Var2);
                            ho6Var2.m = 3;
                            break;
                    }
                case '\t':
                    ho6Var2 = a(ho6Var2);
                    try {
                        ho6Var2.b = yv0.a(attributeValue, false);
                        ho6Var2.c = true;
                        break;
                    } catch (IllegalArgumentException unused) {
                        xu0.v("Failed parsing color value: ", attributeValue, "TtmlParser");
                        break;
                    }
                case '\n':
                    ho6 a = a(ho6Var2);
                    Matcher matcher = e.matcher(attributeValue);
                    float f2 = Float.MAX_VALUE;
                    if (matcher.matches()) {
                        try {
                            String group = matcher.group(1);
                            group.getClass();
                            f2 = Math.min(100.0f, Math.max(-100.0f, Float.parseFloat(group)));
                        } catch (NumberFormatException e2) {
                            ak7.g("TtmlParser", "Failed to parse shear: " + attributeValue, e2);
                        }
                    } else {
                        xu0.v("Invalid value for shear: ", attributeValue, "TtmlParser");
                    }
                    a.s = f2;
                    ho6Var2 = a;
                    break;
                case 11:
                    String c8 = qv7.c(attributeValue);
                    c8.getClass();
                    if (c8.equals("all")) {
                        ho6Var2 = a(ho6Var2);
                        ho6Var2.q = 1;
                        break;
                    } else if (c8.equals("none")) {
                        ho6Var2 = a(ho6Var2);
                        ho6Var2.q = 0;
                        break;
                    } else {
                        break;
                    }
                case '\f':
                    try { if (false) OpexgramThrow.declare(oa6.class);
                        ho6Var2 = a(ho6Var2);
                        d(attributeValue, ho6Var2);
                        break;
                    } catch (oa6 unused2) {
                        xu0.v("Failed parsing fontSize value: ", attributeValue, "TtmlParser");
                        break;
                    }
                case '\r':
                    ho6Var2 = a(ho6Var2);
                    Pattern pattern = ge6.d;
                    if (attributeValue != null) {
                        String c9 = qv7.c(attributeValue.trim());
                        if (!c9.isEmpty()) {
                            String[] split = TextUtils.split(c9, ge6.d);
                            int length = split.length;
                            ek2 p = length != 0 ? length != 1 ? ek2.p(split.length, (Object[]) split.clone()) : new cw5(split[0]) : nb5.p;
                            String str = (String) is8.a(r09.d(ge6.h, p), "outside");
                            int hashCode2 = str.hashCode();
                            if (hashCode2 == -1392885889) {
                                str.equals("before");
                            } else if (hashCode2 != -1106037339) {
                                if (hashCode2 == 92734940 && str.equals("after")) {
                                    i = 2;
                                    d2 = r09.d(ge6.e, p);
                                    if (d2.isEmpty()) {
                                        cs5 d3 = r09.d(ge6.g, p);
                                        cs5 d4 = r09.d(ge6.f, p);
                                        if (d3.isEmpty() && d4.isEmpty()) {
                                            ge6Var = new ge6(-1, 0, i);
                                        } else {
                                            String str2 = (String) is8.a(d3, "filled");
                                            int hashCode3 = str2.hashCode();
                                            if (hashCode3 == -1274499742) {
                                                str2.equals("filled");
                                            } else if (hashCode3 == 3417674 && str2.equals("open")) {
                                                i2 = 2;
                                                String str3 = (String) is8.a(d4, "circle");
                                                hashCode = str3.hashCode();
                                                if (hashCode != -1360216880) {
                                                    str3.equals("circle");
                                                } else if (hashCode != -905816648) {
                                                    if (hashCode == 99657 && str3.equals("dot")) {
                                                        i3 = 2;
                                                        ge6Var = new ge6(i3, i2, i);
                                                    }
                                                } else if (str3.equals("sesame")) {
                                                    i3 = 3;
                                                    ge6Var = new ge6(i3, i2, i);
                                                }
                                                i3 = 1;
                                                ge6Var = new ge6(i3, i2, i);
                                            }
                                            i2 = 1;
                                            String str32 = (String) is8.a(d4, "circle");
                                            hashCode = str32.hashCode();
                                            if (hashCode != -1360216880) {
                                            }
                                            i3 = 1;
                                            ge6Var = new ge6(i3, i2, i);
                                        }
                                    } else {
                                        String str4 = (String) new nn2(d2).next();
                                        int hashCode4 = str4.hashCode();
                                        if (hashCode4 == 3005871) {
                                            str4.equals("auto");
                                        } else if (hashCode4 == 3387192 && str4.equals("none")) {
                                            i4 = 0;
                                            ge6Var = new ge6(i4, 0, i);
                                        }
                                        i4 = -1;
                                        ge6Var = new ge6(i4, 0, i);
                                    }
                                    ho6Var2.r = ge6Var;
                                    break;
                                }
                            } else if (str.equals("outside")) {
                                i = -2;
                                d2 = r09.d(ge6.e, p);
                                if (d2.isEmpty()) {
                                }
                                ho6Var2.r = ge6Var;
                            }
                            i = 1;
                            d2 = r09.d(ge6.e, p);
                            if (d2.isEmpty()) {
                            }
                            ho6Var2.r = ge6Var;
                        }
                    }
                    ge6Var = null;
                    ho6Var2.r = ge6Var;
                    break;
                case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                    String c10 = qv7.c(attributeValue);
                    c10.getClass();
                    if (c10.equals("before")) {
                        ho6Var2 = a(ho6Var2);
                        ho6Var2.n = 1;
                        break;
                    } else if (c10.equals("after")) {
                        ho6Var2 = a(ho6Var2);
                        ho6Var2.n = 2;
                        break;
                    } else {
                        break;
                    }
                case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                    ho6Var2 = a(ho6Var2);
                    try {
                        ho6Var2.d = yv0.a(attributeValue, false);
                        ho6Var2.e = true;
                        break;
                    } catch (IllegalArgumentException unused3) {
                        xu0.v("Failed parsing background value: ", attributeValue, "TtmlParser");
                        break;
                    }
                case 16:
                    ho6Var2 = a(ho6Var2);
                    ho6Var2.v = attributeValue;
                    break;
                case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                    ho6Var2 = a(ho6Var2);
                    String c11 = qv7.c(attributeValue);
                    c11.getClass();
                    switch (c11.hashCode()) {
                        case -1364013995:
                            if (c11.equals("center")) {
                                c4 = 0;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 100571:
                            if (c11.equals("end")) {
                                c4 = 1;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 3317767:
                            if (c11.equals("left")) {
                                c4 = 2;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 108511772:
                            if (c11.equals("right")) {
                                c4 = 3;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 109757538:
                            if (c11.equals("start")) {
                                c4 = 4;
                                break;
                            }
                            c4 = 65535;
                            break;
                        default:
                            c4 = 65535;
                            break;
                    }
                    switch (c4) {
                        case 0:
                            alignment = Layout.Alignment.ALIGN_CENTER;
                            break;
                        case 1:
                        case 3:
                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                            break;
                        case 2:
                        case 4:
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                            break;
                    }
                    ho6Var2.p = alignment;
                    break;
            }
        }
        return ho6Var2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a9, code lost:

        if (r13.equals("ms") == false) goto L36;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:23:0x00d5. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long i(String str, eo6 eo6Var) {
        try {
        double d2;
        double d3;
        Matcher matcher = b.matcher(str);
        char c2 = 4;
        if (matcher.matches()) {
            String group = matcher.group(1);
            group.getClass();
            double parseLong = Long.parseLong(group) * 3600;
            String minutes = matcher.group(2);
            minutes.getClass();
            double parseLong2 = parseLong + (Long.parseLong(minutes) * 60);
            String seconds = matcher.group(3);
            seconds.getClass();
            double parseLong3 = parseLong2 + Long.parseLong(seconds);
            String group2 = matcher.group(4);
            String frames = matcher.group(5);
            String subFrames = matcher.group(6);
            return (long) ((parseLong3 + (group2 != null ? Double.parseDouble(group2) : 0.0d) + (frames != null ? (float) Long.parseLong(frames) / eo6Var.a : 0.0d) + (subFrames != null ? (Long.parseLong(subFrames) / (double) eo6Var.b) / eo6Var.a : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = c.matcher(str);
        if (!matcher2.matches()) {
            throw new oa6(yz4.j("Malformed time expression: ", str));
        }
        String group3 = matcher2.group(1);
        group3.getClass();
        double parseDouble = Double.parseDouble(group3);
        String group4 = matcher2.group(2);
        group4.getClass();
        switch (group4.hashCode()) {
            case 102:
                if (group4.equals("f")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case 104:
                if (group4.equals("h")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 109:
                if (group4.equals("m")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 116:
                if (group4.equals("t")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case 3494:
                break;
            default:
                c2 = 65535;
                break;
        }
        switch (c2) {
            case 0:
                d2 = eo6Var.a;
                parseDouble /= d2;
                break;
            case 1:
                d3 = 3600.0d;
                parseDouble *= d3;
                break;
            case 2:
                d3 = 60.0d;
                parseDouble *= d3;
                break;
            case 3:
                d2 = eo6Var.c;
                parseDouble /= d2;
                break;
            case 4:
                d2 = 1000.0d;
                parseDouble /= d2;
                break;
        }
        return (long) (parseDouble * 1000000.0d);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public static oe3 j(XmlPullParser xmlPullParser) {
        String a = y39.a(xmlPullParser, "extent");
        if (a == null) {
            return null;
        }
        Matcher matcher = h.matcher(a);
        if (!matcher.matches()) {
            ak7.f("TtmlParser", "Ignoring non-pixel tts extent: ".concat(a));
            return null;
        }
        try {
            String group = matcher.group(1);
            group.getClass();
            int parseInt = Integer.parseInt(group);
            String group2 = matcher.group(2);
            group2.getClass();
            return new oe3(parseInt, Integer.parseInt(group2));
        } catch (NumberFormatException unused) {
            ak7.f("TtmlParser", "Ignoring malformed tts extent: ".concat(a));
            return null;
        }
    }

    @Override // wa6
    public final void C(byte[] bArr, int i, int i2, va6 va6Var, m01 m01Var) {
        lt8.b(t(i, i2, bArr), va6Var, m01Var);
    }

    @Override // wa6
    public final int F() {
        return 1;
    }

    @Override // wa6
    public final void reset() {
    }

    @Override // wa6
    public final ma6 t(int i, int i2, byte[] bArr) {
        Exception e = null;
        ma6 ma6Var;
        ma6 ma6Var2 = null;
        try {
            XmlPullParser newPullParser = this.a.newPullParser();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            HashMap hashMap3 = new HashMap();
            hashMap2.put("", new go6("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
            newPullParser.setInput(new ByteArrayInputStream(bArr, i, i2), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            int eventType = newPullParser.getEventType();
            eo6 eo6Var = n;
            int i3 = 15;
            int i4 = 0;
            wv0 wv0Var = null;
            oe3 oe3Var = null;
            while (eventType != 1) {
                do6 do6Var = (do6) arrayDeque.peek();
                if (i4 == 0) {
                    String name = newPullParser.getName();
                    ma6Var = ma6Var2;
                    if (eventType == 2) {
                        try { if (false) OpexgramThrow.declare(XmlPullParserException.class); if (false) OpexgramThrow.declare(IOException.class);
                            if ("tt".equals(name)) {
                                eo6Var = e(newPullParser);
                                i3 = c(newPullParser);
                                oe3Var = j(newPullParser);
                            }
                            eo6 eo6Var2 = eo6Var;
                            int i5 = i3;
                            oe3 oe3Var2 = oe3Var;
                            if (b(name)) {
                                if ("head".equals(name)) {
                                    f(newPullParser, hashMap, i5, oe3Var2, hashMap2, hashMap3);
                                } else {
                                    try { if (false) OpexgramThrow.declare(oa6.class);
                                        do6 g = g(newPullParser, do6Var, hashMap2, eo6Var2);
                                        arrayDeque.push(g);
                                        if (do6Var != null) {
                                            ArrayList arrayList = do6Var.m;
                                            if (arrayList == null) {
                                                arrayList = new ArrayList();
                                                do6Var.m = arrayList;
                                            }
                                            arrayList.add(g);
                                        }
                                    } catch (oa6 e2) {
                                        ak7.g("TtmlParser", "Suppressing parser error", e2);
                                    }
                                }
                                oe3Var = oe3Var2;
                                i3 = i5;
                                eo6Var = eo6Var2;
                            } else {
                                ak7.e("TtmlParser", "Ignoring unsupported tag: " + newPullParser.getName());
                            }
                            i4++;
                            oe3Var = oe3Var2;
                            i3 = i5;
                            eo6Var = eo6Var2;
                        } catch (IOException e3) {
                            e = e3;
                            cn1.g("Unexpected error when reading input.", e);
                            return ma6Var;
                        } catch (XmlPullParserException e4) {
                            e = e4;
                            cn1.g("Unable to decode source", e);
                            return ma6Var;
                        }
                    } else if (eventType == 4) {
                        do6Var.getClass();
                        do6 a = do6.a(newPullParser.getText());
                        ArrayList arrayList2 = do6Var.m;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                            do6Var.m = arrayList2;
                        }
                        arrayList2.add(a);
                    } else if (eventType == 3) {
                        if (newPullParser.getName().equals("tt")) {
                            do6 do6Var2 = (do6) arrayDeque.peek();
                            do6Var2.getClass();
                            wv0Var = new wv0(do6Var2, hashMap, hashMap2, hashMap3);
                        }
                        arrayDeque.pop();
                    }
                } else {
                    ma6Var = ma6Var2;
                    if (eventType == 2) {
                        i4++;
                    } else if (eventType == 3) {
                        i4--;
                    }
                }
                newPullParser.next();
                eventType = newPullParser.getEventType();
                ma6Var2 = ma6Var;
            }
            ma6Var = ma6Var2;
            wv0Var.getClass();
            return wv0Var;
        } catch (IOException e5) {
            e = e5;
            ma6Var = ma6Var2;
        } catch (XmlPullParserException e6) {
            e = e6;
            ma6Var = ma6Var2;
        }

        return null;
}
}
