package org.telegram.ui.Opexgram;
import org.xmlpull.v1.XmlPullParser;

public abstract class y39 {
    public static String a(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if (xmlPullParser.getAttributeName(i).equals(str)) {
                return xmlPullParser.getAttributeValue(i);
            }
        }
        return null;
    }

    public static boolean b(XmlPullParser xmlPullParser, String str) {
        try {
        return xmlPullParser.getEventType() == 3 && xmlPullParser.getName().equals(str);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public static boolean c(XmlPullParser xmlPullParser, String str) {
        try {
        return xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals(str);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
