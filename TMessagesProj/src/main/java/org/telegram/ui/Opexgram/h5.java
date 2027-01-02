package org.telegram.ui.Opexgram;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;
import org.telegram.ui.Cells.StickerSetCell;
import org.telegram.ui.Components.EmojiPacksAlert;
import org.telegram.ui.Components.SuggestEmojiView;
import org.telegram.ui.Components.UniversalRecyclerView;
import org.telegram.ui.PassportActivity;

public final /* synthetic */ class h5 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ h5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean opex_lambda$init$1;
        androidx.recyclerview.widget.ItemTouchHelper mn2Var;
        androidx.recyclerview.widget.ItemTouchHelper mn2Var2;
        boolean opex_lambda$createIdentityInterface$49;
        boolean opex_lambda$createView$0;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                opex_lambda$init$1 = ActionBarPopupWindow.b((ActionBarPopupWindow) obj2, (ActionBarPopupWindow.ActionBarPopupWindowLayout) obj, view, motionEvent);
                return opex_lambda$init$1;
            case 1:
                return EmojiPacksAlert.n0((EmojiPacksAlert) obj2, (um0) obj, view, motionEvent);
            case 2:
                UniversalRecyclerView universalRecyclerView = (UniversalRecyclerView) obj2;
                qj4 qj4Var = (qj4) obj;
                if (motionEvent.getAction() == 0 && universalRecyclerView != null && (mn2Var = universalRecyclerView.itemTouchHelper) != null) {
                    mn2Var.startDrag(universalRecyclerView.getChildViewHolder(qj4Var));
                }
                return false;
            case 3:
                UniversalRecyclerView universalRecyclerView2 = (UniversalRecyclerView) obj2;
                hl4 hl4Var = (hl4) obj;
                if (motionEvent.getAction() == 0 && universalRecyclerView2 != null && (mn2Var2 = universalRecyclerView2.itemTouchHelper) != null) {
                    mn2Var2.startDrag(universalRecyclerView2.getChildViewHolder(hl4Var));
                }
                return false;
            case 4:
                opex_lambda$createIdentityInterface$49 = ((PassportActivity) obj2).opex_lambda$createIdentityInterface$49((Context) obj, view, motionEvent);
                return opex_lambda$createIdentityInterface$49;
            case 5:
                opex_lambda$createView$0 = StickerSetCell.Factory.a((UniversalRecyclerView) obj2, (StickerSetCell) obj, view, motionEvent);
                return opex_lambda$createView$0;
            default:
                return SuggestEmojiView.a((SuggestEmojiView) obj2, (at5) obj, view, motionEvent);
        }
    }
}
