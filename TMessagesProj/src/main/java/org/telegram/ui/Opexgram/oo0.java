package org.telegram.ui.Opexgram;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;

public final /* synthetic */ class oo0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uo0 b;

    public /* synthetic */ oo0(uo0 uo0Var, byte b) {
        this.a = b;
        this.b = uo0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        File[] listFiles;
        byte b = this.a;
        byte b2 = 1;
        uo0 uo0Var = this.b;
        switch (b) {
            case 0:
                uo0Var.c();
                ip0 ip0Var = uo0Var.l;
                if (ip0Var != null) {
                    ip0.b(ip0Var.a);
                }
                uo0Var.F = true;
                uo0Var.h(6);
                uo0Var.k();
                break;
            case 1:
                try {
                    ip0 a = ip0.a();
                    uo0Var.l = a;
                    if (a == null) {
                        uo0Var.e(LocaleController.getString(R.string.OpexgramExportErrorFolder));
                        break;
                    } else {
                        File file = a.a;
                        File filesDirFixed = ApplicationLoader.getFilesDirFixed("chatexport");
                        int i = 0;
                        if (filesDirFixed != null && (listFiles = filesDirFixed.listFiles()) != null) {
                            for (File file2 : listFiles) {
                                if (!file2.equals(file)) {
                                    ip0.b(file2);
                                }
                            }
                        }
                        if (uo0Var.b.a()) {
                            uo0Var.h = new sp0(uo0Var.a.a, uo0Var.l.a, new j53((Object) uo0Var, (byte) 7));
                        }
                        if ((uo0Var.b.a & 1) != 0) {
                            uo0Var.i.add(new mp0(uo0Var.f));
                        }
                        if ((uo0Var.b.a & 2) != 0) {
                            uo0Var.i.add(new np0(uo0Var.f));
                        }
                        ArrayList arrayList = uo0Var.i;
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            cq0 cq0Var = (cq0) obj;
                            cq0Var.c(uo0Var.b, uo0Var.l.a);
                            cq0Var.a(uo0Var.a.a());
                        }
                        uo0Var.f();
                        break;
                    }
                } catch (Throwable th) {
                    FileLog.e("ChatExport: preparing failed", th);
                    uo0Var.e(uo0.i(th));
                    return;
                }
                break;
            default:
                if (!uo0Var.D && !uo0Var.F) {
                    mt6 mt6Var = uo0Var.d;
                    mt6Var.getClass();
                    AndroidUtilities.runOnUIThread(new ho0(mt6Var, b2));
                    uo0Var.e.d = 0L;
                    uo0Var.a();
                    break;
                }
                break;
        }
    }
}
