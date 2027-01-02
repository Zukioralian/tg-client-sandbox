package org.telegram.ui.Opexgram;

import java.util.List;
import org.telegram.messenger.Utilities$Callback;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Components.Premium.boosts.UserSelectorBottomSheet;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes2.dex */
public final /* synthetic */ class ts6 implements Utilities$Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ UserSelectorBottomSheet b;

    public /* synthetic */ ts6(UserSelectorBottomSheet userSelectorBottomSheet, byte b) {
        this.a = b;
        this.b = userSelectorBottomSheet;
    }

    @Override // org.telegram.messenger.Utilities$Callback
    public final void run(Object obj) {
        byte b = this.a;
        UserSelectorBottomSheet userSelectorBottomSheet = this.b;
        switch (b) {
            case 0:
                userSelectorBottomSheet.lambda$new$13((List) obj);
                break;
            case 1:
                userSelectorBottomSheet.dismiss(((Boolean) obj).booleanValue());
                break;
            case 2:
                userSelectorBottomSheet.lambda$openBirthdaySetup$29((TL_account.TL_birthday) obj);
                break;
            default:
                userSelectorBottomSheet.onSearch((String) obj);
                break;
        }
    }
}
