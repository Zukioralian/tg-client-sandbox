package org.telegram.ui.Opexgram;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public final class fd0 extends gu {
    public oj2 i;
    public oj2 j;

    @Override // fo
    public final void c(ByteBuffer byteBuffer) {
        oj2 oj2Var = this.j;
        oj2Var.getClass();
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        ByteBuffer k = k(((limit - position) / this.b.d) * this.c.d);
        while (position < limit) {
            for (int i = 0; i < oj2Var.b; i++) {
                int u = (et6.u(this.b.c) * oj2Var.b(i)) + position;
                int i2 = this.b.c;
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 != 21) {
                                if (i2 != 22) {
                                    if (i2 != 268435456) {
                                        if (i2 != 1342177280) {
                                            if (i2 != 1610612736) {
                                                if (i2 != 1879048192) {
                                                    if (i2 != 1895825408) {
                                                        if (i2 != 1912602624) {
                                                            f67.g(this.b.c, "Unexpected encoding: ");
                                                            return;
                                                        }
                                                    }
                                                }
                                                k.putDouble(byteBuffer.getDouble(u));
                                            }
                                        }
                                    }
                                }
                                k.putInt(byteBuffer.getInt(u));
                            }
                            ByteOrder order = byteBuffer.order();
                            ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
                            byte b = byteBuffer.get(order == byteOrder ? u : u + 2);
                            byte b2 = byteBuffer.get(u + 1);
                            if (byteBuffer.order() == byteOrder) {
                                u += 2;
                            }
                            int i3 = ((((b << 24) & (-16777216)) | ((b2 << 16) & 16711680)) | ((byteBuffer.get(u) << 8) & 65280)) >> 8;
                            wy8.h(((-16777216) & i3) == 0 || (i3 & (-8388608)) == -8388608, "Value out of range of 24-bit integer: %s", Integer.toHexString(i3));
                            wy8.g(k.remaining() >= 3);
                            k.put((byte) (k.order() == byteOrder ? (i3 & 16711680) >> 16 : i3 & 255)).put((byte) ((65280 & i3) >> 8)).put((byte) (k.order() == byteOrder ? i3 & 255 : (i3 & 16711680) >> 16));
                        }
                        k.putFloat(byteBuffer.getFloat(u));
                    } else {
                        k.put(byteBuffer.get(u));
                    }
                }
                k.putShort(byteBuffer.getShort(u));
            }
            position += this.b.d;
        }
        byteBuffer.position(limit);
        k.flip();
    }

    @Override // gu
    public final ao g(ao aoVar) throws eo {
        int i = aoVar.c;
        oj2 oj2Var = this.i;
        if (oj2Var == null) {
            return ao.e;
        }
        int i2 = aoVar.b;
        if (!et6.N(i)) {
            throw new eo(aoVar);
        }
        int i3 = oj2Var.b;
        boolean z = i2 != i3;
        int i4 = 0;
        while (i4 < i3) {
            int b = oj2Var.b(i4);
            if (b >= i2) {
                throw new eo("Channel map (" + oj2Var + ") trying to access non-existent input channel.", aoVar);
            }
            z |= b != i4;
            i4++;
        }
        return z ? new ao(aoVar.a, i3, i) : ao.e;
    }

    @Override // gu
    public final void h() {
        this.j = this.i;
    }

    @Override // gu
    public final void j() {
        this.j = null;
        this.i = null;
    }
}
