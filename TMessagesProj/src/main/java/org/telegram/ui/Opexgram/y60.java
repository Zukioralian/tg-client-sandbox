package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

public final class y60 implements Parcelable {
    public static final Parcelable.Creator<y60> CREATOR = new t99((byte) (17));
    public final qc a;

    public y60(qc qcVar) {
        this.a = qcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static y60 a(int i) {
        try {
        qc qcVar;
        if (i == -262) {
            qcVar = b85.RS1;
        } else {
            b85[] values = b85.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    nm1[] nm1Values = nm1.values();
                    int nm1Length = nm1Values.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= nm1Length) {
                            throw new x60(nv1.j(i, "Algorithm with COSE value ", " not supported"));
                        }
                        nm1 nm1Var = nm1Values[i3];
                        if (nm1Var.a == i) {
                            qcVar = nm1Var;
                            break;
                        }
                        i3++;
                    }
                    break;
                }
                b85 b85Var2 = values[i2];
                if (b85Var2.a == i) {
                    qcVar = b85Var2;
                    break;
                }
                i2++;
            }
        }
        return new y60(qcVar);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof y60) && this.a.a() == ((y60) obj).a.a();
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return x93.j("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
