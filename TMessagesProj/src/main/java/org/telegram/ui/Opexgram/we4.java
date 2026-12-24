package org.telegram.ui.Opexgram;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LiteMode;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.messenger.SharedConfig;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.INavigationLayout;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.NotificationsCheckCell;
import org.telegram.ui.Cells.TextCheckCell;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.ThanosEffect;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.utils.recorder.round.RoundVideoSession;
import org.telegram.utils.settings.SharedSettings;
import org.telegram.utils.wallpaper.drawable.MotionBackgroundDrawable;

import java.util.ArrayList;
import java.util.Locale;

public final class we4 extends UniversalFragment {

    public static final jd4 h = new jd4((byte) 2);
    public static final jd4 l = new jd4((byte) 4);

    public boolean a;
    public boolean b;
    public final int c;
    public int[] d;
    public boolean e;
    public final cm4 f;

    public we4(int i) {
        this.f = new cm4(new re4(this, (byte) 7), new re4(this, (byte) 8), new se4(this, (byte) 10));
        this.c = i;
    }

    public static UItem f(int id, int titleRes, int subtextRes, boolean checked, boolean flag) {
        UItem item = UItem.asButtonCheck(id, LocaleController.getString(titleRes), LocaleController.getString(subtextRes))
                .wrapSubtext()
                .setChecked(checked);
        return item.onBind(flag ? l : h);
    }

    public static String j(int seconds) {
        if (seconds <= 0) {
            return LocaleController.getString(R.string.OpexgramLockGraceOff);
        }
        if (seconds % 3600 == 0) {
            return LocaleController.formatPluralString("Hours", seconds / 3600);
        }
        return LocaleController.formatPluralString("Minutes", seconds / 60);
    }

    public static void k() {
        int mask = MessagesController.UPDATE_MASK_PHONE | MessagesController.UPDATE_MASK_USER_PHONE;
        for (int i = 0; i < 5; i++) {
            if (UserConfig.getInstance(i).isClientActivated()) {
                NotificationCenter.getInstance(i).postNotificationName(NotificationCenter.updateInterfaces, mask);
            }
        }
    }

    public static String l() {
        boolean empty;
        synchronized (jl4.class) {
            jl4.d();
            empty = jl4.b.isEmpty();
        }
        if (empty) {
            return LocaleController.getString(R.string.OpexgramMessageMenuDefault);
        }
        if (!jl4.e()) {
            return LocaleController.getString(R.string.OpexgramDisabled);
        }
        return String.valueOf(jl4.c());
    }

    public static void p(View view, boolean checked) {
        if (view instanceof TextCheckCell) {
            ((TextCheckCell) view).setChecked(checked);
        } else if (view instanceof NotificationsCheckCell) {
            ((NotificationsCheckCell) view).setChecked(checked);
        }
    }

    public static int t(int value) {
        return Math.round(value / 10.0f);
    }

    public static String u() {
        if (!yo4.b()) {
            return LocaleController.getString(R.string.OpexgramDisabled);
        }
        boolean isDefault;
        synchronized (yo4.class) {
            yo4.c();
            isDefault = yo4.e
                    && !yo4.f
                    && yo4.d.isEmpty()
                    && yo4.g == 100
                    && yo4.c.equals(new ArrayList<>(yo4.a.keySet()));
        }
        if (isDefault) {
            return LocaleController.getString(R.string.OpexgramMessageMenuDefault);
        }
        return LocaleController.formatString(R.string.OpexgramMessageMenuVisible, yo4.n(), yo4.a.size());
    }

    public static int v(int category) {
        if (category == 3) {
            return R.string.OpexgramCategoryChats;
        }
        if (category == 4) {
            return R.string.OpexgramCategoryMedia;
        }
        if (category == 5) {
            return R.string.OpexgramCategoryGeneral;
        }
        if (category == 6) {
            return R.string.OpexgramCategoryAi;
        }
        if (category == 7) {
            return R.string.OpexgramOther;
        }
        return R.string.OpexgramCategoryAppearance;
    }

    public static UItem w(int id, int titleRes, int subtextRes, boolean checked) {
        return x(id, subtextRes, LocaleController.getString(titleRes), checked);
    }

    public static UItem x(int id, int subtextRes, CharSequence title, boolean checked) {
        return UItem.asButtonCheck(id, title, LocaleController.getString(subtextRes))
                .wrapSubtext()
                .setChecked(checked)
                .onBind(h);
    }

    public static UItem y(int id, int titleRes, boolean checked) {
        return UItem.asCheck(id, LocaleController.getString(titleRes)).setChecked(checked);
    }

    @Override
    public View createView(Context context) {
        View view = super.createView(context);
        this.listView.setSections();
        return view;
    }

