package org.telegram.ui.Opexgram;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class r52 {
    public static final Pattern c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
    public int a = -1;
    public int b = -1;

    public final boolean a(String str) {
        Matcher matcher = c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String group = matcher.group(1);
            String str2 = et6.a;
            int parseInt = Integer.parseInt(group, 16);
            int parseInt2 = Integer.parseInt(matcher.group(2), 16);
            if (parseInt <= 0 && parseInt2 <= 0) {
                return false;
            }
            this.a = parseInt;
            this.b = parseInt2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x007e, code lost:
    
        if (r0.apply(r6) == false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(tu3 tu3Var) {
        su3 su3Var;
        tu3Var.getClass();
        pj2 p = sj2.p();
        su3[] su3VarArr = tu3Var.a;
        int length = su3VarArr.length;
        int i = 0;
        while (true) {
            su3 su3Var2 = null;
            if (i >= length) {
                break;
            }
            su3 su3Var3 = su3VarArr[i];
            if (hw0.class.isAssignableFrom(su3Var3.getClass())) {
                su3 su3Var4 = (su3) hw0.class.cast(su3Var3);
                if (((hw0) su3Var4).c.equals("iTunSMPB")) {
                    su3Var2 = su3Var4;
                }
            }
            if (su3Var2 != null) {
                p.c(su3Var2);
            }
            i++;
        }
        qj2 listIterator = p.f().listIterator(0);
        while (listIterator.hasNext()) {
            if (a(((hw0) listIterator.next()).d)) {
                return;
            }
        }
        mc1 mc1Var = new mc1((byte) 2);
        pj2 p2 = sj2.p();
        for (su3 su3Var5 : tu3Var.a) {
            if (am2.class.isAssignableFrom(su3Var5.getClass())) {
                su3Var = (su3) am2.class.cast(su3Var5);
            }
            su3Var = null;
            if (su3Var != null) {
                p2.c(su3Var);
            }
        }
        qj2 listIterator2 = p2.f().listIterator(0);
        while (listIterator2.hasNext() && !a(((am2) listIterator2.next()).d)) {
        }
    }
}
