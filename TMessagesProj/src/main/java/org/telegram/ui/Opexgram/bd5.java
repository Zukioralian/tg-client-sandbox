package org.telegram.ui.Opexgram;

public final class bd5 {
    public static final /* synthetic */ Throwable a;
    public static final /* synthetic */ bd5 b;

    static {
        try {
            b = new bd5();
        } catch (Throwable th) {
            a = th;
        }
    }

    public static bd5 a() {
        String stringBuffer;
        bd5 bd5Var = b;
        if (bd5Var != null) {
            return bd5Var;
        }
        Throwable th = a;
        if (th == null) {
            stringBuffer = "com.googlecode.mp4parser.RequiresParseDetailAspect";
        } else {
            StringBuffer stringBuffer2 = new StringBuffer("Exception while initializing com.googlecode.mp4parser.RequiresParseDetailAspect: ");
            stringBuffer2.append(th);
            stringBuffer = stringBuffer2.toString();
        }
        k14 k14Var = new k14(stringBuffer);
        k14Var.a = th;
        throw k14Var;
    }

    public static void b(ir5 ir5Var) {
        Object obj = ir5Var.c;
        if (obj instanceof w0) {
            if (((w0) obj).isParsed()) {
                return;
            }
            ((w0) obj).parseDetails();
        } else {
            throw new RuntimeException("Only methods in subclasses of " + w0.class.getName() + " can  be annotated with ParseDetail");
        }
    }
}