    @Override
    public void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        int cat = this.c;
        if (cat == 3) {
            g(items);
            return;
        }
        if (cat == 4) {
            x93.s(R.string.OpexgramPlaybackHeader, items);
            String playerTitle = LocaleController.getString(R.string.OpexgramPlayerHeader);
            String playerValue;
            if (!SharedConfig.md3Player) {
                playerValue = LocaleController.getString(R.string.OpexgramScrubberStyleDefault);
            } else {
                String matStyle = LocaleController.getString(R.string.OpexgramStyleMaterial);
                int scrubber = SharedConfig.md3PlayerScrubber;
                if (scrubber < 0 || scrubber >= 4) {
                    scrubber = 1;
                }
                int[] values = sm4.l;
                int[] names = sm4.n;
                int nameRes = names[0];
                for (int i = 0; i < 4; i++) {
                    if (values[i] == scrubber) {
                        nameRes = names[i];
                        break;
                    }
                }
                playerValue = LocaleController.formatString(R.string.OpexgramValuePair, matStyle, LocaleController.getString(nameRes));
            }
            items.add(UItem.asButton(116, playerTitle, playerValue));

            String autoplayTitle = LocaleController.getString(R.string.OpexgramAutoplayInRow);
            String[] autoplayChips = new String[]{
                    LocaleController.getString(R.string.OpexgramAutoplayChipVoice),
                    LocaleController.getString(R.string.OpexgramAutoplayChipRound),
                    LocaleController.getString(R.string.OpexgramAutoplayChipMusic)
            };
            int autoplayMask = (uf4.i("autoplay_voice", true) ? 1 : 0)
                    | (uf4.i("autoplay_round", true) ? 2 : 0)
                    | (uf4.i("autoplay_music", true) ? 4 : 0);
            UItem autoplayItem = UItem.ofFactory(ii4.class);
            autoplayItem.id = 118;
            autoplayItem.texts = autoplayChips;
            autoplayItem.object = null;
            autoplayItem.intValue = autoplayMask;
            autoplayItem.checked = true;
            autoplayItem.intCallback = new jd4(this, (byte) 9);
            autoplayItem.text = autoplayTitle;
            items.add(autoplayItem);

            x93.r(R.string.OpexgramAutoplayInfo, -15, items);

            items.add(UItem.asHeader(dp4.b(LocaleController.getString(R.string.OpexgramMediaGlow))));
            fj4.b();
            items.add(y(18, R.string.OpexgramMediaGlowPhotos, fj4.h));
            fj4.b();
            items.add(y(154, R.string.OpexgramMediaGlowVideos, fj4.i));
            fj4.b();
            boolean glowPhotos = fj4.h;
            fj4.b();
            if (glowPhotos || fj4.i) {
                fj4.b();
                int level = fj4.j;
                int levelRes;
                if (level == 0) {
                    levelRes = R.string.OpexgramMediaGlowLevelLow;
                } else if (level == 2) {
                    levelRes = R.string.OpexgramMediaGlowLevelHigh;
                } else {
                    levelRes = R.string.OpexgramMediaGlowLevelMedium;
                }
                items.add(UItem.asButton(155, LocaleController.getString(R.string.OpexgramMediaGlowLevel), LocaleController.getString(levelRes)));
            }
            x93.r(R.string.OpexgramMediaGlowInfo, -39, items);

            String loaderTitle = LocaleController.getString(R.string.OpexgramMediaLoaderHeader);
            String loaderValue = LocaleController.getString(SharedConfig.md3MediaLoader ? R.string.OpexgramStyleMaterial : R.string.OpexgramScrubberStyleDefault);
            items.add(UItem.asSettingsCell(117, R.drawable.msg_download, loaderTitle, loaderValue));

            String cameraTitle = LocaleController.getString(R.string.OpexgramCameraHeader);
            String cameraValue = ((RoundVideoSession.OutputResolution) SharedSettings.roundVideoOutputResolution.get()).getSize() + "p";
            items.add(UItem.asSettingsCell(121, R.drawable.msg_camera, cameraTitle, cameraValue));
            items.add(UItem.asShadow(-11, null));
            return;
        }
        if (cat == 5) {
            h(items);
            return;
        }
        if (cat == 6) {
            boolean aiConfigured = p74.k();
            x93.s(R.string.OpexgramAiConnection, items);
            String providerTitle = LocaleController.getString(R.string.OpexgramAiProvider);
            String providerValue;
            if (!p74.k()) {
                providerValue = LocaleController.getString(R.string.OpexgramAiNotConfigured);
            } else {
                providerValue = LocaleController.getString(p74.o() == 1 ? R.string.OpexgramAiProviderGemini : R.string.OpexgramAiProviderOpenAi);
            }
            items.add(UItem.asSettingsCell(81, providerTitle, providerValue).onBind(new a7((byte) 2, this, aiConfigured)));

            if (aiConfigured) {
                String modelTitle = LocaleController.getString(R.string.OpexgramAiModel);
                String modelValue = p74.l();
                if (modelValue != null && modelValue.length() > 24) {
                    modelValue = modelValue.substring(0, 23).concat("…");
                }
                items.add(UItem.asSettingsCell(134, modelTitle, modelValue));

                String testTitle = LocaleController.getString(R.string.OpexgramAiTest);
                String testValue = null;
                if (this.a) {
                    testValue = LocaleController.getString(R.string.OpexgramAiTesting);
                } else if (!TextUtils.isEmpty(p74.x("test_error" + p74.y(p74.o()), ""))) {
                    testValue = LocaleController.getString(R.string.OpexgramAiTestError);
                } else if (p74.z()) {
                    int ms = 0;
                    try {
                        ms = p74.n().getInt("test_ms" + p74.y(p74.o()), 0);
                    } catch (Throwable ignored) {
                    }
                    testValue = LocaleController.formatString(R.string.OpexgramAiTestSeconds, String.format(Locale.getDefault(), "%.1f", ms / 1000.0f));
                }
                items.add(UItem.asSettingsCell(135, testTitle, testValue).onBind(new re4(this, (byte) 1)));
            }
            items.add(UItem.asShadow(-30, aiConfigured ? null : LocaleController.getString(R.string.OpexgramAiHeroNeedsKey)));

            x93.s(R.string.OpexgramAiFeatures, items);
            items.add(f(90, R.string.OpexgramAiAsk, R.string.OpexgramAiAskInfo, aiConfigured && p74.h("ask"), false));
            items.add(f(85, R.string.OpexgramAiSummarySettings, R.string.OpexgramAiSummaryInfo, aiConfigured && p74.K(), true));
            boolean voiceEnabled = (aiConfigured || p74.F()) && p74.L();
            items.add(f(86, R.string.OpexgramAiVoiceSettings, R.string.OpexgramAiVoiceTranscriptInfo, voiceEnabled, true));
            items.add(f(87, R.string.OpexgramAiFactCheckSettings, R.string.OpexgramAiFactCheckSettingsInfo, aiConfigured && p74.g(), true));
            items.add(f(88, R.string.OpexgramAiImageSettings, R.string.OpexgramAiImageSettingsInfo, aiConfigured && p74.h("image_ask"), false));
            items.add(f(89, R.string.OpexgramAiSearchSettings, R.string.OpexgramAiSearchSettingsInfo, aiConfigured && p74.h("chat_search"), false));
            x93.r(R.string.OpexgramAiFeaturesInfo, -31, items);

            x93.s(R.string.OpexgramAiFx, items);
            boolean fxEnabled = aiConfigured && p74.h("fx");
            items.add(w(113, R.string.OpexgramAiFxToggle, R.string.OpexgramAiFxInfo, fxEnabled));
            if (fxEnabled) {
                int glow = p74.i();
                int glowRes;
                if (glow == 0) {
                    glowRes = R.string.OpexgramAiFxGlowRing;
                } else if (glow == 2) {
                    glowRes = R.string.OpexgramAiFxGlowAurora;
                } else {
                    glowRes = R.string.OpexgramAiFxGlowComet;
                }
                items.add(UItem.asButton(119, LocaleController.getString(R.string.OpexgramAiFxGlow), LocaleController.getString(glowRes)));

                int fxColors = 0;
                try {
                    fxColors = p74.n().getInt("fx_colors", 0);
                } catch (Throwable ignored) {
                }
                items.add(UItem.asButton(145, dp4.b(LocaleController.getString(R.string.OpexgramAiFxColors)), LocaleController.getString(fxColors == 1 ? R.string.OpexgramIconColorsSourceMonet : R.string.OpexgramAiFxColorsRainbow)));
            }
            items.add(UItem.asShadow(-33, null));
            return;
        }
        if (cat == 7) {
            x93.s(R.string.OpexgramUpdatesHeader, items);
            vp4.a();
            items.add(y(100, R.string.OpexgramUpdatesAuto, vp4.c));
            items.add(UItem.asButton(101, LocaleController.getString(R.string.OpexgramUpdatesCheckNow)));
            items.add(UItem.asShadow(-34, null));

            x93.s(R.string.OpexgramBackup, items);
            items.add(UItem.asButton(136, R.drawable.msg_shareout, LocaleController.getString(R.string.OpexgramBackupExport)));
            items.add(UItem.asButton(137, R.drawable.msg_download, LocaleController.getString(R.string.OpexgramBackupImport)));
            x93.r(R.string.OpexgramBackupInfo, -36, items);

            x93.s(R.string.OpexgramCommunityHeader, items);
            rf4.a();
            items.add(w(102, R.string.OpexgramCommunityInvite, R.string.OpexgramCommunityInviteInfo, !rf4.f));
            items.add(UItem.asButton(103, LocaleController.getString(R.string.OpexgramCredits)));
            items.add(UItem.asShadow(-35, null));

            items.add(UItem.asButton(138, R.drawable.msg_reset, LocaleController.getString(R.string.OpexgramResetAll)).red());
            items.add(UItem.asShadow(-38, null));
            return;
        }

        // Category 1 (Appearance, default)
        x93.s(R.string.OpexgramMaterialDesign3, items);
        int md3Flags = (SharedConfig.md3ProfileTabs ? 1 : 0)
                | (SharedConfig.md3ChatList ? 2 : 0)
                | (SharedConfig.md3Sections ? 4 : 0)
                | (SharedConfig.md3Controls ? 8 : 0)
                | (SharedConfig.md3Menus ? 16 : 0);
        if (uf4.r() == 1) {
            md3Flags |= 0x10000;
        }
        if (g73.c()) {
            md3Flags |= 32;
        }
        w94.b();
        if (w94.d) {
            md3Flags |= 64;
        }
        md3Flags |= (g73.g() << 8);
        UItem md3Preview = UItem.ofFactory(pi4.class);
        md3Preview.id = 129;
        md3Preview.intValue = md3Flags;
        items.add(md3Preview);

        w94.b();
        items.add(w(150, R.string.OpexgramMaterialAppBar, R.string.OpexgramMaterialAppBarInfo, w94.d));
        w94.b();
        if (w94.d && Build.VERSION.SDK_INT >= 31) {
            CharSequence appBarBgTitle = dp4.b(LocaleController.getString(R.string.OpexgramAppBarBackground));
            String[] appBarBgOptions = new String[]{
                    LocaleController.getString(R.string.OpexgramAppBarTone),
                    LocaleController.getString(R.string.OpexgramAppBarBlur)
            };
            w94.b();
            int appBarBgVal = (w94.e == 1 && Build.VERSION.SDK_INT >= 31) ? 1 : 0;
            items.add(ii4.a(151, appBarBgTitle, appBarBgOptions, appBarBgVal, new re4(this, (byte) 2)));
        }

        items.add(w(3, R.string.OpexgramMaterialContainers, R.string.OpexgramMaterialContainersInfo, SharedConfig.md3Sections));
        if (SharedConfig.md3Sections) {
            int gap = of4.h(3, 1, 7, -0x7f6a78721628L);
            items.add(bo4.a(75, LocaleController.getString(R.string.OpexgramSectionGap), 1, 7, 1, gap, gap != 3, new m7((byte) 14), new re4(this, (byte) 4), new se4(this, (byte) 3)));
        }

        items.add(w(4, R.string.OpexgramMaterialControls, R.string.OpexgramMaterialControlsInfo, SharedConfig.md3Controls));
        if (SharedConfig.md3Controls) {
            String slidersTitle = LocaleController.getString(R.string.OpexgramSliders);
            int sliderStyle = uf4.M();
            int[] sliderVals = ho4.l;
            int[] sliderNames = ho4.n;
            int sliderNameRes = sliderNames[0];
            for (int i = 0; i < 2; i++) {
                if (sliderVals[i] == sliderStyle) {
                    sliderNameRes = sliderNames[i];
                    break;
                }
            }
            String sliderValue = LocaleController.getString(sliderNameRes);
            if (uf4.K()) {
                sliderValue = LocaleController.formatString(R.string.OpexgramValuePair, sliderValue, LocaleController.getString(R.string.OpexgramPresetCustom));
            }
            items.add(UItem.asButton(79, slidersTitle, sliderValue));
        }

