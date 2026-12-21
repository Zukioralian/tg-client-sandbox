package org.telegram.ui.Opexgram;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;

public final class c81 implements oe5, Iterable, Closeable {
    public final DataHolder a;
    public boolean b = false;
    public ArrayList c;
    public final Status d;

    public c81(DataHolder dataHolder) {
        this.a = dataHolder;
        this.d = new Status(dataHolder.e, null, null, null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        DataHolder dataHolder = this.a;
        if (dataHolder != null) {
            dataHolder.close();
        }
    }

    @Override // oe5
    public final Status g() {
        return this.d;
    }

    public final int i(int i) {
        if (i >= 0 && i < this.c.size()) {
            return ((Integer) this.c.get(i)).intValue();
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 42);
        sb.append("Position ");
        sb.append(i);
        sb.append(" is out of bounds for this buffer");
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new s1(this);
    }

    public final void j() {
        synchronized (this) {
            if (!this.b) {
                DataHolder dataHolder = this.a;
                vy8.h(dataHolder);
                int i = dataHolder.l;
                ArrayList arrayList = new ArrayList();
                this.c = arrayList;
                if (i > 0) {
                    arrayList.add(0);
                    int b = this.a.b(0);
                    DataHolder dataHolder2 = this.a;
                    dataHolder2.c(0, "path");
                    String string = dataHolder2.d[b].getString(0, dataHolder2.c.getInt("path"));
                    for (int i2 = 1; i2 < i; i2++) {
                        int b2 = this.a.b(i2);
                        DataHolder dataHolder3 = this.a;
                        dataHolder3.c(i2, "path");
                        String string2 = dataHolder3.d[b2].getString(i2, dataHolder3.c.getInt("path"));
                        if (string2 == null) {
                            StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 60 + String.valueOf(b2).length());
                            sb.append("Missing value for markerColumn: ");
                            sb.append("path");
                            sb.append(", at row: ");
                            sb.append(i2);
                            sb.append(", for window: ");
                            sb.append(b2);
                            throw new NullPointerException(sb.toString());
                        }
                        if (!string2.equals(string)) {
                            this.c.add(Integer.valueOf(i2));
                            string = string2;
                        }
                    }
                }
                this.b = true;
            }
        }
    }
}
