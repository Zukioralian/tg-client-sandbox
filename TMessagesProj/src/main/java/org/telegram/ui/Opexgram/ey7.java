package org.telegram.ui.Opexgram;

public abstract class ey7 {
    public static void a(long j, sr4 sr4Var, fm6[] fm6VarArr) {
        int i;
        while (true) {
            if (sr4Var.a() <= 1) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (sr4Var.a() == 0) {
                    i = -1;
                    break;
                }
                int A = sr4Var.A();
                i2 += A;
                if (A != 255) {
                    i = i2;
                    break;
                }
            }
            int i3 = 0;
            while (true) {
                if (sr4Var.a() == 0) {
                    i3 = -1;
                    break;
                }
                int A2 = sr4Var.A();
                i3 += A2;
                if (A2 != 255) {
                    break;
                }
            }
            int i4 = sr4Var.b + i3;
            if (i3 == -1 || i3 > sr4Var.a()) {
                ak7.f("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i4 = sr4Var.c;
            } else if (i == 4 && i3 >= 8) {
                int A3 = sr4Var.A();
                int H = sr4Var.H();
                int m = H == 49 ? sr4Var.m() : 0;
                int A4 = sr4Var.A();
                if (H == 47) {
                    sr4Var.O(1);
                }
                boolean z = A3 == 181 && (H == 49 || H == 47) && A4 == 3;
                if (H == 49) {
                    z &= m == 1195456820;
                }
                if (z) {
                    b(j, sr4Var, fm6VarArr);
                }
            }
            sr4Var.N(i4);
        }
    }

    public static void b(long j, sr4 sr4Var, fm6[] fm6VarArr) {
        int A = sr4Var.A();
        if ((A & 64) != 0) {
            sr4Var.O(1);
            int i = (A & 31) * 3;
            int i2 = sr4Var.b;
            for (fm6 fm6Var : fm6VarArr) {
                sr4Var.N(i2);
                fm6Var.sampleData(sr4Var, i);
                wy8.p(j != -9223372036854775807L);
                fm6Var.sampleMetadata(j, 1, i, 0, null);
            }
        }
    }
}
