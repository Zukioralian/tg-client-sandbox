package org.telegram.ui.Opexgram;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.internal.location.zzd;
import com.google.android.gms.location.LocationRequest;
import java.lang.reflect.Constructor;
import java.util.ArrayList;

public final class ay7 extends x2 {
    public static final Parcelable.Creator<ay7> CREATOR = new vp7((byte) 29);
    public final LocationRequest a;

    public ay7(LocationRequest locationRequest, ArrayList arrayList, boolean z, boolean z2, String str, boolean z3, boolean z4, String str2, long j) {
        int i = locationRequest.getPriority();
        long j3 = locationRequest.getIntervalMillis();
        long j4 = locationRequest.getMinUpdateIntervalMillis();
        long j5 = locationRequest.getMaxUpdateDelayMillis();
        long j6 = locationRequest.getDurationMillis();
        int i2 = locationRequest.getMaxUpdates();
        float f = locationRequest.getMinUpdateDistanceMeters();
        boolean z5 = locationRequest.isWaitForAccurateLocation();
        long j7 = locationRequest.getMaxUpdateAgeMillis();
        int i3 = locationRequest.getGranularity();
        int i4 = locationRequest.zza();
        String str3 = locationRequest.zzd();
        boolean z6 = locationRequest.zze();
        WorkSource workSource = locationRequest.zzb();
        zzd zzdVar = locationRequest.zzc();
        if (arrayList != null) {
            if (arrayList.isEmpty()) {
                workSource = null;
            } else {
                workSource = new WorkSource();
                int size = arrayList.size();
                for (int i5 = 0; i5 < size; i5++) {
                    gu0 gu0Var = (gu0) arrayList.get(i5);
                    d87.a(workSource, gu0Var.a, gu0Var.b);
                }
            }
        }
        if (z) {
            i3 = 1;
        }
        if (z2) {
            i4 = 2;
        }
        if (str != null) {
            if (Build.VERSION.SDK_INT < 30) {
                str3 = str;
            }
        } else if (str2 != null && Build.VERSION.SDK_INT < 30) {
            str3 = str2;
        }
        if (z3) {
            z6 = true;
        }
        if (z4) {
            z5 = true;
        }
        if (j != Long.MAX_VALUE) {
            boolean z8 = true;
            if (j != -1 && j < 0) {
                z8 = false;
            }
            vy8.a("maxUpdateAgeMillis must be greater than or equal to 0, or IMPLICIT_MAX_UPDATE_AGE", z8);
            j7 = j;
        }
        if (j4 == -1) {
            j4 = j3;
        } else if (i != 105) {
            j4 = Math.min(j4, j3);
        }
        long j8 = Math.max(j5, j3);
        if (j7 == -1) {
            j7 = j3;
        }
        this.a = create(i, j3, j4, j8, Long.MAX_VALUE, j6, i2, f, z5, j7, i3, i4, str3, z6, new WorkSource(workSource), zzdVar);
    }

    private static LocationRequest create(int i, long j, long j2, long j3, long j4, long j5, int i2, float f, boolean z, long j6, int i3, int i4, String str, boolean z2, WorkSource workSource, zzd zzdVar) {
        try {
            Constructor<LocationRequest> constructor = LocationRequest.class.getDeclaredConstructor(Integer.TYPE, Long.TYPE, Long.TYPE, Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE, Float.TYPE, Boolean.TYPE, Long.TYPE, Integer.TYPE, Integer.TYPE, String.class, Boolean.TYPE, WorkSource.class, zzd.class);
            constructor.setAccessible(true);
            return constructor.newInstance(Integer.valueOf(i), Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(j4), Long.valueOf(j5), Integer.valueOf(i2), Float.valueOf(f), Boolean.valueOf(z), Long.valueOf(j6), Integer.valueOf(i3), Integer.valueOf(i4), str, Boolean.valueOf(z2), workSource, zzdVar);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ay7) {
            return rx8.a(this.a, ((ay7) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.k(parcel, 1, this.a, i);
        d09.s(parcel, r);
    }
}
