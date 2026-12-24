package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import org.telegram.messenger.MessagesController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Business.BusinessRecipientsHelper;
import org.telegram.ui.CacheControlActivity;
import org.telegram.ui.Components.JoinGroupAlert;
import org.telegram.ui.Components.blur3.drawable.color.BlurredBackgroundProviderBuilder;
import org.telegram.ui.Components.spoilers.SpoilerEffect;
import org.telegram.ui.Components.spoilers.SpoilersClickDetector;
import org.telegram.ui.Components.spoilers.SpoilersTextView;
import org.telegram.ui.FilterCreateActivity;
import org.telegram.ui.RtmpStreamActivity;
import org.telegram.ui.Stories.DialogStoriesCell;
import org.telegram.ui.Stories.PeerStoriesView;
import org.telegram.ui.Stories.StoriesListPlaceProvider;
import org.telegram.ui.UsersSelectActivity;

public final /* synthetic */ class f60 implements UsersSelectActivity.FilterUsersActivityDelegate, AlertDialog.OnButtonClickListener, StoriesListPlaceProvider.LoadNextInterface, lx2, MessagesController.ErrorDelegate, ok3, m01, BlurredBackgroundProviderBuilder.ColorProvider, OnSuccessListener, SpoilersClickDetector.OnSpoilerClickedListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ f60(ix4 ix4Var, int i) {
        this.a = (byte) 3;
        this.c = ix4Var;
        this.b = i != 0;
    }

    @Override // m01
    public final void accept(Object obj) {
        ((ky4) obj).b0((fm) this.c, this.b);
    }

    public final void didSelectChats(ArrayList arrayList, int i) {
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                BusinessRecipientsHelper.b((BusinessRecipientsHelper) obj, z, arrayList, i);
                break;
            default:
                FilterCreateActivity.C((FilterCreateActivity) obj, z, arrayList, i);
                break;
        }
    }

    @Override // ok3
    public final Object e(wi3 wi3Var, rh3 rh3Var, int i) {
        long currentPosition;
        int i2;
        byte b = this.a;
        long j = -9223372036854775807L;
        int i3 = -1;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 6:
                try {
                    gb5 u = sj2.u(zd3.a(rh3Var.c, (Bundle) obj));
                    if (z) {
                        currentPosition = -9223372036854775807L;
                        i2 = -1;
                    } else {
                        wi3Var.t();
                        int e0 = wi3Var.t.e0();
                        wi3Var.t();
                        currentPosition = wi3Var.t.getCurrentPosition();
                        i2 = e0;
                    }
                    return wi3Var.o(rh3Var, u, i2, currentPosition);
                } catch (RuntimeException e) {
                    ak7.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    return lo8.b(e);
                }
            default:
                try {
                    sj2 a = c50.a((IBinder) obj);
                    pj2 p = sj2.p();
                    for (int i4 = 0; i4 < a.size(); i4++) {
                        Bundle bundle = (Bundle) a.get(i4);
                        bundle.getClass();
                        p.c(zd3.a(rh3Var.c, bundle));
                    }
                    gb5 f = p.f();
                    if (!z) {
                        wi3Var.t();
                        i3 = wi3Var.t.e0();
                        wi3Var.t();
                        j = wi3Var.t.getCurrentPosition();
                    }
                    return wi3Var.o(rh3Var, f, i3, j);
                } catch (RuntimeException e2) {
                    ak7.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e2);
                    return lo8.b(e2);
                }
        }
    }

    public final int getColor(Theme.ResourcesProvider resourcesProvider, boolean z) {
        return Theme.multAlpha(((uy4) this.c).get(), this.b ? z ? 0.85f : 0.825f : z ? 0.92f : 0.9f);
    }

    public final void invoke(Object obj) {
        ((xx4) obj).z(((ix4) this.c).a, this.b ? 1 : 0);
    }

    public final void loadNext(boolean z) {
        DialogStoriesCell.f((DialogStoriesCell) this.c, this.b, z);
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                CacheControlActivity.o((CacheControlActivity) obj, z, alertDialog, i);
                break;
            case 9:
                PeerStoriesView.s0((PeerStoriesView) obj, z, alertDialog, i);
                break;
            default:
                RtmpStreamActivity.F((RtmpStreamActivity) obj, z, alertDialog, i);
                break;
        }
    }

    public final void onSpoilerClicked(SpoilerEffect spoilerEffect, float f, float f2) {
        SpoilersTextView.d((SpoilersTextView) this.c, this.b, spoilerEffect, f, f2);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        SharedPreferences.Editor edit = hz8.a((Context) this.c).edit();
        edit.putBoolean("proxy_retention", this.b);
        edit.apply();
    }

    @Override // org.telegram.messenger.MessagesController.ErrorDelegate
    public final boolean run(TLRPC.TL_error tL_error) {
        return JoinGroupAlert.r0((JoinGroupAlert) this.c, this.b, tL_error);
    }

    public /* synthetic */ f60(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
