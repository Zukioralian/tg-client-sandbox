package org.telegram.ui.Opexgram;
import android.database.CursorWindow;
import android.net.Uri;
import android.util.Log;
import com.google.android.gms.common.data.DataHolder;
import java.util.HashMap;
import java.util.Map;

public final class fy7 extends x71 {
    public final /* synthetic */ byte d;
    public final int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fy7(DataHolder dataHolder, int i, int i2, byte b) {
        super(dataHolder, i);
        this.d = b;
        this.e = i2;
    }

    public final String toString() {
        String str;
        byte b = this.d;
        int i = this.e;
        DataHolder dataHolder = this.a;
        int i2 = this.c;
        int i3 = this.b;
        switch (b) {
            case 0:
                byte b2 = 1;
                if (dataHolder.getInteger("event_type", i3, i2) == 1) {
                    str = "changed";
                } else {
                    str = dataHolder.getInteger("event_type", i3, i2) == 2 ? "deleted" : "unknown";
                }
                return w80.l("DataEventRef{ type=", str, ", dataitem=", new fy7(dataHolder, i3, i, b2).toString(), " }");
            default:
                boolean isLoggable = Log.isLoggable("DataItem", 3);
                byte[] blob = dataHolder.getByteArray("data", i3, i2);
                HashMap hashMap = new HashMap(i);
                for (int i4 = 0; i4 < i; i4++) {
                    uy7 uy7Var = new uy7(dataHolder, i3 + i4);
                    DataHolder dataHolder2 = uy7Var.a;
                    int i5 = uy7Var.b;
                    int i6 = uy7Var.c;
                    String assetKey = dataHolder2.getString("asset_key", i5, i6);
                    if (assetKey != null) {
                        hashMap.put(assetKey, uy7Var);
                    }
                }
                StringBuilder sb = new StringBuilder("DataItemRef{ ");
                sb.append("uri=".concat(String.valueOf(Uri.parse(dataHolder.getString("path", i3, i2)))));
                sb.append(", dataSz=".concat((blob == null ? "null" : Integer.valueOf(blob.length)).toString()));
                sb.append(", numAssets=" + hashMap.size());
                if (isLoggable && !hashMap.isEmpty()) {
                    sb.append(", assets=[");
                    String str2 = "";
                    for (Map.Entry entry : ((Map<?, ?>) hashMap).entrySet()) {
                        sb.append(str2 + ((String) entry.getKey()) + ": " + ((e81) entry.getValue()).getId());
                        str2 = ", ";
                    }
                    sb.append("]");
                }
                sb.append(" }");
                return sb.toString();
        }
    }
}
