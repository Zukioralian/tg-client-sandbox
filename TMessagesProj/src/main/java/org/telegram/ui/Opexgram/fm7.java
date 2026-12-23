package org.telegram.ui.Opexgram;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

public abstract class fm7 {
    public static volatile ArrayList a;
    public static final Object b = new Object();

    public static String a(XmlResourceParser parser, String name) {
        String value = parser.getAttributeValue("http://schemas.android.com/apk/res/android", name);
        return value == null ? parser.getAttributeValue(null, name) : value;
    }

    public static dt5 b(XmlResourceParser parser) throws IOException, XmlPullParserException {
        String targetClass = a(parser, "targetClass");
        ArrayList data = new ArrayList();
        ArrayList categories = new ArrayList();
        while (true) {
            int event = parser.next();
            if (event == 1) {
                break;
            }
            if (event == 2) {
                String name = parser.getName();
                name.getClass();
                if (name.equals("data")) {
                    a(parser, "scheme");
                    a(parser, "host");
                    a(parser, "port");
                    a(parser, "path");
                    a(parser, "pathPattern");
                    a(parser, "pathPrefix");
                    data.add(new ct5(a(parser, "mimeType")));
                } else if (name.equals("category")) {
                    categories.add(a(parser, "name"));
                }
            } else if (event == 3 && parser.getName().equals("share-target")) {
                break;
            }
        }
        if (data.isEmpty() || targetClass == null || categories.isEmpty()) {
            return null;
        }
        return new dt5((ct5[]) data.toArray(new ct5[data.size()]), targetClass,
                (String[]) categories.toArray(new String[categories.size()]));
    }

    public static ArrayList c(Context context) {
        ArrayList targets = new ArrayList();
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> activities = context.getPackageManager().queryIntentActivities(intent, 128);
        if (activities != null) {
            for (ResolveInfo resolved : activities) {
                ActivityInfo activity = resolved.activityInfo;
                Bundle metadata = activity.metaData;
                if (metadata == null || !metadata.containsKey("android.app.shortcuts")) {
                    continue;
                }
                ArrayList parsed = new ArrayList();
                XmlResourceParser parser = activity.loadXmlMetaData(context.getPackageManager(), "android.app.shortcuts");
                if (parser == null) {
                    bw0.e(activity.name, "Failed to open android.app.shortcuts meta-data resource of ");
                    return null;
                }
                try {
                    while (true) {
                        int event = parser.next();
                        if (event == 1) {
                            break;
                        }
                        if (event == 2 && parser.getName().equals("share-target")) {
                            dt5 target = b(parser);
                            if (target != null) {
                                parsed.add(target);
                            }
                        }
                    }
                } catch (Exception exception) {
                    Log.e("ShareTargetXmlParser", "Failed to parse the Xml resource: ", exception);
                }
                parser.close();
                targets.addAll(parsed);
            }
        }
        return targets;
    }
}
