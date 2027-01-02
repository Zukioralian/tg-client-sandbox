package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;
import android.view.View;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.PushListenerController;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.json.TLJsonParser;
import org.telegram.tlgen.*;
import org.telegram.ui.Cells.DialogCell;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.QrShare.QrScanOverlay;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.ui.bots.AffiliateProgramFragment;

public final /* synthetic */ class m7 implements Utilities.CallbackReturn {
    public final /* synthetic */ byte a;

    /* JADX WARN: Code restructure failed: missing block: B:67:0x019f, code lost:

        if (r4.isArchivePullOnly() == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01aa, code lost:

        if ((r4 instanceof org.telegram.ui.Cells.ProfileSearchCell) == false) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object run(Object obj) {
        CharSequence opex_lambda$fillItems$11;
        Boolean opex_lambda$didReceivedNotification7$225;
        Boolean opex_lambda$didReceivedNotification7$226;
        boolean z = true;
        switch (this.a) {
            case 0:
                opex_lambda$fillItems$11 = AffiliateProgramFragment.opex_lambda$fillItems$11((Integer) obj);
                return opex_lambda$fillItems$11;
            case 1:
                return AlertsCreator.I3((Integer) obj);
            case 2:
                return AlertsCreator.F3((Integer) obj);
            case 3:
                opex_lambda$didReceivedNotification7$225 = ChatActivity.opex_lambda$didReceivedNotification7$225((MessageObject) obj);
                return opex_lambda$didReceivedNotification7$225;
            case 4:
                opex_lambda$didReceivedNotification7$226 = ChatActivity.opex_lambda$didReceivedNotification7$226((MessageObject) obj);
                return opex_lambda$didReceivedNotification7$226;
            case 5:
                return ip0.c(aq0.i[Math.max(0, Math.min(7, ((Integer) obj).intValue()))]);
            case 6:
                return GramWallet.p((TLGen_InputCheckPasswordSRP) obj);
            case 7:
                return GramWallet.I0((TLGen_InputCheckPasswordSRP) obj);
            case 8:
                return GramWallet.a((TLGen_InputCheckPasswordSRP) obj);
            case 9:
                View view = (View) obj;
                if (!(view instanceof DialogCell)) {
                    break;
                }
                return Boolean.valueOf(z);
            case 10:
                View view2 = (View) obj;
                if (view2 instanceof DialogCell) {
                    DialogCell dialogCell = (DialogCell) view2;
                    if (!dialogCell.isHiddenArchiveCollapsed()) {
                        break;
                    }
                    return Boolean.valueOf(z);
                }
                z = false;
                return Boolean.valueOf(z);
            case 11:
                return Boolean.valueOf(y73.c((View) obj));
            case 12:
                StringBuilder sb = new StringBuilder();
                sb.append((Integer) obj);
                return x93.l(sb, -223924435686952L);
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                StringBuilder sb2 = new StringBuilder();
                sb2.append((Integer) obj);
                return x93.l(sb2, -223933025621544L);
            case 14:
                Integer num = (Integer) obj;
                num.intValue();
                return LocaleController.formatString(R.string.OpexgramValueDp, new Object[]{num});
            case 15:
                return (((Integer) obj).intValue() * 10) + "%";
            case 16:
                StringBuilder sb3 = new StringBuilder();
                sb3.append((Integer) obj);
                return x93.l(sb3, -223941615556136L);
            case 17:
                return "\u00d7" + ((Integer) obj);
            case 18:
                return (((Integer) obj).intValue() * 5) + "%";
            case 19:
                Integer num2 = (Integer) obj;
                int intValue = num2.intValue();
                return intValue <= 0 ? LocaleController.getString(R.string.OpexgramRoundingPresetSquare) : intValue >= 28 ? LocaleController.getString(R.string.OpexgramRoundingPresetRound) : LocaleController.formatString(R.string.OpexgramValueDp, new Object[]{num2});
            case 20:
                Integer num3 = (Integer) obj;
                return num3.intValue() <= 0 ? LocaleController.getString(R.string.OpexgramMaterialPlayerWaveStill) : LocaleController.formatString(R.string.OpexgramMaterialPlayerWaveSpeedValue, new Object[]{num3});
            case 21:
                return LocaleController.formatString(R.string.OpexgramValueDp, new Object[]{(Integer) obj});
            case 22:
                Integer num4 = (Integer) obj;
                return num4.intValue() <= 0 ? LocaleController.getString(R.string.OpexgramMaterialPlayerWaveStill) : LocaleController.formatString(R.string.OpexgramMaterialPlayerWaveSpeedValue, new Object[]{num4});
            case 23:
                return lm4.g(((Integer) obj).intValue());
            case 24:
                Integer num5 = (Integer) obj;
                num5.intValue();
                return LocaleController.formatString(R.string.OpexgramValueDp, new Object[]{num5});
            case 25:
                Integer num6 = (Integer) obj;
                return num6.intValue() <= 0 ? LocaleController.getString(R.string.OpexgramDisabled) : LocaleController.formatString(R.string.OpexgramValueDp, new Object[]{num6});
            case 26:
                return (((Integer) obj).intValue() * 10) + "%";
            case 27:
                return Boolean.valueOf(QrScanOverlay.isTelegramLink((String) obj));
            case 28:
                return RecyclerListView.m((View) obj);
            default:
                return TLRPC.TL_textWithEntities.TLJsonDeserialize((TLJsonParser) obj);
        }

        return null;
}

    public /* synthetic */ m7(byte b) {
        this.a = b;
    }

    public /* synthetic */ m7(lm4 lm4Var) {
        this.a = (byte) 23;
    }
}
