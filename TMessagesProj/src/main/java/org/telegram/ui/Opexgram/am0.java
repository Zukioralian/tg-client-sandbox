package org.telegram.ui.Opexgram;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Cells.DialogsEmptyCell;
import org.telegram.ui.ChatEditActivity;
import org.telegram.ui.Components.ChatAttachAlertLocationLayout;
import org.telegram.ui.Components.ChatThemeBottomSheet;
import org.telegram.ui.Components.EmbedBottomSheet;
import org.telegram.ui.Components.EmptyTextProgressView;
import org.telegram.ui.Components.PasscodeView;
import org.telegram.ui.Components.ProximitySheet;
import org.telegram.ui.Components.SearchViewPager;
import org.telegram.ui.Components.ShareAlert;
import org.telegram.ui.Components.SharedMediaLayout;
import org.telegram.ui.Components.StickersAlert;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.GroupCreateFinalActivity;
import org.telegram.ui.IdenticonActivity;
import org.telegram.ui.LocationActivity;
import org.telegram.ui.NewContactBottomSheet;
import org.telegram.ui.PaymentFormActivity;
import org.telegram.ui.PeerColorActivity;
import org.telegram.ui.PhotoAlbumPickerActivity;
import org.telegram.ui.PhotoPickerActivity;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.Stories.recorder.StoryRecorder;
import org.telegram.ui.ThemePreviewActivity;
import org.telegram.ui.ThemeSetUrlActivity;
import org.telegram.ui.web.HistoryFragment;

public final /* synthetic */ class am0 implements View.OnTouchListener {
    public final /* synthetic */ byte a;

    public /* synthetic */ am0(byte b) {
        this.a = b;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean lambda$new$3;
        boolean lambda$setupLightDarkTheme$11;
        boolean lambda$new$1;
        boolean lambda$new$2;
        boolean lambda$new$0;
        boolean lambda$onShow$17;
        boolean lambda$new$02;
        boolean lambda$showActionMode$1;
        boolean lambda$new$17;
        boolean lambda$new$28;
        boolean lambda$init$12;
        switch (this.a) {
            case 0:
                lambda$new$3 = ChatAttachAlertLocationLayout.lambda$new$3(view, motionEvent);
                return lambda$new$3;
            case 1:
                return ChatEditActivity.o0(view, motionEvent);
            case 2:
                lambda$setupLightDarkTheme$11 = ChatThemeBottomSheet.lambda$setupLightDarkTheme$11(view, motionEvent);
                return lambda$setupLightDarkTheme$11;
            case 3:
                return DialogsActivity.Q(view, motionEvent);
            case 4:
                return DialogsEmptyCell.e(view, motionEvent);
            case 5:
                lambda$new$1 = EmbedBottomSheet.lambda$new$1(view, motionEvent);
                return lambda$new$1;
            case 6:
                lambda$new$2 = EmbedBottomSheet.lambda$new$2(view, motionEvent);
                return lambda$new$2;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                lambda$new$0 = EmptyTextProgressView.lambda$new$0(view, motionEvent);
                return lambda$new$0;
            case 8:
                return GroupCreateFinalActivity.f(view, motionEvent);
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                return HistoryFragment.f(view, motionEvent);
            case 10:
                return IdenticonActivity.e(view, motionEvent);
            case 11:
                return LocationActivity.t(view, motionEvent);
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                return NewContactBottomSheet.o0(view, motionEvent);
            case VoIPService.STATE_WAITING /* 13 */:
                TextView textView = (TextView) view;
                sh4 b = ll7.b(textView);
                if (b == null) {
                    return false;
                }
                boolean a = ll7.a(textView, b, motionEvent.getX(), motionEvent.getY());
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 1) {
                        if (action == 2) {
                            if (b.f && !a) {
                                b.a(textView, false);
                            }
                            return b.f;
                        }
                        if (action != 3 || !b.f) {
                            return false;
                        }
                        b.a(textView, false);
                    } else {
                        if (!b.f) {
                            return false;
                        }
                        b.a(textView, false);
                        if (a) {
                            b.a.onClick(textView);
                        }
                    }
                } else {
                    if (!a) {
                        return false;
                    }
                    b.a(textView, true);
                }
                return true;
            case VoIPService.STATE_REQUESTING /* 14 */:
                lambda$onShow$17 = PasscodeView.lambda$onShow$17(view, motionEvent);
                return lambda$onShow$17;
            case VoIPService.STATE_WAITING_INCOMING /* 15 */:
                return PaymentFormActivity.f0(view, motionEvent);
            case 16:
                return PeerColorActivity.e(view, motionEvent);
            case VoIPService.STATE_BUSY /* 17 */:
                return PhotoAlbumPickerActivity.j(view, motionEvent);
            case 18:
                return PhotoAlbumPickerActivity.h(view, motionEvent);
            case 19:
                return PhotoPickerActivity.r(view, motionEvent);
            case 20:
                return PopupNotificationActivity.f(view, motionEvent);
            case 21:
                lambda$new$02 = ProximitySheet.lambda$new$0(view, motionEvent);
                return lambda$new$02;
            case 22:
                if (motionEvent.getActionMasked() == 0 && (view.canScrollVertically(1) || view.canScrollVertically(-1))) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                }
                return false;
            case 23:
                lambda$showActionMode$1 = SearchViewPager.lambda$showActionMode$1(view, motionEvent);
                return lambda$showActionMode$1;
            case 24:
                lambda$new$17 = ShareAlert.lambda$new$17(view, motionEvent);
                return lambda$new$17;
            case 25:
                lambda$new$28 = SharedMediaLayout.lambda$new$28(view, motionEvent);
                return lambda$new$28;
            case 26:
                lambda$init$12 = StickersAlert.lambda$init$12(view, motionEvent);
                return lambda$init$12;
            case 27:
                return StoryRecorder.a1(view, motionEvent);
            case 28:
                return ThemePreviewActivity.L(view, motionEvent);
            default:
                return ThemeSetUrlActivity.h(view, motionEvent);
        }
    }
}
