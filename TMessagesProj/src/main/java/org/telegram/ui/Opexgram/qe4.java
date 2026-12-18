package org.telegram.ui.Opexgram;

import android.content.Context;
import android.view.View;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.Cells.NotificationsCheckCell;
import org.telegram.ui.Cells.TextCheckCell;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;
import org.telegram.utils.recorder.round.RoundVideoSession;
import org.telegram.utils.settings.SharedSettings;

import java.util.ArrayList;

public final class qe4 extends UniversalFragment {
    public static final int[] a = {750000, 1000000, 1200000, 2000000};

    public static void f(int i, int i2, int i3, int i4, ArrayList arrayList) {
        if ((i & i4) != 0) {
            arrayList.add(UItem.asCheck(i2, LocaleController.getString(i3)).setChecked(pe4.b(i4)));
        }
    }

    public static void g(View view, boolean z) {
        if (view instanceof TextCheckCell) {
            ((TextCheckCell) view).setChecked(z);
        } else if (view instanceof NotificationsCheckCell) {
            ((NotificationsCheckCell) view).setChecked(z);
        }
    }

    @Override
    public final View createView(Context context) {
        View createView = super.createView(context);
        this.listView.setSections();
        return createView;
    }

    @Override
    public final void fillItems(ArrayList arrayList, UniversalAdapter universalAdapter) {
        arrayList.add(UItem.asHeader(LocaleController.getString(R.string.OpexgramCameraVideoMessages)));
        arrayList.add(UItem.asButton(
                3,
                LocaleController.getString(R.string.OpexgramCameraResolution),
                String.valueOf(SharedSettings.roundVideoOutputResolution.get().getSize())
        ));
        arrayList.add(UItem.asButton(
                4,
                LocaleController.getString(R.string.OpexgramCameraFps),
                LocaleController.formatString(R.string.OpexgramCameraFpsValue, String.valueOf(SharedSettings.roundVideoFrameRate.get().getValue()))
        ));
        arrayList.add(UItem.asButton(
                2,
                LocaleController.getString(R.string.OpexgramCameraBitrate),
                LocaleController.formatString(R.string.OpexgramCameraBitrateValue, SharedSettings.roundVideoVideoBitrate.get() / 1000)
        ));
        arrayList.add(UItem.asShadow(-2, LocaleController.getString(R.string.OpexgramCameraResolutionInfo)));
        arrayList.add(UItem.asHeader(LocaleController.getString(R.string.OpexgramCameraCapture)));
        String string = LocaleController.getString(R.string.OpexgramCameraRear);
        String string2 = LocaleController.getString(R.string.OpexgramCameraRearInfo);
        pe4.c();
        arrayList.add(UItem.asButtonCheck(5, string, string2).wrapSubtext().setChecked(pe4.f));
        arrayList.add(UItem.asButtonCheck(
                12,
                LocaleController.getString(R.string.OpexgramCompactCamera),
                LocaleController.getString(R.string.OpexgramCompactCameraInfo)
        ).wrapSubtext().setChecked(uf4.i("compact_camera", false)));
        arrayList.add(UItem.asShadow(-4, null));

        int i = 0;
        for (int i2 = 1; i2 <= 31; i2 <<= 1) {
            if (gl7.a(i2)) {
                i |= i2;
            }
        }
        pe4.c();
        arrayList.add(UItem.asHeader(LocaleController.formatString(
                R.string.OpexgramCameraEnhancements,
                Integer.bitCount(pe4.e & i),
                Integer.bitCount(i)
        )));
        if (i == 0) {
            arrayList.add(UItem.asShadow(-3, LocaleController.getString(R.string.OpexgramCameraEnhancementsUnavailable)));
            return;
        }
        f(i, 7, R.string.OpexgramCameraOis, 1, arrayList);
        f(i, 8, R.string.OpexgramCameraEis, 2, arrayList);
        f(i, 9, R.string.OpexgramCameraAutofocus, 4, arrayList);
        f(i, 10, R.string.OpexgramCameraNoise, 8, arrayList);
        f(i, 11, R.string.OpexgramCameraFaces, 16, arrayList);
        arrayList.add(UItem.asShadow(-3, LocaleController.getString(R.string.OpexgramCameraEnhancementsInfo)));
    }

