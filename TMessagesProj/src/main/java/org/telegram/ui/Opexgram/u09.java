package org.telegram.ui.Opexgram;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import android.util.Xml;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlSerializer;

public abstract class u09 {
    public static String a(XmlPullParser xmlPullParser, String str) {
        String attributeValue = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str);
        return attributeValue == null ? xmlPullParser.getAttributeValue(null, str) : attributeValue;
    }

    public static qi b(File file, Context context) {
        wu5 c;
        qi qiVar = new qi(0);
        try {
            try (FileInputStream fileInputStream = new FileInputStream(file)) {
                if (file.exists()) {
                    XmlPullParser newPullParser = Xml.newPullParser();
                    newPullParser.setInput(fileInputStream, "UTF_8");
                    while (true) {
                        int next = newPullParser.next();
                        if (next == 1) {
                            break;
                        }
                        if (next == 2 && newPullParser.getName().equals("target") && (c = c(newPullParser, context)) != null) {
                            qiVar.put(c.c.b, c);
                        }
                    }
                }
                return qiVar;
            }
        } catch (Exception e) {
            file.delete();
            Log.e("ShortcutInfoCompatSaver", "Failed to load saved values from file " + file.getAbsolutePath() + ". Old state removed, new added", e);
            return qiVar;
        }
    }

    public static wu5 c(XmlPullParser xmlPullParser, Context context) throws java.io.IOException, org.xmlpull.v1.XmlPullParserException {
        wu5 wu5Var;
        Intent intent;
        if (!xmlPullParser.getName().equals("target")) {
            return null;
        }
        String a = a(xmlPullParser, "id");
        String a2 = a(xmlPullParser, "short_label");
        if (TextUtils.isEmpty(a) || TextUtils.isEmpty(a2)) {
            return null;
        }
        int parseInt = Integer.parseInt(a(xmlPullParser, "rank"));
        String a3 = a(xmlPullParser, "long_label");
        String a4 = a(xmlPullParser, "disabled_message");
        String a5 = a(xmlPullParser, "component");
        ComponentName unflattenFromString = TextUtils.isEmpty(a5) ? null : ComponentName.unflattenFromString(a5);
        String a6 = a(xmlPullParser, "icon_resource_name");
        String a7 = a(xmlPullParser, "icon_bitmap_path");
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                wu5Var = null;
                break;
            }
            if (next != 2) {
                wu5Var = null;
                if (next == 3 && xmlPullParser.getName().equals("target")) {
                    break;
                }
            } else {
                String name = xmlPullParser.getName();
                name.getClass();
                if (name.equals("intent")) {
                    String a8 = a(xmlPullParser, "action");
                    String a9 = a(xmlPullParser, "targetPackage");
                    String a10 = a(xmlPullParser, "targetClass");
                    if (a8 == null) {
                        intent = null;
                    } else {
                        intent = new Intent(a8);
                        if (!TextUtils.isEmpty(a9) && !TextUtils.isEmpty(a10)) {
                            intent.setClassName(a9, a10);
                        }
                    }
                    if (intent != null) {
                        arrayList.add(intent);
                    }
                } else if (name.equals("categories")) {
                    String a11 = a(xmlPullParser, "name");
                    if (!TextUtils.isEmpty(a11)) {
                        hashSet.add(a11);
                    }
                }
            }
        }
        qu5 qu5Var = new qu5();
        qu5Var.a = context;
        qu5Var.b = a;
        qu5Var.e = a2;
        qu5Var.m = parseInt;
        if (!TextUtils.isEmpty(a3)) {
            qu5Var.f = a3;
        }
        if (!TextUtils.isEmpty(a4)) {
            qu5Var.g = a4;
        }
        if (unflattenFromString != null) {
            qu5Var.d = unflattenFromString;
        }
        if (!arrayList.isEmpty()) {
            qu5Var.c = (Intent[]) arrayList.toArray(new Intent[0]);
        }
        if (!hashSet.isEmpty()) {
            ri riVar = new ri(0);
            riVar.addAll(hashSet);
            qu5Var.j = riVar;
        }
        if (TextUtils.isEmpty(qu5Var.e)) {
            bq2.j("Shortcut must have a non-empty label");
            return wu5Var;
        }
        Intent[] intentArr = qu5Var.c;
        if (intentArr != null && intentArr.length != 0) {
            return new wu5(qu5Var, a6, a7);
        }
        bq2.j("Shortcut must have an intent");
        return wu5Var;
    }

    public static void d(XmlSerializer xmlSerializer, String str, String str2) throws java.io.IOException {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        xmlSerializer.attribute(null, str, str2);
    }

    public static void e(XmlSerializer xmlSerializer, wu5 wu5Var) throws java.io.IOException {
        xmlSerializer.startTag(null, "target");
        qu5 qu5Var = wu5Var.c;
        String str = wu5Var.b;
        String str2 = wu5Var.a;
        d(xmlSerializer, "id", qu5Var.b);
        d(xmlSerializer, "short_label", qu5Var.e.toString());
        d(xmlSerializer, "rank", Integer.toString(qu5Var.m));
        if (!TextUtils.isEmpty(qu5Var.f)) {
            d(xmlSerializer, "long_label", qu5Var.f.toString());
        }
        if (!TextUtils.isEmpty(qu5Var.g)) {
            d(xmlSerializer, "disabled_message", qu5Var.g.toString());
        }
        ComponentName componentName = qu5Var.d;
        if (componentName != null) {
            d(xmlSerializer, "component", componentName.flattenToString());
        }
        if (!TextUtils.isEmpty(str2)) {
            d(xmlSerializer, "icon_resource_name", str2);
        }
        if (!TextUtils.isEmpty(str)) {
            d(xmlSerializer, "icon_bitmap_path", str);
        }
        Intent[] intentArr = qu5Var.c;
        for (Intent intent : (Intent[]) Arrays.copyOf(intentArr, intentArr.length)) {
            xmlSerializer.startTag(null, "intent");
            d(xmlSerializer, "action", intent.getAction());
            if (intent.getComponent() != null) {
                d(xmlSerializer, "targetPackage", intent.getComponent().getPackageName());
                d(xmlSerializer, "targetClass", intent.getComponent().getClassName());
            }
            xmlSerializer.endTag(null, "intent");
        }
        for (Object category : qu5Var.j) {
            String str3 = (String) category;
            if (!TextUtils.isEmpty(str3)) {
                xmlSerializer.startTag(null, "categories");
                d(xmlSerializer, "name", str3);
                xmlSerializer.endTag(null, "categories");
            }
        }
        xmlSerializer.endTag(null, "target");
    }
}
