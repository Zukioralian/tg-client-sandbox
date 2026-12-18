package org.telegram.ui.Opexgram;

public final class xf4 {
    public final /* synthetic */ byte a;
    public int b;
    public String c;

    public /* synthetic */ xf4() {
        this.a = 1;
    }

    public xf4(String str, byte b) {
        this.a = b;
        switch (b) {
            case 3:
                this.c = str;
                this.b = 0;
                return;
            default:
                String[] split = str.split(" +", 3);
                if (split.length >= 2) {
                    this.b = Integer.parseInt(split[1]);
                    this.c = str;
                    return;
                } else {
                    eu4.f();
                    throw null;
                }
        }
    }

    public xf4(String str, int i) {
        this.a = 0;
        this.c = str;
        this.b = i;
    }

    public xf4(String str, int i, Object[] objArr) {
        this.a = 1;
        this.c = String.format(str, objArr);
        this.b = i;
    }

    public final int a() {
        String str = this.c;
        int i = this.b;
        this.b = i + 1;
        char charAt = str.charAt(i);
        if (charAt < 0xd800) {
            return charAt;
        }
        int i2 = charAt & 0x1fff;
        int i3 = 13;
        while (true) {
            int i4 = this.b;
            this.b = i4 + 1;
            char charAt2 = str.charAt(i4);
            if (charAt2 < 0xd800) {
                return i2 | (charAt2 << i3);
            }
            i2 |= (charAt2 & 0x1fff) << i3;
            i3 += 13;
        }
    }

    @Override
    public final String toString() {
        switch (this.a) {
            case 1:
                return this.b + ": " + this.c;
            case 2:
                return this.c;
            default:
                return super.toString();
        }
    }
}
