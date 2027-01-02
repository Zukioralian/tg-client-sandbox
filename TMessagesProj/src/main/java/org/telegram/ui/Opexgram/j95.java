package org.telegram.ui.Opexgram;





import android.R;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Parcel;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;

public class j95 implements xv6, ok5, qu4, pb5, OnSuccessListener, jx2, OnCompleteListener {
    public final /* synthetic */ byte a;
    public Object b;

    public j95(byte b) {
        this.a = b;
        switch (b) {
            case 5:
                this.b = new SparseArray();
                break;
            default:
                this.b = new HashSet();
                break;
        }
    }

    public static int f(CharSequence charSequence) {
        int length = charSequence.length();
        int i = 0;
        int i2 = 0;
        while (i2 < length && charSequence.charAt(i2) < 128) {
            i2++;
        }
        int i3 = length;
        while (true) {
            if (i2 >= length) {
                break;
            }
            char charAt = charSequence.charAt(i2);
            if (charAt < 2048) {
                i3 += (127 - charAt) >>> 31;
                i2++;
            } else {
                int length2 = charSequence.length();
                while (i2 < length2) {
                    char charAt2 = charSequence.charAt(i2);
                    if (charAt2 < 2048) {
                        i += (127 - charAt2) >>> 31;
                    } else {
                        i += 2;
                        if (55296 <= charAt2 && charAt2 <= 57343) {
                            if (Character.codePointAt(charSequence, i2) < 65536) {
                                StringBuilder sb = new StringBuilder(39);
                                sb.append("Unpaired surrogate at index ");
                                sb.append(i2);
                                throw new IllegalArgumentException(sb.toString());
                            }
                            i2++;
                        }
                    }
                    i2++;
                }
                i3 += i;
            }
        }
        if (i3 >= length) {
            return i3;
        }
        StringBuilder sb2 = new StringBuilder(54);
        sb2.append("UTF-8 length does not fit in int: ");
        sb2.append(i3 + 4294967296L);
        throw new IllegalArgumentException(sb2.toString());
    }

