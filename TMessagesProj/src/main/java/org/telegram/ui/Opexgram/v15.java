package org.telegram.ui.Opexgram;
import android.view.View;
import org.telegram.ui.ProfileActivity;

public final /* synthetic */ class v15 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ v15(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                profileActivity.showStarRatingBottomSheet(view);
                break;
            case 1:
                profileActivity.opex_lambda$createView$43(view);
                break;
            case 2:
                profileActivity.opex_lambda$createView$45(view);
                break;
            case 3:
                profileActivity.opex_lambda$createView$13(view);
                break;
            case 4:
                profileActivity.opex_lambda$createView$46(view);
                break;
            case 5:
                profileActivity.opex_lambda$createView$14(view);
                break;
            case 6:
                profileActivity.opex_lambda$createActionBar$4(view);
                break;
            case 7:
                profileActivity.opex_lambda$updateProfileData$115(view);
                break;
            case 8:
                profileActivity.opex_lambda$updateProfileData$116(view);
                break;
            case 9:
                profileActivity.opex_lambda$updateProfileData$118(view);
                break;
            case 10:
                profileActivity.opex_lambda$updateProfileData$120(view);
                break;
            case 11:
                profileActivity.opex_lambda$createView$40(view);
                break;
            case 12:
                profileActivity.showAccountAgeCredits(view);
                break;
            default:
                profileActivity.onTextDetailCellImageClicked(view);
                break;
        }
    }
}
