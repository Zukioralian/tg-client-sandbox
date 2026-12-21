package org.telegram.ui.Opexgram;
import org.telegram.messenger.Utilities;

public final /* synthetic */ class ko0 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mo0 b;

    public /* synthetic */ ko0(mo0 mo0Var, byte b) {
        this.a = b;
        this.b = mo0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
    @Override // org.telegram.messenger.Utilities.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run(java.lang.Object r5) {
        /*
            r4 = this;
            byte r0 = r4.a
            r1 = 0
            mo0 r4 = r4.b
            switch(r0) {
                case 0: goto L1a;
                default: goto L8;
            }
        L8:
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            r0 = 7
            int r5 = java.lang.Math.min(r0, r5)
            int r5 = java.lang.Math.max(r1, r5)
            r4.p = r5
            return
        L1a:
            java.lang.String r5 = (java.lang.String) r5
            if (r5 == 0) goto L3a
            r2 = -54075658999336(0xffffced1878de9d8, double:NaN)
            java.lang.String r0 = li7.a(r2)
            r2 = -54105723770408(0xffffceca878de9d8, double:NaN)
            java.lang.String r2 = li7.a(r2)
            java.lang.String r5 = r5.replaceAll(r0, r2)
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto L3c
        L3a:
            r5 = r1
            goto L4c
        L3c:
            int r0 = r5.length()
            r2 = 9
            if (r0 <= r2) goto L48
            r5 = 2147483647(0x7fffffff, float:NaN)
            goto L4c
        L48:
            int r5 = java.lang.Integer.parseInt(r5)
        L4c:
            if (r5 <= 0) goto L69
            r4.s = r5
            r0 = r1
        L51:
            r2 = 8
            if (r0 >= r2) goto L63
            int[] r2 = aq0.j
            r2 = r2[r0]
            if (r2 != r5) goto L60
            r4.r = r0
            r4.s = r1
            goto L63
        L60:
            int r0 = r0 + 1
            goto L51
        L63:
            org.telegram.ui.Components.UniversalAdapter r4 = r4.e
            r5 = 1
            r4.update(r5)
        L69:
            return
        */
        mo0 target = this.b;
        if (this.a != 0) {
            int index = ((Integer) r5).intValue();
            target.p = Math.max(0, Math.min(7, index));
            return;
        }

        String text = (String) r5;
        int parsed;
        if (text == null) {
            parsed = 0;
        } else {
            text = text.replaceAll(li7.a(-54075658999336L), li7.a(-54105723770408L));
            if (text.isEmpty()) {
                parsed = 0;
            } else if (text.length() > 9) {
                parsed = Integer.MAX_VALUE;
            } else {
                parsed = Integer.parseInt(text);
            }
        }

        if (parsed > 0) {
            target.s = parsed;
            for (int index = 0; index < 8; index++) {
                if (aq0.j[index] == parsed) {
                    target.r = index;
                    target.s = 0;
                    break;
                }
            }
            target.e.update(true);
        }
    }
}
