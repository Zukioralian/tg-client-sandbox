package org.telegram.ui.Opexgram;
import android.content.Context;
import android.view.View;
import org.telegram.ui.Components.Paint.ColorPickerBottomSheet;
import org.telegram.ui.Components.UniversalFragment;

public abstract class nf4 {
    public static void a(UniversalFragment universalFragment, int i, n01 n01Var) {
        Context context = universalFragment.getContext();
        if (context == null) {
            return;
        }
        View fragmentView = universalFragment.getFragmentView();
        ColorPickerBottomSheet colorPickerBottomSheet = new ColorPickerBottomSheet(context, universalFragment.getResourceProvider());
        colorPickerBottomSheet.setColor(i);
        colorPickerBottomSheet.setColorListener(new yj(n01Var, (byte) 11));
        colorPickerBottomSheet.setPipetteDelegate(new mf4(fragmentView, n01Var));
        colorPickerBottomSheet.show();
    }
}
