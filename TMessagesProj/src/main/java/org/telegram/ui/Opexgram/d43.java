package org.telegram.ui.Opexgram;
import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Arrays;
import org.json.JSONObject;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.Utilities;

public abstract class d43 {
    public static int a;

    static {
    }

    public static File a(String str) {
        File filesDirFixed;
        if (TextUtils.isEmpty(str) || (filesDirFixed = ApplicationLoader.getFilesDirFixed("opexgram/lyrics")) == null) {
            return null;
        }
        return new File(filesDirFixed, Utilities.MD5(str) + ".json");
    }

    public static void b(String str, c43 c43Var) {
        File[] listFiles;
        if (c43Var != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("v", 4);
                if (c43Var.h) {
                    jSONObject.put("miss", System.currentTimeMillis());
                } else {
                    jSONObject.put("synced", c43Var.a);
                    jSONObject.put("file", c43Var.b);
                    jSONObject.put("plain", c43Var.c);
                    jSONObject.put("source", c43Var.d);
                    jSONObject.put("artist", c43Var.e);
                    jSONObject.put("track", c43Var.f);
                    jSONObject.put("duration", c43Var.g);
                    if (c43Var.i) {
                        jSONObject.put("weak", System.currentTimeMillis());
                    }
                }
                File a2 = a(str);
                if (a2 != null) {
                    FileOutputStream fileOutputStream = new FileOutputStream(a2);
                    try {
                        fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
                        fileOutputStream.close();
                        int i = a + 1;
                        a = i;
                        if (i >= 20) {
                            a = 0;
                            File filesDirFixed = ApplicationLoader.getFilesDirFixed("opexgram/lyrics");
                            if (filesDirFixed == null || (listFiles = filesDirFixed.listFiles()) == null || listFiles.length <= 300) {
                                return;
                            }
                            Arrays.sort(listFiles, new hf3((byte) 10));
                            for (int i2 = 0; i2 < listFiles.length - 300; i2++) {
                                listFiles[i2].delete();
                            }
                        }
                    } finally {
                    }
                }
            } catch (Throwable th) {
                FileLog.e(th, false);
            }
        }
    }
}
