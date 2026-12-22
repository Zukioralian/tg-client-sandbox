package org.telegram.ui.Opexgram;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

import androidx.recyclerview.widget.RecyclerView;
public final class sc1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ yc1 c;

    public /* synthetic */ sc1(yc1 yc1Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = yc1Var;
        this.b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        byte b = this.a;
        ArrayList arrayList = this.b;
        yc1 yc1Var = this.c;
        switch (b) {
            case 0:
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    xc1 xc1Var = (xc1) obj;
                    yc1Var.animateMoveImpl(xc1Var.holder, xc1Var);
                    yc1Var.currentMoves.add(xc1Var);
                }
                arrayList.clear();
                yc1Var.mMovesList.remove(arrayList);
                break;
            default:
                int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    i2 = Math.min(i2, ((RecyclerView.ViewHolder) arrayList.get(size2)).getAdapterPosition());
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    RecyclerView.ViewHolder qVar = (RecyclerView.ViewHolder) arrayList.get(size3);
                    long adapterPosition = qVar.getAdapterPosition() - i2;
                    j = yc1Var.delayIncrement;
                    yc1Var.animateAddImpl(qVar, j * adapterPosition);
                }
                arrayList.clear();
                yc1Var.mAdditionsList.remove(arrayList);
                break;
        }
    }
}
