package org.telegram.ui.Opexgram;

import android.content.Context;
import android.text.InputType;
import android.view.View;
import android.widget.FrameLayout;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.INavigationLayout;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

import java.util.ArrayList;

public final class jf4 extends UniversalFragment {
    public if4 a;

    public static String g(int mode) {
        if (mode == 0) {
            return LocaleController.getString(R.string.OpexgramChatsHeaderModeNever);
        }
        if (mode == 2) {
            return LocaleController.getString(R.string.OpexgramChatsHeaderModeAlways);
        }
        return LocaleController.getString(R.string.OpexgramChatsHeaderModeHolidays);
    }

    @Override
    public View createView(Context context) {
        FrameLayout root = (FrameLayout) super.createView(context);
        listView.setSections();
        if4 preview = new if4(context, currentAccount, getResourceProvider());
        this.a = preview;
        root.addView(preview, LayoutHelper.createFrame(-1, -2, 48));
        preview.measure(View.MeasureSpec.makeMeasureSpec(AndroidUtilities.displaySize.x, View.MeasureSpec.EXACTLY), 0);
        int height = preview.getMeasuredHeight();
        if (listView != null) {
            FrameLayout.LayoutParams lp = (FrameLayout.LayoutParams) listView.getLayoutParams();
            if (lp.topMargin != height) {
                lp.topMargin = height;
                listView.setLayoutParams(lp);
            }
        }
        preview.addOnLayoutChangeListener((v, left, top, right, bottom, oldLeft, oldTop, oldRight, oldBottom) -> {
            int h = v.getMeasuredHeight();
            if (listView != null) {
                FrameLayout.LayoutParams lp = (FrameLayout.LayoutParams) listView.getLayoutParams();
                if (lp.topMargin != h) {
                    lp.topMargin = h;
                    listView.setLayoutParams(lp);
                }
            }
        });
        return root;
    }

    public final void f() {
        if (a != null) {
            a.c(true);
        }
        INavigationLayout layout = getParentLayout();
        if (layout != null) {
            layout.rebuildAllFragmentViews(false, false);
        }
    }

    @Override
    protected void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        items.add(UItem.asHeader(LocaleController.getString(R.string.OpexgramChatsHeaderTitle)));

        String titleLabel = LocaleController.getString(R.string.OpexgramChatsHeaderTitleRow);
        ff4.b();
        String currentTitle = ff4.c;
        if (currentTitle.isEmpty()) {
            currentTitle = ApplicationLoader.applicationContext.getResources().getString(R.string.AppName);
        }
        items.add(UItem.asButton(1, titleLabel, currentTitle));

        UItem centeredItem = UItem.asCheck(2, LocaleController.getString(R.string.OpexgramChatsHeaderCentered));
        ff4.b();
        centeredItem.setChecked(ff4.d);
        items.add(centeredItem);

        items.add(UItem.asShadow(LocaleController.getString(R.string.OpexgramChatsHeaderTitleInfo)));
        items.add(UItem.asHeader(LocaleController.getString(R.string.OpexgramChatsHeaderHolidays)));

        ff4.b();
        items.add(UItem.asButton(3, LocaleController.getString(R.string.OpexgramChatsHeaderSnow), g(ff4.e)));
        ff4.b();
        items.add(UItem.asButton(4, LocaleController.getString(R.string.OpexgramChatsHeaderHat), g(ff4.f)));

        items.add(UItem.asShadow(-1, LocaleController.getString(R.string.OpexgramChatsHeaderHolidaysInfo)));
        items.add(UItem.asHeader(LocaleController.getString(R.string.OpexgramChatsHeaderButtons)));

        UItem searchItem = UItem.asCheck(6, LocaleController.getString(R.string.OpexgramSearchInHeader));
        ff4.b();
        searchItem.setChecked(ff4.g);
        items.add(searchItem);

        UItem downloadsItem = UItem.asCheck(5, LocaleController.getString(R.string.OpexgramPinnedDownloads));
        downloadsItem.setChecked(uf4.i("pinned_downloads", false));
        items.add(downloadsItem);

