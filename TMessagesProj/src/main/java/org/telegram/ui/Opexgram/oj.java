package org.telegram.ui.Opexgram;
import android.content.DialogInterface;
import java.util.ArrayList;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.ArticleViewer;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.Crop.CropView;
import org.telegram.ui.Components.Paint.ShapeDetector;
import org.telegram.ui.Components.PhonebookShareAlert;
import org.telegram.ui.Components.UniversalFragment;
import org.telegram.ui.Components.UniversalRecyclerView;
import org.telegram.ui.PassportActivity;
import org.telegram.ui.SessionBottomSheet;

public final /* synthetic */ class oj implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ oj(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((ArticleViewer) obj2).opex_lambda$showCopyPopup$0((String) obj, dialogInterface, i);
                break;
            case 1:
                ((ChatActivity) obj2).opex_lambda$didLongPressCopyButton$494((String) obj, dialogInterface, i);
                break;
            case 2:
                CropView.a((CropView) obj2, (Integer[][]) obj, dialogInterface, i);
                break;
            case 3:
                hc4 hc4Var = (hc4) obj2;
                String[] strArr = (String[]) obj;
                if (!strArr[i].equals(hc4Var.c)) {
                    hc4Var.c = strArr[i];
                    hc4Var.e = false;
                    hc4Var.a.clear();
                    UniversalRecyclerView universalRecyclerView = ((UniversalFragment) hc4Var).listView;
                    if (universalRecyclerView != null) {
                        universalRecyclerView.adapter.update(true);
                    }
                    hc4Var.h();
                    break;
                }
                break;
            case 4:
                ((sc4) obj2).presentFragment(new oc4((String) ((ArrayList) obj).get(i)));
                break;
            case 5:
                ((PassportActivity) obj2).opex_lambda$openAddDocumentAlert$23((ArrayList) obj, dialogInterface, i);
                break;
            case 6:
                PhonebookShareAlert.o0((PhonebookShareAlert) obj2, (AndroidUtilities.VcardItem) obj, dialogInterface, i);
                break;
            case 7:
                ((SessionBottomSheet) obj2).opex_lambda$copyText$1((String) obj, dialogInterface, i);
                break;
            default:
                ShapeDetector.b((ShapeDetector) obj2, (ArrayList) obj, dialogInterface, i);
                break;
        }
    }
}
