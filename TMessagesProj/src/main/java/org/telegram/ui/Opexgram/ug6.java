package org.telegram.ui.Opexgram;
import java.nio.ByteBuffer;

public final class ug6 extends gu {
    public final /* synthetic */ byte i;

    public ug6(byte b) {
        this.i = b;
    }

    public static void l(int i, ByteBuffer byteBuffer) {
        float f = (float) (i * 4.656612875245797E-10d);
        byteBuffer.putInt(Float.isNaN(f) ? 0 : Float.floatToIntBits(f));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0180 A[ADDED_TO_REGION, LOOP:9: B:62:0x0180->B:63:0x0182, LOOP_START, PHI: r2
      0x0180: PHI (r2v24 int) = (r2v23 int), (r2v25 int) binds: [B:19:0x0056, B:63:0x0182] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // fo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(ByteBuffer byteBuffer) {
        ByteBuffer k;
        int i;
        switch (this.i) {
            case 0:
                int position = byteBuffer.position();
                int limit = byteBuffer.limit();
                int i2 = limit - position;
                int i3 = this.b.c;
                if (i3 == 2) {
                    k = k(i2 << 1);
                    while (position < limit) {
                        l(byteBuffer.getShort(position) << 16, k);
                        position += 2;
                    }
                } else if (i3 == 3) {
                    k = k(i2 << 2);
                    while (position < limit) {
                        l(((byteBuffer.get(position) & 255) - 128) << 24, k);
                        position++;
                    }
                } else if (i3 == 21) {
                    k = k((i2 / 3) << 2);
                    while (position < limit) {
                        l(wr8.c(byteBuffer.get(position + 2), byteBuffer.get(position + 1), byteBuffer.get(position), (byte) 0), k);
                        position += 3;
                    }
                } else if (i3 == 22) {
                    k = k(i2);
                    while (position < limit) {
                        l(byteBuffer.getInt(position), k);
                        position += 4;
                    }
                } else if (i3 == 268435456) {
                    k = k(i2 << 1);
                    while (position < limit) {
                        l(Short.reverseBytes(byteBuffer.getShort(position)) << 16, k);
                        position += 2;
                    }
                } else if (i3 == 1342177280) {
                    k = k((i2 / 3) << 2);
                    while (position < limit) {
                        l(wr8.c(byteBuffer.get(position), byteBuffer.get(position + 1), byteBuffer.get(position + 2), (byte) 0), k);
                        position += 3;
                    }
                } else if (i3 == 1610612736) {
                    k = k(i2);
                    while (position < limit) {
                        l(Integer.reverseBytes(byteBuffer.getInt(position)), k);
                        position += 4;
                    }
                } else if (i3 == 1879048192) {
                    k = k(i2 / 2);
                    while (position < limit) {
                        k.putFloat((float) byteBuffer.getDouble(position));
                        position += 8;
                    }
                } else if (i3 == 1895825408) {
                    k = k(i2);
                    while (position < limit) {
                        k.putFloat(Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt(position))));
                        position += 4;
                    }
                } else if (i3 != 1912602624) {
                    le6.d();
                    break;
                } else {
                    k = k(i2 / 2);
                    while (position < limit) {
                        k.putFloat((float) Double.longBitsToDouble(Long.reverseBytes(byteBuffer.getLong(position))));
                        position += 8;
                    }
                }
                byteBuffer.position(byteBuffer.limit());
                k.flip();
                break;
            default:
                int position2 = byteBuffer.position();
                int limit2 = byteBuffer.limit();
                int i4 = limit2 - position2;
                int i5 = this.b.c;
                if (i5 != 3) {
                    if (i5 != 4) {
                        if (i5 != 21) {
                            if (i5 != 22) {
                                if (i5 != 268435456) {
                                    if (i5 != 1342177280) {
                                        if (i5 != 1610612736) {
                                            if (i5 != 1879048192) {
                                                if (i5 != 1895825408) {
                                                    if (i5 != 1912602624) {
                                                        le6.d();
                                                        break;
                                                    }
                                                }
                                            }
                                            i4 /= 4;
                                        }
                                    }
                                }
                                ByteBuffer k2 = k(i4);
                                i = this.b.c;
                                if (i == 3) {
                                    while (position2 < limit2) {
                                        k2.put((byte) 0);
                                        k2.put((byte) ((byteBuffer.get(position2) & 255) - 128));
                                        position2++;
                                    }
                                } else if (i == 4) {
                                    while (position2 < limit2) {
                                        short h = (short) (et6.h(byteBuffer.getFloat(position2), -1.0f, 1.0f) * 32767.0f);
                                        k2.put((byte) (h & 255));
                                        k2.put((byte) ((h >> 8) & 255));
                                        position2 += 4;
                                    }
                                } else if (i == 21) {
                                    while (position2 < limit2) {
                                        k2.put(byteBuffer.get(position2 + 1));
                                        k2.put(byteBuffer.get(position2 + 2));
                                        position2 += 3;
                                    }
                                } else if (i == 22) {
                                    while (position2 < limit2) {
                                        k2.put(byteBuffer.get(position2 + 2));
                                        k2.put(byteBuffer.get(position2 + 3));
                                        position2 += 4;
                                    }
                                } else if (i == 268435456) {
                                    while (position2 < limit2) {
                                        k2.put(byteBuffer.get(position2 + 1));
                                        k2.put(byteBuffer.get(position2));
                                        position2 += 2;
                                    }
                                } else if (i == 1342177280) {
                                    while (position2 < limit2) {
                                        k2.put(byteBuffer.get(position2 + 1));
                                        k2.put(byteBuffer.get(position2));
                                        position2 += 3;
                                    }
                                } else if (i == 1610612736) {
                                    while (position2 < limit2) {
                                        k2.put(byteBuffer.get(position2 + 1));
                                        k2.put(byteBuffer.get(position2));
                                        position2 += 4;
                                    }
                                } else if (i == 1879048192) {
                                    while (position2 < limit2) {
                                        short max = (short) (Math.max(-1.0d, Math.min(byteBuffer.getDouble(position2), 1.0d)) * 32767.0d);
                                        k2.put((byte) (max & 255));
                                        k2.put((byte) ((max >> 8) & 255));
                                        position2 += 8;
                                    }
                                } else if (i == 1895825408) {
                                    while (position2 < limit2) {
                                        short h2 = (short) (et6.h(Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt(position2))), -1.0f, 1.0f) * 32767.0f);
                                        k2.put((byte) (h2 & 255));
                                        k2.put((byte) ((h2 >> 8) & 255));
                                        position2 += 4;
                                    }
                                } else if (i != 1912602624) {
                                    le6.d();
                                    break;
                                } else {
                                    while (position2 < limit2) {
                                        short max2 = (short) (Math.max(-1.0d, Math.min(Double.longBitsToDouble(Long.reverseBytes(byteBuffer.getLong(position2))), 1.0d)) * 32767.0d);
                                        k2.put((byte) (max2 & 255));
                                        k2.put((byte) ((max2 >> 8) & 255));
                                        position2 += 8;
                                    }
                                }
                                byteBuffer.position(byteBuffer.limit());
                                k2.flip();
                                break;
                            }
                        }
                        i4 /= 3;
                    }
                    i4 /= 2;
                    ByteBuffer k22 = k(i4);
                    i = this.b.c;
                    if (i == 3) {
                    }
                    byteBuffer.position(byteBuffer.limit());
                    k22.flip();
                }
                i4 <<= 1;
                ByteBuffer k222 = k(i4);
                i = this.b.c;
                if (i == 3) {
                }
                byteBuffer.position(byteBuffer.limit());
                k222.flip();
        }
    }

    @Override // gu
    public final ao g(ao aoVar) throws eo {
        switch (this.i) {
            case 0:
                int i = aoVar.c;
                if (et6.N(i)) {
                    return i != 4 ? new ao(aoVar.a, aoVar.b, 4) : ao.e;
                }
                throw new eo(aoVar);
            default:
                int i2 = aoVar.c;
                if (et6.N(i2)) {
                    return i2 != 2 ? new ao(aoVar.a, aoVar.b, 2) : ao.e;
                }
                throw new eo(aoVar);
        }
    }
}
