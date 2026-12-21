package org.telegram.ui.Opexgram;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import java.util.Objects;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public final class ni5 implements Closeable {
    public static final lp1 f = new lp1("proto");
    public final kk5 a;
    public final pu0 b;
    public final pu0 c;
    public final ir d;
    public final z45 e;

    public ni5(pu0 pu0Var, pu0 pu0Var2, ir irVar, kk5 kk5Var, z45 z45Var) {
        this.a = kk5Var;
        this.b = pu0Var;
        this.c = pu0Var2;
        this.d = irVar;
        this.e = z45Var;
    }

    public static Long b(SQLiteDatabase sQLiteDatabase, zr zrVar) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(zrVar.a, String.valueOf(p05.a(zrVar.c))));
        byte[] bArr = zrVar.b;
        if (bArr != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(bArr, 0));
        } else {
            sb.append(" and extras is null");
        }
        Cursor query = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            return !query.moveToNext() ? null : Long.valueOf(query.getLong(0));
        } finally {
            query.close();
        }
    }

    public static String g(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((rr) it.next()).a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object h(Cursor cursor, li5 li5Var) {
        try {
            return li5Var.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public final SQLiteDatabase a() {
        kk5 kk5Var = this.a;
        Objects.requireNonNull(kk5Var);
        pu0 pu0Var = this.c;
        long f2 = pu0Var.f();
        while (true) {
            try {
                return kk5Var.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e) {
                if (pu0Var.f() >= this.d.c + f2) {
                    throw new wb6("Timed out while trying to open db.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    public final Object c(li5 li5Var) {
        SQLiteDatabase a = a();
        a.beginTransaction();
        try {
            Object apply = li5Var.apply(a);
            a.setTransactionSuccessful();
            return apply;
        } finally {
            a.endTransaction();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    public final ArrayList d(SQLiteDatabase sQLiteDatabase, zr zrVar, int i) {
        ArrayList arrayList = new ArrayList();
        Long b = b(sQLiteDatabase, zrVar);
        if (b == null) {
            return arrayList;
        }
        h(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{b.toString()}, null, null, null, String.valueOf(i)), new pi1((Object) this, (Object) arrayList, (Object) zrVar, (byte) 24));
        return arrayList;
    }

    public final void e(long j, r03 r03Var, String str) {
        c(new r10((Object) str, (Object) r03Var, j, (byte) 9));
    }

    public final Object f(xb6 xb6Var) {
        SQLiteDatabase a = a();
        pu0 pu0Var = this.c;
        long f2 = pu0Var.f();
        while (true) {
            try {
                a.beginTransaction();
                try {
                    Object b = xb6Var.b();
                    a.setTransactionSuccessful();
                    return b;
                } finally {
                    a.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e) {
                if (pu0Var.f() >= this.d.c + f2) {
                    throw new wb6("Timed out while trying to acquire the lock.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }
}
