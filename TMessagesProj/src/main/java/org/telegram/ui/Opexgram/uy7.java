package org.telegram.ui.Opexgram;
import com.google.android.gms.common.data.DataHolder;

public final class uy7 extends x71 implements e81 {
    @Override // e81
    public final String a() {
        DataHolder dataHolder = this.a;
        int i = this.b;
        return dataHolder.getString("asset_key", i, this.c);
    }

    @Override // e81
    public final String getId() {
        DataHolder dataHolder = this.a;
        int i = this.b;
        return dataHolder.getString("asset_id", i, this.c);
    }

    public uy7(DataHolder dataHolder, int i) {
        super(dataHolder, i);
    }
}
