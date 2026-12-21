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
        Thread lambda$new$0;
        Thread lambda$new$1;
        Thread lambda$static$0;
        Thread lambda$static$02;
        Thread lambda$new$02;
        Thread lambda$new$03;
        Thread lambda$new$12;
        Thread lambda$new$04;
        Thread lambda$static$1;
        Thread lambda$static$03;
        switch (this.a) {
            case 0:
                lambda$new$0 = AudioRecordingSession.lambda$new$0(runnable);
                return lambda$new$0;
            case 1:
                lambda$new$1 = AudioRecordingSession.lambda$new$1(runnable);
                return lambda$new$1;
            case 2:
                lambda$static$0 = DictationLid.lambda$static$0(runnable);
                return lambda$static$0;
            case 3:
                lambda$static$02 = GramWalletStorage.lambda$static$0(runnable);
                return lambda$static$02;
            case 4:
                lambda$new$02 = PrismaHighlightingService.lambda$new$0(runnable);
                return lambda$new$02;
            case 5:
                return RLottieDrawable.d(runnable);
            case 6:
                return RLottieDrawable.i(runnable);
            case 7:
                lambda$new$03 = RoundVideoSession.lambda$new$0(runnable);
                return lambda$new$03;
            case 8:
                lambda$new$12 = RoundVideoSession.lambda$new$1(runnable);
                return lambda$new$12;
            case 9:
                return new Thread(runnable, "ExoPlayer:AudioTrackReleaseThread");
            case 10:
                lambda$new$04 = WalletEngine2.lambda$new$0(runnable);
                return lambda$new$04;
            case 11:
                lambda$static$1 = WidgetEngineService.lambda$static$1(runnable);
                return lambda$static$1;
            default:
                lambda$static$03 = WidgetSandboxResources.lambda$static$0(runnable);
                return lambda$static$03;
        }
    }
}
