package org.telegram.ui.Opexgram;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

public enum uk7 {
    RESPONSE_CODE_UNSPECIFIED(-999),
    /* JADX INFO: Fake field, exist only in values array */
    SERVICE_TIMEOUT(-3),
    /* JADX INFO: Fake field, exist only in values array */
    FEATURE_NOT_SUPPORTED(-2),
    /* JADX INFO: Fake field, exist only in values array */
    SERVICE_DISCONNECTED(-1),
    /* JADX INFO: Fake field, exist only in values array */
    OK(0),
    /* JADX INFO: Fake field, exist only in values array */
    USER_CANCELED(1),
    /* JADX INFO: Fake field, exist only in values array */
    SERVICE_UNAVAILABLE(2),
    /* JADX INFO: Fake field, exist only in values array */
    BILLING_UNAVAILABLE(3),
    /* JADX INFO: Fake field, exist only in values array */
    ITEM_UNAVAILABLE(4),
    /* JADX INFO: Fake field, exist only in values array */
    DEVELOPER_ERROR(5),
    /* JADX INFO: Fake field, exist only in values array */
    ERROR(6),
    /* JADX INFO: Fake field, exist only in values array */
    ITEM_ALREADY_OWNED(7),
    /* JADX INFO: Fake field, exist only in values array */
    ITEM_NOT_OWNED(8),
    /* JADX INFO: Fake field, exist only in values array */
    EXPIRED_OFFER_TOKEN(11),
    /* JADX INFO: Fake field, exist only in values array */
    NETWORK_ERROR(12);

    public static final es7 c;
    public final int a;

    static {
        gg ggVar = new gg((byte) 12);
        ggVar.c = new Object[8];
        ggVar.b = 0;
        for (uk7 uk7Var : values()) {
            Integer valueOf = Integer.valueOf(uk7Var.a);
            int i = ggVar.b + 1;
            Object[] objArr = (Object[]) ggVar.c;
            int length = objArr.length;
            int i2 = i << 1;
            if (i2 > length) {
                if (i2 > length) {
                    length = length + (length >> 1) + 1;
                    length = length < i2 ? Integer.highestOneBit(i2 - 1) << 1 : length;
                    if (length < 0) {
                        length = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    }
                }
                objArr = Arrays.copyOf(objArr, length);
                ggVar.c = objArr;
            }
            int i3 = ggVar.b;
            int i4 = i3 << 1;
            objArr[i4] = valueOf;
            objArr[i4 + 1] = uk7Var;
            ggVar.b = i3 + 1;
        }
        vo7 vo7Var = (vo7) ggVar.d;
        if (vo7Var != null) {
            throw vo7Var.a();
        }
        es7 b = es7.b(ggVar.b, (Object[]) ggVar.c, ggVar);
        vo7 vo7Var2 = (vo7) ggVar.d;
        if (vo7Var2 != null) {
            throw vo7Var2.a();
        }
        c = b;
    }

    uk7(int i) {
        this.a = i;
    }
}
