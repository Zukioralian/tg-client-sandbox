package org.telegram.ui.Opexgram;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;

public final class js6 implements xb6 {
    public final byte a;
    public final ni5 b;

    public js6(ni5 ni5Var, byte b) {
        this.a = b;
        this.b = ni5Var;
    }

    public final Object b() {
        SQLiteDatabase a;
        byte b = this.a;
        ni5 ni5Var = this.b;
        switch (b) {
            case 0:
                ni5Var.getClass();
                int i = ju0.e;
                ir5 ir5Var = new ir5((byte) 8, false);
                ir5Var.c = null;
                ir5Var.d = new ArrayList();
                ir5Var.e = null;
                ir5Var.b = "";
                HashMap hashMap = new HashMap();
                a = ni5Var.a();
                a.beginTransaction();
                try {
                    ju0 ju0Var = (ju0) ni5.h(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new pi1(ni5Var, hashMap, ir5Var, (byte) 25));
                    a.setTransactionSuccessful();
                    return ju0Var;
                } finally {
                }
            default:
                long f = ni5Var.b.f() - ni5Var.d.d;
                a = ni5Var.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(f)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        try {
                            ni5Var.e(rawQuery.getInt(0), r03.MESSAGE_TOO_OLD, rawQuery.getString(1));
                        } catch (Throwable th) {
                            rawQuery.close();
                            throw th;
                        }
                    }
                    rawQuery.close();
                    int delete = a.delete("events", "timestamp_ms < ?", strArr);
                    a.setTransactionSuccessful();
                    a.endTransaction();
                    return Integer.valueOf(delete);
                } finally {
                }
        }
    }
}
