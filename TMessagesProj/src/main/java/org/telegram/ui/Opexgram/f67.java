package org.telegram.ui.Opexgram;
import android.util.Log;
import android.view.WindowInsetsAnimation;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.internal.zzdm;
import com.google.android.recaptcha.internal.zzsw;
import com.google.android.recaptcha.internal.zzsx;

public final /* synthetic */ class f67 {
    public static /* synthetic */ void c() {
        throw new UnsupportedOperationException();
    }

    public static /* synthetic */ void d(int i, int i2) {
        throw new IllegalArgumentException("Length too large: " + i + i2);
    }

    public static /* synthetic */ void h(int i, StringBuilder sb) {
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void g(int i, String str) {
        throw new IllegalStateException(str + i);
    }

    public static /* synthetic */ void i(long j) {
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + j);
    }

    public static /* synthetic */ void j(String str) {
        throw new NullPointerException(str);
    }

    public static /* synthetic */ void k(Throwable th) {
        throw new vx0(th);
    }

    public static /* synthetic */ void m(int i, int i2) {
        throw new ArrayIndexOutOfBoundsException("Failed writing " + (char) i + " at index " + i2);
    }

    public static /* synthetic */ void n(String str) {
        try {
        throw new nd8(str);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}


    public static /* synthetic */ void f(int i, Object obj) {
        throw new IllegalStateException("Source subfield " + i + ((Object) " is present but null: ") + ((Object) obj.toString()));
    }



    public static /* bridge */ /* synthetic */ WindowInsetsAnimation b(Object obj) {
        return (WindowInsetsAnimation) obj;
    }
}
