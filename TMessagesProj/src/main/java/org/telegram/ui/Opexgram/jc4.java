package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.tgnet.ConnectionsManager;

public abstract class jc4 {
    public static final ArrayList a = new ArrayList();
    public static final int[] b = new int[5];

    static {
        for (int i = 0; i < 5; i++) {
            a.add(new ArrayList());
        }
    }

    public static void a(int i, int i2, int i3, long j, long j2, int i4, String str) {
        if (c(i)) {
            return;
        }
        if (i3 == 0) {
            i3 = ConnectionsManager.getInstance(i).getCurrentTime();
        }
        ic4 ic4Var = new ic4(i2, i3, j, j2, i4, str);
        ArrayList arrayList = a;
        ArrayList arrayList2 = (ArrayList) arrayList.get(i);
        synchronized (arrayList) {
            arrayList2.add(0, ic4Var);
            while (arrayList2.size() > 200) {
                arrayList2.remove(arrayList2.size() - 1);
            }
            int[] iArr = b;
            iArr[i] = iArr[i] + 1;
        }
        AndroidUtilities.runOnUIThread(new g30(i, (byte) 10));
    }

    public static int b(int i) {
        int size;
        if (c(i)) {
            return 0;
        }
        ArrayList arrayList = a;
        synchronized (arrayList) {
            size = ((ArrayList) arrayList.get(i)).size();
        }
        return size;
    }

    public static boolean c(int i) {
        return i < 0 || i >= 5;
    }

    public static List d(int i) {
        ArrayList arrayList;
        if (c(i)) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList2 = a;
        synchronized (arrayList2) {
            arrayList = new ArrayList((Collection) arrayList2.get(i));
        }
        return arrayList;
    }

    public static void e(int i) {
        if (c(i)) {
            return;
        }
        synchronized (a) {
            int[] iArr = b;
            if (iArr[i] == 0) {
                return;
            }
            iArr[i] = 0;
            AndroidUtilities.runOnUIThread(new g30(i, (byte) 9));
        }
    }
}
