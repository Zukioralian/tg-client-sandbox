package org.telegram.ui.Opexgram;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import com.google.android.gms.tasks.OnFailureListener;
import org.telegram.ui.Components.Paint.Views.PhotoView;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;

public final /* synthetic */ class e94 implements AlertDialog.OnButtonClickListener, OnFailureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e94(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onFailure(Exception exc) {
        ((PhotoView) this.b).opex_lambda$segmentImage$3((Bitmap) this.c, exc);
    }

    @Override
    public final void onClick(AlertDialog alertDialog, int i) {
        switch (this.a) {
            case 2:
                BaseFragment baseFragment = (BaseFragment) this.b;
                bo boVar = (bo) this.c;
                Activity parentActivity = baseFragment == null ? null : baseFragment.getParentActivity();
                if (parentActivity == null) {
                    return;
                }
                boolean ok = false;
                if (boVar != null) {
                    JSONObject prefs = ((JSONObject) boVar.b).optJSONObject("prefs");
                    if (prefs != null) {
                        uf4.e();
                        pe4.d();
                        xl4.i();
                        nh4.f();
                        fj4.c();
                        fp4.e();
                        gh4.b();
                        Iterator<String> keys = prefs.keys();
                        while (keys.hasNext()) {
                            String name = keys.next();
                            JSONObject prefsObj = prefs.optJSONObject(name);
                            if (prefsObj == null) {
                                continue;
                            }
                            if ("mainconfig".equals(name)) {
                                try {
                                    SharedPreferences.Editor edit = ApplicationLoader.applicationContext.getSharedPreferences("mainconfig", 0).edit();
                                    HashMap f = qa4.f(prefsObj);
                                    for (String key : qa4.d) {
                                        Object value = f.get(key);
                                        if (value == null) {
                                            edit.remove(key);
                                        } else {
                                            qa4.d(edit, key, value);
                                        }
                                    }
                                    ok |= edit.commit();
                                } catch (Throwable th) {
                                    FileLog.e("OpexgramBackup: cannot restore the shared settings", th);
                                    ok |= false;
                                }
                            } else if (!TextUtils.isEmpty(name)) {
                                boolean skip = false;
                                for (String prefix : qa4.b) {
                                    if (name.startsWith(prefix)) {
                                        skip = true;
                                        break;
                                    }
                                }
                                if (!skip && name.startsWith("opexgram_")) {
                                    try {
                                        SharedPreferences sp = ApplicationLoader.applicationContext.getSharedPreferences(name, 0);
                                        HashMap keep = new HashMap();
                                        for (Map.Entry<String, ?> entry : sp.getAll().entrySet()) {
                                            if (qa4.c(entry.getKey())) {
                                                keep.put(entry.getKey(), entry.getValue());
                                            }
                                        }
                                        SharedPreferences.Editor edit = sp.edit();
                                        edit.clear();
                                        for (Map.Entry entry2 : ((Map<?, ?>) qa4.f(prefsObj)).entrySet()) {
                                            qa4.d(edit, (String) entry2.getKey(), entry2.getValue());
                                        }
                                        for (Map.Entry entry3 : ((Map<?, ?>) keep).entrySet()) {
                                            qa4.d(edit, (String) entry3.getKey(), entry3.getValue());
                                        }
                                        ok |= edit.commit();
                                    } catch (Throwable th2) {
                                        FileLog.e("OpexgramBackup: cannot restore " + name, th2);
                                        ok |= false;
                                    }
                                }
                            }
                        }
                    }
                }
                if (ok) {
                    sa4.c(parentActivity);
                } else {
                    sa4.b(R.string.OpexgramBackupImportFailed, baseFragment);
                }
                return;
            case 5:
                ah4 ah4Var = (ah4) this.b;
                og4 og4Var = (og4) this.c;
                String fontId = og4Var.a;
                sg4.b();
                boolean wasCurrent = fontId.equals(sg4.b);
                int i2 = xg4.a;
                synchronized (sg4.class) {
                    sg4.b();
                    ArrayList arrayList = new ArrayList(sg4.c);
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (((rg4) arrayList.get(size)).a.equals(fontId)) {
                            arrayList.remove(size);
                        }
                    }
                    sg4.c = Collections.unmodifiableList(arrayList);
                    if (fontId.equals(sg4.b)) {
                        sg4.b = "system";
                    }
                    try {
                        sg4.a().apply();
                    } catch (Throwable unused3) {
                    }
                }
                bh4.a(fontId);
                File file = og4.a(fontId);
                if (file.exists() && !file.delete()) {
                    FileLog.e("OpexgramFontImport: cannot remove " + file);
                }
                if (wasCurrent && ah4Var.a != null) {
                    sg4.b();
                    ah4Var.a.a(sg4.b, true);
                }
                if (ah4Var.listView != null) {
                    ah4Var.listView.adapter.update(true);
                }
                sg4.b();
                ah4Var.g(sg4.b);
                return;
            default:
                return;
        }
    }
}
