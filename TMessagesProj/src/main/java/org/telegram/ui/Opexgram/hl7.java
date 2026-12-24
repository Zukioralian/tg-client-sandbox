package org.telegram.ui.Opexgram;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.Utilities;

public abstract class hl7 {
    public static final tf4 a = new tf4((byte) 3);
    public static volatile boolean b;

    public static void a() {
        tf4 tf4Var = a;
        AndroidUtilities.cancelRunOnUIThread(tf4Var);
        AndroidUtilities.runOnUIThread(tf4Var, Utilities.random.nextInt(60001) + 60000);
    }
}
