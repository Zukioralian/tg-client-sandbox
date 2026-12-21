package org.telegram.ui.Opexgram;
import android.util.Base64;
import java.util.ArrayList;
import java.util.List;

public abstract class d07 {
    public static final oj2 a = new oj2(3, new int[]{0, 2, 1});
    public static final oj2 b = new oj2(5, new int[]{0, 2, 1, 3, 4});
    public static final oj2 c = new oj2(6, new int[]{0, 2, 1, 5, 3, 4});
    public static final oj2 d = oj2.c(2, 1, 6, 5, 3, 4);
    public static final oj2 e = oj2.c(2, 1, 7, 5, 6, 3, 4);

    public static tu3 a(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            String str2 = et6.a;
            String[] split = str.split("=", 2);
            if (split.length != 2) {
                ak7.f("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (split[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(kw4.d(new sr4(Base64.decode(split[1], 0))));
                } catch (RuntimeException e2) {
                    ak7.g("VorbisUtil", "Failed to parse vorbis picture", e2);
                }
            } else {
                arrayList.add(new zz6(split[0], split[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new tu3(arrayList);
    }
}
