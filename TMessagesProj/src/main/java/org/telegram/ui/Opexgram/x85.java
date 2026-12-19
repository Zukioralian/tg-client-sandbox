package org.telegram.ui.Opexgram;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;

public final class x85 implements vj5 {
    public final LinkedHashSet a = new LinkedHashSet();

    public x85(wj5 wj5Var) {
        wj5Var.c("androidx.savedstate.Restarter", this);
    }

    @Override // vj5
    public final Bundle saveState() {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.a));
        return bundle;
    }
}
