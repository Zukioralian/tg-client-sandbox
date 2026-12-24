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
                dataHolder.c(i3, "event_type");
                byte b2 = 1;
                if (dataHolder.d[i2].getInt(i3, dataHolder.c.getInt("event_type")) == 1) {
                    str = "changed";
                } else {
                    dataHolder.c(i3, "event_type");
                    str = dataHolder.d[i2].getInt(i3, dataHolder.c.getInt("event_type")) == 2 ? "deleted" : "unknown";
                }
                return w80.l("DataEventRef{ type=", str, ", dataitem=", new fy7(dataHolder, i3, i, b2).toString(), " }");
            default:
                boolean isLoggable = Log.isLoggable("DataItem", 3);
                dataHolder.c(i3, "data");
                byte[] blob = dataHolder.d[i2].getBlob(i3, dataHolder.c.getInt("data"));
                HashMap hashMap = new HashMap(i);
                for (int i4 = 0; i4 < i; i4++) {
                    uy7 uy7Var = new uy7(dataHolder, i3 + i4);
                    DataHolder dataHolder2 = uy7Var.a;
                    int i5 = uy7Var.b;
                    dataHolder2.c(i5, "asset_key");
                    CursorWindow[] cursorWindowArr = dataHolder2.d;
                    int i6 = uy7Var.c;
                    if (cursorWindowArr[i6].getString(i5, dataHolder2.c.getInt("asset_key")) != null) {
                        dataHolder2.c(i5, "asset_key");
                        hashMap.put(dataHolder2.d[i6].getString(i5, dataHolder2.c.getInt("asset_key")), uy7Var);
                    }
                }
                StringBuilder sb = new StringBuilder("DataItemRef{ ");
                dataHolder.c(i3, "path");
                sb.append("uri=".concat(String.valueOf(Uri.parse(dataHolder.d[i2].getString(i3, dataHolder.c.getInt("path"))))));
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
