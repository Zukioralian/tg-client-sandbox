package org.telegram.ui.Opexgram;
import com.google.android.gms.common.data.DataHolder;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class s1 implements Iterator {
    public final /* synthetic */ byte a;
    public int b;
    public final Object c;

    public s1(c81 c81Var) {
        this.a = (byte) 3;
        this.c = c81Var;
        this.b = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (this.b < ((v1) obj).g()) {
                    break;
                }
                break;
            case 1:
                if (this.b < ((Object[]) obj).length) {
                    break;
                }
                break;
            case 2:
                if (this.b < ((ol) obj).a) {
                    break;
                }
                break;
            default:
                int i = this.b;
                ((c81) obj).j();
                if (i < r3.c.size() - 1) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int intValue;
        int intValue2;
        byte b = this.a;
        Object obj = this.c;
        int i = 1;
        switch (b) {
            case 0:
                if (!hasNext()) {
                    bq2.h();
                    return null;
                }
                int i2 = this.b;
                this.b = i2 + 1;
                return ((v1) obj).get(i2);
            case 1:
                try {
                    int i3 = this.b;
                    this.b = i3 + 1;
                    return ((Object[]) obj)[i3];
                } catch (ArrayIndexOutOfBoundsException e) {
                    this.b--;
                    throw new NoSuchElementException(e.getMessage());
                }
            case 2:
                ol olVar = (ol) obj;
                String[] strArr = olVar.c;
                int i4 = this.b;
                String str = strArr[i4];
                String str2 = olVar.b[i4];
                if (str == null) {
                    str = "";
                }
                nl nlVar = new nl();
                if (str2 == null) {
                    bq2.j("Object must not be null");
                    return null;
                }
                nlVar.a = str2.trim();
                if (str2.length() == 0) {
                    bq2.j("String must not be empty");
                    return null;
                }
                nlVar.b = str;
                nlVar.c = olVar;
                this.b++;
                return nlVar;
            default:
                if (!hasNext()) {
                    int i5 = this.b;
                    throw new NoSuchElementException(xu0.r(i5, "Cannot advance the iterator beyond ", new StringBuilder(String.valueOf(i5).length() + 35)));
                }
                c81 c81Var = (c81) obj;
                int i6 = this.b;
                int i7 = i6 + 1;
                this.b = i7;
                DataHolder dataHolder = c81Var.a;
                c81Var.j();
                int i8 = c81Var.i(i7);
                byte b2 = 0;
                if (i7 < 0 || i7 == c81Var.c.size()) {
                    i = 0;
                } else {
                    if (i7 == c81Var.c.size() - 1) {
                        vy8.h(dataHolder);
                        intValue = dataHolder.getCount();
                        intValue2 = ((Integer) c81Var.c.get(i7)).intValue();
                    } else {
                        intValue = ((Integer) c81Var.c.get(i6 + 2)).intValue();
                        intValue2 = ((Integer) c81Var.c.get(i7)).intValue();
                    }
                    int i9 = intValue - intValue2;
                    if (i9 == 1) {
                        int i10 = c81Var.i(i7);
                        vy8.h(dataHolder);
                        dataHolder.getWindowIndex(i10);
                    } else {
                        i = i9;
                    }
                }
                return new fy7(dataHolder, i8, i, b2);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                ol olVar = (ol) this.c;
                int i = this.b;
                int i2 = i - 1;
                this.b = i2;
                int i3 = olVar.a;
                if (i2 >= i3) {
                    bq2.j("Must be false");
                    return;
                }
                int i4 = (i3 - i2) - 1;
                if (i4 > 0) {
                    String[] strArr = olVar.b;
                    System.arraycopy(strArr, i, strArr, i2, i4);
                    String[] strArr2 = olVar.c;
                    System.arraycopy(strArr2, i, strArr2, i2, i4);
                }
                int i5 = olVar.a - 1;
                olVar.a = i5;
                olVar.b[i5] = null;
                olVar.c[i5] = null;
                return;
            default:
                throw new UnsupportedOperationException("Cannot remove elements from a DataBufferIterator");
        }
    }

    public s1(Object[] objArr) {
        this.a = (byte) 1;
        objArr.getClass();
        this.c = objArr;
    }

    public s1(v1 v1Var) {
        this.a = (byte) 0;
        this.c = v1Var;
    }

    public s1(ol olVar) {
        this.a = (byte) 2;
        this.c = olVar;
        this.b = 0;
    }
}
