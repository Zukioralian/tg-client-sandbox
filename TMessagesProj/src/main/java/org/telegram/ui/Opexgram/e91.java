package org.telegram.ui.Opexgram;
import java.io.File;
import java.util.LinkedHashSet;

public final class e91 extends fr2 implements t32 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ z91 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e91(z91 z91Var, byte b) {
        super(0);
        this.b = b;
        this.c = z91Var;
    }

    @Override // t32
    public final Object invoke() {
        try {
        switch (this.b) {
            case 0:
                return ((tv1) this.c.p.a()).b;
            default:
                qv1 qv1Var = this.c.a;
                File canonicalFile = ((File) qv1Var.b.invoke()).getCanonicalFile();
                synchronized (qv1.d) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = qv1.c;
                    if (linkedHashSet.contains(absolutePath)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    absolutePath.getClass();
                    linkedHashSet.add(absolutePath);
                }
                return new tv1(canonicalFile, (yv5) qv1Var.a.invoke(canonicalFile), new pv1(canonicalFile, (byte) 0));
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
