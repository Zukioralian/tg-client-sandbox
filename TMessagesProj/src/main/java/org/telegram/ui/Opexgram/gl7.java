package org.telegram.ui.Opexgram;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;

import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.SharedConfig;

public abstract class gl7 {
    public static final CameraCharacteristics[] a = new CameraCharacteristics[2];
    public static final boolean[] b = new boolean[2];
    public static final int[] c = new int[]{0, 0};

    public static boolean a(int i) {
        pe4.c();
        boolean z = pe4.f;
        int i2 = z ? 1 : 0;
        boolean z2 = !z;
        CameraCharacteristics[] cameraCharacteristicsArr = a;
        boolean[] zArr = b;
        CameraCharacteristics cameraCharacteristics;
        if (zArr[i2]) {
            cameraCharacteristics = cameraCharacteristicsArr[i2];
        } else {
            zArr[i2] = true;
            try {
                CameraManager cameraManager = (CameraManager) ApplicationLoader.applicationContext.getSystemService(Context.CAMERA_SERVICE);
                for (String str : cameraManager.getCameraIdList()) {
                    CameraCharacteristics characteristics = cameraManager.getCameraCharacteristics(str);
                    Integer num = (Integer) characteristics.get(CameraCharacteristics.LENS_FACING);
                    if (num != null && num == i2) {
                        cameraCharacteristicsArr[i2] = characteristics;
                        break;
                    }
                }
            } catch (Throwable th) {
                FileLog.e(th);
            }
            cameraCharacteristics = cameraCharacteristicsArr[i2];
        }
        if (cameraCharacteristics == null) {
            return false;
        }
        if (i == 1) {
            return c(cameraCharacteristics, CameraCharacteristics.LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION, 1);
        }
        if (i == 2) {
            return c(cameraCharacteristics, CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES, 1);
        }
        if (i == 4) {
            CameraCharacteristics.Key<int[]> key = CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES;
            return c(cameraCharacteristics, key, 3) && c(cameraCharacteristics, key, 0);
        }
        if (i == 8) {
            return c(cameraCharacteristics, CameraCharacteristics.NOISE_REDUCTION_AVAILABLE_NOISE_REDUCTION_MODES, 1);
        }
        if (i == 16) {
            return b(cameraCharacteristics, z2) != 0;
        }
        return false;
    }

    public static int b(CameraCharacteristics cameraCharacteristics, boolean z) {
        if (z && SharedConfig.getDevicePerformanceClass() >= 1 && c(cameraCharacteristics, CameraCharacteristics.STATISTICS_INFO_AVAILABLE_FACE_DETECT_MODES, 2)) {
            return 2;
        }
        return c(cameraCharacteristics, CameraCharacteristics.STATISTICS_INFO_AVAILABLE_FACE_DETECT_MODES, 1) ? 1 : 0;
    }

    public static boolean c(CameraCharacteristics cameraCharacteristics, CameraCharacteristics.Key<int[]> key, int i) {
        try {
            int[] iArr = (int[]) cameraCharacteristics.get(key);
            if (iArr != null) {
                for (int val : iArr) {
                    if (val == i) {
                        return true;
                    }
                }
            }
        } catch (Throwable ignored) {
        }
        return false;
    }
}
