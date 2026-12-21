package org.telegram.ui.Opexgram;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;

public final class w47 {
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public int e;
    public boolean f;
    public byte[] g;

    public static w47 a(int i, String str) {
        w47 w47Var = new w47();
        w47Var.a = true;
        w47Var.e = 8;
        byte[] bArr = {3, (byte) (i & 255)};
        if (str == null || str.length() == 0) {
            w47Var.c(bArr);
            return w47Var;
        }
        byte[] a = nv3.a(str);
        byte[] bArr2 = new byte[a.length + 2];
        System.arraycopy(bArr, 0, bArr2, 0, 2);
        System.arraycopy(a, 0, bArr2, 2, a.length);
        w47Var.c(bArr2);
        return w47Var;
    }

    public final int b() {
        byte[] bArr = this.g;
        if (bArr == null || bArr.length < 2) {
            return 1005;
        }
        return ((bArr[0] & 255) << 8) | (bArr[1] & 255);
    }

    public final void c(byte[] bArr) {
        if (bArr != null && bArr.length == 0) {
            bArr = null;
        }
        this.g = bArr;
    }

    public final String toString() {
        String str;
        StringBuilder n = nv1.n("WebSocketFrame(FIN=");
        n.append(this.a ? "1" : "0");
        n.append(",RSV1=");
        n.append(this.b ? "1" : "0");
        n.append(",RSV2=");
        n.append(this.c ? "1" : "0");
        n.append(",RSV3=");
        n.append(this.d ? "1" : "0");
        n.append(",Opcode=");
        int i = this.e;
        SecureRandom secureRandom = nv3.a;
        if (i == 0) {
            str = "CONTINUATION";
        } else if (i == 1) {
            str = "TEXT";
        } else if (i != 2) {
            switch (i) {
                case 8:
                    str = "CLOSE";
                    break;
                case 9:
                    str = "PING";
                    break;
                case 10:
                    str = "PONG";
                    break;
                default:
                    if (1 <= i && i <= 7) {
                        str = String.format("DATA(0x%X)", Integer.valueOf(i));
                        break;
                    } else if (8 <= i && i <= 15) {
                        str = String.format("CONTROL(0x%X)", Integer.valueOf(i));
                        break;
                    } else {
                        str = String.format("0x%X", Integer.valueOf(i));
                        break;
                    }
                    break;
            }
        } else {
            str = "BINARY";
        }
        n.append(str);
        n.append(",Length=");
        byte[] bArr = this.g;
        n.append(bArr == null ? 0 : bArr.length);
        int i2 = this.e;
        String str2 = null;
        if (i2 == 1) {
            n.append(",Payload=");
            if (this.g == null) {
                n.append("null");
            } else if (this.b) {
                n.append("compressed");
            } else {
                n.append("\"");
                byte[] bArr2 = this.g;
                if (bArr2 != null) {
                    try {
                        str2 = new String(bArr2, 0, bArr2.length, "UTF-8");
                    } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                    }
                }
                n.append(str2);
                n.append("\"");
            }
        } else if (i2 == 2) {
            n.append(",Payload=");
            if (this.g == null) {
                n.append("null");
            } else if (this.b) {
                n.append("compressed");
            } else {
                int i3 = 0;
                while (true) {
                    byte[] bArr3 = this.g;
                    if (i3 < bArr3.length) {
                        n.append(String.format("%02X ", Integer.valueOf(bArr3[i3] & 255)));
                        i3++;
                    } else if (bArr3.length != 0) {
                        n.setLength(n.length() - 1);
                    }
                }
            }
        } else if (i2 == 8) {
            n.append(",CloseCode=");
            n.append(b());
            n.append(",Reason=");
            byte[] bArr4 = this.g;
            if (bArr4 != null && bArr4.length >= 3) {
                try {
                    str2 = new String(bArr4, 2, bArr4.length - 2, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused2) {
                }
            }
            if (str2 == null) {
                n.append("null");
            } else {
                n.append("\"");
                n.append(str2);
                n.append("\"");
            }
        }
        n.append(")");
        return n.toString();
    }
}
