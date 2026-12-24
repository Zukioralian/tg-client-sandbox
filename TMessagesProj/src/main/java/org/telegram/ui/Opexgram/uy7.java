package org.telegram.ui.Opexgram;
import com.google.android.gms.common.data.DataHolder;

public final class uy7 extends x71 implements e81 {
    @Override // e81
    public final String a() {
        DataHolder dataHolder = this.a;
        int i = this.b;
        dataHolder.c(i, "asset_key");
        return dataHolder.d[this.c].getString(i, dataHolder.c.getInt("asset_key"));
    }

    @Override // e81
    public final String getId() {
        DataHolder dataHolder = this.a;
        int i = this.b;
        dataHolder.c(i, "asset_id");
        return dataHolder.d[this.c].getString(i, dataHolder.c.getInt("asset_id"));
    }

    public uy7(DataHolder dataHolder, int i) {
        super(dataHolder, i);
    }
}
