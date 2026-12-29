package org.telegram.ui.Opexgram;
import android.view.KeyEvent;
import android.view.View;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestTimeDelegate;
import org.telegram.ui.ActionBar.ActionBarMenuItem;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.DrawerLayoutContainer;
import org.telegram.ui.ChatsWidgetConfigActivity;
import org.telegram.ui.Components.ColorPicker;
import org.telegram.ui.Components.CustomPopupMenu;
import org.telegram.ui.Components.EditTextEffects;
import org.telegram.ui.Components.InviteMembersBottomSheet;
import org.telegram.ui.Components.PopupSwipeBackLayout;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.spoilers.SpoilerEffect;
import org.telegram.ui.Components.spoilers.SpoilersClickDetector;
import org.telegram.ui.ContactsWidgetConfigActivity;
import org.telegram.ui.CreateGroupCallSheet;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.Dictation.DictationModels;
import org.telegram.ui.EditWidgetActivity;
import org.telegram.ui.EnableTopicsActivity;
import org.telegram.ui.Stories.DialogStoriesCell;
import org.telegram.utils.proxy.ProxySettings;
import org.telegram.utils.proxy.WebProxyConnectionTester;

public final /* synthetic */ class rs0 implements EditWidgetActivity.EditWidgetActivityDelegate, ActionBarMenuItem.ActionBarMenuItemDelegate, WebProxyConnectionTester.TestImplementation, RecyclerListView.OnItemClickListenerExtended, OnSuccessListener, ActionBarPopupWindow.OnDispatchKeyEventListener, lx2, m01, ke1, ay1, RecyclerListView.OnItemLongClickListener, PopupSwipeBackLayout.IntCallback, DictationModels.Progress, b54, SpoilersClickDetector.OnSpoilerClickedListener, InviteMembersBottomSheet.InviteMembersBottomSheetDelegate, Utilities.Callback5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rs0(wc wcVar, my2 my2Var, de3 de3Var, IOException iOException, boolean z) {
        this.a = (byte) 15;
        this.b = de3Var;
    }

    private final void b(View view, int i, float f, float f2) {
    }

    private final void c(View view, int i, float f, float f2) {
    }

    @Override // ke1
    public final gb5 a(int i, bm6 bm6Var, int[] iArr) {
        ie1 ie1Var = (ie1) this.b;
        pj2 p = sj2.p();
        for (int i2 = 0; i2 < bm6Var.a; i2++) {
            p.c(new fe1(i, bm6Var, i2, ie1Var, iArr[i2]));
        }
        return p.f();
    }

    @Override // m01
    public final void accept(Object obj) {
        ((gl1) obj).a((ke2) this.b);
    }

    @Override // ay1
    public final void d(float f) {
        av6 av6Var = ((vu6) this.b).c;
        if (av6Var.f == f) {
            return;
        }
        av6Var.f = f;
        av6Var.c(false);
    }

    @Override
    public final void doCheck(ProxySettings settings, int port, RequestTimeDelegate delegate) {
        ConnectionsManager.d((ConnectionsManager) this.b, settings, port, delegate);
    }

    @Override
    public final void run(int height) {
        DialogsActivity.L0((BaseFragment[]) this.b, height);
    }

    @Override
    public final void didSelectDialogs(ArrayList<Long> arrayList) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ChatsWidgetConfigActivity.o((ChatsWidgetConfigActivity) obj, arrayList);
                break;
            case 3:
                ContactsWidgetConfigActivity.o((ContactsWidgetConfigActivity) obj, arrayList);
                break;
            default:
                EditWidgetActivity.f((EditWidgetActivity) obj, arrayList);
                break;
        }
    }

    public final boolean hasDoubleTap(View view, int i) {
        byte b = this.a;
        return false;
    }

    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 12:
                ((xc) obj).r((hx4) obj2);
                break;
            case 13:
                ((xc) obj).onSeekStarted((wc) obj2);
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                ((xc) obj).h((ia1) obj2);
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                ((xc) obj).g((de3) obj2);
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                ((xx4) obj).x((he3) obj2);
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                ((xx4) obj).j((fm) obj2);
                break;
            default:
                ((xx4) obj).onTrackSelectionParametersChanged((km6) obj2);
                break;
        }
    }

    public final void on(long j, long j2) {
        DictationLid.f((long[]) this.b, j, j2);
    }

    @Override // b54
    public final l77 onApplyWindowInsets(View view, l77 l77Var) {
        return DrawerLayoutContainer.a((DrawerLayoutContainer) this.b, view, l77Var);
    }

    public final void onDispatchKeyEvent(KeyEvent keyEvent) {
        CustomPopupMenu.c((CustomPopupMenu) this.b, keyEvent);
    }

    public final void onDoubleTap(View view, int i, float f, float f2) {
        byte b = this.a;
    }

    public final void onItemClick(View view, int i, float f, float f2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                CreateGroupCallSheet.p0((CreateGroupCallSheet) obj, view, i, f, f2);
                break;
            default:
                DataAutoDownloadActivity.g((DataAutoDownloadActivity) obj, view, i, f, f2);
                break;
        }
    }

    public final void onSpoilerClicked(SpoilerEffect spoilerEffect, float f, float f2) {
        EditTextEffects.a((EditTextEffects) this.b, spoilerEffect, f, f2);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 5:
                ((h41) obj2).invoke(obj);
                break;
            case 6:
                ((g51) obj2).invoke(obj);
                break;
            case 7:
                ((g51) obj2).invoke(obj);
                break;
            case 8:
                ((g51) obj2).invoke(obj);
                break;
            default:
                ((x51) obj2).invoke(obj);
                break;
        }
    }

    @Override // org.telegram.messenger.Utilities.Callback5
    /* renamed from: run */
    public final void run(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        EnableTopicsActivity.f((EnableTopicsActivity) this.b, (UItem) obj, (View) obj2, ((Integer) obj3).intValue(), ((Float) obj4).floatValue(), ((Float) obj5).floatValue());
    }

    public /* synthetic */ rs0(wc wcVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void onItemClick(int i) {
        ColorPicker.f((ColorPicker) this.b, i);
    }

    public /* synthetic */ rs0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final boolean onItemClick(View view, int i) {
        return DialogStoriesCell.e((DialogStoriesCell) this.b, view, i);
    }
}
