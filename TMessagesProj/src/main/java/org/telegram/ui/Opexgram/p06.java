package org.telegram.ui.Opexgram;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.OnFailureListener;
import java.io.FileNotFoundException;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.Paint.Views.StickerMakerView;
import org.telegram.ui.Components.SiblingRecyclerPagerLayout;
import org.telegram.ui.Components.StickersAlert;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stars.StarsIntroActivity;

public final /* synthetic */ class p06 implements AlertDialog.OnButtonClickListener, SiblingRecyclerPagerLayout.Pages, OnFailureListener, Utilities.CallbackVoidReturn, Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ p06(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void b(Object obj, String str) {
        try {
        throw new FileNotFoundException(str + obj);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 11:
                return TLGen_AttachMenuPeerType.TLdeserialize(inputSerializedData, i, z);
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                return TLGen_AttachMenuBotIcon.TLdeserialize(inputSerializedData, i, z);
            case VoIPService.STATE_WAITING /* 13 */:
                return TLGen_AttachMenuBotIconColor.TLdeserialize(inputSerializedData, i, z);
            case VoIPService.STATE_REQUESTING /* 14 */:
                return TLGen_AttachMenuBot.TLdeserialize(inputSerializedData, i, z);
            case VoIPService.STATE_WAITING_INCOMING /* 15 */:
                return TLGen_User.TLdeserialize(inputSerializedData, i, z);
            case 16:
                return TLGen_RestrictionReason.TLdeserialize(inputSerializedData, i, z);
            case VoIPService.STATE_BUSY /* 17 */:
                return TLGen_Username.TLdeserialize(inputSerializedData, i, z);
            case 18:
                return TLGen_BotInfo.TLdeserialize(inputSerializedData, i, z);
            case 19:
                return TLGen_MessageRange.TLdeserialize(inputSerializedData, i, z);
            case 20:
                return TLGen_ChannelAdminLogEvent.TLdeserialize(inputSerializedData, i, z);
            case 21:
                return TLGen_Chat.TLdeserialize(inputSerializedData, i, z);
            case 22:
                return TLRPC.ChannelParticipant.TLdeserialize(inputSerializedData, i, z);
            case 23:
                return TLGen_SendAsPeer.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return TLGen_SponsoredMessageReportOption.TLdeserialize(inputSerializedData, i, z);
            case 25:
                return TLRPC.ChatParticipant.TLdeserialize(inputSerializedData, i, z);
            case 26:
                return TLGen_ThemeSettings.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TLGen_CommunityPeer.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TLGen_DcOption.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLGen_PeerBlocked.TLdeserialize(inputSerializedData, i, z);
        }
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        switch (this.a) {
            case 0:
                StarGiftSheet.W4(alertDialog, i);
                break;
            case 4:
                StickersAlert.opex_lambda$showNameEnterAlert$36(alertDialog, i);
                break;
            default:
                alertDialog.dismiss();
                break;
        }
    }

    public final void onFailure(Exception exc) {
        StickerMakerView.opex_lambda$segment$11(exc);
    }

    @Override // org.telegram.ui.Components.SiblingRecyclerPagerLayout.Pages
    public final RecyclerView recyclerView(View view) {
        return StarsIntroActivity.P0(view);
    }

    @Override // org.telegram.ui.Components.SiblingRecyclerPagerLayout.Pages
    public final /* synthetic */ void resetToStart(RecyclerView recyclerView) {
        rq5.e(recyclerView);
    }

    @Override // org.telegram.ui.Components.SiblingRecyclerPagerLayout.Pages
    public final float scrollOffset(RecyclerView recyclerView) {
        return SiblingRecyclerPagerLayout.getStartOffset(recyclerView);
    }

    @Override // org.telegram.messenger.Utilities.CallbackVoidReturn
    public final Object run() {
        throw new AbstractMethodError();
    }
}
