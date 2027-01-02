package org.telegram.ui.Opexgram;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.ui.Components.EmojiView;

public final /* synthetic */ class uo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;

    public /* synthetic */ uo1(Object obj, boolean z, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        boolean z2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                ((EmojiView) obj).opex_lambda$showStickerBanHint$22(z2, z);
                break;
            case 1:
                ((NativeInstance) obj).opex_lambda$onNetworkStateUpdated$0(z2, z);
                break;
            case 2:
                ((VideoPlayerHolderBase) obj).opex_lambda$setAudioEnabled$8(z2, z);
                break;
            case 3:
                ((VoIPService) obj).opex_lambda$createGroupInstance$76(z2, z);
                break;
            case 4:
                VoipAudioManager.opex_lambda$isBluetoothAndSpeakerOnAsync$3((Utilities.Callback2) obj, z2, z);
                break;
            default:
                ((by5) ((h07) obj).c).g(z2, z);
                break;
        }
    }
}
