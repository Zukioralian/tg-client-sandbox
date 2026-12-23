package org.telegram.ui.Opexgram;
import androidx.car.app.navigation.model.Maneuver;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Scope;
import java.util.Objects;
import java.io.File;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.Comparator;
import java.util.Map;

public final class hf3 implements Comparator {
    public static final hf3 b = new hf3((byte) 0);
    public static final hf3 c = new hf3((byte) 1);
    public static final hf3 d = new hf3((byte) 2);
    public static final /* synthetic */ hf3 e = new hf3((byte) 3);
    public static final /* synthetic */ hf3 f = new hf3((byte) 13);
    public static final /* synthetic */ hf3 h = new hf3((byte) 14);
    public final /* synthetic */ byte a;

    public /* synthetic */ hf3(byte b2) {
        this.a = b2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return ((ch3) obj).d.compareToIgnoreCase(((ch3) obj2).d);
            case 1:
                return ((ch3) obj).d.compareToIgnoreCase(((ch3) obj2).d);
            case 2:
                return ((ch3) obj).d.compareToIgnoreCase(((ch3) obj2).d);
            case 3:
                ((ld7) obj2).getClass();
                ((ld7) obj).getClass();
                return 0;
            case 4:
                return ((vv0) obj2).b() - ((vv0) obj).b();
            case 5:
                sj1 sj1Var = (sj1) obj;
                sj1 sj1Var2 = (sj1) obj2;
                int i = sj1Var.a - sj1Var2.a;
                return i == 0 ? sj1Var.b - sj1Var2.b : i;
            case 6:
                q52 q52Var = (q52) obj;
                q52 q52Var2 = (q52) obj2;
                RecyclerView recyclerView = q52Var.d;
                if ((recyclerView == null) == (q52Var2.d == null)) {
                    boolean z = q52Var.a;
                    if (z == q52Var2.a) {
                        int i2 = q52Var2.b - q52Var.b;
                        if (i2 != 0) {
                            return i2;
                        }
                        int i3 = q52Var.c - q52Var2.c;
                        if (i3 == 0) {
                            return 0;
                        }
                        return i3;
                    }
                    if (!z) {
                        return 1;
                    }
                } else if (recyclerView == null) {
                    return 1;
                }
                return -1;
            case 7:
                return ((g56) obj).d - ((g56) obj2).d;
            case 8:
                return ((Comparable) obj).compareTo((Comparable) obj2);
            case 9:
                return Long.compare(((a43) obj).a, ((a43) obj2).a);
            case 10:
                return Long.compare(((File) obj).lastModified(), ((File) obj2).lastModified());
            case 11:
                InetAddress inetAddress = (InetAddress) obj;
                if (inetAddress.getClass() == ((InetAddress) obj2).getClass()) {
                    return 0;
                }
                return inetAddress instanceof Inet6Address ? -1 : 1;
            case 12:
                return ((yw6) obj).b - ((yw6) obj2).b;
            case 13:
                return ((Scope) obj).toString().compareTo(((Scope) obj2).toString());
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                nt1 nt1Var = (nt1) obj2;
                nt1 nt1Var2 = (nt1) obj;
                return !nt1Var2.a.equals(nt1Var.a) ? nt1Var2.a.compareTo(nt1Var.a) : Long.compare(nt1Var2.b(), nt1Var.b());
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                return ((Scope) obj).toString().compareTo(((Scope) obj2).toString());
            default:
                Map.Entry entry = (Map.Entry) obj;
                Map.Entry entry2 = (Map.Entry) obj2;
                Objects.requireNonNull(entry);
                Objects.requireNonNull(entry2);
                Comparable comparable = (Comparable) entry.getKey();
                Comparable comparable2 = (Comparable) entry2.getKey();
                comparable.getClass();
                comparable2.getClass();
                return comparable.compareTo(comparable2);
        }
    }
}
