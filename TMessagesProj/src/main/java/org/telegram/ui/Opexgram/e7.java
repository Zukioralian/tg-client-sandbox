package org.telegram.ui.Opexgram;
import android.view.View;
import androidx.car.app.navigation.model.Maneuver;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;
import org.telegram.ui.Cells.FeedPromptCell;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.AdminLogFilterAlert2;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.GroupCallRecordAlert;
import org.telegram.ui.Components.MediaActivity;
import org.telegram.ui.Components.chat.layouts.ChatActivityChannelButtonsLayout;
import org.telegram.ui.Components.chat.layouts.ChatActivitySideControlsButtonsLayout;
import org.telegram.ui.Components.voip.PrivateVideoPreviewDialog;
import org.telegram.ui.Components.voip.PrivateVideoPreviewDialogNew;
import org.telegram.ui.ContentPreviewViewer;
import org.telegram.ui.KeepMediaPopupView;
import org.telegram.ui.MainTabsActivity;
import org.telegram.ui.NewsActivity;
import org.telegram.ui.PassportActivity;
import org.telegram.ui.PhotoAlbumPickerActivity;
import org.telegram.ui.PhotoPickerActivity;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.recorder.MultipleStoriesSelector;

public final /* synthetic */ class e7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e7(int i, MessageObject messageObject) {
        this.a = (byte) 26;
        this.b = i;
        this.c = messageObject;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                AdminLogFilterAlert2.m0((AdminLogFilterAlert2) obj, i, view);
                break;
            case 1:
                AlertsCreator.v1((boolean[]) obj, i, view);
                break;
            case 2:
                ChatActivity.L3((ChatActivity) obj, i, view);
                break;
            case 3:
                ChatActivityChannelButtonsLayout.a((ChatActivityChannelButtonsLayout) obj, i, view);
                break;
            case 4:
                ChatActivitySideControlsButtonsLayout.a((ChatActivitySideControlsButtonsLayout) obj, i, view);
                break;
            case 5:
                ChatAttachAlertPhotoLayout.H(i, view, (ChatAttachAlertPhotoLayout) obj);
                break;
            case 6:
                ContentPreviewViewer.p((ActionBarPopupWindow.ActionBarPopupWindowLayout) obj, i, view);
                break;
            case 7:
                FeedPromptCell.f((FeedPromptCell) obj, i, view);
                break;
            case 8:
                GroupCallRecordAlert.l0((GroupCallRecordAlert) obj, i, view);
                break;
            case 9:
                KeepMediaPopupView.k((KeepMediaPopupView) obj, i, view);
                break;
            case 10:
                MainTabsActivity.r((MainTabsActivity) obj, i, view);
                break;
            case 11:
                MediaActivity.f((MediaActivity) obj, i, view);
                break;
            case 12:
                MultipleStoriesSelector.f((MultipleStoriesSelector) obj, i, view);
                break;
            case 13:
                NewsActivity.b0((NewsActivity) obj, i, view);
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                editTextBoldCursor.setText(String.valueOf(i));
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                fa4 fa4Var = (fa4) obj;
                int i2 = ga4.d[i];
                if (fa4Var.f != i2) {
                    fa4Var.f = i2;
                    int i3 = 0;
                    while (true) {
                        ea4[] ea4VarArr = fa4Var.e;
                        if (i3 >= ea4VarArr.length) {
                            Utilities.Callback callback = fa4Var.h;
                            if (callback != null) {
                                callback.run(Integer.valueOf(i2));
                                break;
                            }
                        } else {
                            ea4 ea4Var = ea4VarArr[i3];
                            ea4Var.f = i3 == i;
                            ea4Var.invalidate();
                            i3++;
                        }
                    }
                }
                break;
            case 16:
                la4 la4Var = (la4) obj;
                if (la4Var.f != i) {
                    la4Var.f = i;
                    int i4 = 0;
                    while (true) {
                        ka4[] ka4VarArr = la4Var.e;
                        if (i4 >= ka4VarArr.length) {
                            Utilities.Callback callback2 = la4Var.h;
                            if (callback2 != null) {
                                callback2.run(Integer.valueOf(i));
                                break;
                            }
                        } else {
                            ka4 ka4Var = ka4VarArr[i4];
                            ka4Var.l = i4 == i;
                            ka4Var.invalidate();
                            i4++;
                        }
                    }
                }
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                cf4 cf4Var = (cf4) obj;
                if (cf4Var.f != i) {
                    cf4Var.f = i;
                    int i5 = 0;
                    while (true) {
                        bf4[] bf4VarArr = cf4Var.e;
                        if (i5 >= bf4VarArr.length) {
                            Utilities.Callback callback3 = cf4Var.h;
                            if (callback3 != null) {
                                callback3.run(Integer.valueOf(i));
                                break;
                            }
                        } else {
                            bf4 bf4Var = bf4VarArr[i5];
                            bf4Var.r = i5 == i;
                            bf4Var.invalidate();
                            i5++;
                        }
                    }
                }
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                mg4 mg4Var = (mg4) obj;
                int i6 = mg4Var.f;
                int i7 = mg4.r[i];
                if (i6 != i7) {
                    mg4Var.f = i7;
                    int i8 = 0;
                    while (true) {
                        lg4[] lg4VarArr = mg4Var.e;
                        if (i8 >= lg4VarArr.length) {
                            Utilities.Callback callback4 = mg4Var.h;
                            if (callback4 != null) {
                                callback4.run(Integer.valueOf(mg4Var.f));
                                break;
                            }
                        } else {
                            lg4 lg4Var = lg4VarArr[i8];
                            lg4Var.r = i8 == i;
                            lg4Var.invalidate();
                            i8++;
                        }
                    }
                }
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                mi4 mi4Var = (mi4) obj;
                mi4Var.v = i;
                mi4Var.c.setTabSelected(mi4Var.d[i], true);
                break;
            case 20:
                sm4 sm4Var = (sm4) obj;
                int i9 = sm4Var.f;
                int i10 = sm4.l[i];
                if (i9 != i10) {
                    sm4Var.f = i10;
                    int i11 = 0;
                    while (true) {
                        rm4[] rm4VarArr = sm4Var.e;
                        if (i11 >= rm4VarArr.length) {
                            Utilities.Callback callback5 = sm4Var.h;
                            if (callback5 != null) {
                                callback5.run(Integer.valueOf(sm4Var.f));
                                break;
                            }
                        } else {
                            rm4 rm4Var = rm4VarArr[i11];
                            rm4Var.p = i11 == i;
                            rm4Var.invalidate();
                            i11++;
                        }
                    }
                }
                break;
            case 21:
                yn4 yn4Var = (yn4) obj;
                int i12 = yn4.z[i];
                if (yn4Var.s != i12) {
                    yn4Var.s = i12;
                    int i13 = 0;
                    while (true) {
                        wn4[] wn4VarArr = yn4Var.n;
                        if (i13 >= wn4VarArr.length) {
                            AndroidUtilities.vibrateCursor(yn4Var);
                            yn4Var.e();
                            Utilities.Callback callback6 = yn4Var.t;
                            if (callback6 != null) {
                                callback6.run(Integer.valueOf(i12));
                                break;
                            }
                        } else {
                            wn4 wn4Var = wn4VarArr[i13];
                            wn4Var.h = i13 == i;
                            wn4Var.invalidate();
                            i13++;
                        }
                    }
                }
                break;
            case 22:
                ho4 ho4Var = (ho4) obj;
                int i14 = ho4Var.f;
                int i15 = ho4.l[i];
                if (i14 != i15) {
                    ho4Var.f = i15;
                    int i16 = 0;
                    while (true) {
                        go4[] go4VarArr = ho4Var.e;
                        if (i16 >= go4VarArr.length) {
                            Utilities.Callback callback7 = ho4Var.h;
                            if (callback7 != null) {
                                callback7.run(Integer.valueOf(ho4Var.f));
                                break;
                            }
                        } else {
                            go4 go4Var = go4VarArr[i16];
                            go4Var.n = i16 == i;
                            go4Var.invalidate();
                            i16++;
                        }
                    }
                }
                break;
            case 23:
                PassportActivity.n((PassportActivity) obj, i, view);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                PhotoAlbumPickerActivity.l((PhotoAlbumPickerActivity) obj, i, view);
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                PhotoPickerActivity.f(i, view, (PhotoPickerActivity) obj);
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                PopupNotificationActivity.a(i, (MessageObject) obj, view);
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                PrivateVideoPreviewDialog.c((PrivateVideoPreviewDialog) obj, i, view);
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                PrivateVideoPreviewDialogNew.c((PrivateVideoPreviewDialogNew) obj, i, view);
                break;
            default:
                ProfileActivity.X(i, view, (ProfileActivity) obj);
                break;
        }
    }

    public /* synthetic */ e7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
