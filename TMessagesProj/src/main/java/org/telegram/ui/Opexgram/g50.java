package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.SharedMemory;
import android.system.OsConstants;
import java.nio.ByteBuffer;

public final class g50 {
    public final SharedMemory a;

    public g50(SharedMemory sharedMemory) {
        this.a = sharedMemory;
    }

    public static g50 a(byte[] bArr) {
        SharedMemory sharedMemory;
        try {
            sharedMemory = SharedMemory.create("BundleableByteArray", bArr.length);
        } catch (Exception e) {
            ak7.g("BundleableByteArray", "Failed to allocate shared memory for byte array, size=" + bArr.length, e);
            sharedMemory = null;
            return null;
        }
        try {
            ByteBuffer mapReadWrite = sharedMemory.mapReadWrite();
            mapReadWrite.put(bArr);
            SharedMemory.unmap(mapReadWrite);
            sharedMemory.setProtect(OsConstants.PROT_READ);
            return new g50(sharedMemory);
        } catch (Exception e2) {
            ak7.g("BundleableByteArray", "Failed to allocate shared memory for byte array, size=" + bArr.length, e2);
            if (sharedMemory != null) {
                sharedMemory.close();
            }
            return null;
        }
    }

    public static byte[] b(Bundle bundle) {
        SharedMemory sharedMemory = (SharedMemory) bundle.getParcelable(i50.f);
        if (sharedMemory == null) {
            return null;
        }
        ByteBuffer byteBuffer = null;
        try {
            byteBuffer = sharedMemory.mapReadOnly();
            byte[] bytes = new byte[sharedMemory.getSize()];
            byteBuffer.get(bytes);
            return bytes;
        } catch (Exception e) {
            ak7.g("BundleableByteArray", "Failed to read byte array from shared memory", e);
            return null;
        } finally {
            if (byteBuffer != null) {
                SharedMemory.unmap(byteBuffer);
            }
            sharedMemory.close();
        }
    }
}
