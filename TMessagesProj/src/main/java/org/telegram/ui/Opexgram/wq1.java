package org.telegram.ui.Opexgram;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public final class wq1 {
    public final int a;
    public final int b;
    public final long c;
    public final byte[] d;

    public wq1(int i, byte[] bArr, int i2, long j) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = bArr;
    }

    public static wq1 a(long j, ByteOrder byteOrder) {
        long[] jArr = {j};
        ByteBuffer wrap = ByteBuffer.wrap(new byte[ar1.F[4]]);
        wrap.order(byteOrder);
        wrap.putInt((int) jArr[0]);
        return new wq1(4, 1, wrap.array());
    }

    public static wq1 b(yq1 yq1Var, ByteOrder byteOrder) {
        yq1[] yq1VarArr = {yq1Var};
        ByteBuffer wrap = ByteBuffer.wrap(new byte[ar1.F[5]]);
        wrap.order(byteOrder);
        yq1 yq1Var2 = yq1VarArr[0];
        wrap.putInt((int) yq1Var2.a);
        wrap.putInt((int) yq1Var2.b);
        return new wq1(5, 1, wrap.array());
    }

    public static wq1 c(int i, ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[ar1.F[3]]);
        wrap.order(byteOrder);
        wrap.putShort((short) new int[]{i}[0]);
        return new wq1(3, 1, wrap.array());
    }

    public final double d(ByteOrder byteOrder) {
        Object g = g(byteOrder);
        if (g == null) {
            throw new NumberFormatException("NULL can't be converted to a double value");
        }
        if (g instanceof String) {
            return Double.parseDouble((String) g);
        }
        if (g instanceof long[]) {
            if (((long[]) g).length == 1) {
                return ((long[]) g)[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (g instanceof int[]) {
            if (((int[]) g).length == 1) {
                return ((int[]) g)[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (g instanceof double[]) {
            double[] dArr = (double[]) g;
            if (dArr.length == 1) {
                return dArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(g instanceof yq1[])) {
            throw new NumberFormatException("Couldn't find a double value");
        }
        yq1[] yq1VarArr = (yq1[]) g;
        if (yq1VarArr.length != 1) {
            throw new NumberFormatException("There are more than one component");
        }
        yq1 yq1Var = yq1VarArr[0];
        return yq1Var.a / yq1Var.b;
    }

    public final int e(ByteOrder byteOrder) {
        Object g = g(byteOrder);
        if (g == null) {
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }
        if (g instanceof String) {
            return Integer.parseInt((String) g);
        }
        if (g instanceof long[]) {
            long[] jArr = (long[]) g;
            if (jArr.length == 1) {
                return (int) jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(g instanceof int[])) {
            throw new NumberFormatException("Couldn't find a integer value");
        }
        int[] iArr = (int[]) g;
        if (iArr.length == 1) {
            return iArr[0];
        }
        throw new NumberFormatException("There are more than one component");
    }

    public final String f(ByteOrder byteOrder) {
        Object g = g(byteOrder);
        if (g == null) {
            return null;
        }
        if (g instanceof String) {
            return (String) g;
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        if (g instanceof long[]) {
            long[] jArr = (long[]) g;
            while (i < jArr.length) {
                sb.append(jArr[i]);
                i++;
                if (i != jArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (g instanceof int[]) {
            int[] iArr = (int[]) g;
            while (i < iArr.length) {
                sb.append(iArr[i]);
                i++;
                if (i != iArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (g instanceof double[]) {
            double[] dArr = (double[]) g;
            while (i < dArr.length) {
                sb.append(dArr[i]);
                i++;
                if (i != dArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (!(g instanceof yq1[])) {
            return null;
        }
        yq1[] yq1VarArr = (yq1[]) g;
        while (i < yq1VarArr.length) {
            sb.append(yq1VarArr[i].a);
            sb.append('/');
            sb.append(yq1VarArr[i].b);
            i++;
            if (i != yq1VarArr.length) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0105: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:262), block:B:105:0x0105 */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0131 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v14, types: [int[]] */
    /* JADX WARN: Type inference failed for: r13v15, types: [long[]] */
    /* JADX WARN: Type inference failed for: r13v16, types: [yq1[]] */
    /* JADX WARN: Type inference failed for: r13v17, types: [int[]] */
    /* JADX WARN: Type inference failed for: r13v18, types: [int[]] */
    /* JADX WARN: Type inference failed for: r13v19, types: [yq1[]] */
    /* JADX WARN: Type inference failed for: r13v20, types: [double[]] */
    /* JADX WARN: Type inference failed for: r13v21, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r13v22, types: [double[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable g(ByteOrder byteOrder) {
        try {
        Exception e = null;
        Throwable th = null;
        vq1 vq1Var;
        InputStream inputStream = null;
        String str;
        byte b;

        byte[] bArr = this.d;
        InputStream inputStream2 = null;
        try {
            try {
                vq1Var = new vq1(bArr);
                try {
                    vq1Var.b = byteOrder;
                    int i = this.a;
                    int i2 = 0;
                    int i3 = this.b;
                    switch (i) {
                        case 1:
                        case 6:
                            if (bArr.length != 1 || (b = bArr[0]) < 0 || b > 1) {
                                str = new String(bArr, ar1.O);
                                try {
                                    vq1Var.close();
                                    return str;
                                } catch (IOException e$1) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e);
                                    return str;
                                }
                            }
                            String str2 = new String(new char[]{(char) (b + 48)});
                            try {
                                vq1Var.close();
                                return str2;
                            } catch (IOException e2) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e2);
                                return str2;
                            }
                        case 2:
                        case 7:
                            if (i3 >= ar1.G.length) {
                                int i4 = 0;
                                while (true) {
                                    byte[] bArr2 = ar1.G;
                                    if (i4 >= bArr2.length) {
                                        i2 = bArr2.length;
                                    } else if (bArr[i4] == bArr2[i4]) {
                                        i4++;
                                    }
                                }
                            }
                            StringBuilder sb = new StringBuilder();
                            while (i2 < i3) {
                                byte b2 = bArr[i2];
                                if (b2 == 0) {
                                    str = sb.toString();
                                    vq1Var.close();
                                    return str;
                                }
                                if (b2 >= 32) {
                                    sb.append((char) b2);
                                } else {
                                    sb.append('?');
                                }
                                i2++;
                            }
                            str = sb.toString();
                            vq1Var.close();
                            return str;
                        case 3:
                            int[] r13_3 = new int[i3];
                            while (i2 < i3) {
                                r13_3[i2] = vq1Var.readUnsignedShort();
                                i2++;
                            }
                            try {
                                vq1Var.close();
                                return r13_3;
                            } catch (IOException e3) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e3);
                                return r13_3;
                            }
                        case 4:
                            long[] r13_4 = new long[i3];
                            while (i2 < i3) {
                                r13_4[i2] = vq1Var.readInt() & 4294967295L;
                                i2++;
                            }
                            vq1Var.close();
                            return r13_4;
                        case 5:
                            yq1[] r13_5 = new yq1[i3];
                            while (i2 < i3) {
                                r13_5[i2] = new yq1(vq1Var.readInt() & 4294967295L, vq1Var.readInt() & 4294967295L);
                                i2++;
                            }
                            vq1Var.close();
                            return r13_5;
                        case 8:
                            int[] r13_8 = new int[i3];
                            while (i2 < i3) {
                                r13_8[i2] = vq1Var.readShort();
                                i2++;
                            }
                            vq1Var.close();
                            return r13_8;
                        case 9:
                            int[] r13_9 = new int[i3];
                            while (i2 < i3) {
                                r13_9[i2] = vq1Var.readInt();
                                i2++;
                            }
                            vq1Var.close();
                            return r13_9;
                        case 10:
                            yq1[] r13_10 = new yq1[i3];
                            while (i2 < i3) {
                                r13_10[i2] = new yq1(vq1Var.readInt(), vq1Var.readInt());
                                i2++;
                            }
                            vq1Var.close();
                            return r13_10;
                        case 11:
                            double[] r13_11 = new double[i3];
                            while (i2 < i3) {
                                r13_11[i2] = vq1Var.readFloat();
                                i2++;
                            }
                            vq1Var.close();
                            return r13_11;
                        case 12:
                            double[] r13_12 = new double[i3];
                            while (i2 < i3) {
                                r13_12[i2] = vq1Var.readDouble();
                                i2++;
                            }
                            vq1Var.close();
                            return r13_12;
                        default:
                            try {
                                vq1Var.close();
                                return null;
                            } catch (IOException e4) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e4);
                                return null;
                            }
                    }
                } catch (IOException e5) {
                    e = e5;
                    Log.w("ExifInterface", "IOException occurred during reading a value", e);
                    if (vq1Var != null) {
                        try {
                            vq1Var.close();
                        } catch (IOException e6) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e6);
                        }
                    }
                    return null;
                }
            } catch (Throwable th$1) {
                th = th$1;
                inputStream2 = inputStream;
                if (inputStream2 != null) {
                    try {
                        inputStream2.close();
                    } catch (IOException e7) {
                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e7);
                    }
                }
                throw th;
            }
        } catch (IOException e8) {
            e = e8;
            vq1Var = null;
        } catch (Throwable th2) {
            th = th2;
            if (inputStream2 != null) {
            }
            throw th;
        }


        return null;
        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(ar1.E[this.a]);
        sb.append(", data length:");
        return rq5.p(this.d.length, ")", sb);
    }

    public wq1(int i, int i2, byte[] bArr) {
        this(i, bArr, i2, -1L);
    }
}
