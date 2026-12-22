package org.telegram.ui.Opexgram;
import java.io.Closeable;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

public abstract class hv implements r11, Iterator, Closeable {
    public static final gv c = new gv("eof ");
    public q30 a;
    public ArrayList b;

    static {
        x03.a(hv.class);
    }

    public final void a(q30 q30Var) {
        if (q30Var != null) {
            this.b = new ArrayList(this.b);
            q30Var.setParent(this);
            this.b.add(q30Var);
        }
    }

    public final long b() {
        long j = 0;
        for (int i = 0; i < this.b.size(); i++) {
            j += ((q30) this.b.get(i)).getSize();
        }
        return j;
    }

    public final void c(WritableByteChannel writableByteChannel) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((q30) obj).getBox(writableByteChannel);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        q30 q30Var = this.a;
        gv gvVar = c;
        if (q30Var == gvVar) {
            return false;
        }
        if (q30Var != null) {
            return true;
        }
        try {
            if (q30Var == null || q30Var == gvVar) {
                this.a = gvVar;
                throw new NoSuchElementException();
            }
            this.a = q30Var;
            return true;
        } catch (NoSuchElementException unused) {
            this.a = gvVar;
            return false;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        q30 q30Var = this.a;
        gv gvVar = c;
        if (q30Var != null && q30Var != gvVar) {
            this.a = null;
            return q30Var;
        }
        this.a = gvVar;
        bq2.h();
        return null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("[");
        for (int i = 0; i < this.b.size(); i++) {
            if (i > 0) {
                sb.append(";");
            }
            sb.append(((q30) this.b.get(i)).toString());
        }
        sb.append("]");
        return sb.toString();
    }
}
