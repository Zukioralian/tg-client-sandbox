package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.UserConfig;

public abstract class li4 {
    public static final int[] a;
    public static SharedPreferences b;
    public static int[] c;

    static {
        a = new int[]{5, 0, 1, 2, 3, 4};
    }

    public static boolean a(int i, int i2) {
        return i2 == 5 ? MessagesController.getInstance(i).newsFeedAllowed() : ((i2 == 1 || i2 == 2) && nb4.a(i)) ? false : true;
    }

    public static boolean b(int i, int i2) {
        if (!a(i, i2)) {
            return false;
        }
        if (i2 == 1) {
            AtomicLong atomicLong = uf4.a;
            return uf4.i("tab_contacts", true);
        }
        if (i2 == 2) {
            return UserConfig.getInstance(i).showCallsTab;
        }
        if (i2 == 3) {
            AtomicLong atomicLong2 = uf4.a;
            return uf4.i("tab_settings", true);
        }
        if (i2 == 4) {
            AtomicLong atomicLong3 = uf4.a;
            return uf4.i("tab_profile", true);
        }
        if (i2 != 5) {
            return true;
        }
        return uf4.i("tab_news", true);
    }

    public static synchronized int[] c() {
        int[] iArr;
        synchronized (li4.class) {
            iArr = c;
            if (iArr == null) {
                String a2 = "";
                try {
                    a2 = e().getString("order", "");
                } catch (Throwable unused) {
                }
                iArr = d(a2);
                c = iArr;
            }
        }
        return iArr;
    }

    public static int[] d(String str) {
        int i;
        int[] iArr = new int[6];
        if (str == null || str.isEmpty()) {
            i = 0;
        } else {
            i = 0;
            for (String str2 : str.split(",")) {
                try {
                    int parseInt = Integer.parseInt(str2.trim());
                    if (parseInt >= 0 && parseInt < 6) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= i) {
                                iArr[i] = parseInt;
                                i++;
                                break;
                            }
                            if (iArr[i2] != parseInt) {
                                i2++;
                            }
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }
        int i3 = 0;
        while (true) {
            if (i3 >= i) {
                System.arraycopy(iArr, 0, iArr, 1, i);
                i++;
                iArr[0] = 5;
                break;
            }
            if (iArr[i3] == 5) {
                break;
            }
            i3++;
        }
        for (int i4 : a) {
            int i5 = 0;
            while (true) {
                if (i5 >= i) {
                    iArr[i] = i4;
                    i++;
                    break;
                }
                if (iArr[i5] != i4) {
                    i5++;
                }
            }
        }
        return iArr;
    }

    public static synchronized SharedPreferences e() {
        SharedPreferences sharedPreferences;
        synchronized (li4.class) {
            sharedPreferences = b;
            if (sharedPreferences == null) {
                sharedPreferences = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_main_tabs", 0);
                b = sharedPreferences;
            }
        }
        return sharedPreferences;
    }

    public static synchronized void f() {
        synchronized (li4.class) {
            c = (int[]) a.clone();
            try {
                e().edit().remove("order").apply();
            } catch (Throwable unused) {
            }
        }
    }

    public static void g(int i, int i2, boolean z) {
        if (!a(i, i2) || b(i, i2) == z) {
            return;
        }
        if (!z) {
            if (!(i2 == 0 ? false : i2 == 3 ? b(i, 4) : i2 == 4 ? b(i, 3) : true)) {
                return;
            }
        }
        if (i2 == 1) {
            AtomicLong atomicLong = uf4.a;
            uf4.y("tab_contacts", z);
            uf4.e();
        } else if (i2 == 2) {
            UserConfig.getInstance(i).setShowCallsTab(z);
        } else if (i2 == 3) {
            AtomicLong atomicLong2 = uf4.a;
            uf4.y("tab_settings", z);
            uf4.e();
        } else if (i2 == 4) {
            AtomicLong atomicLong3 = uf4.a;
            uf4.y("tab_profile", z);
            uf4.e();
        } else {
            if (i2 != 5) {
                return;
            }
            uf4.y("tab_news", z);
            uf4.e();
        }
        NotificationCenter.getInstance(i).postNotificationName(NotificationCenter.callTabsVisibleToggled, new Object[0]);
    }
}
