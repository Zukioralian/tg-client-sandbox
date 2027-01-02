package org.telegram.ui.Opexgram;





import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.car.app.navigation.model.Maneuver;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.ConnectionsManager;

public final class i8 implements xx, uw5 {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;

    public i8(int i, byte b) {
        this.a = b;
        switch (b) {
            case 3:
                this.c = ByteBuffer.allocate(i);
                this.b = 0;
                return;
            case 8:
                this.c = new long[i];
                return;
            case 9:
                if (i > 0) {
                    this.c = new Object[i];
                    return;
                } else {
                    bq2.j("The max pool size must be > 0");
                    throw null;
                }
            case 12:
                this.c = new CountDownLatch(1);
                this.b = i;
                return;
            default:
                this.c = new byte[i];
                this.b = 0;
                return;
        }
    }

    public final Object a() {
        Object[] objArr = (Object[]) this.c;
        int i = this.b;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object obj = objArr[i2];
        obj.getClass();
        objArr[i2] = null;
        this.b--;
        return obj;
    }

    public final void b(long j) {
        int i = this.b;
        long[] jArr = (long[]) this.c;
        if (i == jArr.length) {
            jArr = Arrays.copyOf(jArr, i << 1);
            this.c = jArr;
        }
        int i2 = this.b;
        this.b = i2 + 1;
        jArr[i2] = j;
    }

    public final void c(long[] jArr) {
        int length = this.b + jArr.length;
        long[] jArr2 = (long[]) this.c;
        if (length > jArr2.length) {
            jArr2 = Arrays.copyOf(jArr2, Math.max(jArr2.length << 1, length));
            this.c = jArr2;
        }
        System.arraycopy(jArr, 0, jArr2, this.b, jArr.length);
        this.b = length;
    }

