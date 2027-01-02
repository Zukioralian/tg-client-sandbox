package org.telegram.ui.Opexgram;
import androidx.car.app.navigation.model.Maneuver;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.TreeMap;

public abstract class s89 {
    public static final mp8 a(cq8 cq8Var) {
        try {
        try {
            fu6 d = cq8Var.d();
            if (d == null) {
                throw new jo8("Parser being asked to parse an empty input stream");
            }
            try {
                byte b = d.b;
                byte b2 = d.a;
                int i = 0;
                if (b2 == Byte.MIN_VALUE) {
                    long a = cq8Var.a();
                    if (a > 1000) {
                        throw new jo8("Parser being asked to read a large CBOR array");
                    }
                    b(b, a);
                    mp8[] mp8VarArr = new mp8[(int) a];
                    while (i < a) {
                        mp8VarArr[i] = a(cq8Var);
                        i++;
                    }
                    return new qn8(lr7.B(mp8VarArr));
                }
                if (b2 != -96) {
                    if (b2 == -64) {
                        throw new jo8("Tags are currently unsupported");
                    }
                    if (b2 == -32) {
                        return new wn8(cq8Var.e());
                    }
                    if (b2 == 0 || b2 == 32) {
                        long b3 = cq8Var.b();
                        b(b, b3 > 0 ? b3 : ~b3);
                        return new oo8(b3);
                    }
                    if (b2 == 64) {
                        cq8Var.h((byte) 64);
                        byte[] j = cq8Var.j();
                        int length = j.length;
                        b(b, length);
                        return new xn8(jk8.o(length, j));
                    }
                    if (b2 != 96) {
                        throw new jo8("Unidentifiable major type: " + ((b2 >> 5) & 7));
                    }
                    cq8Var.h((byte) 96);
                    String str = new String(cq8Var.j(), StandardCharsets.UTF_8);
                    b(b, str.length());
                    return new bp8(str);
                }
                long c = cq8Var.c();
                if (c > 1000) {
                    throw new jo8("Parser being asked to read a large CBOR map");
                }
                b(b, c);
                int i2 = (int) c;
                by5[] by5VarArr = new by5[i2];
                mp8 mp8Var = null;
                int i3 = 0;
                while (i3 < c) {
                    mp8 a2 = a(cq8Var);
                    if (mp8Var != null && a2.compareTo(mp8Var) <= 0) {
                        throw new iv0("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + mp8Var.toString() + "\nCurrent key: " + a2.toString());
                    }
                    by5VarArr[i3] = new by5(a2, a(cq8Var), (byte) 22);
                    i3++;
                    mp8Var = a2;
                }
                TreeMap treeMap = new TreeMap();
                while (i < i2) {
                    by5 by5Var = by5VarArr[i];
                    if (treeMap.containsKey((mp8) by5Var.b)) {
                        throw new iv0("Attempted to add duplicate key to canonical CBOR Map.");
                    }
                    treeMap.put((mp8) by5Var.b, (mp8) by5Var.c);
                    i++;
                }
                return new xo8(bt7.b(treeMap));
            } catch (IOException | RuntimeException e) {
                throw new jo8(e);
            }
        } catch (IOException e2) {
            throw new jo8(e2);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public static final void b(byte b, long j) {
        try {
        switch (b) {
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                if (j < 24) {
                    throw new iv0(yz4.i(j, "Integer value ", " after add info could have been represented in 0 additional bytes, but used 1"));
                }
                return;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                if (j < 256) {
                    throw new iv0(yz4.i(j, "Integer value ", " after add info could have been represented in 0-1 additional bytes, but used 2"));
                }
                return;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                if (j < 65536) {
                    throw new iv0(yz4.i(j, "Integer value ", " after add info could have been represented in 0-2 additional bytes, but used 4"));
                }
                return;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                if (j < 4294967296L) {
                    throw new iv0(yz4.i(j, "Integer value ", " after add info could have been represented in 0-4 additional bytes, but used 8"));
                }
                return;
            default:
                return;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
