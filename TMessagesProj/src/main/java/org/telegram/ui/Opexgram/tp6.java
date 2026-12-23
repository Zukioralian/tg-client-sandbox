package org.telegram.ui.Opexgram;
import java.io.IOException;
import java.util.Calendar;

public class tp6 extends zo6 {
    @Override // zo6
    public final void write(cq2 cq2Var, Object obj) throws IOException {
        Calendar calendar = (Calendar) obj;
        if (calendar == null) {
            cq2Var.i();
            return;
        }
        cq2Var.c();
        cq2Var.g("year");
        cq2Var.o(calendar.get(1));
        cq2Var.g("month");
        cq2Var.o(calendar.get(2));
        cq2Var.g("dayOfMonth");
        cq2Var.o(calendar.get(5));
        cq2Var.g("hourOfDay");
        cq2Var.o(calendar.get(11));
        cq2Var.g("minute");
        cq2Var.o(calendar.get(12));
        cq2Var.g("second");
        cq2Var.o(calendar.get(13));
        cq2Var.f();
    }
}
