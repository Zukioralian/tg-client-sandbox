package org.telegram.ui.Opexgram;
import java.util.Objects;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

public final class gp2 implements pm1 {
    public final /* synthetic */ byte a;
    public String b;

    public gp2(String str, byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = str;
                break;
            default:
                str.getClass();
                this.b = str;
                break;
        }
    }

    public static CharSequence e(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    @Override // pm1
    public final int a(int i) {
        return -1;
    }

    @Override // pm1
    public final boolean b(int i) {
        return false;
    }

    public final void c(StringBuilder sb, Iterator it) {
        try { if (false) OpexgramThrow.declare(IOException.class);
            if (it.hasNext()) {
                sb.append(e(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) this.b);
                    sb.append(e(it.next()));
                }
            }
        } catch (IOException e) {
            gk3.d(e);
        }
    }

    @Override // pm1
    public final char charAt(int i) {
        return this.b.charAt(i);
    }

    public final String d(List list) {
        Iterator it = list.iterator();
        StringBuilder sb = new StringBuilder();
        c(sb, it);
        return sb.toString();
    }

    @Override // pm1
    public final int length() {
        return this.b.length();
    }

    @Override // pm1
    public final CharSequence subSequence(int i, int i2) {
        return this.b.subSequence(i, i2);
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                return this.b;
            default:
                return super.toString();
        }
    }

    public /* synthetic */ gp2() {
        this.a = (byte) 1;
    }
}