        items.add(w(35, R.string.OpexgramMaterialChatList, R.string.OpexgramMaterialChatListInfo, SharedConfig.md3ChatList));
        items.add(w(25, R.string.OpexgramMaterialProfileTabs, R.string.OpexgramMaterialProfileTabsInfo, SharedConfig.md3ProfileTabs));

        String menuStyleTitle = LocaleController.getString(R.string.OpexgramMenuStyle);
        int menuStyle = SharedConfig.md3Menus ? uf4.r() : -1;
        int menuStyleRes;
        if (menuStyle == -1) {
            menuStyleRes = R.string.OpexgramFoldersStyleTelegram;
        } else if (menuStyle == 1) {
            menuStyleRes = R.string.OpexgramMenuStyleSegments;
        } else {
            menuStyleRes = R.string.OpexgramMenuStyleGroups;
        }
        items.add(UItem.asButton(131, menuStyleTitle, LocaleController.getString(menuStyleRes)));

        items.add(UItem.asCheck(142, dp4.b(LocaleController.getString(R.string.OpexgramMaterialSearch))).setChecked(uf4.q()));

        if (Build.VERSION.SDK_INT >= 34) {
            boolean predBack = uf4.i("predictive_back", true);
            items.add(UItem.asCheck(143, dp4.b(LocaleController.getString(R.string.OpexgramPredictiveBack))).setChecked(predBack));
            if (predBack) {
                String[] motionOpts = new String[]{
                        LocaleController.getString(R.string.OpexgramFolderSwipeSpringStandard),
                        LocaleController.getString(R.string.OpexgramFolderSwipeSpringExpressive)
                };
                int motionVal = of4.h(1, 0, 1, -0x834a78721628L);
                items.add(ii4.a(144, LocaleController.getString(R.string.OpexgramPredictiveBackMotion), motionOpts, motionVal, new jd4((byte) 7)));
            }
        }

        pm4.b();
        items.add(x(148, R.string.OpexgramScrollEdgeScaleInfo, dp4.b(LocaleController.getString(R.string.OpexgramScrollEdgeScale)), pm4.d));
        pm4.b();
        if (pm4.d && Build.VERSION.SDK_INT >= 33) {
            String[] edgeOpts = new String[]{
                    LocaleController.getString(R.string.OpexgramScrollEdgeShrink),
                    LocaleController.getString(R.string.OpexgramScrollEdgeDrum)
            };
            pm4.b();
            int edgeVal = (pm4.e == 1 && Build.VERSION.SDK_INT >= 33) ? 1 : 0;
            items.add(ii4.a(149, LocaleController.getString(R.string.OpexgramSliderStyle), edgeOpts, edgeVal, new jd4((byte) 8)));
        }

        if (Build.VERSION.SDK_INT >= 26) {
            sg4.b();
            og4 font = og4.b(sg4.b);
            String fontName = font == null ? LocaleController.getString(R.string.OpexgramFontSystem) : font.b;
            items.add(UItem.asButton(141, dp4.b(LocaleController.getString(R.string.OpexgramFont)), fontName));
        }

        items.add(UItem.asShadow(4, null));

        x93.s(R.string.OpexgramShapeHeader, items);
        ga4.a();
        long roundingHash = xl4.c.get() * 31L + ga4.i;
        UItem roundingItem = UItem.ofFactory(bm4.class);
        roundingItem.id = 8;
        roundingItem.text = LocaleController.getString(R.string.OpexgramRounding);
        roundingItem.iconResId = R.drawable.media_crop;
        roundingItem.longValue = roundingHash;
        roundingItem.object = this.f;
        roundingItem.clickCallback = new te4(this, (byte) 0);
        items.add(roundingItem);

        ga4.a();
        String avatarShapeVal;
        int avatarShapeInt;
        if (!ga4.f) {
            avatarShapeVal = LocaleController.getString(R.string.OpexgramDisabled);
            avatarShapeInt = 0;
        } else {
            int first = ga4.g(0);
            boolean mixed = false;
            for (int i = 0; i < 5; i++) {
                if (ga4.g(i) != first) {
                    mixed = true;
                    break;
                }
            }
            if (mixed) {
                avatarShapeVal = LocaleController.getString(R.string.OpexgramAvatarShapeMixed);
                avatarShapeInt = -1;
            } else {
                avatarShapeVal = LocaleController.getString(ca4.i(first));
                avatarShapeInt = first;
            }
        }
        ga4.a();
        UItem avatarShapeItem = UItem.ofFactory(xn4.class);
        avatarShapeItem.id = 23;
        avatarShapeItem.text = LocaleController.getString(R.string.OpexgramAvatarShape);
        avatarShapeItem.iconResId = R.drawable.msg_openprofile;
        avatarShapeItem.textValue = avatarShapeVal;
        avatarShapeItem.intValue = avatarShapeInt;
        avatarShapeItem.longValue = ga4.i;
        avatarShapeItem.intCallback = new re4(this, (byte) 5);
        avatarShapeItem.clickCallback = new te4(this, (byte) 1);
        items.add(avatarShapeItem);

        items.add(y(48, R.string.OpexgramBubbleTails, uf4.a()));
        items.add(UItem.asShadow(-2, null));

        x93.s(R.string.OpexgramGlassHeader, items);
        items.add(y(9, R.string.OpexgramPopupGlass, SharedConfig.popupGlass));
        gh4.a();
        items.add(UItem.asCheck(156, dp4.b(LocaleController.getString(R.string.OpexgramGlassHighlights))).setChecked(gh4.d));
        hh4.a();
        items.add(y(38, R.string.OpexgramGlassMessages, hh4.c));
        hh4.a();
        if (hh4.c) {
            hh4.a();
            int transp = hh4.d;
            items.add(bo4.a(39, LocaleController.getString(R.string.OpexgramGlassMessagesTransparency), 10, 100, 1, transp, transp != 55, new m7((byte) 16), new jd4((byte) 3), new se4(this, (byte) 1)));
            hh4.a();
            items.add(y(40, R.string.OpexgramGlassMessagesBorder, hh4.e));
        }
        if (Build.VERSION.SDK_INT >= 31) {
            items.add(y(91, R.string.OpexgramChatEdgeBlur, uf4.i("chat_edge_blur", false)));
        }
        x93.r(R.string.OpexgramGlassMessagesInfo, -9, items);

        x93.s(R.string.OpexgramScreensHeader, items);
        String[] mainTabsStyles = new String[]{
                LocaleController.getString(R.string.OpexgramMainTabsStyleGlass),
                LocaleController.getString(R.string.OpexgramMainTabsStyleBar),
                LocaleController.getString(R.string.OpexgramMainTabsStyleFloating)
        };
        items.add(UItem.asSettingsCell(33, R.drawable.menu_add_tab_24, LocaleController.getString(R.string.OpexgramMainTabs), mainTabsStyles[g73.g()]));

        ff4.b();
        boolean chatsHeaderDefault = TextUtils.isEmpty(ff4.c) && !ff4.d && !ff4.g && ff4.e == 1 && ff4.f == 1;
        String chatsHeaderVal = chatsHeaderDefault
                ? ApplicationLoader.applicationContext.getResources().getString(R.string.AppName)
                : LocaleController.getString(R.string.OpexgramChatsHeaderCustomized);
        items.add(UItem.asSettingsCell(37, R.drawable.msg_jobtitle, LocaleController.getString(R.string.OpexgramChatsHeader), chatsHeaderVal));

        int totalMenu = un4Size();
        int hiddenMenu = un4HiddenCount();
        String settingsMenuVal = sn4.i();
        if (hiddenMenu > 0) {
            settingsMenuVal = String.format("%s, %s", settingsMenuVal, String.format(LocaleController.getString(R.string.OpexgramSettingsMenuHiddenValue), hiddenMenu));
        }
        items.add(UItem.asSettingsCell(58, R.drawable.msg_settings, LocaleController.getString(R.string.OpexgramSettingsMenu), settingsMenuVal));
        items.add(UItem.asShadow(-6, null));

        x93.s(R.string.OpexgramFolders, items);
        UItem foldersPreview = UItem.ofFactory(kg4.class);
        foldersPreview.id = 6;
        foldersPreview.intValue = SharedConfig.foldersStyle;
        foldersPreview.intCallback = new re4(this, (byte) 3);
        items.add(foldersPreview);