        items.add(UItem.asShadow(-2, LocaleController.getString(R.string.OpexgramPinnedDownloadsInfo)));
    }

    @Override
    public CharSequence getTitle() {
        return LocaleController.getString(R.string.OpexgramChatsHeader);
    }

    public final void h(View view, int current, Utilities.Callback<Integer> callback) {
        if (getContext() == null || listView == null) {
            return;
        }
        ItemOptions options = kh5.b(this, listView, view);
        options.addChecked(current == 0, LocaleController.getString(R.string.OpexgramChatsHeaderModeNever), () -> callback.run(0));
        options.addChecked(current == 1, LocaleController.getString(R.string.OpexgramChatsHeaderModeHolidays), () -> callback.run(1));
        options.addChecked(current == 2, LocaleController.getString(R.string.OpexgramChatsHeaderModeAlways), () -> callback.run(2));
        options.show();
    }

    @Override
    public void onClick(UItem item, View view, int position, float x, float y) {
        int id = item.id;
        if (id == 1) {
            Context ctx = getContext();
            if (ctx == null) {
                return;
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(ctx, getResourceProvider());
            builder.setTitle(LocaleController.getString(R.string.OpexgramChatsHeaderTitleRow));

            EditTextBoldCursor editText = new EditTextBoldCursor(ctx);
            editText.setTextSize(1, 18.0f);
            editText.setTextColor(Theme.getColor(Theme.key_dialogTextBlack, getResourceProvider()));
            editText.setHintTextColor(Theme.getColor(Theme.key_dialogTextHint, getResourceProvider()));
            editText.setHeaderHintColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlueHeader, getResourceProvider()));
            editText.setSingleLine(true);
            editText.setFocusable(true);
            editText.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_SENTENCES);
            editText.setLineColors(
                    Theme.getColor(Theme.key_windowBackgroundWhiteInputField, getResourceProvider()),
                    Theme.getColor(Theme.key_windowBackgroundWhiteInputFieldActivated, getResourceProvider()),
                    Theme.getColor(Theme.key_text_RedRegular, getResourceProvider())
            );
            editText.setHint(ApplicationLoader.applicationContext.getResources().getString(R.string.AppName));
            ff4.b();
            editText.setText(ff4.c);
            editText.setSelection(editText.getText().length());

            FrameLayout container = new FrameLayout(ctx);
            container.addView(editText, LayoutHelper.createFrame(-1, -2, 0, 24, 6, 24, 6));
            builder.setView(container);
            builder.setNegativeButton(LocaleController.getString(R.string.Cancel), null);
            builder.setPositiveButton(LocaleController.getString(R.string.Save), (dialog, which) -> {
                String text = editText.getText() == null ? "" : editText.getText().toString().trim();
                ff4.b();
                ff4.c = text;
                try {
                    ff4.c().edit().putString("title", text).apply();
                } catch (Throwable unused) {
                }
                if (listView != null) {
                    listView.adapter.update(true);
                }
                f();
            });
            builder.show();
            editText.requestFocus();
            AndroidUtilities.showKeyboard(editText);
        } else if (id == 2) {
            ff4.b();
            boolean newVal = !ff4.d;
            ff4.b();
            ff4.d = newVal;
            try {
                ff4.c().edit().putBoolean("centered", newVal).apply();
            } catch (Throwable unused) {
            }
            item.setChecked(newVal);
            if (listView != null) {
                listView.adapter.update(true);
            }
            f();
        } else if (id == 3) {
            ff4.b();
            h(view, ff4.e, val -> {
                if (ff4.d(val, "snow")) {
                    ff4.e = val;
                }
                if (listView != null) {
                    listView.adapter.update(true);
                }
                f();
            });
        } else if (id == 4) {
            ff4.b();
            h(view, ff4.f, val -> {
                if (ff4.d(val, "hat")) {
                    ff4.f = val;
                }
                if (listView != null) {
                    listView.adapter.update(true);
                }
                f();
            });
        } else if (id == 5) {
            boolean newVal = !uf4.i("pinned_downloads", false);
            uf4.y("pinned_downloads", newVal);
            uf4.e();
            item.setChecked(newVal);
            if (listView != null) {
                listView.adapter.update(true);
            }
            f();
        } else if (id == 6) {
            ff4.b();
            boolean newVal = !ff4.g;
            ff4.b();
            ff4.g = newVal;
            try {
                ff4.c().edit().putBoolean("search_in_header", newVal).apply();
            } catch (Throwable unused) {
            }
            item.setChecked(newVal);
            if (listView != null) {
                listView.adapter.update(true);
            }
            f();
        }
    }

    @Override
    public boolean onLongClick(UItem item, View view, int position, float x, float y) {
        return false;
    }

    @Override
    public void onResume() {
        super.onResume();
        if (listView != null) {
            listView.adapter.update(true);
        }
    }
}
