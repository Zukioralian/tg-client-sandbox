package org.telegram.ui.Opexgram;

import androidx.car.app.navigation.model.Maneuver;
import org.telegram.ui.LinkManager;
import org.telegram.ui.ProfileActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class wv2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ wv2(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                LinkManager.opex_lambda$handleSettings$3(profileActivity);
                break;
            case 1:
                LinkManager.opex_lambda$handleSettings$5(profileActivity);
                break;
            case 2:
                LinkManager.opex_lambda$handleSettings$4(profileActivity);
                break;
            case 3:
                LinkManager.opex_lambda$handleSettings$6(profileActivity);
                break;
            case 4:
                profileActivity.opex_lambda$checkSharedMediaDragMode$130();
                break;
            case 5:
                profileActivity.opex_lambda$editNotes$133();
                break;
            case 6:
                profileActivity.opex_lambda$editNotes$134();
                break;
            case 7:
                profileActivity.opex_lambda$editRow$137();
                break;
            case 8:
                profileActivity.opex_lambda$editRow$163();
                break;
            case 9:
                profileActivity.opex_lambda$editRow$138();
                break;
            case 10:
                profileActivity.opex_lambda$editRow$140();
                break;
            case 11:
                profileActivity.opex_lambda$editRow$145();
                break;
            case 12:
                profileActivity.opex_lambda$editRow$150();
                break;
            case 13:
                profileActivity.opex_lambda$editRow$151();
                break;
            case 14:
                profileActivity.opex_lambda$editRow$152();
                break;
            case 15:
                profileActivity.opex_lambda$editRow$156();
                break;
            case 16:
                profileActivity.opex_lambda$collapseAvatarInstant$58();
                break;
            case 17:
                profileActivity.opex_lambda$stopTabsReorder$51();
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                profileActivity.opex_lambda$didReceivedNotification$105();
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                profileActivity.createBirthdayEffect();
                break;
            case 20:
                profileActivity.opex_lambda$didReceivedNotification$106();
                break;
            case 21:
                profileActivity.opex_lambda$didReceivedNotification$107();
                break;
            case 22:
                profileActivity.applyPagesInsets();
                break;
            case 23:
                profileActivity.opex_lambda$setUserInfo$113();
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                profileActivity.opex_lambda$updateProfileData$114();
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                profileActivity.opex_lambda$loadJoinDate$60();
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                profileActivity.opex_lambda$onWriteButtonClick$63();
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                profileActivity.opex_lambda$createView$16();
                break;
            default:
                profileActivity.opex_lambda$createView$18();
                break;
        }
    }
}
