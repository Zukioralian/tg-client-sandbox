package org.telegram.ui.Opexgram;
import android.content.pm.PackageManager;
import android.content.pm.Signature;

public final class yb1 extends b99 {
    public yb1(byte kind) {
        super(kind);
    }
    @Override // b99
    public final Signature[] k(PackageManager packageManager, String str) {
        try {
        return packageManager.getPackageInfo(str, 64).signatures;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
