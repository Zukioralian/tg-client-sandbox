package org.telegram.ui.Opexgram;

import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;

import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.messenger.SharedConfig;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Cells.NotificationsCheckCell;
import org.telegram.ui.Cells.TextCheckCell;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;
import org.telegram.ui.Components.UniversalRecyclerView;

import java.util.ArrayList;

public final class tk4 extends UniversalFragment {

    public int[] a;

    public static void f(View view, boolean checked) {
        if (view instanceof TextCheckCell) {
            ((TextCheckCell) view).setChecked(checked);
        } else if (view instanceof NotificationsCheckCell) {
            ((NotificationsCheckCell) view).setChecked(checked);
        }
    }

    @Override
    public View createView(Context context) {
        View view = super.createView(context);
        listView.setSections();
        return view;
    }

    @Override
    public void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        x93.s(R.string.OpexgramCategoryAppearance, items);

        items.add(
                UItem.asButtonCheck(
                        1,
                        LocaleController.getString(R.string.OpexgramMaterialPlayer),
                        LocaleController.getString(R.string.OpexgramMaterialPlayerInfo)
                )
                        .wrapSubtext()
                        .setChecked(SharedConfig.md3Player)
                        .onBind(new jd4((byte) 20))
        );

        String bgTitle = LocaleController.getString(R.string.OpexgramPlayerBackground);
        int bgMode = ok4.a();
        int bgRes;
        if (bgMode == 1) {
            bgRes = R.string.OpexgramPlayerBackgroundTint;
        } else if (bgMode == 2) {
            bgRes = R.string.OpexgramPlayerBackgroundCover;
        } else {
            bgRes = R.string.OpexgramDisabled;
        }
        items.add(UItem.asButton(5, bgTitle, LocaleController.getString(bgRes)));
        x93.r(R.string.OpexgramPlayerBackgroundInfo, -1, items);

        if (SharedConfig.md3Player) {
            x93.s(R.string.OpexgramMaterialPlayerScrubber, items);

            int scrubber = SharedConfig.md3PlayerScrubber;
            qk4 callback = new qk4(this, (byte) 0);
            int unused = qm4.a;
            UItem scrubberItem = UItem.ofFactory(qm4.class);
            scrubberItem.id = 2;
            scrubberItem.intValue = scrubber;
            scrubberItem.intCallback = callback;
            items.add(scrubberItem);

            items.add(
                    UItem.asButtonCheck(
                            3,
                            LocaleController.getString(R.string.OpexgramMaterialPlayerApplyToMedia),
                            LocaleController.getString(R.string.OpexgramMaterialPlayerApplyToMediaInfo)
                    )
                            .wrapSubtext()
                            .setChecked(SharedConfig.md3PlayerScrubberApplyToMedia)
                            .onBind(new jd4((byte) 20))
            );

            if (g73.u(SharedConfig.md3PlayerScrubber)) {
                String waveTitle = LocaleController.getString(R.string.OpexgramMaterialPlayerWaveSpeed);
                int waveSpeed = SharedConfig.md3PlayerWaveSpeed;
                boolean canReset = waveSpeed != 10;
                items.add(
                        bo4.a(
                                4,
                                waveTitle,
                                0,
                                40,
                                1,
                                waveSpeed,
                                canReset,
                                new m7((byte) 22),
                                new qk4(this, (byte) 1),
                                new e74(this, (byte) 17)
                        )
                );
            }

            items.add(UItem.asShadow(-2, null));
        }

        x93.s(R.string.OpexgramLyrics, items);

        items.add(
                UItem.asCheck(6, LocaleController.getString(R.string.OpexgramLyricsInMiniPlayer))
                        .setChecked(hi4.b())
        );

        if (hi4.b()) {
            String miniStyleTitle = LocaleController.getString(R.string.OpexgramLyricsMiniStyle);
            int miniStyle = hi4.c();
            int miniStyleRes;
            if (miniStyle == 1) {
                miniStyleRes = R.string.OpexgramLyricsMiniStyleWords;
            } else if (miniStyle == 2) {
                miniStyleRes = R.string.OpexgramLyricsMiniStyleRibbon;
            } else {
                miniStyleRes = R.string.OpexgramLyricsMiniStyleCascade;
            }
            items.add(UItem.asButton(7, miniStyleTitle, LocaleController.getString(miniStyleRes)));
        }

