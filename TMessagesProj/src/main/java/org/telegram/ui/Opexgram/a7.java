package org.telegram.ui.Opexgram;
import android.net.Uri;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.TextSettingsCell;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.ReactionsContainerLayout;
import org.telegram.ui.Components.ViewPagerFixed;
import org.telegram.ui.Dictation.SpeechSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.Stories.PeerStoriesView;
import org.telegram.ui.web.AddressBarList;
import org.telegram.ui.web.WebBrowserSettings;

public final /* synthetic */ class a7 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a7(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public final void run(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                AddressBarList.h((String) obj, (AddressBarList) obj2, z);
                break;
            case 1:
                ((ChatActivity) obj2).lambda$toggleIsAllChats$112(z, (View) obj);
                break;
            case 2:
                we4 we4Var = (we4) obj2;
                View view = (View) obj;
                int i = z ? Theme.key_windowBackgroundWhiteValueText : Theme.key_text_RedRegular;
                if (view instanceof TextSettingsCell) {
                    ((TextSettingsCell) view).setTextValueColor(Theme.getColor(i, we4Var.getResourceProvider()));
                    break;
                }
                break;
            case 3:
                PasscodeActivity.lambda$createView$5((View) obj2, z, (Boolean) obj);
                break;
            case 4:
                PeerStoriesView.b0((PeerStoriesView) obj2, z, (Uri) obj);
                break;
            case 5:
                ReactionsContainerLayout.d((ReactionsContainerLayout) obj2, z, (View) obj);
                break;
            case 6:
                SpeechSettingsActivity.g((SpeechSettingsActivity) obj2, z, (Integer) obj);
                break;
            case 7:
                StarsController.d((StarsController) obj2, z, (HashSet) obj);
                break;
            case 8:
                ViewPagerFixed.TabsView.d((ViewPagerFixed.TabsView) obj2, z, (View) obj);
                break;
            default:
                ((WebBrowserSettings) obj2).lambda$onClick$10(z, (String) obj);
                break;
        }
    }
}
