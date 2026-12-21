package org.telegram.ui.Opexgram;
import java.nio.ByteBuffer;
import java.util.UUID;
import org.telegram.tgnet.ConnectionsManager;

public abstract class lz8 {
    public static byte[] a(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length << 4) + 4;
        }
        ByteBuffer allocate = ByteBuffer.allocate(length);
        allocate.putInt(length);
        allocate.putInt(1886614376);
        allocate.putInt(uuidArr != null ? ConnectionsManager.FileTypePhoto : 0);
        allocate.putLong(uuid.getMostSignificantBits());
        allocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            allocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                allocate.putLong(uuid2.getMostSignificantBits());
                allocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr == null || bArr.length == 0) {
            allocate.putInt(0);
        } else {
            allocate.putInt(bArr.length);
            allocate.put(bArr);
        }
        return allocate.array();
    }

    public static l55 b(byte[] bArr) {
        UUID[] uuidArr;
        sr4 sr4Var = new sr4(bArr);
        if (sr4Var.c < 32) {
            return null;
        }
        sr4Var.N(0);
        int a = sr4Var.a();
        int m = sr4Var.m();
        if (m != a) {
            ak7.f("PsshAtomUtil", "Advertised atom size (" + m + ") does not match buffer size: " + a);
            return null;
        }
        int m2 = sr4Var.m();
        if (m2 != 1886614376) {
            yz4.t(m2, "Atom type is not pssh: ", "PsshAtomUtil");
            return null;
        }
        int e = z30.e(sr4Var.m());
        if (e > 1) {
            yz4.t(e, "Unsupported pssh version: ", "PsshAtomUtil");
            return null;
        }
        UUID uuid = new UUID(sr4Var.u(), sr4Var.u());
        if (e == 1) {
            int E = sr4Var.E();
            uuidArr = new UUID[E];
            for (int i = 0; i < E; i++) {
                uuidArr[i] = new UUID(sr4Var.u(), sr4Var.u());
            }
        } else {
            uuidArr = null;
        }
        int E2 = sr4Var.E();
        int a2 = sr4Var.a();
        if (E2 == a2) {
            byte[] bArr2 = new byte[E2];
            sr4Var.k(0, E2, bArr2);
            return new l55(uuid, e, bArr2, uuidArr);
        }
        ak7.f("PsshAtomUtil", "Atom data size (" + E2 + ") does not match the bytes left: " + a2);
        return null;
    }

    public static byte[] c(UUID uuid, byte[] bArr) {
        l55 b = b(bArr);
        if (b == null) {
            return null;
        }
        UUID uuid2 = (UUID) b.c;
        if (uuid.equals(uuid2)) {
            return b.b;
        }
        ak7.f("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + uuid2 + ".");
        return null;
    }
}