    public final j8 d() {
        v7 v7Var = (v7) this.c;
        ContextThemeWrapper contextThemeWrapper = v7Var.a;
        j8 j8Var = new j8(contextThemeWrapper, this.b);
        View view = v7Var.e;
        y7 y7Var = j8Var.e;
        if (view != null) {
            y7Var.r = view;
        } else {
            CharSequence charSequence = v7Var.d;
            if (charSequence != null) {
                y7Var.d = charSequence;
                TextView textView = y7Var.p;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = v7Var.c;
            if (drawable != null) {
                y7Var.n = drawable;
                ImageView imageView = y7Var.o;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    y7Var.o.setImageDrawable(drawable);
                }
            }
        }
        CharSequence charSequence2 = v7Var.f;
        if (charSequence2 != null) {
            ox oxVar = v7Var.g;
            y7Var.getClass();
            Message obtainMessage = oxVar != null ? y7Var.z.obtainMessage(-2, oxVar) : null;
            y7Var.j = charSequence2;
            y7Var.k = obtainMessage;
        }
        if (v7Var.i != null) {
            android.widget.ListView alertController$RecycleListView = (android.widget.ListView) v7Var.b.inflate(y7Var.v, (ViewGroup) null);
            int i = v7Var.l ? y7Var.w : y7Var.x;
            ListAdapter listAdapter = v7Var.i;
            if (listAdapter == null) {
                listAdapter = new x7(contextThemeWrapper, i, R.id.text1, null);
            }
            y7Var.s = listAdapter;
            y7Var.t = v7Var.m;
            if (v7Var.j != null) {
                alertController$RecycleListView.setOnItemClickListener(new u7(v7Var, y7Var));
            }
            if (v7Var.l) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            y7Var.e = alertController$RecycleListView;
        }
        View view2 = v7Var.k;
        if (view2 != null) {
            y7Var.f = view2;
            y7Var.g = false;
        }
        j8Var.setCancelable(true);
        j8Var.setCanceledOnTouchOutside(true);
        j8Var.setOnCancelListener(null);
        j8Var.setOnDismissListener(null);
        am3 am3Var = v7Var.h;
        if (am3Var != null) {
            j8Var.setOnKeyListener(am3Var);
        }
        return j8Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final co6 e(int i, l55 l55Var) {
        String str = (String) l55Var.c;
        if (i != 2) {
            if (i == 3 || i == 4) {
                return new zu4(new ix3(str, l55Var.a(), "video/mp2t"));
            }
            if (i == 21) {
                return new zu4(new cm1());
            }
            if (i == 27) {
                if (m(4)) {
                    return null;
                }
                return new zu4(new nd2(new zm5(k(l55Var), (byte) 0), m(1), m(8)));
            }
            if (i == 36) {
                return new zu4(new pd2(new zm5(k(l55Var), (byte) 0)));
            }
            if (i == 45) {
                return new zu4(new kx3());
            }
            if (i == 89) {
                return new zu4(new cm1((List) l55Var.d));
            }
            if (i == 172) {
                return new zu4(new c3(str, l55Var.a(), "video/mp2t", (byte) 1));
            }
            if (i == 257) {
                return new im5(new pw3("application/vnd.dvb.ait", (byte) 1));
            }
            if (i != 138) {
                if (i == 139) {
                    return new zu4(new rl1(str, l55Var.a(), 5408));
                }
                switch (i) {
                    case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                        if (m(2)) {
                            return null;
                        }
                        return new zu4(new g7(l55Var.a(), str, "video/mp2t", false));
                    case 16:
                        return new zu4(new kd2(new zm5(k(l55Var), (byte) 1)));
                    case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                        if (m(2)) {
                            return null;
                        }
                        return new zu4(new rr2(str, l55Var.a()));
                    default:
                        switch (i) {
                            case ConnectionsManager.RequestFlagNeedQuickAck /* 128 */:
                                break;
                            case 129:
                                return new zu4(new c3(str, l55Var.a(), "video/mp2t", (byte) 0));
                            case 130:
                                if (!m(64)) {
                                    return null;
                                }
                                break;
                            default:
                                switch (i) {
                                    case 134:
                                        if (m(16)) {
                                            return null;
                                        }
                                        return new im5(new pw3("application/x-scte35", (byte) 1));
                                    case 135:
                                        break;
                                    case 136:
                                        break;
                                    default:
                                        return null;
                                }
                        }
                }
            }
            return new zu4(new rl1(str, l55Var.a(), 4096));
        }
        return new zu4(new hd2(new zm5(k(l55Var), (byte) 1), "video/mp2t"));
    }

    public final void f(int i) {
        ByteBuffer allocate = ByteBuffer.allocate(i);
        int position = ((ByteBuffer) this.c).position();
        ((ByteBuffer) this.c).position(0);
        allocate.put((ByteBuffer) this.c);
        allocate.position(position);
        this.c = allocate;
    }

    public final byte g(int i) {
        if (i < 0 || this.b <= i) {
            throw new IndexOutOfBoundsException(String.format("Bad index: index=%d, length=%d", Integer.valueOf(i), Integer.valueOf(this.b)));
        }
        return ((ByteBuffer) this.c).get(i);
    }

    public final long h(int i) {
        if (i >= 0 && i < this.b) {
            return ((long[]) this.c)[i];
        }
        bq2.i(this.b, rq5.r(i, "Invalid index ", ", size is "));
        return 0L;
    }

    @Override // xx
    public final hx2 i(he3 he3Var) {
        hx2 i = ((xx) this.c).i(he3Var);
        if (i == null) {
            return null;
        }
        return z2.o(i, new g32(this, (byte) 3));
    }

    public final boolean j(int i) {
        return (g(i / 8) & (1 << (i % 8))) != 0;
    }

    public final List k(l55 l55Var) {
        String str;
        int i;
        List list;
        List list2 = (List) this.c;
        if (m(32)) {
            return list2;
        }
        sr4 sr4Var = new sr4(l55Var.b);
        while (sr4Var.a() > 0) {
            int A = sr4Var.A();
            int A2 = sr4Var.b + sr4Var.A();
            if (A == 134) {
                ArrayList arrayList = new ArrayList();
                int A3 = sr4Var.A() & 31;
                for (int i2 = 0; i2 < A3; i2++) {
                    String y = sr4Var.y(3, StandardCharsets.UTF_8);
                    int A4 = sr4Var.A();
                    boolean z = (A4 & ConnectionsManager.RequestFlagNeedQuickAck) != 0;
                    if (z) {
                        i = A4 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte A5 = (byte) sr4Var.A();
                    sr4Var.O(1);
                    if (z) {
                        boolean z2 = (A5 & 64) != 0;
                        byte[] bArr = dv0.a;
                        list = Collections.singletonList(z2 ? new byte[]{1} : new byte[]{0});
                    } else {
                        list = null;
                    }
                    s02 s02Var = new s02();
                    s02Var.s = ev3.n(str);
                    s02Var.d = y;
                    s02Var.S = i;
                    s02Var.v = list;
                    arrayList.add(new t02(s02Var));
                }
                list2 = arrayList;
            }
            sr4Var.N(A2);
        }
        return list2;
    }

    @Override // xx
    public final hx2 l(byte[] bArr) {
        return z2.o(((xx) this.c).l(bArr), new g32(this, (byte) 3));
    }

    public final boolean m(int i) {
        return (this.b & i) != 0;
    }

    public final void n(int i) {
        int capacity = ((ByteBuffer) this.c).capacity();
        int i2 = this.b;
        if (capacity < i2 + 1) {
            f(i2 + ConnectionsManager.RequestFlagDoNotWaitFloodWait);
        }
        ((ByteBuffer) this.c).put((byte) i);
        this.b++;
    }

    public final void o(byte[] bArr) {
        int capacity = ((ByteBuffer) this.c).capacity();
        int i = this.b;
        if (capacity < bArr.length + i) {
            f(i + bArr.length + ConnectionsManager.RequestFlagDoNotWaitFloodWait);
        }
        ((ByteBuffer) this.c).put(bArr);
        this.b += bArr.length;
    }

    public final int p(int i, int[] iArr) {
        int i2 = iArr[0];
        int i3 = 1;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i) {
            if (j(i2 + i4)) {
                i5 += i3;
            }
            i4++;
            i3 <<= 1;
        }
        iArr[0] = iArr[0] + i;
        return i5;
    }

    public final long q(ys1 ys1Var) {
        try {
        sr4 sr4Var = (sr4) this.c;
        int i = 0;
        ys1Var.a(0, 1, sr4Var.a);
        int i2 = sr4Var.a[0] & 255;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = ConnectionsManager.RequestFlagNeedQuickAck;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (~i3);
        ys1Var.a(1, i4, sr4Var.a);
        while (i < i4) {
            i++;
            i5 = (i5 << 8) + (sr4Var.a[i] & 255);
        }
        this.b = i4 + 1 + this.b;
        return i5;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void r(Object obj) {
        Object[] objArr = (Object[]) this.c;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == obj) {
                le6.f("Already in the pool!");
                return;
            }
        }
        int i3 = this.b;
        if (i3 < objArr.length) {
            objArr[i3] = obj;
            this.b = i3 + 1;
        }
    }

    public final byte[] s(int i, int i2) {
        int i3 = i2 - i;
        if (i3 < 0 || i < 0 || this.b < i2) {
            throw new IllegalArgumentException(String.format("Bad range: beginIndex=%d, endIndex=%d, length=%d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(this.b)));
        }
        byte[] bArr = new byte[i3];
        if (i3 != 0) {
            System.arraycopy(((ByteBuffer) this.c).array(), i, bArr, 0, i3);
        }
        return bArr;
    }

    public final String toString() {
        switch (this.a) {
            case 4:
                return new String((char[]) this.c, 0, this.b);
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                oj2 oj2Var = (oj2) this.c;
                int i = oj2Var.b;
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 < i; i2++) {
                    arrayList.add(et6.f0(oj2Var.b(i2)));
                }
                return "UnsupportedBrands{major=" + et6.f0(this.b) + ", compatible=" + arrayList + "}";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ i8(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public i8(sz0 sz0Var, int i) {
        this.a = (byte) 15;
        vy8.h(sz0Var);
        this.c = sz0Var;
        this.b = i;
    }

    public i8(byte b) {
        this.a = b;
        switch (b) {
            case 11:
                this.c = new sr4(8);
                break;
            default:
                this.b = 0;
                this.c = new StringBuilder();
                break;
        }
    }

    public /* synthetic */ i8(byte b, boolean z) {
        this.a = b;
    }

    public i8(int i, int[] iArr) {
        this.a = (byte) 14;
        this.b = i;
        oj2 oj2Var = oj2.c;
        if (iArr != null && iArr.length != 0) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            oj2Var = new oj2(copyOf.length, copyOf);
        }
        this.c = oj2Var;
    }

    public i8(int i, List list) {
        this.a = (byte) 6;
        this.b = i;
        this.c = list;
    }

    public i8(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 5:
                this.c = context;
                this.b = -1;
                break;
            default:
                int e = j8.e(context, 0);
                this.c = new v7(new ContextThemeWrapper(context, j8.e(context, e)));
                this.b = e;
                break;
        }
    }
}
