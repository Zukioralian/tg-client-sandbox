package org.telegram.ui.Opexgram;
import com.google.android.gms.dynamite.DynamiteModule;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule.DynamiteLoaderClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

public final class mm1 {
    public static Boolean d = null;
    public static String e = null;
    public static boolean f = false;
    public static int g = -1;
    public static Boolean h;
    public static ih9 l;
    public static hj9 m;
    public final Context a;
    public static final ThreadLocal i = new ThreadLocal();
    public static final aa4 j = new aa4((byte) 8);
    public static final kf9 k = new kf9((byte) 26);
    public static final wv3 b = new wv3((byte) 27);
    public static final wv3 c = new wv3((byte) 28);

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void throwUnchecked(Throwable throwable) throws T {
        throw (T) throwable;
    }

    public mm1(Context context) {
        this.a = context;
    }

    public static int a(Context context, String str) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            StringBuilder sb = new StringBuilder(str.length() + 61);
            sb.append("com.google.android.gms.dynamite.descriptors.");
            sb.append(str);
            sb.append(".ModuleDescriptor");
            Class<?> loadClass = classLoader.loadClass(sb.toString());
            Field declaredField = loadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = loadClass.getDeclaredField("MODULE_VERSION");
            if (rx8.a(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            String valueOf = String.valueOf(declaredField.get(null));
            StringBuilder sb2 = new StringBuilder(valueOf.length() + 50 + str.length() + 1);
            sb2.append("Module descriptor id '");
            sb2.append(valueOf);
            sb2.append("' didn't match expected id '");
            sb2.append(str);
            sb2.append("'");
            Log.e("DynamiteModule", sb2.toString());
            return 0;
        } catch (ClassNotFoundException unused) {
            StringBuilder sb3 = new StringBuilder(str.length() + 45);
            sb3.append("Local module descriptor class for ");
            sb3.append(str);
            sb3.append(" not found.");
            Log.w("DynamiteModule", sb3.toString());
            return 0;
        } catch (Exception e2) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e2.getMessage())));
            return 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02f9 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0304 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02fd A[DONT_GENERATE] */
    /* JADX WARN: Type inference failed for: r30v0, types: [wv3] */
    /* JADX WARN: Type inference failed for: r7v1, types: [aa4, java.lang.ThreadLocal] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [android.content.Context] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static mm1 c(Context context, wv3 wv3Var, String str) {
        try {
        int i2;
        mm1 mm1Var;
        int i3;
        xh2 x;
        hj9 hj9Var;
        boolean z;
        xh2 x2;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new km1("null application Context");
        }
        ThreadLocal threadLocal = i;
        tc9 tc9Var = (tc9) threadLocal.get();
        tc9 tc9Var2 = new tc9();
        threadLocal.set(tc9Var2);
        aa4 r7 = j;
        Long l2 = (Long) r7.get();
        long longValue = l2.longValue();
        try {
            r7.set(Long.valueOf(SystemClock.uptimeMillis()));
            ls o = wv3Var.o(context, str, k);
            int i4 = o.a;
            int i5 = o.b;
            StringBuilder sb = new StringBuilder(str.length() + 26 + String.valueOf(i4).length() + 19 + str.length() + 1 + String.valueOf(i5).length());
            sb.append("Considering local module ");
            sb.append(str);
            sb.append(":");
            sb.append(i4);
            sb.append(" and remote module ");
            sb.append(str);
            sb.append(":");
            sb.append(i5);
            Log.i("DynamiteModule", sb.toString());
            int i6 = o.c;
            if (i6 != 0) {
                if (i6 == -1) {
                    if (o.a != 0) {
                        i6 = -1;
                    }
                }
                if (i6 != 1 || o.b != 0) {
                    if (i6 == -1) {
                        Log.i("DynamiteModule", "Selected local version of ".concat(str));
                        mm1 mm1Var2 = new mm1(applicationContext);
                        if (longValue == 0) {
                            r7.remove();
                        } else {
                            r7.set(l2);
                        }
                        Cursor cursor = tc9Var2.a;
                        if (cursor != null) {
                            cursor.close();
                        }
                        threadLocal.set(tc9Var);
                        return mm1Var2;
                    }
                    if (i6 != 1) {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i6).length() + 36);
                        sb2.append("VersionPolicy returned invalid code:");
                        sb2.append(i6);
                        throw new km1(sb2.toString());
                    }
                    try {
                        try { if (false) OpexgramThrow.declare(km1.class);
                            i3 = o.b;
                        } catch (km1 e2) {
                            String message = e2.getMessage();
                            StringBuilder sb3 = new StringBuilder(String.valueOf(message).length() + 30);
                            sb3.append("Failed to load remote module: ");
                            sb3.append(message);
                            Log.w("DynamiteModule", sb3.toString());
                            i2 = o.a;
                            if (i2 != 0 || wv3Var.o(context, str, new ly3(i2)).c != -1) {
                                throw new km1("Remote load failed. No local fallback found.", e2);
                            }
                            Log.i("DynamiteModule", "Selected local version of ".concat(str));
                            mm1Var = new mm1(applicationContext);
                            return mm1Var;
                        }
                    } catch (km1 e3) {
                        String message2 = e3.getMessage();
                        StringBuilder sb32 = new StringBuilder(String.valueOf(message2).length() + 30);
                        sb32.append("Failed to load remote module: ");
                        sb32.append(message2);
                        Log.w("DynamiteModule", sb32.toString());
                        i2 = o.a;
                        if (i2 != 0) {
                        }
                        throw new km1("Remote load failed. No local fallback found.", e3);
                    }
                    try { if (false) OpexgramThrow.declare(RemoteException.class);
                        try { if (false) OpexgramThrow.declare(km1.class); if (false) OpexgramThrow.declare(RemoteException.class);
                            try {
                                synchronized (mm1.class) {
                                    try {
                                        if (!e(context)) {
                                            throw new km1("Remote loading disabled");
                                        }
                                        Boolean bool = d;
                                        if (bool == null) {
                                            throw new km1("Failed to determine which loading route to use.");
                                        }
                                        if (bool.booleanValue()) {
                                            StringBuilder sb4 = new StringBuilder(str.length() + 40 + String.valueOf(i3).length());
                                            sb4.append("Selected remote version of ");
                                            sb4.append(str);
                                            sb4.append(", version >= ");
                                            sb4.append(i3);
                                            Log.i("DynamiteModule", sb4.toString());
                                            synchronized (mm1.class) {
                                                try {
                                                    hj9Var = m;
                                                } finally {
                                                }
                                            }
                                            if (hj9Var == null) {
                                                throw new km1("DynamiteLoaderV2 was not cached.");
                                            }
                                            tc9 tc9Var3 = (tc9) threadLocal.get();
                                            if (tc9Var3 == null || tc9Var3.a == null) {
                                                throw new km1("No result cursor");
                                            }
                                            Context applicationContext2 = context.getApplicationContext();
                                            Cursor cursor2 = tc9Var3.a;
                                            new p44(null);
                                            synchronized (mm1.class) {
                                                try {
                                                    z = g >= 2;
                                                } finally {
                                                }
                                            }
                                            if (z) {
                                                Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                                x2 = hj9Var.y(new p44(applicationContext2), str, i3, new p44(cursor2));
                                            } else {
                                                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                                x2 = hj9Var.x(new p44(applicationContext2), str, i3, new p44(cursor2));
                                            }
                                            Context context2 = (Context) p44.s(x2);
                                            if (context2 == null) {
                                                throw new km1("Failed to get module context");
                                            }
                                            mm1Var = new mm1(context2);
                                        } else {
                                            StringBuilder sb5 = new StringBuilder(str.length() + 40 + String.valueOf(i3).length());
                                            sb5.append("Selected remote version of ");
                                            sb5.append(str);
                                            sb5.append(", version >= ");
                                            sb5.append(i3);
                                            Log.i("DynamiteModule", sb5.toString());
                                            ih9 h2 = h(context);
                                            if (h2 == null) {
                                                throw new km1("Failed to create IDynamiteLoader.");
                                            }
                                            Parcel n = h2.n(h2.p(), 6);
                                            int readInt = n.readInt();
                                            n.recycle();
                                            if (readInt >= 3) {
                                                tc9 tc9Var4 = (tc9) threadLocal.get();
                                                if (tc9Var4 == null) {
                                                    throw new km1("No cached result cursor holder");
                                                }
                                                x = h2.A(new p44(context), str, i3, new p44(tc9Var4.a));
                                            } else if (readInt == 2) {
                                                Log.w("DynamiteModule", "IDynamite loader version = 2");
                                                x = h2.y(new p44(context), str, i3);
                                            } else {
                                                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                                x = h2.x(new p44(context), str, i3);
                                            }
                                            Object s = p44.s(x);
                                            if (s == null) {
                                                throw new km1("Failed to load remote module.");
                                            }
                                            mm1Var = new mm1((Context) s);
                                        }
                                        return mm1Var;
                                    } catch (Throwable th) {
                                        mm1.<RuntimeException>throwUnchecked(th);
                                    }
                                }
                            } catch (Throwable th2) {
                                mm1.<RuntimeException>throwUnchecked(th2);
                            }
                        } catch (RemoteException e4) {
                            throw new km1("Failed to load remote module.", e4);
                        } catch (km1 e5) {
                            throw e5;
                        } catch (Throwable th3) {
                            throw new km1("Failed to load remote module.", th3);
                        }
                    } catch (RemoteException e6) {
                        throw new km1("Failed to load remote module.", e6);
                    } catch (km1 e7) {
                        throw e7;
                    } catch (Throwable th4) {
                        throw new km1("Failed to load remote module.", th4);
                    }
                }
            }
            int i7 = o.a;
            int i8 = o.b;
            StringBuilder sb6 = new StringBuilder(str.length() + 46 + String.valueOf(i7).length() + 23 + String.valueOf(i8).length() + 1);
            sb6.append("No acceptable module ");
            sb6.append(str);
            sb6.append(" found. Local version is ");
            sb6.append(i7);
            sb6.append(" and remote version is ");
            sb6.append(i8);
            sb6.append(".");
            throw new km1(sb6.toString());
        } finally {
            aa4 aa4Var = j;
            if (longValue == 0) {
                aa4Var.remove();
            } else {
                aa4Var.set(l2);
            }
            Cursor cursor3 = tc9Var2.a;
            if (cursor3 != null) {
                cursor3.close();
            }
            i.set(tc9Var);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x017a, code lost:

        if (r4 == false) goto L90;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int d(Context context, String str, boolean z) {
        Field declaredField = null;
        Throwable th;
        RemoteException remoteException;
        int readInt;
        Cursor cursor;
        try {
            synchronized (mm1.class) {
                Boolean bool = d;
                boolean z2 = true;
                Cursor cursor2 = null;
                if (bool == null) {
                    try { if (false) OpexgramThrow.declare(IllegalAccessException.class);
                        declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteModule.DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e2) {
                        String obj = e2.toString();
                        StringBuilder sb = new StringBuilder(obj.length() + 30);
                        sb.append("Failed to load module via V2: ");
                        sb.append(obj);
                        Log.w("DynamiteModule", sb.toString());
                        bool = Boolean.FALSE;
                    }
                    synchronized (declaredField.getDeclaringClass()) {
                        try {
                        ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                        if (classLoader == ClassLoader.getSystemClassLoader()) {
                            bool = Boolean.FALSE;
                        } else if (classLoader != null) {
                            try { if (false) OpexgramThrow.declare(km1.class);
                                g(classLoader);
                            } catch (km1 unused) {
                            }
                            bool = Boolean.TRUE;
                        } else {
                            if (!e(context)) {
                                return 0;
                            }
                            if (!f) {
                                Boolean bool2 = Boolean.TRUE;
                                if (!bool2.equals(null)) {
                                    try { if (false) OpexgramThrow.declare(km1.class);
                                        int f2 = f(context, str, z, true);
                                        String str2 = e;
                                        if (str2 == null || str2.isEmpty()) {
                                            return f2;
                                        }
                                        ClassLoader a = qk7.a();
                                        if (a == null) {
                                            if (Build.VERSION.SDK_INT >= 29) {
                                                String str3 = e;
                                                vy8.h(str3);
                                                a = new dalvik.system.DelegateLastClassLoader(str3, ClassLoader.getSystemClassLoader());
                                            } else {
                                                String str4 = e;
                                                vy8.h(str4);
                                                a = new ex7(str4, ClassLoader.getSystemClassLoader());
                                            }
                                        }
                                        g(a);
                                        declaredField.set(null, a);
                                        d = bool2;
                                        return f2;
                                    } catch (km1 unused2) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    }
                                }
                            }
                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                            bool = Boolean.FALSE;
                        }
                        d = bool;
                        } catch (Throwable _opexEx) {
                            throw OpexgramThrow.sneaky(_opexEx);
                        }
                    }
                }
                if (bool.booleanValue()) {
                    try { if (false) OpexgramThrow.declare(km1.class);
                        return f(context, str, z, false);
                    } catch (km1 e3) {
                        String message = e3.getMessage();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 42);
                        sb2.append("Failed to retrieve remote module version: ");
                        sb2.append(message);
                        Log.w("DynamiteModule", sb2.toString());
                        return 0;
                    }
                }
                ih9 h2 = h(context);
                try {
                    if (h2 == null) {
                        return 0;
                    }
                    try {
                        Parcel n = h2.n(h2.p(), 6);
                        int readInt2 = n.readInt();
                        n.recycle();
                        if (readInt2 >= 3) {
                            ThreadLocal threadLocal = i;
                            tc9 tc9Var = (tc9) threadLocal.get();
                            if (tc9Var != null && (cursor = tc9Var.a) != null) {
                                return cursor.getInt(0);
                            }
                            Cursor cursor3 = (Cursor) p44.s(h2.z(new p44(context), str, z, ((Long) j.get()).longValue()));
                            if (cursor3 != null) {
                                try { if (false) OpexgramThrow.declare(RemoteException.class);
                                    if (cursor3.moveToFirst()) {
                                        readInt = cursor3.getInt(0);
                                        if (readInt > 0) {
                                            tc9 tc9Var2 = (tc9) threadLocal.get();
                                            if (tc9Var2 == null || tc9Var2.a != null) {
                                                z2 = false;
                                            } else {
                                                tc9Var2.a = cursor3;
                                            }
                                        }
                                        cursor2 = cursor3;
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                    }
                                } catch (RemoteException e4) {
                                    remoteException = e4;
                                    cursor2 = cursor3;
                                    String message2 = remoteException.getMessage();
                                    StringBuilder sb3 = new StringBuilder(String.valueOf(message2).length() + 42);
                                    sb3.append("Failed to retrieve remote module version: ");
                                    sb3.append(message2);
                                    Log.w("DynamiteModule", sb3.toString());
                                    if (cursor2 == null) {
                                        return 0;
                                    }
                                    cursor2.close();
                                    return 0;
                                } catch (Throwable th2) {
                                    th = th2;
                                    cursor2 = cursor3;
                                    if (cursor2 == null) {
                                        throw th;
                                    }
                                    cursor2.close();
                                    throw th;
                                }
                            }
                            Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                            if (cursor3 == null) {
                                return 0;
                            }
                            cursor3.close();
                            return 0;
                        }
                        if (readInt2 == 2) {
                            Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                            p44 p44Var = new p44(context);
                            Parcel p = h2.p();
                            zp7.b(p, p44Var);
                            p.writeString(str);
                            p.writeInt(z ? 1 : 0);
                            Parcel n2 = h2.n(p, 5);
                            readInt = n2.readInt();
                            n2.recycle();
                        } else {
                            Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                            p44 p44Var2 = new p44(context);
                            Parcel p2 = h2.p();
                            zp7.b(p2, p44Var2);
                            p2.writeString(str);
                            p2.writeInt(z ? 1 : 0);
                            Parcel n3 = h2.n(p2, 3);
                            readInt = n3.readInt();
                            n3.recycle();
                        }
                        return readInt;
                    } catch (RemoteException e5) {
                        remoteException = e5;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } finally {
        }

        return 0;
        }

    public static boolean e(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(h)) {
            return true;
        }
        boolean z = false;
        if (h == null) {
            ProviderInfo resolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", Build.VERSION.SDK_INT >= 29 ? 268435456 : 0);
            if (k82.b.c(context, 10000000) == 0 && resolveContentProvider != null && "com.google.android.gms".equals(resolveContentProvider.packageName)) {
                z = true;
            }
            h = Boolean.valueOf(z);
            if (z && (applicationInfo = resolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                f = true;
            }
        }
        if (!z) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x012e, code lost:

        if (r6 == false) goto L81;
     */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int f(Context context, String str, boolean z, boolean z2) {
        Throwable th;
        Exception exc;
        MatrixCursor matrixCursor;
        boolean z3;
        Cursor query = null;
        MatrixCursor matrixCursor2 = null;
        try {
            try {
                boolean z4 = true;
                Uri build = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartUptime", String.valueOf(((Long) j.get()).longValue())).build();
                ContentProviderClient acquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(build);
                boolean z5 = false;
                if (acquireUnstableContentProviderClient != null) {
                    try {
                        query = acquireUnstableContentProviderClient.query(build, null, null, null, null);
                    } catch (RemoteException unused) {
                    } catch (Throwable th2) {
                        acquireUnstableContentProviderClient.release();
                        throw th2;
                    }
                    if (query != null) {
                        try {
                            int count = query.getCount();
                            int columnCount = query.getColumnCount();
                            matrixCursor = new MatrixCursor(query.getColumnNames(), count);
                            for (int i2 = 0; i2 < count; i2++) {
                                if (!query.moveToPosition(i2)) {
                                    throw new RemoteException("Cursor read incomplete (ContentProvider dead?)");
                                }
                                Object[] objArr = new Object[columnCount];
                                for (int i3 = 0; i3 < columnCount; i3++) {
                                    int type = query.getType(i3);
                                    if (type == 0) {
                                        objArr[i3] = null;
                                    } else if (type == 1) {
                                        objArr[i3] = Long.valueOf(query.getLong(i3));
                                    } else if (type == 2) {
                                        objArr[i3] = Double.valueOf(query.getDouble(i3));
                                    } else if (type == 3) {
                                        objArr[i3] = query.getString(i3);
                                    } else {
                                        if (type != 4) {
                                            throw new RemoteException("Unknown column type");
                                        }
                                        objArr[i3] = query.getBlob(i3);
                                    }
                                }
                                matrixCursor.addRow(objArr);
                            }
                            query.close();
                            acquireUnstableContentProviderClient.release();
                            if (matrixCursor != null) {
                                try {
                                    if (matrixCursor.moveToFirst()) {
                                        int i4 = matrixCursor.getInt(0);
                                        if (i4 > 0) {
                                            synchronized (mm1.class) {
                                                e = matrixCursor.getString(2);
                                                int columnIndex = matrixCursor.getColumnIndex("loaderVersion");
                                                if (columnIndex >= 0) {
                                                    g = matrixCursor.getInt(columnIndex);
                                                }
                                                int columnIndex2 = matrixCursor.getColumnIndex("disableStandaloneDynamiteLoader2");
                                                if (columnIndex2 >= 0) {
                                                    z3 = matrixCursor.getInt(columnIndex2) != 0;
                                                    f = z3;
                                                } else {
                                                    z3 = false;
                                                }
                                            }
                                            tc9 tc9Var = (tc9) i.get();
                                            if (tc9Var == null || tc9Var.a != null) {
                                                z4 = false;
                                            } else {
                                                tc9Var.a = matrixCursor;
                                            }
                                            z5 = z3;
                                        }
                                        matrixCursor2 = matrixCursor;
                                        if (z2 && z5) {
                                            throw new km1("forcing fallback to container DynamiteLoader impl");
                                        }
                                        if (matrixCursor2 != null) {
                                            matrixCursor2.close();
                                        }
                                        return i4;
                                    }
                                } catch (Exception e2) {
                                    exc = e2;
                                    if (exc instanceof km1) {
                                        throw exc;
                                    }
                                    String message = exc.getMessage();
                                    StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 25);
                                    sb.append("V2 version check failed: ");
                                    sb.append(message);
                                    throw new km1(sb.toString(), exc);
                                } catch (Throwable th3) {
                                    th = th3;
                                    matrixCursor2 = matrixCursor;
                                    if (matrixCursor2 == null) {
                                        throw th;
                                    }
                                    matrixCursor2.close();
                                    throw th;
                                }
                            }
                            Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                            throw new km1("Failed to connect to dynamite module ContentResolver.");
                        } finally {
                        }
                    }
                    acquireUnstableContentProviderClient.release();
                }
                matrixCursor = null;
                if (matrixCursor != null) {
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new km1("Failed to connect to dynamite module ContentResolver.");
            } catch (Exception e3) {
                exc = e3;
            }
        } catch (Throwable th4) {
            th = th4;
        }

        return 0;
        }

    public static void g(ClassLoader classLoader) {
        try {
        try {
            hj9 hj9Var = null;
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder != null) {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                hj9Var = queryLocalInterface instanceof hj9 ? (hj9) queryLocalInterface : new hj9(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2", (byte) 4);
            }
            m = hj9Var;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e2) {
            throw new km1("Failed to instantiate dynamite loader", e2);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public static ih9 h(Context context) {
        ih9 ih9Var;
        synchronized (mm1.class) {
            ih9 ih9Var2 = l;
            if (ih9Var2 != null) {
                return ih9Var2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    ih9Var = null;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    ih9Var = queryLocalInterface instanceof ih9 ? (ih9) queryLocalInterface : new ih9(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader", (byte) 4);
                }
                if (ih9Var != null) {
                    l = ih9Var;
                    return ih9Var;
                }
            } catch (Exception e2) {
                String message = e2.getMessage();
                StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 45);
                sb.append("Failed to load IDynamiteLoader from GmsCore: ");
                sb.append(message);
                Log.e("DynamiteModule", sb.toString());
            }
            return null;
        }
    }

    public final IBinder b(String str) {
        try {
        try {
            return (IBinder) this.a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e2) {
            throw new km1("Failed to instantiate module class: ".concat(str), e2);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }
}
