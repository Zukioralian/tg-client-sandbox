package org.telegram.ui.Opexgram;

import android.content.SharedPreferences;
import android.hardware.camera2.CameraCharacteristics;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.messenger.SharedConfig;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.INavigationLayout;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.UsersSelectActivity;

import java.util.ArrayList;

public final /* synthetic */ class kn3 implements UsersSelectActivity.FilterUsersActivityDelegate, AlertDialog.OnButtonClickListener {
    public final /* synthetic */ we4 a;

    public /* synthetic */ kn3(we4 we4Var) {
        this.a = we4Var;
    }

    @Override
    public final void didSelectChats(ArrayList arrayList, int i) {
        AndroidUtilities.runOnUIThread(() -> mn3.a(this.a, 0, arrayList), 100L);
    }

    @Override
    public final void onClick(AlertDialog alertDialog, int i) {
        we4 we4Var = this.a;
        uf4.y("bulk_gifts", false);
        uf4.y("scheduled_gifts", false);
        uf4.y("hide_account_phone", false);
        uf4.y("profile_name_switch", true);
        uf4.y("show_peer_id", false);
        uf4.y("open_archive_on_pull", true);
        uf4.y("remember_last_folder", true);
        uf4.y("tab_contacts", true);
        uf4.y("tab_news", true);
        uf4.y("tab_profile", true);
        uf4.y("tab_settings", true);
        uf4.y("hide_all_chats_folder", false);
        uf4.y("big_reactions", false);
        uf4.y("weekday_in_date", false);
        uf4.y("swipe_hide_keyboard", false);
        uf4.z(100, "sticker_size");
        uf4.z(100, "gif_size");
        uf4.z(0, "folder_tabs_style");
        uf4.z(0, "delete_effect");
        uf4.y("pinned_downloads", false);
        uf4.y("compact_camera", false);
        uf4.y("bubble_tails", true);
        uf4.y("chat_edge_blur", false);
        uf4.y("folder_counters", true);
        uf4.y("folder_swipe", true);
        uf4.z(8, "folder_swipe_shrink");
        uf4.z(2, "folder_swipe_motion");
        uf4.y("time_seconds", false);
        uf4.y("forward_time", true);
        uf4.y("autoplay_voice", true);
        uf4.y("autoplay_round", true);
        uf4.y("autoplay_music", true);
        uf4.y("selection_no_limit", false);
        uf4.y("selection_fast", true);
        uf4.z(4, "selection_speed");
        uf4.y("slowmode_queue", true);
        uf4.y("poll_results_preview", true);
        uf4.y("poll_peek_warned", false);
        uf4.y("sticker_pack_owner", true);
        uf4.y("forwards_counter", true);
        uf4.y("join_date", true);
        uf4.y("chat_page_up_button", true);
        uf4.z(28, "main_tabs_radius");
        uf4.y("main_tabs_fab_inline", true);
        uf4.y("main_tabs_fab_shaped", true);
        uf4.z(25, "main_tabs_fab_shape");
        uf4.z(3, "section_gap");
        uf4.y("md3_search", true);
        uf4.y("predictive_back", true);
        uf4.z(1, "predictive_back_motion");
        uf4.z(0, "menu_style");
        for (int i2 = 0; i2 <= 1; i2++) {
            uf4.z(i2, "slider_style");
            uf4.w();
        }
        uf4.z(0, "slider_style");

        ff4.b();
        ff4.c = "";
        ff4.d = false;
        ff4.e = 1;
        ff4.f = 1;
        ff4.g = false;
        try {
            ff4.c().edit().clear().apply();
        } catch (Throwable unused) {
        }

        pe4.c();
        boolean z = pe4.f;
        pe4.e = 2;
        pe4.f = false;
        pe4.g = 0;
        pe4.a()
                .putInt("type", -1)
                .putInt("fps", 0)
                .putInt("enhancements", pe4.e)
                .putBoolean("rear_camera", false)
                .putBoolean("dual_camera", false)
                .putInt("resolution", 0);
        if (z) {
            gl7.b[1] = false;
            gl7.b[0] = false;
            gl7.a[1] = null;
            gl7.a[0] = null;
            gl7.c[1] = 0;
            gl7.c[0] = 0;
        }
        pe4.d();

        to4.a();
        to4.c = false;
        to4.d = false;
        to4.e = false;
        try {
            to4.c().edit().clear().apply();
        } catch (Throwable unused2) {
        }

        ef4.a();
        ef4.c = false;
        try {
            ef4.b().edit().clear().apply();
        } catch (Throwable unused3) {
        }

        fj4.b();
        synchronized (fj4.class) {
            fj4.h = true;
            fj4.i = true;
            fj4.j = 1;
            fj4.f = null;
        }
        try {
            fj4.e().edit()
                    .remove("photos")
                    .remove("videos")
                    .remove("level")
                    .apply();
        } catch (Throwable unused4) {
        }
        fj4.d.incrementAndGet();

        try {
            p74.n().edit()
                    .remove("unread_summary")
                    .remove("selection_summary")
                    .remove("summary_prompt")
                    .remove("voice_transcript")
                    .remove("voice_transcript_round")
                    .remove("voice_transcript_incoming")
                    .remove("voice_transcript_quote")
                    .remove("transcribe_model")
                    .remove("transcribe_model_gemini")
                    .remove("ask")
                    .remove("fact_check")
                    .remove("web_search")
                    .remove("image_ask")
                    .remove("tldr")
                    .remove("chat_search")
                    .remove("search_depth")
                    .remove("fx")
                    .remove("fx_glow")
                    .remove("fx_colors")
                    .apply();
        } catch (Throwable unused5) {
        }

        hi4.c = -1;
        try {
            hi4.d().edit().clear().apply();
        } catch (Throwable unused6) {
        }

        uj4.h();
        rj4.e();
        bg4.e();
        yo4.h();
        xl4.q(false);
        xl4.o();
        un4.h();
        vh4.c();
        hh4.a();
        hh4.c = false;
        hh4.d = 55;
        hh4.e = true;
        hh4.b().edit()
                .putBoolean("enabled", false)
                .putInt("transparency", 55)
                .putBoolean("border", true)
                .apply();

        gh4.d();
        pm4.d();
        w94.d();
        nh4.h();
        fp4.g();
        ga4.d(false);
        ga4.e(false);
        for (int i3 = 0; i3 < ga4.h.length; i3++) {
            ga4.f(i3, 1);
        }

        sg4.d("system");
        li4.f();
        mb4.a().edit().remove("etag").apply();
        if (lb4.j()) {
            Utilities.externalNetworkQueue.postRunnable(new wq2((byte) 26));
        }

        xe4.f();
        ql4.c();
        ql4.e = 0;
        ql4.f = -15261397;
        ql4.g = 0;
        ql4.h = 0;
        ql4.i = false;
        ql4.b()
                .putInt("background", 0)
                .putInt("background_color", -15261397)
                .putInt("hidden", 0)
                .putInt("mask", 0)
                .putInt("selection_button", 0);
        ql4.d.incrementAndGet();
        ql4.d();
        jl4.a();
        ok4.d(1);
        vp4.a();
        if (!vp4.c) {
            vp4.c = true;
            vp4.b().edit().putBoolean("enabled", true).apply();
        }
        rf4.d(true);

        if (!SharedConfig.md3Sections) {
            SharedConfig.toggleMd3Sections();
        }
        if (!SharedConfig.md3ChatList) {
            SharedConfig.toggleMd3ChatList();
        }
        if (!SharedConfig.md3Controls) {
            SharedConfig.toggleMd3Controls();
        }
        if (!SharedConfig.md3Menus) {
            SharedConfig.toggleMd3Menus();
        }
        SharedConfig.setMd3NavigationStyle(0);
        if (!SharedConfig.md3Player) {
            SharedConfig.toggleMd3Player();
        }
        if (!SharedConfig.md3ProfileTabs) {
            SharedConfig.toggleMd3ProfileTabs();
        }
        if (!SharedConfig.popupGlass) {
            SharedConfig.togglePopupGlass();
        }
        SharedConfig.setFoldersStyle(1);
        SharedConfig.setMd3PlayerWaveSpeed(10);
        SharedConfig.setMd3PlayerScrubber(1);
        if (!SharedConfig.md3PlayerScrubberApplyToMedia) {
            SharedConfig.toggleMd3PlayerScrubberApplyToMedia();
        }
        if (!SharedConfig.md3MediaLoader) {
            SharedConfig.toggleMd3MediaLoader();
        }
        SharedConfig.setMd3MediaLoaderThickness(4);
        SharedConfig.setMd3MediaLoaderGap(4);
        if (SharedConfig.md3MediaLoaderWave) {
            SharedConfig.toggleMd3MediaLoaderWave();
        }
        SharedConfig.setMd3MediaLoaderWaveHeight(2);
        SharedConfig.setMd3MediaLoaderWaveLength(16);
        SharedConfig.setMd3MediaLoaderWaveSpeed(24);
        if (!SharedConfig.md3MediaLoaderDot) {
            SharedConfig.toggleMd3MediaLoaderDot();
        }

        NotificationCenter.getGlobalInstance().postNotificationName(NotificationCenter.mainTabsAppearanceChanged);
        for (int i4 = 0; i4 < 5; i4++) {
            if (UserConfig.getInstance(i4).isClientActivated()) {
                NotificationCenter.getInstance(i4).postNotificationName(NotificationCenter.callTabsVisibleToggled);
            }
        }
        we4.k();
        INavigationLayout parentLayout = we4Var.getParentLayout();
        if (parentLayout != null) {
            parentLayout.rebuildAllFragmentViews(true, true);
        }
        if (we4Var.listView != null) {
            we4Var.listView.adapter.update(true);
        }
        BulletinFactory.of(we4Var).createSimpleBulletin(R.raw.done, LocaleController.getString(R.string.OpexgramResetAllDone)).show();
    }
}