    public static int n(int i, String str) {
        int t = t(i);
        int f = f(str);
        return w(f) + f + t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v15 */
    public static void p(CharSequence charSequence, ByteBuffer byteBuffer) {
        int i;
        char charAt;
        if (byteBuffer.isReadOnly()) {
            throw new ReadOnlyBufferException();
        }
        char c = 57343;
        int i2 = 0;
        if (!byteBuffer.hasArray()) {
            int length = charSequence.length();
            while (i2 < length) {
                char charAt2 = charSequence.charAt(i2);
                char c2 = charAt2;
                if (charAt2 >= 128) {
                    if (charAt2 < 2048) {
                        byteBuffer.put((byte) ((charAt2 >>> 6) | 960));
                    } else {
                        if (charAt2 >= 55296 && 57343 >= charAt2) {
                            int i3 = i2 + 1;
                            if (i3 != charSequence.length()) {
                                char charAt3 = charSequence.charAt(i3);
                                if (Character.isSurrogatePair(charAt2, charAt3)) {
                                    int codePoint = Character.toCodePoint(charAt2, charAt3);
                                    byteBuffer.put((byte) ((codePoint >>> 18) | 240));
                                    byteBuffer.put((byte) (((codePoint >>> 12) & 63) | ConnectionsManager.RequestFlagNeedQuickAck));
                                    byteBuffer.put((byte) (((codePoint >>> 6) & 63) | ConnectionsManager.RequestFlagNeedQuickAck));
                                    byteBuffer.put((byte) ((codePoint & 63) | ConnectionsManager.RequestFlagNeedQuickAck));
                                    i2 = i3;
                                    i2++;
                                } else {
                                    i2 = i3;
                                }
                            }
                            StringBuilder sb = new StringBuilder(39);
                            sb.append("Unpaired surrogate at index ");
                            sb.append(i2 - 1);
                            throw new IllegalArgumentException(sb.toString());
                        }
                        byteBuffer.put((byte) ((charAt2 >>> '\f') | 480));
                        byteBuffer.put((byte) (((charAt2 >>> 6) & 63) | ConnectionsManager.RequestFlagNeedQuickAck));
                    }
                    c2 = (char) ((charAt2 & 63) | 128);
                }
                byteBuffer.put((byte) c2);
                i2++;
            }
            return;
        }
        try {
            byte[] array = byteBuffer.array();
            int arrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
            int remaining = byteBuffer.remaining();
            int length2 = charSequence.length();
            int i4 = remaining + arrayOffset;
            while (i2 < length2) {
                int i5 = i2 + arrayOffset;
                if (i5 >= i4 || (charAt = charSequence.charAt(i2)) >= 128) {
                    break;
                }
                array[i5] = (byte) charAt;
                i2++;
            }
            if (i2 == length2) {
                i = arrayOffset + length2;
            } else {
                i = arrayOffset + i2;
                while (i2 < length2) {
                    char charAt4 = charSequence.charAt(i2);
                    if (charAt4 < 128 && i < i4) {
                        array[i] = (byte) charAt4;
                        i++;
                    } else if (charAt4 < 2048 && i <= i4 - 2) {
                        int i6 = i + 1;
                        array[i] = (byte) ((charAt4 >>> 6) | 960);
                        i += 2;
                        array[i6] = (byte) ((charAt4 & '?') | ConnectionsManager.RequestFlagNeedQuickAck);
                    } else {
                        if ((charAt4 >= 55296 && c >= charAt4) || i > i4 - 3) {
                            if (i > i4 - 4) {
                                StringBuilder sb2 = new StringBuilder(37);
                                sb2.append("Failed writing ");
                                sb2.append(charAt4);
                                sb2.append(" at index ");
                                sb2.append(i);
                                throw new ArrayIndexOutOfBoundsException(sb2.toString());
                            }
                            int i7 = i2 + 1;
                            if (i7 != charSequence.length()) {
                                char charAt5 = charSequence.charAt(i7);
                                if (Character.isSurrogatePair(charAt4, charAt5)) {
                                    int codePoint2 = Character.toCodePoint(charAt4, charAt5);
                                    array[i] = (byte) ((codePoint2 >>> 18) | 240);
                                    array[i + 1] = (byte) (((codePoint2 >>> 12) & 63) | ConnectionsManager.RequestFlagNeedQuickAck);
                                    int i8 = i + 3;
                                    array[i + 2] = (byte) (((codePoint2 >>> 6) & 63) | ConnectionsManager.RequestFlagNeedQuickAck);
                                    i += 4;
                                    array[i8] = (byte) ((codePoint2 & 63) | ConnectionsManager.RequestFlagNeedQuickAck);
                                    i2 = i7;
                                } else {
                                    i2 = i7;
                                }
                            }
                            StringBuilder sb3 = new StringBuilder(39);
                            sb3.append("Unpaired surrogate at index ");
                            sb3.append(i2 - 1);
                            throw new IllegalArgumentException(sb3.toString());
                        }
                        array[i] = (byte) ((charAt4 >>> '\f') | 480);
                        int i9 = i + 2;
                        array[i + 1] = (byte) (((charAt4 >>> 6) & 63) | ConnectionsManager.RequestFlagNeedQuickAck);
                        i += 3;
                        array[i9] = (byte) ((charAt4 & '?') | ConnectionsManager.RequestFlagNeedQuickAck);
                    }
                    i2++;
                    c = 57343;
                }
            }
            byteBuffer.position(i - byteBuffer.arrayOffset());
        } catch (ArrayIndexOutOfBoundsException e) {
            BufferOverflowException bufferOverflowException = new BufferOverflowException();
            bufferOverflowException.initCause(e);
            throw bufferOverflowException;
        }
    }

    public static int s(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (j & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public static int t(int i) {
        return w(i << 3);
    }

    public static int w(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public final void a(gb5 gb5Var) {
        for (int i = 0; i < gb5Var.d; i++) {
            ((HashSet) this.b).add(new lr5(((Integer) gb5Var.get(i)).intValue()));
        }
    }

    @Override // pb5
    public final void accept(Object obj, Object obj2) {
        byte b = 1;
        switch (this.a) {
            case 11:
                fd7 fd7Var = new fd7((TaskCompletionSource) obj2);
                ce7 ce7Var = (ce7) ((id7) obj).k();
                pv pvVar = (pv) this.b;
                Parcel e = ce7Var.e();
                int i = nd7.a;
                e.writeStrongBinder(fd7Var);
                nd7.c(e, pvVar);
                ce7Var.f(e, 1);
                break;
            default:
                v19 v19Var = new v19((TaskCompletionSource) obj2, b);
                ch7 ch7Var = (ch7) ((af9) obj).k();
                String[] strArr = (String[]) this.b;
                Parcel p = ch7Var.p();
                wp7.d(p, v19Var);
                p.writeStringArray(strArr);
                ch7Var.u(p, 6);
                break;
        }
    }

    @Override // jx2
    public final /* synthetic */ void b(Object obj) {
        ((vz2) obj).onLocationAvailability((LocationAvailability) this.b);
    }

    public void c() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public final void d(pw3 pw3Var) {
        ng7 ng7Var = (ng7) this.b;
        ng7Var.a = pw3Var;
        Iterator it = ng7Var.c.iterator();
        while (it.hasNext()) {
            ((kc7) it.next()).a();
        }
        ng7Var.c.clear();
        ng7Var.b = null;
    }

    public void e() {
        View view;
        View view2 = (View) this.b;
        if (view2 != null) {
            if (view2.isInEditMode() || view2.onCheckIsTextEditor()) {
                view2.requestFocus();
                view = view2;
            } else {
                view = view2.getRootView().findFocus();
            }
            if (view == null) {
                view = view2.getRootView().findViewById(R.id.content);
            }
            if (view == null || !view.hasWindowFocus()) {
                return;
            }
            view.post(new c8(view, (byte) 7));
        }
    }

    @Override // xv6
    public final int g(View view) {
        return ((RecyclerView.LayoutManager) this.b).getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((m95) view.getLayoutParams())).leftMargin;
    }

    public final void h(int i, String str) {
        try {
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        o(i, 2);
        try {
            int w = w(str.length());
            if (w != w(str.length() * 3)) {
                m(f(str));
                p(str, byteBuffer);
                return;
            }
            int position = byteBuffer.position();
            if (byteBuffer.remaining() < w) {
                throw new iv0(position + w, byteBuffer.limit());
            }
            byteBuffer.position(position + w);
            p(str, byteBuffer);
            int position2 = byteBuffer.position();
            byteBuffer.position(position);
            m((position2 - position) - w);
            byteBuffer.position(position2);
        } catch (BufferOverflowException e) {
            iv0 iv0Var = new iv0(byteBuffer.position(), byteBuffer.limit());
            iv0Var.initCause(e);
            throw iv0Var;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void i(int i, byte[] bArr) {
        try {
        o(i, 2);
        m(bArr.length);
        int length = bArr.length;
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        if (byteBuffer.remaining() < length) {
            throw new iv0(byteBuffer.position(), byteBuffer.limit());
        }
        byteBuffer.put(bArr, 0, length);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // qu4
    public final Object j(com.google.android.gms.common.api.Result oe5Var) {
        bj5 bj5Var = (bj5) this.b;
        bj5Var.a = oe5Var;
        return bj5Var;
    }

    @Override // xv6
    public final int k() {
        return ((RecyclerView.LayoutManager) this.b).getPaddingLeft();
    }

    public final void l(int i) {
        try {
        byte b = (byte) i;
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        if (!byteBuffer.hasRemaining()) {
            throw new iv0(byteBuffer.position(), byteBuffer.limit());
        }
        byteBuffer.put(b);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void m(int i) {
        while ((i & (-128)) != 0) {
            l((i & 127) | ConnectionsManager.RequestFlagNeedQuickAck);
            i >>>= 7;
        }
        l(i);
    }

    public final void o(int i, int i2) {
        m((i << 3) | i2);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        sa0.h((sa0) ((if7) this.b).c, "joinApplication", task);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ef9 ef9Var;
        eb9 b;
        byte b2 = this.a;
        Object obj2 = this.b;
        switch (b2) {
            case 12:
                kn7 kn7Var = (kn7) obj2;
                kn7Var.h = (sr5) obj;
                a80 a80Var = kn7Var.g;
                if (a80Var != null) {
                    a80Var.a();
                    return;
                }
                return;
            default:
                pa0 pa0Var = (pa0) obj2;
                Bundle bundle = (Bundle) obj;
                if (ag8.j) {
                    Context context = pa0Var.a;
                    wt1 wt1Var = pa0Var.f;
                    ag8 ag8Var = new ag8(context, wt1Var, pa0Var.c, pa0Var.j, pa0Var.g);
                    int i = bundle.containsKey("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE") ? bundle.getInt("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", 0) : (bundle.containsKey("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED") && bundle.getBoolean("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", false)) ? 1 : 0;
                    boolean z = bundle.getBoolean("com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED", false);
                    if (i == 0) {
                        if (!z) {
                            return;
                        }
                        i = 0;
                        z = true;
                    }
                    String packageName = context.getPackageName();
                    Locale locale = Locale.ROOT;
                    String k = nv1.k(packageName, ".client_cast_analytics_data");
                    ag8Var.h = bundle.getLong("com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE") == 0 ? (byte) 1 : (byte) 2;
                    pn6.b(context);
                    ag8Var.g = pn6.a().c(w60.e).a("CAST_SENDER_SDK", new lp1("proto"), wf8.e);
                    if (bundle.containsKey("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE")) {
                        ag8Var.e = Long.valueOf(bundle.getLong("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE"));
                    }
                    SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(k, 0);
                    if (i != 0) {
                        rd6 b3 = sd6.b();
                        b3.a = new j95(wt1Var, new String[]{"com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", "com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON"}, (byte) 15);
                        b3.c = new nt1[]{qn7.c};
                        b3.b = false;
                        b3.d = (char) 8426;
                        wt1Var.e(0, b3.a()).addOnSuccessListener(new jq9(ag8Var, packageName, i, sharedPreferences));
                    }
                    if (z) {
                        vy8.h(sharedPreferences);
                        y03 y03Var = ef9.i;
                        synchronized (ef9.class) {
                            ef9Var = ef9.k;
                            if (ef9Var == null) {
                                ef9Var = new ef9(sharedPreferences, ag8Var, packageName);
                                ef9.k = ef9Var;
                            }
                        }
                        String str = ef9Var.c;
                        SharedPreferences sharedPreferences2 = ef9Var.b;
                        HashSet hashSet = ef9Var.f;
                        String string = sharedPreferences2.getString("feature_usage_sdk_version", null);
                        String string2 = sharedPreferences2.getString("feature_usage_package_name", null);
                        hashSet.clear();
                        HashSet hashSet2 = ef9Var.g;
                        hashSet2.clear();
                        ef9Var.h = 0L;
                        String str2 = ef9.j;
                        if (str2.equals(string) && str.equals(string2)) {
                            ef9Var.h = sharedPreferences2.getLong("feature_usage_last_report_time", 0L);
                            long currentTimeMillis = System.currentTimeMillis();
                            HashSet hashSet3 = new HashSet();
                            for (String str3 : sharedPreferences2.getAll().keySet()) {
                                if (str3.startsWith("feature_usage_timestamp_")) {
                                    long j = sharedPreferences2.getLong(str3, 0L);
                                    if (j != 0 && currentTimeMillis - j > 1209600000) {
                                        hashSet3.add(str3);
                                    } else if (str3.startsWith("feature_usage_timestamp_reported_feature_")) {
                                        eb9 b4 = ef9.b(str3.substring(41));
                                        if (b4 != null) {
                                            hashSet2.add(b4);
                                            hashSet.add(b4);
                                        }
                                    } else if (str3.startsWith("feature_usage_timestamp_detected_feature_") && (b = ef9.b(str3.substring(41))) != null) {
                                        hashSet.add(b);
                                    }
                                }
                            }
                            ef9Var.c(hashSet3);
                            ef9Var.e.post(ef9Var.d);
                        } else {
                            HashSet hashSet4 = new HashSet();
                            for (String str4 : sharedPreferences2.getAll().keySet()) {
                                if (str4.startsWith("feature_usage_timestamp_")) {
                                    hashSet4.add(str4);
                                }
                            }
                            hashSet4.add("feature_usage_last_report_time");
                            ef9Var.c(hashSet4);
                            sharedPreferences2.edit().putString("feature_usage_sdk_version", str2).putString("feature_usage_package_name", str).apply();
                        }
                        ef9.a(eb9.CAST_CONTEXT);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // xv6
    public final int q() {
        RecyclerView.LayoutManager kVar = (RecyclerView.LayoutManager) this.b;
        return kVar.getWidth() - kVar.getPaddingRight();
    }

    public final void r(long j) {
        while (((-128) & j) != 0) {
            l((((int) j) & 127) | ConnectionsManager.RequestFlagNeedQuickAck);
            j >>>= 7;
        }
        l((int) j);
    }

    @Override // xv6
    public final View u(int i) {
        return ((RecyclerView.LayoutManager) this.b).getChildAt(i);
    }

    @Override // xv6
    public final int v(View view) {
        return ((RecyclerView.LayoutManager) this.b).getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((m95) view.getLayoutParams())).rightMargin;
    }

    public /* synthetic */ j95(i82 i82Var, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ j95(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public j95(byte[] bArr, int i) {
        this.a = (byte) 16;
        ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i);
        this.b = wrap;
        wrap.order(ByteOrder.LITTLE_ENDIAN);
    }

    public /* synthetic */ j95(byte b, boolean z) {
        this.a = b;
    }
}
