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
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_communities;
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
                return TLRPC.AttachMenuPeerType.TLdeserialize(inputSerializedData, i, z);
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                return TLRPC.TL_attachMenuBotIcon.TLdeserialize(inputSerializedData, i, z);
            case VoIPService.STATE_WAITING /* 13 */:
                return TLRPC.TL_attachMenuBotIconColor.TLdeserialize(inputSerializedData, i, z);
            case VoIPService.STATE_REQUESTING /* 14 */:
                return TLRPC.AttachMenuBot.TLdeserialize(inputSerializedData, i, z);
            case VoIPService.STATE_WAITING_INCOMING /* 15 */:
                return TLRPC.User.TLdeserialize(inputSerializedData, i, z);
            case 16:
                return TLRPC.RestrictionReason.TLdeserialize(inputSerializedData, i, z);
            case VoIPService.STATE_BUSY /* 17 */:
                return TLRPC.TL_username.TLdeserialize(inputSerializedData, i, z);
            case 18:
                return TL_bots.BotInfo.TLdeserialize(inputSerializedData, i, z);
            case 19:
                return TLRPC.TL_messageRange.TLdeserialize(inputSerializedData, i, z);
            case 20:
                return TLRPC.TL_channelAdminLogEvent.TLdeserialize(inputSerializedData, i, z);
            case 21:
                return TLRPC.Chat.TLdeserialize(inputSerializedData, i, z);
            case 22:
                return TLRPC.ChannelParticipant.TLdeserialize(inputSerializedData, i, z);
            case 23:
                return TLRPC.TL_sendAsPeer.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return TLRPC.TL_sponsoredMessageReportOption.TLdeserialize(inputSerializedData, i, z);
            case 25:
                return TLRPC.ChatParticipant.TLdeserialize(inputSerializedData, i, z);
            case 26:
                return TLRPC.ThemeSettings.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TL_communities.CommunityPeer.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TLRPC.TL_dcOption.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLRPC.TL_peerBlocked.TLdeserialize(inputSerializedData, i, z);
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