    @Override
    public final CharSequence getTitle() {
        return LocaleController.getString(R.string.OpexgramCameraHeader);
    }

    @Override
    public final void onClick(UItem uItem, View view, int i, float f, float f2) {
        int i2 = uItem.id;
        int i3 = 2;
        if (i2 == 3) {
            if (getContext() != null && this.listView != null && view != null) {
                RoundVideoSession.OutputResolution outputResolution = SharedSettings.roundVideoOutputResolution.get();
                ItemOptions makeOptions = kh5.b(this, this.listView, view);
                RoundVideoSession.OutputResolution[] values = {
                        RoundVideoSession.OutputResolution.P360,
                        RoundVideoSession.OutputResolution.P480
                };
                for (RoundVideoSession.OutputResolution res : values) {
                    makeOptions.addChecked(outputResolution == res, String.valueOf(res.getSize()), () -> {
                        SharedSettings.roundVideoOutputResolution.set(res);
                        if (this.listView != null && this.listView.adapter != null) {
                            this.listView.adapter.update(true);
                        }
                    });
                }
                makeOptions.show();
            }
        } else if (i2 == 4) {
            if (getContext() != null && this.listView != null && view != null) {
                RoundVideoSession.FrameRate frameRate = SharedSettings.roundVideoFrameRate.get();
                ItemOptions makeOptions = kh5.b(this, this.listView, view);
                for (RoundVideoSession.FrameRate fps : RoundVideoSession.FrameRate.values()) {
                    makeOptions.addChecked(
                            frameRate == fps,
                            LocaleController.formatString(R.string.OpexgramCameraFpsValue, String.valueOf(fps.getValue())),
                            () -> {
                                SharedSettings.roundVideoFrameRate.set(fps);
                                if (this.listView != null && this.listView.adapter != null) {
                                    this.listView.adapter.update(true);
                                }
                            }
                    );
                }
                makeOptions.show();
            }
        } else if (i2 == 2) {
            if (getContext() != null && this.listView != null && view != null) {
                int bitrate = SharedSettings.roundVideoVideoBitrate.get();
                ItemOptions makeOptions = kh5.b(this, this.listView, view);
                for (int b : a) {
                    makeOptions.addChecked(
                            bitrate == b,
                            LocaleController.formatString(R.string.OpexgramCameraBitrateValue, b / 1000),
                            () -> {
                                SharedSettings.roundVideoVideoBitrate.set(b);
                                if (this.listView != null && this.listView.adapter != null) {
                                    this.listView.adapter.update(true);
                                }
                            }
                    );
                }
                makeOptions.show();
            }
        } else if (i2 == 5) {
            pe4.c();
            pe4.f = !pe4.f;
            pe4.a().putBoolean("rear_camera", pe4.f);
            gl7.b[1] = false;
            gl7.b[0] = false;
            gl7.a[1] = null;
            gl7.a[0] = null;
            gl7.c[1] = 0;
            gl7.c[0] = 0;
            AndroidUtilities.cancelRunOnUIThread(pe4.h);
            AndroidUtilities.runOnUIThread(pe4.h, 250L);
            pe4.c();
            g(view, pe4.f);
            if (this.listView != null) {
                this.listView.adapter.update(true);
            }
        } else if (i2 == 12) {
            uf4.y("compact_camera", !uf4.i("compact_camera", false));
            uf4.e();
            g(view, uf4.i("compact_camera", false));
        } else {
            switch (i2) {
                case 7:
                    i3 = 1;
                    break;
                case 8:
                    break;
                case 9:
                    i3 = 4;
                    break;
                case 10:
                    i3 = 8;
                    break;
                case 11:
                    i3 = 16;
                    break;
                default:
                    i3 = 1;
                    break;
            }
            if (i3 != 0) {
                pe4.c();
                pe4.e = (pe4.e ^ i3) & 31;
                pe4.a().putInt("enhancements", pe4.e);
                AndroidUtilities.cancelRunOnUIThread(pe4.h);
                AndroidUtilities.runOnUIThread(pe4.h, 250L);
                g(view, pe4.b(i3));
                if (this.listView != null) {
                    this.listView.adapter.update(true);
                }
            }
        }
    }

    @Override
    public final boolean onLongClick(UItem uItem, View view, int i, float f, float f2) {
        return false;
    }
}