        items.add(UItem.asButton(8, LocaleController.getString(R.string.OpexgramLyricsClearCache)));
        items.add(UItem.asShadow(-3, null));
    }

    @Override
    public CharSequence getTitle() {
        return LocaleController.getString(R.string.OpexgramPlayerHeader);
    }

    @Override
    public void onClick(UItem item, View view, int position, float x, float y) {
        int id = item.id;
        if (id == 1) {
            SharedConfig.toggleMd3Player();
            f(view, SharedConfig.md3Player);
            if (listView != null) {
                listView.adapter.update(true);
            }
            return;
        }
        if (id == 3) {
            SharedConfig.toggleMd3PlayerScrubberApplyToMedia();
            f(view, SharedConfig.md3PlayerScrubberApplyToMedia);
            return;
        }
        if (id == 5) {
            if (getContext() != null && listView != null && view != null) {
                int current = ok4.a();
                ItemOptions options = kh5.b(this, listView, view);
                int[] modes = new int[]{1, 2, 0};
                for (int i = 0; i < 3; i++) {
                    int mode = modes[i];
                    boolean checked = current == mode;
                    int resId;
                    if (mode == 1) {
                        resId = R.string.OpexgramPlayerBackgroundTint;
                    } else if (mode == 2) {
                        resId = R.string.OpexgramPlayerBackgroundCover;
                    } else {
                        resId = R.string.OpexgramDisabled;
                    }
                    options.addChecked(checked, LocaleController.getString(resId), new rk4(this, mode, (byte) 0));
                }
                options.show();
            }
            return;
        }
        if (id == 6) {
            boolean newVal = !hi4.b();
            try {
                hi4.d().edit().putBoolean("mini_player", newVal).apply();
            } catch (Throwable ignored) {
            }
            f(view, hi4.b());
            if (listView != null) {
                listView.adapter.update(true);
            }
            return;
        }
        if (id == 7) {
            if (getContext() != null && listView != null && view != null) {
                int current = hi4.c();
                ItemOptions options = kh5.b(this, listView, view);
                int[] styles = new int[]{0, 1, 2};
                for (int i = 0; i < 3; i++) {
                    int style = styles[i];
                    boolean checked = current == style;
                    int resId;
                    if (style == 1) {
                        resId = R.string.OpexgramLyricsMiniStyleWords;
                    } else if (style == 2) {
                        resId = R.string.OpexgramLyricsMiniStyleRibbon;
                    } else {
                        resId = R.string.OpexgramLyricsMiniStyleCascade;
                    }
                    options.addChecked(checked, LocaleController.getString(resId), new rk4(this, style, (byte) 1));
                }
                options.show();
            }
            return;
        }
        if (id == 8) {
            if (getContext() != null) {
                new AlertDialog.Builder(getContext(), getResourceProvider())
                        .setTitle(LocaleController.getString(R.string.OpexgramLyricsClearCacheTitle))
                        .setMessage(LocaleController.getString(R.string.OpexgramLyricsClearCacheMessage))
                        .setNegativeButton(LocaleController.getString(R.string.Cancel), null)
                        .setPositiveButton(LocaleController.getString(R.string.OpexgramClear), new xx3(this, (byte) 20))
                        .makeRed(-1)
                        .show();
            }
        }
    }

    @Override
    public boolean onLongClick(UItem item, View view, int position, float x, float y) {
        return false;
    }

    @Override
    public void onTransitionAnimationEnd(boolean isOpen, boolean backward) {
        super.onTransitionAnimationEnd(isOpen, backward);
        if (isOpen && !backward && a != null && listView != null) {
            int[] ids = a;
            a = null;
            int foundId = 0;
            int pos = -1;
            for (int i = 0; i < ids.length; i++) {
                foundId = ids[i];
                pos = listView.findPositionByItemId(foundId);
                if (pos >= 0) {
                    break;
                }
            }
            if (pos >= 0) {
                listView.layoutManager.scrollToPositionWithOffset(pos, org.telegram.messenger.AndroidUtilities.dp(60.0f));
                ViewTreeObserver vto = listView.getViewTreeObserver();
                vto.addOnPreDrawListener(new sk4(this, vto, foundId));
            }
        }
    }
}
