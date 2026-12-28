package org.telegram.ui.Opexgram;
import android.app.Activity;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.AnimationUtils;
import androidx.car.app.navigation.model.Maneuver;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.FileLoader;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.R;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.ActionBarMenuItem;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Business.OpeningHoursActivity;
import org.telegram.ui.Cells.RadioButtonCell;
import org.telegram.ui.Cells.TextCell;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.EditTextCaption;
import org.telegram.ui.Components.PagerSlidingTabStrip;
import org.telegram.ui.Components.Paint.Painting;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalRecyclerView;

public final /* synthetic */ class e74 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e74(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int orientation;
        Bitmap m;
        byte b = this.a;
        mm4 mm4Var = null;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                OpeningHoursActivity.f((OpeningHoursActivity) obj);
                break;
            case 1:
                h84 h84Var = (h84) obj;
                int i = h84Var.c + 1;
                int[] iArr = h84.d;
                int length = i % iArr.length;
                h84Var.c = length;
                h84Var.a.setText(LocaleController.getString(iArr[length]), true);
                AndroidUtilities.runOnUIThread(h84Var.b, 2400L);
                break;
            case 2:
                v94 v94Var = (v94) obj;
                ArrayList arrayList = v94Var.a;
                if (v94Var.listView != null) {
                    String g = v94Var.g();
                    if (g.equals(v94Var.c)) {
                        for (int i2 = 0; i2 < v94Var.listView.getChildCount(); i2++) {
                            View childAt = v94Var.listView.getChildAt(i2);
                            if (childAt instanceof RadioButtonCell) {
                                RadioButtonCell radioButtonCell = (RadioButtonCell) childAt;
                                int i3 = radioButtonCell.itemId - 100;
                                if (i3 >= 0 && i3 < arrayList.size()) {
                                    radioButtonCell.valueTextView.setText(v94.m((mk) arrayList.get(i3)));
                                }
                            }
                        }
                        break;
                    } else {
                        v94Var.c = g;
                        v94Var.h();
                        break;
                    }
                }
                break;
            case 3:
                kk kkVar = ((mk) obj).f;
                y94.d(0, kkVar.a);
                mk mkVar = x94.c;
                if (mkVar != null && mkVar.f == kkVar) {
                    x94.c();
                    break;
                }
                break;
            case 4:
                UniversalRecyclerView universalRecyclerView = ((sc4) obj).listView;
                if (universalRecyclerView != null) {
                    universalRecyclerView.adapter.update(true);
                    break;
                }
                break;
            case 5:
                EditTextBoldCursor editTextBoldCursor = ((wc4) obj).h;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    AndroidUtilities.showKeyboard(editTextBoldCursor);
                    break;
                }
                break;
            case 6:
                WeakReference weakReference = (WeakReference) obj;
                pf4.b = null;
                BaseFragment baseFragment = (BaseFragment) weakReference.get();
                if (pf4.a(baseFragment)) {
                    int currentAccount = baseFragment.getCurrentAccount();
                    TLObject tL_chatlists_checkChatlistInvite = new TL_chatlists.TL_chatlists_checkChatlistInvite();
                    ((TL_chatlists.TL_chatlists_checkChatlistInvite) tL_chatlists_checkChatlistInvite).slug = "lCHXizqqHB4xODFk";
                    ConnectionsManager.getInstance(currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(currentAccount).sendRequest(tL_chatlists_checkChatlistInvite, new bl0(weakReference, currentAccount, (byte) 6)), baseFragment.getClassGuid());
                    break;
                } else {
                    pf4.a = false;
                    break;
                }
            case 7:
                Browser.openUrl(((yf4) obj).getContext(), LocaleController.getString(R.string.OpexgramCreditsExteraUrl));
                break;
            case 8:
                Activity parentActivity = ((ah4) obj).getParentActivity();
                if (parentActivity != null) {
                    sg4.b();
                    try {
                        sg4.a().commit();
                    } catch (Throwable unused) {
                    }
                    sa4.c(parentActivity);
                    break;
                }
                break;
            case 9:
                qh4 qh4Var = (qh4) obj;
                nh4.f();
                kh4.e(((BaseFragment) qh4Var).fragmentView, wd2.t);
                UniversalRecyclerView universalRecyclerView2 = qh4Var.listView;
                if (universalRecyclerView2 != null) {
                    universalRecyclerView2.adapter.update(true);
                    break;
                }
                break;
            case 10:
                ((ActionBarMenuItem) obj).callOnClick();
                break;
            case 11:
                ((th4) obj).b.setPressed(false);
                break;
            case 12:
                gf gfVar = (gf) obj;
                String str = (String) gfVar.f;
                if (!str.equals(gi4.b)) {
                    gi4.b = str;
                    gi4.e(gfVar, null, null);
                    break;
                }
                break;
            case 13:
                ((hr2) obj).h(null, 1);
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                uf4.e();
                ((oi4) obj).listView.adapter.update(true);
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                ej4 ej4Var = (ej4) obj;
                if (!ej4Var.L && !ej4Var.K && ej4Var.A()) {
                    ImageReceiver sideImage = ej4Var.a.getSideImage();
                    Bitmap bitmap = sideImage != null ? sideImage.getBitmap() : null;
                    if (bitmap != null && !bitmap.isRecycled()) {
                        int identityHashCode = System.identityHashCode(bitmap);
                        aj4 aj4Var = ej4Var.o;
                        if (aj4Var == null || aj4Var.e != identityHashCode) {
                            aj4 aj4Var2 = ej4Var.k;
                            if ((aj4Var2 == null || aj4Var2.e != identityHashCode) && (m = ej4Var.m(bitmap, (orientation = sideImage.getOrientation()), sideImage.getInvert())) != null) {
                                Bitmap p = ej4Var.p(m);
                                if (p == null) {
                                    ej4Var.g.Z(m);
                                    break;
                                } else {
                                    ej4Var.K = true;
                                    ej4.D().post(new xi4(ej4Var, ej4Var.J, identityHashCode, m, p, ej4.s(bitmap, orientation)));
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 16:
                zj4 zj4Var = (zj4) obj;
                if (((BaseFragment) zj4Var).fragmentView != null) {
                    rj4.c();
                    int i4 = rj4.g;
                    String string = LocaleController.getString(i4 == 0 ? R.string.OpexgramMessageFocusStyleList : i4 == 2 ? R.string.OpexgramMessageFocusStyleCapsule : R.string.OpexgramMessageFocusStyleTiles);
                    UItem findItemByItemId = zj4Var.listView.findItemByItemId(3);
                    if (findItemByItemId != null) {
                        findItemByItemId.textValue = string;
                    }
                    View findViewByItemId = zj4Var.listView.findViewByItemId(3);
                    if (findViewByItemId instanceof TextCell) {
                        ((TextCell) findViewByItemId).setValue(string, true);
                    }
                    zj4Var.a.a(null, true);
                    break;
                }
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                ((tk4) obj).listView.adapter.update(true);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                ((ml4) obj).c.fullScroll(17);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                ol4 ol4Var = (ol4) obj;
                if (ol4Var.b != null && ol4Var.c) {
                    ol4Var.k(ol4Var.i());
                    if (!ol4Var.d) {
                        ol4Var.b.setTranslationY(0.0f);
                        break;
                    }
                }
                break;
            case 20:
                cm4 cm4Var = ((gm4) obj).v;
                if (cm4Var != null) {
                    cm4Var.c.run();
                    break;
                }
                break;
            case 21:
                om4 om4Var = (om4) obj;
                ArrayList arrayList2 = om4Var.c;
                int i5 = om4Var.a;
                if (!om4Var.f && uf4.x()) {
                    if (UserConfig.getInstance(i5).isClientActivated()) {
                        int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            mm4 mm4Var2 = (mm4) arrayList2.get(i6);
                            if (mm4Var2.l == 0 && Math.max(mm4Var2.i, mm4Var2.j) <= currentTime && ((!mm4Var2.h || om4Var.f(mm4Var2.b)) && (mm4Var == null || mm4Var2.i < mm4Var.i))) {
                                mm4Var = mm4Var2;
                            }
                        }
                        if (mm4Var == null) {
                            om4Var.j();
                            break;
                        } else if (mm4Var.h || currentTime - mm4Var.i <= 86400) {
                            mm4Var.l = 1;
                            mm4Var.m = false;
                            om4Var.k(false);
                            om4Var.h();
                            om4Var.f = true;
                            TLRPC.InputPeer inputPeer = MessagesController.getInstance(i5).getInputPeer(mm4Var.b);
                            if (inputPeer == null) {
                                om4Var.b(mm4Var, "NO_RECIPIENT", true);
                                break;
                            } else {
                                TLRPC.TL_inputInvoiceStarGift tL_inputInvoiceStarGift = new TLRPC.TL_inputInvoiceStarGift();
                                tL_inputInvoiceStarGift.hide_name = mm4Var.d;
                                tL_inputInvoiceStarGift.include_upgrade = mm4Var.e;
                                tL_inputInvoiceStarGift.peer = inputPeer;
                                tL_inputInvoiceStarGift.gift_id = mm4Var.c;
                                TLRPC.TL_textWithEntities tL_textWithEntities = mm4Var.q;
                                if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                                    tL_inputInvoiceStarGift.flags |= 2;
                                    tL_inputInvoiceStarGift.message = mm4Var.q;
                                }
                                TLObject tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                                ((TLRPC.TL_payments_getPaymentForm) tL_payments_getPaymentForm).invoice = tL_inputInvoiceStarGift;
                                ConnectionsManager.getInstance(i5).sendRequest(tL_payments_getPaymentForm, new sa3(om4Var, mm4Var.a, tL_inputInvoiceStarGift, (byte) 13));
                                break;
                            }
                        } else {
                            om4Var.b(mm4Var, "MISSED", true);
                            break;
                        }
                    } else {
                        AndroidUtilities.runOnUIThread(om4Var.e, 60000L);
                        break;
                    }
                }
                break;
            case 22:
                for (wn4 wn4Var : ((yn4) obj).n) {
                    if (wn4Var != null) {
                        wn4Var.invalidate();
                    }
                }
                break;
            case 23:
                ((eo4) obj).f();
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                oo4 oo4Var = (oo4) obj;
                int i7 = oo4Var.a;
                if (!oo4Var.h) {
                    File a = ro4.a(i7, oo4Var.b);
                    if (a != null) {
                        oo4Var.a(a, false);
                        break;
                    } else {
                        try {
                            z = FileLoader.getInstance(i7).isLoadingFile(oo4Var.c);
                        } catch (Throwable unused2) {
                        }
                        if (!z || SystemClock.elapsedRealtime() - oo4Var.f > 60000) {
                            oo4Var.a((File) null, true);
                            break;
                        } else {
                            AndroidUtilities.runOnUIThread(oo4Var.e, 5000L);
                            break;
                        }
                    }
                }
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                wo4 wo4Var = (wo4) obj;
                if (wo4Var.a.isOpen()) {
                    wo4Var.e();
                    break;
                }
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                ((cp4) obj).listView.adapter.update(true);
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                kp4 kp4Var = (kp4) obj;
                EditTextCaption editTextCaption = kp4Var.l;
                ArrayList arrayList3 = kp4Var.n;
                if (kp4Var.s && !arrayList3.isEmpty()) {
                    ip4 ip4Var = (ip4) arrayList3.get(kp4Var.r);
                    kp4Var.r = (kp4Var.r + 1) % arrayList3.size();
                    if (!ip4Var.e) {
                        editTextCaption.setText(ip4Var.a);
                        editTextCaption.setSelection(Math.min(ip4Var.c, editTextCaption.length()), Math.min(ip4Var.d, editTextCaption.length()));
                    } else if (editTextCaption.length() != 0) {
                        bl2 bl2Var = editTextCaption.getTextAnimation().d;
                        if (bl2Var != null) {
                            bl2Var.y = AnimationUtils.currentAnimationTimeMillis();
                        }
                        editTextCaption.setText("");
                    }
                    kp4Var.postDelayed(kp4Var.p, ip4Var.b);
                    break;
                }
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                ((PagerSlidingTabStrip) obj).notifyDataSetChanged();
                break;
            default:
                Painting.j((Painting) obj);
                break;
        }
    }
}
