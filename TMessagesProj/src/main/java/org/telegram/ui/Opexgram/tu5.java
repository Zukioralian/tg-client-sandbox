package org.telegram.ui.Opexgram;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public final class tu5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ zd5 c;
    public final /* synthetic */ OpexgramShortcutInfoCompatSaver d;

    public /* synthetic */ tu5(OpexgramShortcutInfoCompatSaver saver, ArrayList list, zd5 result, byte role) {
        this.a = role;
        this.d = saver;
        this.b = list;
        this.c = result;
    }

    @Override
    public final void run() {
        zd5 result = this.c;
        ArrayList list = this.b;
        OpexgramShortcutInfoCompatSaver saver = this.d;
        if (this.a == 0) {
            int size = list.size();
            for (int index = 0; index < size;) {
                String id = (String) list.get(index++);
                saver.b.remove(id);
                hx2 bitmap = (hx2) saver.c.remove(id);
                if (bitmap != null) {
                    bitmap.cancel(false);
                }
            }
            saver.h(result);
            return;
        }
        int size = list.size();
        for (int index = 0; index < size;) {
            qu5 original = (qu5) list.get(index++);
            Set categories = original.j;
            if (categories == null || categories.isEmpty()) {
                continue;
            }
            IconCompat icon = original.h;
            String resourceName = null;
            String bitmapPath = null;
            if (icon != null) {
                int type = icon.getType();
                if (type == 2) {
                    resourceName = saver.a.getResources().getResourceName(icon.getResId());
                } else if (type == 1 || type == 5) {
                    bitmapPath = new File(saver.g, UUID.randomUUID().toString()).getAbsolutePath();
                }
            }
            qu5 copy = new qu5();
            copy.a = original.a;
            copy.b = original.b;
            copy.c = Arrays.copyOf(original.c, original.c.length);
            copy.d = original.d;
            copy.e = original.e;
            copy.f = original.f;
            copy.g = original.g;
            copy.h = original.h;
            copy.k = original.k;
            copy.l = original.l;
            copy.m = original.m;
            if (original.i != null) {
                copy.i = Arrays.copyOf(original.i, original.i.length);
            }
            if (original.j != null) {
                copy.j = new HashSet(original.j);
            }
            PersistableBundle extras = original.n;
            if (extras != null) {
                copy.n = extras;
            }
            copy.h = null;
            if (TextUtils.isEmpty(copy.e)) {
                bq2.j("Shortcut must have a non-empty label");
                return;
            }
            Intent[] intents = copy.c;
            if (intents == null || intents.length == 0) {
                bq2.j("Shortcut must have an intent");
                return;
            }
            wu5 container = new wu5(copy, resourceName, bitmapPath);
            IconCompat originalIcon = original.h;
            Bitmap bitmap = bitmapPath != null ? originalIcon.getBitmap() : null;
            String id = original.b;
            saver.b.put(id, container);
            if (bitmap != null) {
                gv7 write = new gv7(saver, bitmap, bitmapPath, (byte) 12);
                zd5 written = new zd5();
                saver.e.submit(new z42(written, write, (byte) 11));
                hx2 previous = (hx2) saver.c.put(id, written);
                if (previous != null) {
                    previous.cancel(false);
                }
                written.a(new ad5(this, id, written, (byte) 1), saver.d);
            }
        }
        saver.h(result);
    }
}
