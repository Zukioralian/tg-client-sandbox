package org.telegram.ui.Opexgram;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class OpexgramShortcutInfoCompatSaver extends su5 {
    public static final Object h = new Object();
    public static volatile OpexgramShortcutInfoCompatSaver i;
    public final Context a;
    public final qi b = new qi(0);
    public final qi c = new qi(0);
    public final ThreadPoolExecutor d;
    public final ThreadPoolExecutor e;
    public final File f;
    public final File g;

    public OpexgramShortcutInfoCompatSaver(Context context, ThreadPoolExecutor cache, ThreadPoolExecutor disk) {
        this.a = context.getApplicationContext();
        this.d = cache;
        this.e = disk;
        File directory = new File(context.getFilesDir(), "ShortcutInfoCompatSaver_share_targets");
        this.g = new File(directory, "ShortcutInfoCompatSaver_share_targets_bitmaps");
        this.f = new File(directory, "targets.xml");
        cache.submit(new gv7(this, directory, false, (byte) 11));
    }

    public static void f(File file) {
        if ((!file.exists() || file.isDirectory() || file.delete()) && !file.exists()) {
            file.mkdirs();
        }
    }

    public static OpexgramShortcutInfoCompatSaver getInstance(Context context) {
        if (i == null) {
            synchronized (h) {
                if (i == null) {
                    TimeUnit unit = TimeUnit.SECONDS;
                    i = new OpexgramShortcutInfoCompatSaver(context,
                            new ThreadPoolExecutor(0, 1, 20L, unit, new LinkedBlockingQueue()),
                            new ThreadPoolExecutor(0, 1, 20L, unit, new LinkedBlockingQueue()));
                }
            }
        }
        return i;
    }

    @Override
    public final Object a(List list) {
        ArrayList copies = new ArrayList(list.size());
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            qu5 original = (qu5) iterator.next();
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
            if (TextUtils.isEmpty(copy.e)) {
                bq2.j("Shortcut must have a non-empty label");
                return null;
            }
            Intent[] intents = copy.c;
            if (intents == null || intents.length == 0) {
                bq2.j("Shortcut must have an intent");
                return null;
            }
            copies.add(copy);
        }
        zd5 result = new zd5();
        this.d.submit(new tu5(this, copies, result, (byte) 1));
        return result;
    }

    @Override
    public final List b() throws InterruptedException, ExecutionException {
        return (List) this.d.submit(new yv3(this, (byte) 1)).get();
    }

    @Override
    public final Object c() {
        zd5 result = new zd5();
        this.d.submit(new z42(this, result, false, (byte) 10));
        return result;
    }

    @Override
    public final Object d(List list) {
        ArrayList ids = new ArrayList(list);
        zd5 result = new zd5();
        this.d.submit(new tu5(this, ids, result, (byte) 0));
        return result;
    }

    public final void e(ArrayList containers) {
        ArrayList paths = new ArrayList();
        int size = containers.size();
        for (int index = 0; index < size;) {
            wu5 container = (wu5) containers.get(index++);
            if (!TextUtils.isEmpty(container.b)) {
                paths.add(container.b);
            }
        }
        for (File file : this.g.listFiles()) {
            if (!paths.contains(file.getAbsolutePath())) {
                file.delete();
            }
        }
    }

    public final IconCompat g(String id) throws InterruptedException, ExecutionException {
        Context context = this.a;
        wu5 container = (wu5) this.d.submit(new uu5(this, id)).get();
        if (container == null) {
            return null;
        }
        String resourceName = container.a;
        if (!TextUtils.isEmpty(resourceName)) {
            int resourceId;
            try {
                resourceId = context.getResources().getIdentifier(resourceName, null, null);
            } catch (Exception unused) {
                resourceId = 0;
            }
            if (resourceId != 0) {
                return IconCompat.createWithResource(context, resourceId);
            }
        }
        if (TextUtils.isEmpty(container.b)) {
            return null;
        }
        Bitmap bitmap = (Bitmap) this.e.submit(new yv3(container, (byte) 2)).get();
        if (bitmap != null) {
            return IconCompat.createWithBitmap(bitmap);
        }
        return null;
    }

    public final void h(zd5 result) {
        ArrayList containers = new ArrayList(this.b.values());
        gv7 write = new gv7(this, containers, false, (byte) 10);
        zd5 written = new zd5();
        this.e.submit(new z42(written, write, (byte) 11));
        written.a(new z42(written, result, (byte) 9), this.d);
    }
}