        UItem folderTabsPreview = UItem.ofFactory(ig4.class);
        folderTabsPreview.id = 47;
        folderTabsPreview.intValue = (uf4.h() << 3) + SharedConfig.foldersStyle;
        items.add(folderTabsPreview);

        int folderTabStyle = uf4.h();
        int folderTabStyleRes;
        if (folderTabStyle == 0) {
            folderTabStyleRes = R.string.OpexgramFolderTabsText;
        } else if (folderTabStyle == 1) {
            folderTabStyleRes = R.string.OpexgramFolderTabsIcon;
        } else {
            folderTabStyleRes = R.string.OpexgramFolderTabsIconAndText;
        }
        items.add(UItem.asButton(41, LocaleController.getString(R.string.OpexgramFolderTabsStyle), LocaleController.getString(folderTabStyleRes)));
        items.add(y(49, R.string.OpexgramFolderCounters, uf4.i("folder_counters", true)));
        items.add(y(78, R.string.OpexgramHideAllChatsFolder, uf4.i("hide_all_chats_folder", false)));
        items.add(y(34, R.string.OpexgramRememberLastFolder, uf4.i("remember_last_folder", true)));
        items.add(x(124, R.string.OpexgramFolderSwipeInfo, dp4.b(LocaleController.getString(R.string.OpexgramFolderSwipe)), uf4.f()));
        if (uf4.f()) {
            int shrink = uf4.Q(uf4.j(8, "folder_swipe_shrink"));
            items.add(bo4.a(125, LocaleController.getString(R.string.OpexgramFolderSwipeShrink), 2, 20, 2, shrink, shrink != 8, new m7((byte) 13), new jd4((byte) 5), new se4(this, (byte) 2)));
            String[] springOpts = new String[]{
                    LocaleController.getString(R.string.OpexgramOff),
                    LocaleController.getString(R.string.OpexgramFolderSwipeSpringStandard),
                    LocaleController.getString(R.string.OpexgramFolderSwipeSpringExpressive)
            };
            items.add(ii4.a(126, LocaleController.getString(R.string.OpexgramFolderSwipeSpring), springOpts, uf4.g(), new jd4((byte) 6)));
        }
        x93.r(R.string.OpexgramFolderTabsStyleInfo, -5, items);
    }

    private static int un4Size() {
        return un4.a.size();
    }

    private static int un4HiddenCount() {
        int total = un4.a.size();
        int visible;
        synchronized (un4.class) {
            un4.b();
            visible = total - un4.e.size();
        }
        return total - visible;
    }

    public final void g(ArrayList<UItem> items) {
        String msgMenuTitle = LocaleController.getString(R.string.OpexgramMessageMenu);
        String msgMenuVal;
        if (uj4.e()) {
            msgMenuVal = LocaleController.getString(R.string.OpexgramMessageMenuDefault);
        } else {
            int visible;
            int total;
            synchronized (uj4.class) {
                uj4.b();
                total = uj4.a.size();
                visible = total - uj4.d.size();
            }
            if (visible == total) {
                msgMenuVal = LocaleController.getString(R.string.OpexgramMessageMenuReordered);
            } else {
                msgMenuVal = LocaleController.formatString(R.string.OpexgramMessageMenuVisible, visible, total);
            }
        }
        items.add(UItem.asSettingsCell(19, R.drawable.msg_list, msgMenuTitle, msgMenuVal));

        items.add(UItem.asSettingsCell(29, R.drawable.msg_reactions2, LocaleController.getString(R.string.OpexgramQuickReactions), l()));

        CharSequence textAnimTitle = dp4.b(LocaleController.getString(R.string.OpexgramTextAnimation));
        String textAnimVal = LocaleController.getString(fp4.d("enabled") ? R.string.OpexgramEnabled : R.string.OpexgramDisabled);
        items.add(UItem.asSettingsCell(146, R.drawable.opexgram_text_animation, textAnimTitle, textAnimVal));

        String deleteEffTitle = LocaleController.getString(R.string.OpexgramDeleteEffect);
        String deleteEffVal;
        if (ThanosEffect.supports() && LiteMode.isEnabled(0x10000)) {
            int effect = of4.h(0, 0, 3, -0x829e78721628L);
            if (!zf4.c(effect)) {
                effect = 0;
            }
            deleteEffVal = LocaleController.getString(zf4.b[effect]);
        } else {
            deleteEffVal = LocaleController.getString(R.string.OpexgramDisabled);
        }
        items.add(UItem.asSettingsCell(112, R.drawable.msg_delete, deleteEffTitle, deleteEffVal));

        CharSequence quotesTitle = dp4.b(LocaleController.getString(R.string.OpexgramQuotes));
        ql4.c();
        String quotesVal = LocaleController.getString(rl4.a[ql4.e]);
        items.add(UItem.asSettingsCell(152, R.drawable.msg_screencast, quotesTitle, quotesVal));
        items.add(UItem.asShadow(-8, null));

        x93.s(R.string.OpexgramMediaSize, items);
        UItem mediaSizePreview = UItem.ofFactory(nj4.class);
        mediaSizePreview.id = 46;
        mediaSizePreview.intValue = uf4.S() * 1000 + uf4.m();
        items.add(mediaSizePreview);

        int stickerSize = uf4.S();
        items.add(bo4.a(44, LocaleController.getString(R.string.OpexgramStickerSize), t(50), t(150), 1, t(stickerSize), stickerSize != 100, new m7((byte) 15), new re4(this, (byte) 9), new se4(this, (byte) 15)));

        int gifSize = uf4.m();
        items.add(bo4.a(45, LocaleController.getString(R.string.OpexgramGifSize), t(50), t(130), 1, t(gifSize), gifSize != 100, new m7((byte) 15), new re4(this, (byte) 10), new se4(this, (byte) 15)));
        x93.r(R.string.OpexgramMediaSizeInfo, -12, items);

        x93.s(R.string.OpexgramChatLookHeader, items);
        ef4.a();
        items.add(w(133, R.string.OpexgramChatHeaderExpressive, R.string.OpexgramChatHeaderExpressiveInfo, ef4.c));
        items.add(x(147, R.string.OpexgramSlowmodeQueueInfo, dp4.b(LocaleController.getString(R.string.OpexgramSlowmodeQueue)), uf4.P()));

        UItem chatBoxPreview = UItem.ofFactory(ye4.class);
        chatBoxPreview.id = 77;
        chatBoxPreview.intValue = xe4.i();
        items.add(chatBoxPreview);

        UItem chatBoxPicker = UItem.ofFactory(af4.class);
        chatBoxPicker.id = 76;
        chatBoxPicker.intValue = xe4.i();
        chatBoxPicker.intCallback = new re4(this, (byte) 11);
        items.add(chatBoxPicker);

        xe4.d();
        if (xe4.c) {
            if (!xe4.a()) {
                xe4.d();
                items.add(y(71, R.string.OpexgramChatBoxAnimations, xe4.e));
                xe4.d();
                if (xe4.e) {
                    xe4.d();
                    int motionRes = xe4.f == 1 ? R.string.OpexgramChatBoxMotionStandard : R.string.OpexgramChatBoxMotionExpressive;
                    items.add(UItem.asButton(72, LocaleController.getString(R.string.OpexgramChatBoxMotion), LocaleController.getString(motionRes)));
                }
            }
            xe4.d();
            int contrast = xe4.g;
            items.add(bo4.a(73, LocaleController.getString(R.string.OpexgramChatBoxContrast), 5, 100, 1, contrast, contrast != 40, new m7((byte) 12), new re4(this, (byte) 0), new se4(this, (byte) 0)));
        }
        x93.r(R.string.OpexgramChatBoxInfo, -16, items);

        x93.s(R.string.OpexgramGestures, items);
        items.add(y(43, R.string.OpexgramSwipeHidesKeyboard, uf4.i("swipe_hide_keyboard", false)));
        items.add(UItem.asButton(56, dp4.b(LocaleController.getString(R.string.OpexgramSwipeActions)), u()));

        ag4 outAction = (ag4) bg4.b.get(bg4.a(true));
        String outVal = outAction == null ? "" : LocaleController.getString(outAction.b);
        items.add(UItem.asButton(30, LocaleController.getString(R.string.OpexgramDoubleTapOutgoing), outVal));

        ag4 inAction = (ag4) bg4.b.get(bg4.a(false));
        String inVal = inAction == null ? "" : LocaleController.getString(inAction.b);
        items.add(UItem.asButton(31, LocaleController.getString(R.string.OpexgramDoubleTapIncoming), inVal));

        items.add(w(114, R.string.OpexgramChatPageUpButton, R.string.OpexgramChatPageUpButtonInfo, uf4.i("chat_page_up_button", true)));
        items.add(UItem.asShadow(-11, null));

        x93.s(R.string.OpexgramSelectionHeader, items);
        items.add(w(99, R.string.OpexgramSelectionNoLimit, R.string.OpexgramSelectionNoLimitInfo, uf4.i("selection_no_limit", false)));
        items.add(y(104, R.string.OpexgramSelectionFast, uf4.d()));
        if (uf4.d()) {
            int speed = of4.h(4, 2, 8, -0x851078721628L);
            items.add(bo4.a(153, LocaleController.getString(R.string.OpexgramSelectionSpeed), 2, 8, 1, speed, speed != 4, new m7((byte) 17), new jd4((byte) 10), new se4(this, (byte) 14)));
        }
        items.add(UItem.asShadow(-33, null));

        x93.s(R.string.OpexgramChatDetailsHeader, items);
        items.add(y(42, R.string.OpexgramWeekdayInDate, uf4.i("weekday_in_date", false)));
        items.add(y(50, R.string.OpexgramTimeSeconds, uf4.i("time_seconds", false)));
        items.add(y(60, R.string.OpexgramForwardTime, uf4.i("forward_time", true)));
        items.add(y(105, R.string.OpexgramPollResultsPreview, uf4.i("poll_results_preview", true)));
        items.add(y(106, R.string.OpexgramStickerPackOwner, uf4.i("sticker_pack_owner", true)));
        items.add(y(107, R.string.OpexgramForwardsCounter, uf4.i("forwards_counter", true)));
        items.add(UItem.asShadow(-10, null));
    }

    @Override
    public CharSequence getTitle() {
        return LocaleController.getString(v(this.c));
    }

    public final void h(ArrayList<UItem> items) {
        x93.s(R.string.OpexgramProfileHeader, items);
        items.add(y(10, R.string.OpexgramHideAccountPhone, uf4.i("hide_account_phone", false)));
        items.add(y(26, R.string.OpexgramShowPeerId, uf4.F()));
        items.add(y(108, R.string.OpexgramJoinDate, uf4.i("join_date", true)));
        items.add(w(22, R.string.OpexgramProfileNameSwitch, R.string.OpexgramProfileNameSwitchInfo, uf4.i("profile_name_switch", true)));

        if (lb4.j()) {
            String badgeTitle = LocaleController.getString(R.string.OpexgramBadge);
            String badgeVal = lb4.o() == 0 ? LocaleController.getString(R.string.OpexgramBadgeNone) : null;
            items.add(UItem.asButton(24, badgeTitle, badgeVal));
        }
        items.add(UItem.asShadow(-1, null));

        x93.s(R.string.OpexgramStoriesAndArchive, items);
        to4.a();
        items.add(y(109, R.string.OpexgramStoriesHideList, to4.c));
        to4.a();
        items.add(y(110, R.string.OpexgramStoriesHideProfile, to4.d));
        to4.a();
        items.add(y(111, R.string.OpexgramStoriesHidePosting, to4.e));
        items.add(w(32, R.string.OpexgramOpenArchiveOnPull, R.string.OpexgramOpenArchiveOnPullInfo, uf4.i("open_archive_on_pull", true)));
        items.add(UItem.asShadow(-2, null));

        x93.s(R.string.OpexgramCategoryGifts, items);
        items.add(w(7, R.string.OpexgramBulkGifts, R.string.OpexgramBulkGiftsInfo, uf4.i("bulk_gifts", false)));
        items.add(w(14, R.string.OpexgramScheduledGifts, R.string.OpexgramScheduledGiftsSettingInfo, uf4.x()));
        if (uf4.x()) {
            int count = om4.d(this.currentAccount).c.size();
            if (count > 0) {
                items.add(UItem.asButton(17, LocaleController.getString(R.string.OpexgramScheduledGiftsTitle), String.valueOf(count)));
            }
        }
        items.add(UItem.asShadow(-3, null));

        boolean lockEnabled = zh4.a();
        x93.s(R.string.OpexgramLockHeader, items);
        items.add(UItem.asButton(162, LocaleController.getString(R.string.Passcode), LocaleController.getString(lockEnabled ? R.string.OpexgramEnabled : R.string.OpexgramDisabled)));
        boolean lockArchive = false;
        if (lockEnabled) {
            ai4.b();
            lockArchive = ai4.d;
        }
        items.add(y(51, R.string.OpexgramLockArchive, lockArchive));
        boolean lockSecret = false;
        if (lockEnabled) {
            ai4.b();
            lockSecret = ai4.e;
        }
        items.add(y(52, R.string.OpexgramLockSecret, lockSecret));
        boolean lockSaved = false;
        if (lockEnabled) {
            ai4.b();
            lockSaved = ai4.f;
        }
        items.add(y(53, R.string.OpexgramLockSaved, lockSaved));
        boolean lockDelete = false;
        if (lockEnabled) {
            ai4.b();
            lockDelete = ai4.g;
        }
        items.add(y(54, R.string.OpexgramLockDelete, lockDelete));

        ai4.b();
        items.add(UItem.asButton(123, LocaleController.getString(R.string.OpexgramLockGrace), j(ai4.h)));

        ai4.b();
        int lockedCount;
        synchronized (ai4.i) {
            lockedCount = ai4.i.size();
        }
        if (lockedCount > 0) {
            items.add(UItem.asButton(55, LocaleController.getString(R.string.OpexgramLockClearChats), String.valueOf(lockedCount)));
        }
        x93.r(R.string.OpexgramLockInfo, -14, items);

        x93.s(R.string.OpexgramHaptics, items);
        String[] hapticsOpts = new String[]{
                LocaleController.getString(R.string.OpexgramHapticsLevelOff),
                LocaleController.getString(R.string.OpexgramHapticsLevelSoft),
                LocaleController.getString(R.string.OpexgramHapticsLevelNormal),
                LocaleController.getString(R.string.OpexgramHapticsLevelStrong)
        };
        nh4.d();
        int hapticsLevel;
        if (!nh4.h) {
            hapticsLevel = 0;
        } else {
            int strength = nh4.i;
            if (strength < 75) {
                hapticsLevel = 1;
            } else if (strength < 135) {
                hapticsLevel = 2;
            } else {
                hapticsLevel = 3;
            }
        }
        UItem hapticsItem = UItem.ofFactory(ji4.class);
        hapticsItem.id = 130;
        hapticsItem.texts = hapticsOpts;
        hapticsItem.object = null;
        hapticsItem.intValue = hapticsLevel;
        hapticsItem.checked = false;
        hapticsItem.intCallback = new re4(this, (byte) 6);
        items.add(hapticsItem);

        String hapticsTuneTitle = LocaleController.getString(R.string.OpexgramHapticsTune);
        nh4.d();
        String hapticsTuneVal;
        if (!nh4.h) {
            hapticsTuneVal = LocaleController.getString(R.string.OpexgramDisabled);
        } else {
            nh4.d();
            int activeCount = 0;
            for (Object value : nh4.b.values()) {
                lh4 effect = (lh4) value;
                int idx = effect.f;
                if (nh4.j[idx] && !nh4.k[idx].a()) {
                    activeCount++;
                }
            }
            hapticsTuneVal = LocaleController.formatString(R.string.OpexgramHapticsActive, activeCount, nh4.b.size());
        }
        items.add(UItem.asButton(94, hapticsTuneTitle, hapticsTuneVal));
        items.add(UItem.asShadow(-10, null));

        items.add(UItem.asButton(98, R.drawable.msg_chats_remove, LocaleController.getString(R.string.OpexgramDeleteMyMessages)).red());
        x93.r(R.string.OpexgramDeleteMyMessagesInfo, -32, items);
    }

    public final View i(int id) {
        if (this.listView == null) {
            return null;
        }
        for (int i = 0; i < this.listView.getChildCount(); i++) {
            View child = this.listView.getChildAt(i);
            int pos = this.listView.getChildAdapterPosition(child);
            UItem item = pos < 0 ? null : this.listView.adapter.getItem(pos);
            if (item != null && item.id == id) {
                return child;
            }
        }
        return null;
    }

    public final void m() {
        INavigationLayout layout = getParentLayout();
        if (layout != null) {
            layout.rebuildAllFragmentViews(false, false);
        }
    }

    public final void n() {
        if (this.a) {
            return;
        }
        if (!p74.k()) {
            if (this.listView != null) {
                this.listView.adapter.update(true);
            }
            return;
        }
        this.a = true;
        if (this.listView != null) {
            this.listView.adapter.update(true);
        }
        long startTime = SystemClock.elapsedRealtime();
        lo1 callback = new lo1(this, startTime, (byte) 2);
        o74.e("You are a connection test. Answer with the single word OK.", "ping", new rm0(callback, (byte) 5));
    }

    public final void o(int mode) {
        w94.b();
        int newMode = mode == 1 ? 1 : 0;
        if (w94.e != newMode) {
            w94.e = newMode;
            w94.a().putInt("background", newMode);
            AndroidUtilities.cancelRunOnUIThread(w94.f);
            AndroidUtilities.runOnUIThread(w94.f, 250L);
        }
        ActionBar bar = this.actionBar;
        if (bar == null) {
            return;
        }
        j73.c(bar, this);
        ViewParent parent = bar.getParent();
        if (parent instanceof View) {
            ((View) parent).requestLayout();
        }
        bar.invalidate();
    }

    @Override
    public void onActivityResultFragment(int requestCode, int resultCode, Intent data) {
        super.onActivityResultFragment(requestCode, resultCode, data);
        if (requestCode == 4711) {
            Uri uri = (resultCode == -1 && data != null) ? data.getData() : null;
            if (uri == null) {
                return;
            }
            Utilities.globalQueue.postRunnable(new ra4(uri, this, (byte) 0));
        }
    }

    @Override
    public void onClick(UItem item, View view, int position, float x, float y) {
        int id = item.id;
        if (id == 90 || id == 88 || id == 89 || id == 85 || id == 86 || id == 87) {
            boolean onToggle = LocaleController.isRTL ? x <= AndroidUtilities.dp(76.0f) : x >= view.getMeasuredWidth() - AndroidUtilities.dp(76.0f);
            boolean allowWithoutKey = id == 86 && (!onToggle || p74.F());
            if (!p74.k() && !allowWithoutKey) {
                w84.b(this, new se4(this, (byte) 9));
                return;
            }
            if ((id == 85 || id == 86 || id == 87) && !onToggle) {
                if (id == 85) {
                    presentFragment(new g94());
                } else if (id == 86) {
                    presentFragment(new v94());
                } else {
                    presentFragment(new w74());
                }
                return;
            }
            boolean checked;
            switch (id) {
                case 85:
                    p74.A();
                    checked = p74.K();
                    break;
                case 86:
                    p74.v("voice_transcript", !p74.L());
                    checked = p74.L();
                    break;
                case 87:
                    p74.v("fact_check", !p74.g());
                    checked = p74.g();
                    break;
                case 88:
                    p74.v("image_ask", !p74.h("image_ask"));
                    checked = p74.h("image_ask");
                    break;
                case 90:
                    p74.v("ask", !p74.h("ask"));
                    checked = p74.h("ask");
                    break;
                default:
                    p74.v("chat_search", !p74.h("chat_search"));
                    checked = p74.h("chat_search");
                    break;
            }
            p(view, checked);
            if (this.listView != null) {
                this.listView.adapter.update(true);
            }
            return;
        }
        if (id == 41) {
            if (getContext() != null && this.listView != null && view != null) {
                int current = uf4.h();
                ItemOptions options = kh5.b(this, this.listView, view);
                int[] vals = new int[]{2, 1, 0};
                for (int v : vals) {
                    int res = v == 0 ? R.string.OpexgramFolderTabsText : (v == 1 ? R.string.OpexgramFolderTabsIcon : R.string.OpexgramFolderTabsIconAndText);
                    options.addChecked(current == v, LocaleController.getString(res), new ue4(this, v, (byte) 1));
                }
                options.show();
            }
            return;
        }
        if (id == 112) {
            if (getContext() != null && this.listView != null && view != null) {
                if (ThanosEffect.supports() && LiteMode.isEnabled(0x10000)) {
                    int current = of4.h(0, 0, 3, -0x829e78721628L);
                    ItemOptions options = kh5.b(this, this.listView, view);
                    for (int v : zf4.a) {
                        int idx = zf4.c(v) ? v : 0;
                        options.addChecked(current == v, LocaleController.getString(zf4.b[idx]), new ue4(this, v, (byte) 2));
                    }
                    options.show();
                    return;
                }
                BulletinFactory.of(this).createSimpleBulletin(
                        R.raw.chats_infotip,
                        LocaleController.getString(R.string.OpexgramDeleteEffectOff),
                        LocaleController.getString(R.string.Open),
                        new se4(this, (byte) 11)
                ).show();
            }
            return;
        }
        if (id == 146) {
            presentFragment(new mp4());
            return;
        }
        if (id == 152) {
            presentFragment(new rl4());
            return;
        }
        if (id == 42 || id == 50 || id == 60 || id == 105 || id == 106 || id == 107) {
            if (id == 42) {
                uf4.y("weekday_in_date", !uf4.i("weekday_in_date", false));
                uf4.e();
            } else if (id == 50) {
                uf4.y("time_seconds", !uf4.i("time_seconds", false));
                uf4.e();
            } else if (id == 60) {
                uf4.y("forward_time", !uf4.i("forward_time", true));
                uf4.e();
            } else if (id == 105) {
                uf4.y("poll_results_preview", !uf4.i("poll_results_preview", true));
                uf4.e();
            } else if (id == 106) {
                uf4.y("sticker_pack_owner", !uf4.i("sticker_pack_owner", true));
                uf4.e();
            } else {
                uf4.y("forwards_counter", !uf4.i("forwards_counter", true));
                uf4.e();
            }
            boolean checked;
            if (id == 42) {
                checked = uf4.i("weekday_in_date", false);
            } else if (id == 50) {
                checked = uf4.i("time_seconds", false);
            } else if (id == 60) {
                checked = uf4.i("forward_time", true);
            } else if (id == 105) {
                checked = uf4.i("poll_results_preview", true);
            } else if (id == 106) {
                checked = uf4.i("sticker_pack_owner", true);
            } else {
                checked = uf4.i("forwards_counter", true);
            }
            p(view, checked);
            m();
            return;
        }
        if (id == 10) {
            uf4.y("hide_account_phone", !uf4.i("hide_account_phone", false));
            uf4.e();
            p(view, uf4.i("hide_account_phone", false));
            k();
            m();
            return;
        }
        if (id == 99) {
            uf4.y("selection_no_limit", !uf4.i("selection_no_limit", false));
            uf4.e();
            p(view, uf4.i("selection_no_limit", false));
            return;
        }
        if (id == 147) {
            uf4.y("slowmode_queue", !uf4.P());
            uf4.e();
            p(view, uf4.P());
            return;
        }
        if (id == 104) {
            uf4.y("selection_fast", !uf4.d());
            uf4.e();
            p(view, uf4.d());
            this.listView.adapter.update(true);
            return;
        }
        if (id == 108) {
            uf4.y("join_date", !uf4.i("join_date", true));
            uf4.e();
            p(view, uf4.i("join_date", true));
            m();
            return;
        }
        if (id == 114) {
            uf4.y("chat_page_up_button", !uf4.i("chat_page_up_button", true));
            uf4.e();
            p(view, uf4.i("chat_page_up_button", true));
            return;
        }
        if (id == 100) {
            vp4.a();
            boolean newVal = !vp4.c;
            vp4.a();
            if (vp4.c != newVal) {
                vp4.c = newVal;
                vp4.b().edit().putBoolean("enabled", newVal).apply();
            }
            vp4.a();
            p(view, vp4.c);
            return;
        }
        if (id == 101) {
            if (!this.b) {
                this.b = true;
                vp4.a();
                if (vp4.d != null) {
                    vp4.d = null;
                    vp4.b().edit().remove("dismissed_version").apply();
                }
                up4.d(new se4(this, (byte) 12), true);
            }
            return;
        }
        if (id == 102) {
            rf4.a();
            rf4.d(rf4.f);
            rf4.a();
            p(view, !rf4.f);
            return;
        }
        if (id == 103) {
            presentFragment(new yf4());
            return;
        }
        if (id == 136) {
            Activity activity = getParentActivity();
            if (activity != null) {
                Utilities.globalQueue.postRunnable(new ra4(this, activity, (byte) 3));
            }
            return;
        }
        if (id == 137) {
            if (getParentActivity() != null) {
                try {
                    Intent intent = new Intent("android.intent.action.GET_CONTENT");
                    intent.addCategory("android.intent.category.OPENABLE");
                    intent.setType("*/*");
                    startActivityForResult(Intent.createChooser(intent, LocaleController.getString(R.string.OpexgramBackupImport)), 4711);
                } catch (Throwable e) {
                    FileLog.e("OpexgramBackup: the file picker is not available", e);
                    sa4.b(R.string.OpexgramBackupImportFailed, this);
                }
            }
            return;
        }
        if (id == 138) {
            new AlertDialog.Builder(getContext(), getResourceProvider())
                    .setTitle(LocaleController.getString(R.string.OpexgramResetAllTitle))
                    .setMessage(LocaleController.getString(R.string.OpexgramResetAllMessage))
                    .setNegativeButton(LocaleController.getString(R.string.Cancel), null)
                    .setPositiveButton(LocaleController.getString(R.string.Reset), new kn3(this))
                    .show();
            return;
        }
        if (id == 139) {
            return;
        }
        if (id == 150 || id == 3 || id == 4 || id == 35 || id == 25) {
            boolean checked;
            if (id == 150) {
                w94.b();
                w94.d = !w94.d;
                w94.a().putBoolean("enabled", w94.d);
                AndroidUtilities.cancelRunOnUIThread(w94.f);
                AndroidUtilities.runOnUIThread(w94.f, 250L);
                if (this.actionBar != null) {
                    j73.c(this.actionBar, this);
                    ViewParent parent = this.getActionBar().getParent();
                    if (parent instanceof View) {
                        ((View) parent).requestLayout();
                    }
                    this.getActionBar().invalidate();
                }
                w94.b();
                checked = w94.d;
            } else if (id == 3) {
                SharedConfig.toggleMd3Sections();
                checked = SharedConfig.md3Sections;
            } else if (id == 4) {
                SharedConfig.toggleMd3Controls();
                checked = SharedConfig.md3Controls;
            } else if (id == 35) {
                SharedConfig.toggleMd3ChatList();
                checked = SharedConfig.md3ChatList;
            } else {
                SharedConfig.toggleMd3ProfileTabs();
                checked = SharedConfig.md3ProfileTabs;
            }
            p(view, checked);
            if (id != 150) {
                m();
            }
            if (this.listView != null) {
                if (id == 3) {
                    this.listView.updateColors();
                    this.listView.adapter.update(false);
                } else if (id == 4) {
                    this.listView.adapter.update(false);
                } else {
                    this.listView.adapter.update(true);
                }
            }
            return;
        }
        if (id == 142) {
            uf4.y("md3_search", !uf4.q());
            uf4.e();
            p(view, uf4.q());
            m();
            return;
        }
        if (id == 143) {
            uf4.y("predictive_back", !uf4.i("predictive_back", true));
            uf4.e();
            p(view, uf4.i("predictive_back", true));
            this.listView.adapter.update(true);
            return;
        }
        if (id == 48) {
            uf4.y("bubble_tails", !uf4.a());
            uf4.e();
            p(view, uf4.a());
            m();
            return;
        }
        if (id == 49) {
            uf4.y("folder_counters", !uf4.i("folder_counters", true));
            uf4.e();
            p(view, uf4.i("folder_counters", true));
            m();
            return;
        }
        if (id == 162) {
            presentFragment(PasscodeActivity.determineOpenFragment());
            return;
        }
        if (id == 51) {
            ai4.b();
            z(ai4.d, new se4(this, (byte) 4), view);
            return;
        }
        if (id == 52) {
            ai4.b();
            z(ai4.e, new se4(this, (byte) 5), view);
            return;
        }
        if (id == 53) {
            ai4.b();
            z(ai4.f, new se4(this, (byte) 6), view);
            return;
        }
        if (id == 54) {
            ai4.b();
            z(ai4.g, new wq2((byte) 28), view);
            return;
        }
        if (id == 123) {
            if (getContext() != null && this.listView != null && view != null) {
                ai4.b();
                int current = ai4.h;
                ItemOptions options = kh5.b(this, this.listView, view);
                for (int v : ai4.a) {
                    options.addChecked(v == current, j(v), new bj(this, v, current, (byte) 10));
                }
                options.show();
            }
            return;
        }
        if (id == 55) {
            zh4.m(new se4(this, (byte) 7));
            return;
        }
        if (id == 98) {
            hn3 current = (hn3.p != null && !hn3.p.h) ? hn3.p : null;
            if (current == null) {
                UsersSelectActivity activity = new fn3(true, new ArrayList<>(), 0);
                activity.noChatTypes = true;
                activity.setDelegate(new kn3(this));
                presentFragment(activity);
            } else {
                ln3 sheet = new ln3(this);
                current.c = sheet;
                sheet.a(current);
            }
            return;
        }
        if (id == 94) {
            presentFragment(new qh4());
            return;
        }
        if (id == 56) {
            presentFragment(new cp4());
            return;
        }
        if (id == 133) {
            ef4.a();
            ef4.c = !ef4.c;
            try {
                ef4.b().edit().putBoolean("expressive", ef4.c).apply();
            } catch (Throwable ignored) {
            }
            ef4.a();
            p(view, ef4.c);
            m();
            return;
        }
        if (id == 71) {
            xe4.d();
            boolean newVal = !xe4.e;
            synchronized (xe4.class) {
                xe4.d();
                if (xe4.e != newVal) {
                    xe4.e = newVal;
                    xe4.g().putBoolean("animations", newVal).apply();
                }
            }
            xe4.d();
            p(view, xe4.e);
            this.listView.adapter.update(true);
            return;
        }
        if (id == 72) {
            if (getContext() != null && this.listView != null && view != null) {
                xe4.d();
                int current = xe4.f;
                ItemOptions options = kh5.b(this, this.listView, view);
                int[] vals = new int[]{0, 1};
                for (int v : vals) {
                    int res = v == 1 ? R.string.OpexgramChatBoxMotionStandard : R.string.OpexgramChatBoxMotionExpressive;
                    options.addChecked(v == current, LocaleController.getString(res), new ue4(this, v, (byte) 4));
                }
                options.show();
            }
            return;
        }
        if (id == 43) {
            uf4.y("swipe_hide_keyboard", !uf4.i("swipe_hide_keyboard", false));
            uf4.e();
            p(view, uf4.i("swipe_hide_keyboard", false));
            return;
        }
        if (id == 37) {
            presentFragment(new jf4());
            return;
        }
        if (id == 19) {
            presentFragment(new zj4());
            return;
        }
        if (id == 33) {
            presentFragment(new oi4());
            return;
        }
        if (id == 109) {
            to4.a();
            to4.c = !to4.c;
            to4.d("hide_list", to4.c);
            to4.a();
            p(view, to4.c);
            so4.a();
            m();
            return;
        }
        if (id == 110) {
            to4.a();
            to4.d = !to4.d;
            to4.d("hide_profile", to4.d);
            to4.a();
            p(view, to4.d);
            so4.a();
            m();
            return;
        }
        if (id == 111) {
            to4.a();
            to4.e = !to4.e;
            to4.d("hide_posting", to4.e);
            to4.a();
            p(view, to4.e);
            so4.a();
            m();
            return;
        }
        if (id == 78) {
            uf4.y("hide_all_chats_folder", !uf4.i("hide_all_chats_folder", false));
            uf4.e();
            p(view, uf4.i("hide_all_chats_folder", false));
            m();
            return;
        }
        if (id == 34) {
            uf4.y("remember_last_folder", !uf4.i("remember_last_folder", true));
            uf4.e();
            p(view, uf4.i("remember_last_folder", true));
            return;
        }
        if (id == 124) {
            uf4.y("folder_swipe", !uf4.f());
            uf4.e();
            p(view, uf4.f());
            this.listView.adapter.update(true);
            return;
        }
        if (id == 29) {
            presentFragment(new ol4());
            return;
        }
        if (id == 30 || id == 31) {
            q(view, id == 30);
            return;
        }
        if (id == 18) {
            fj4.b();
            boolean newVal = !fj4.h;
            fj4.b();
            if (fj4.h != newVal) {
                fj4.h = newVal;
                fj4.a().putBoolean("photos", newVal);
                fj4.d.incrementAndGet();
                AndroidUtilities.cancelRunOnUIThread(fj4.k);
                AndroidUtilities.runOnUIThread(fj4.k, 250L);
            }
            fj4.b();
            p(view, fj4.h);
            this.listView.adapter.update(true);
            return;
        }
        if (id == 154) {
            fj4.b();
            boolean newVal = !fj4.i;
            fj4.b();
            if (fj4.i != newVal) {
                fj4.i = newVal;
                fj4.a().putBoolean("videos", newVal);
                fj4.d.incrementAndGet();
                AndroidUtilities.cancelRunOnUIThread(fj4.k);
                AndroidUtilities.runOnUIThread(fj4.k, 250L);
            }
            fj4.b();
            p(view, fj4.i);
            this.listView.adapter.update(true);
            return;
        }
        if (id == 155) {
            if (getContext() != null && this.listView != null && view != null) {
                fj4.b();
                int current = fj4.j;
                ItemOptions options = kh5.b(this, this.listView, view);
                for (int v = 0; v < 3; v++) {
                    int res = v == 0 ? R.string.OpexgramMediaGlowLevelLow : (v == 2 ? R.string.OpexgramMediaGlowLevelHigh : R.string.OpexgramMediaGlowLevelMedium);
                    options.addChecked(v == current, LocaleController.getString(res), new ue4(this, v, (byte) 5));
                }
                options.show();
            }
            return;
        }
        if (id == 116) {
            presentFragment(new tk4());
            return;
        }
        if (id == 117) {
            presentFragment(new kj4());
            return;
        }
        if (id == 121) {
            presentFragment(new qe4());
            return;
        }
        if (id == 58) {
            presentFragment(new sn4());
            return;
        }
        if (id == 24) {
            presentFragment(new db4());
            return;
        }
        if (id == 81 || id == 134) {
            if (!p74.k()) {
                w84.b(this, new se4(this, (byte) 9));
            } else {
                presentFragment(new j84());
            }
            return;
        }
        if (id == 135) {
            n();
            return;
        }
        if (id == 9) {
            SharedConfig.togglePopupGlass();
            p(view, SharedConfig.popupGlass);
            return;
        }
        if (id == 156) {
            gh4.e();
            gh4.a();
            p(view, gh4.d);
            return;
        }
        if (id == 38) {
            hh4.a();
            boolean newVal = !hh4.c;
            hh4.a();
            if (hh4.c != newVal) {
                hh4.c = newVal;
                hh4.b().edit().putBoolean("enabled", newVal).apply();
            }
            hh4.a();
            p(view, hh4.c);
            if (this.listView != null) {
                this.listView.adapter.update(true);
            }
            hh4.a();
            if (hh4.c) {
                Drawable wp = Theme.getCachedWallpaperNonBlocking();
                if (wp == null || (wp instanceof ColorDrawable) || ((wp instanceof MotionBackgroundDrawable) && ((MotionBackgroundDrawable) wp).getIntensity() < 0 && !((MotionBackgroundDrawable) wp).hasPattern())) {
                    BulletinFactory.of(this).createSimpleBulletin(
                            R.raw.chats_infotip,
                            LocaleController.getString(R.string.OpexgramGlassMessagesNoWallpaper),
                            LocaleController.getString(R.string.OpexgramGlassMessagesWallpaper),
                            new se4(this, (byte) 8)
                    ).show();
                }
            }
            return;
        }
        if (id == 40) {
            hh4.a();
            boolean newVal = !hh4.e;
            hh4.a();
            if (hh4.e != newVal) {
                hh4.e = newVal;
                hh4.b().edit().putBoolean("border", newVal).apply();
            }
            hh4.a();
            p(view, hh4.e);
            return;
        }
        if (id == 91) {
            uf4.y("chat_edge_blur", !uf4.i("chat_edge_blur", false));
            uf4.e();
            p(view, uf4.i("chat_edge_blur", false));
            return;
        }
        if (id == 148) {
            pm4.b();
            pm4.d = !pm4.d;
            pm4.a().putBoolean("edge_scale", pm4.d);
            AndroidUtilities.cancelRunOnUIThread(pm4.f);
            AndroidUtilities.runOnUIThread(pm4.f, 250L);
            pm4.b();
            p(view, pm4.d);
            this.listView.adapter.update(true);
            return;
        }
        if (id == 113) {
            if (!p74.k()) {
                w84.b(this, new se4(this, (byte) 9));
                return;
            }
            p74.v("fx", !p74.h("fx"));
            p(view, p74.h("fx"));
            if (this.listView != null) {
                this.listView.adapter.update(true);
            }
            return;
        }
        if (id == 119) {
            if (getContext() != null && this.listView != null && view != null) {
                int current = p74.i();
                ItemOptions options = kh5.b(this, this.listView, view);
                int[] vals = new int[]{1, 0, 2};
                for (int v : vals) {
                    int res = v == 0 ? R.string.OpexgramAiFxGlowRing : (v == 2 ? R.string.OpexgramAiFxGlowAurora : R.string.OpexgramAiFxGlowComet);
                    options.addChecked(current == v, LocaleController.getString(res), new ue4(this, v, (byte) 0));
                }
                options.show();
            }
            return;
        }
        if (id == 145) {
            r(view);
            return;
        }
        if (id == 7) {
            uf4.y("bulk_gifts", !uf4.i("bulk_gifts", false));
            uf4.e();
            p(view, uf4.i("bulk_gifts", false));
            return;
        }
        if (id == 14) {
            uf4.y("scheduled_gifts", !uf4.x());
            uf4.e();
            p(view, uf4.x());
            if (uf4.x()) {
                AndroidUtilities.runOnUIThread(new tf4((byte) 15), 3000L);
            }
            if (this.listView != null) {
                this.listView.adapter.update(true);
            }
            return;
        }
        if (id == 17) {
            if (getContext() != null) {
                new gk5(getContext(), this.currentAccount, getResourceProvider()).show();
            }
            return;
        }
        if (id == 22) {
            uf4.y("profile_name_switch", !uf4.i("profile_name_switch", true));
            uf4.e();
            p(view, uf4.i("profile_name_switch", true));
            return;
        }
        if (id == 26) {
            uf4.U();
            p(view, uf4.F());
            if (getParentLayout() != null) {
                getParentLayout().rebuildAllFragmentViews(false, false);
            }
            return;
        }
        if (id == 32) {
            uf4.T();
            p(view, uf4.i("open_archive_on_pull", true));
            return;
        }
        if (id == 79) {
            presentFragment(new eo4());
            return;
        }
        if (id == 131) {
            s(view);
            return;
        }
        if (id == 141) {
            presentFragment(new ah4());
        }
    }

    @Override
    public boolean onLongClick(UItem item, View view, int position, float x, float y) {
        return false;
    }

    @Override
    public void onResume() {
        super.onResume();
        if (this.listView != null) {
            this.listView.adapter.update(true);
        }
    }

    @Override
    public void onTransitionAnimationEnd(boolean isOpen, boolean backward) {
        super.onTransitionAnimationEnd(isOpen, backward);
        if (isOpen && !backward && this.d != null && this.listView != null) {
            int[] ids = this.d;
            this.d = null;
            int foundId = 0;
            int foundPos = -1;
            for (int id : ids) {
                foundId = id;
                foundPos = this.listView.findPositionByItemId(id);
                if (foundPos >= 0) {
                    break;
                }
            }
            if (foundPos >= 0) {
                this.listView.layoutManager.scrollToPositionWithOffset(foundPos, AndroidUtilities.dp(60.0f));
                ViewTreeObserver vto = this.listView.getViewTreeObserver();
                vto.addOnPreDrawListener(new ve4(this, vto, foundId));
            }
        }
    }

    public final void q(View view, boolean outgoing) {
        if (getContext() != null && this.listView != null) {
            String current = bg4.a(outgoing);
            ItemOptions options = kh5.b(this, this.listView, view);
            ArrayList<ag4> list;
            synchronized (bg4.class) {
                list = new ArrayList<>(bg4.b.size());
                for (Object value : bg4.b.values()) {
                    ag4 action = (ag4) value;
                    if (outgoing || !"edit".equals(action.a)) {
                        list.add(action);
                    }
                }
            }
            for (ag4 action : list) {
                options.addChecked(
                        action.a.equals(current),
                        action.c,
                        LocaleController.getString(action.b),
                        new d7(this, outgoing, action, (byte) 29)
                );
            }
            options.show();
        }
    }

    public final void r(View view) {
        if (getContext() != null && this.listView != null && view != null) {
            int val = 0;
            try {
                val = p74.n().getInt("fx_colors", 0);
            } catch (Throwable ignored) {
            }
            int current = val == 1 ? 1 : 0;
            ItemOptions options = kh5.b(this, this.listView, view);
            int[] vals = new int[]{0, 1};
            for (int v : vals) {
                int res = v == 1 ? R.string.OpexgramIconColorsSourceMonet : R.string.OpexgramAiFxColorsRainbow;
                options.addChecked(current == v, LocaleController.getString(res), new ue4(this, v, (byte) 3));
            }
            options.show();
        }
    }

    public final void s(View view) {
        if (getContext() != null && this.listView != null && view != null) {
            int current = SharedConfig.md3Menus ? uf4.r() : -1;
            ItemOptions options = kh5.b(this, this.listView, view);
            int[] vals = new int[]{0, 1, -1};
            for (int v : vals) {
                int res = v == -1 ? R.string.OpexgramFoldersStyleTelegram : (v == 1 ? R.string.OpexgramMenuStyleSegments : R.string.OpexgramMenuStyleGroups);
                options.addChecked(current == v, LocaleController.getString(res), new ue4(this, v, (byte) 6));
            }
            options.show();
        }
    }

    public final void z(boolean currentlyEnabled, Runnable action, View view) {
        if (!zh4.a()) {
            zh4.c(this);
            return;
        }
        if (currentlyEnabled) {
            zh4.m(new ra4(this, action, (byte) 17));
            return;
        }
        action.run();
        p(view, true);
        if (this.listView != null) {
            this.listView.adapter.update(true);
        }
    }
}
