package org.telegram.ui.Opexgram;
import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.AudioDescriptor;
import android.media.MediaDrm;
import android.media.metrics.LogSessionId;
import android.media.session.MediaSession;
import android.os.Build;
import android.telephony.TelephonyManager;
import java.util.Comparator;
import java.io.ByteArrayInputStream;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import java.util.concurrent.Executor;

public abstract class om {
    public static Bitmap a(int i, int i2, byte[] bArr) {
        try {
        BitmapFactory.Options options;
        int i3 = 0;
        if (i2 != -1) {
            options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, i, options);
            options.inJustDecodeBounds = false;
            options.inSampleSize = 1;
            for (int max = Math.max(options.outWidth, options.outHeight); max > i2; max /= 2) {
                options.inSampleSize <<= 1;
            }
        } else {
            options = null;
        }
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, i, options);
        if (options != null) {
            options.inSampleSize = 1;
        }
        if (decodeByteArray == null) {
            throw wr4.a("Could not decode image data", new IllegalStateException());
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            ar1 ar1Var = new ar1(byteArrayInputStream);
            byteArrayInputStream.close();
            switch (ar1Var.c()) {
                case 3:
                case 4:
                    i3 = 180;
                    break;
                case 5:
                case 8:
                    i3 = 270;
                    break;
                case 6:
                case 7:
                    i3 = 90;
                    break;
            }
            if (i3 == 0) {
                return decodeByteArray;
            }
            Matrix matrix = new Matrix();
            matrix.postRotate(i3);
            return Bitmap.createBitmap(decodeByteArray, 0, 0, decodeByteArray.getWidth(), decodeByteArray.getHeight(), matrix, false);
        } finally {
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public static void b(Context context, z11 z11Var) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            telephonyManager.getClass();
            vz3 vz3Var = new vz3(z11Var);
            telephonyManager.registerTelephonyCallback((Executor) z11Var.b, vz3Var);
            telephonyManager.unregisterTelephonyCallback(vz3Var);
        } catch (RuntimeException unused) {
            z11Var.i(5);
        }
    }

    public static sj2 c(List list) {
        if (Build.VERSION.SDK_INT < 31 || list == null) {
            qj2 qj2Var = sj2.b;
            return gb5.e;
        }
        TreeSet treeSet = new TreeSet(Comparator.comparing(new nm((byte) 0)).reversed());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AudioDescriptor a = sl.a(it.next());
            if (a.getStandard() == 1) {
                byte[] descriptor = a.getDescriptor();
                if (descriptor.length != 3) {
                    ak7.f("AudioDescriptorUtil", "Invalid SAD length: " + descriptor.length);
                } else {
                    byte b = descriptor[0];
                    int i = (b & 7) + 1;
                    if (((b >> 3) & 15) == 1) {
                        treeSet.add(Integer.valueOf(et6.t(i)));
                    }
                }
            }
        }
        return sj2.q(treeSet);
    }

    public static Bitmap d(Bitmap bitmap) {
        return Build.VERSION.SDK_INT >= 31 ? bitmap.asShared() : bitmap;
    }

    public static boolean e(MediaDrm mediaDrm, String str, int i) {
        return mediaDrm.requiresSecureDecoder(str, i);
    }

    public static void f(Notification.Action.Builder builder) {
        builder.setAuthenticationRequired(false);
    }

    public static void g(MediaDrm mediaDrm, byte[] bArr, ey4 ey4Var) {
        LogSessionId a = ey4Var.a();
        if (a.equals(eu4.e())) {
            return;
        }
        MediaDrm.PlaybackComponent playbackComponent = mediaDrm.getPlaybackComponent(bArr);
        playbackComponent.getClass();
        playbackComponent.setLogSessionId(a);
    }

    public static void h(m83 m83Var, ey4 ey4Var) {
        LogSessionId a = ey4Var.a();
        if (a.equals(eu4.e())) {
            return;
        }
        m83Var.b.setString("log-session-id", a.getStringId());
    }

    public static void i(ni3 ni3Var, ComponentName componentName) {
        try {
            MediaSession mediaSession = ((di3) ni3Var.b).a;
            mediaSession.getClass();
            mediaSession.setMediaButtonBroadcastReceiver(componentName);
        } catch (IllegalArgumentException e) {
            if (!Build.MANUFACTURER.equals("motorola")) {
                throw e;
            }
            ak7.d("MediaSessionLegacyStub", "caught IllegalArgumentException on a motorola device when attempting to set the media button broadcast receiver. See https://github.com/androidx/media/issues/1730 for details.", e);
        }
    }
}
