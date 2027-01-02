package org.telegram.ui.Opexgram;
import java.util.concurrent.ThreadFactory;
import org.telegram.ui.Components.RLottieDrawable;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.Wallet.GramWalletStorage;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.utils.code.highlight.PrismaHighlightingService;
import org.telegram.utils.recorder.audio.AudioRecordingSession;
import org.telegram.utils.recorder.round.RoundVideoSession;
import org.telegram.utils.twidget.WidgetEngineService;
import org.telegram.utils.twidget.WidgetSandboxResources;

public final /* synthetic */ class io implements ThreadFactory {
    public final /* synthetic */ byte a;

    public /* synthetic */ io(byte b) {
        this.a = b;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread opex_lambda$new$0;
        Thread opex_lambda$new$1;
        Thread opex_lambda$static$0;
        Thread opex_lambda$static$02;
        Thread opex_lambda$new$02;
        Thread opex_lambda$new$03;
        Thread opex_lambda$new$12;
        Thread opex_lambda$new$04;
        Thread opex_lambda$static$1;
        Thread opex_lambda$static$03;
        switch (this.a) {
            case 0:
                opex_lambda$new$0 = AudioRecordingSession.opex_lambda$new$0(runnable);
                return opex_lambda$new$0;
            case 1:
                opex_lambda$new$1 = AudioRecordingSession.opex_lambda$new$1(runnable);
                return opex_lambda$new$1;
            case 2:
                opex_lambda$static$0 = DictationLid.opex_lambda$static$0(runnable);
                return opex_lambda$static$0;
            case 3:
                opex_lambda$static$02 = GramWalletStorage.opex_lambda$static$0(runnable);
                return opex_lambda$static$02;
            case 4:
                opex_lambda$new$02 = PrismaHighlightingService.opex_lambda$new$0(runnable);
                return opex_lambda$new$02;
            case 5:
                return RLottieDrawable.d(runnable);
            case 6:
                return RLottieDrawable.i(runnable);
            case 7:
                opex_lambda$new$03 = RoundVideoSession.opex_lambda$new$0(runnable);
                return opex_lambda$new$03;
            case 8:
                opex_lambda$new$12 = RoundVideoSession.opex_lambda$new$1(runnable);
                return opex_lambda$new$12;
            case 9:
                return new Thread(runnable, "ExoPlayer:AudioTrackReleaseThread");
            case 10:
                opex_lambda$new$04 = WalletEngine2.opex_lambda$new$0(runnable);
                return opex_lambda$new$04;
            case 11:
                opex_lambda$static$1 = WidgetEngineService.opex_lambda$static$1(runnable);
                return opex_lambda$static$1;
            default:
                opex_lambda$static$03 = WidgetSandboxResources.opex_lambda$static$0(runnable);
                return opex_lambda$static$03;
        }
    }
}
