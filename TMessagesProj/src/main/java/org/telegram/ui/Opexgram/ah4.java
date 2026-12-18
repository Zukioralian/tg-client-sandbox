package org.telegram.ui.Opexgram;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.Bulletin;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

import java.util.ArrayList;

public final class ah4 extends UniversalFragment {
    public zg4 a;
    public Bulletin b;

    @Override
    public View createView(Context context) {
        FrameLayout root = (FrameLayout) super.createView(context);
        zg4 preview = new zg4(context, getResourceProvider());
        this.a = preview;
        sg4.b();
        preview.a(sg4.b, false);
        root.addView(this.a, LayoutHelper.createFrame(-1, 176, Gravity.TOP));
        listView.setSections();
        listView.setClipToPadding(true);
        listView.setPadding(0, AndroidUtilities.dp(176.0f), 0, 0);
        int unused = xg4.a;
        Utilities.globalQueue.postRunnable(new tf4((byte) 1));
        return root;
    }

    public final void f(String title, String subtitle) {
        if (b != null) {
            b.hide();
            b = null;
        }
        BulletinFactory bf = BulletinFactory.of(this);
        Bulletin bulletin;
        if (subtitle == null) {
            bulletin = bf.createSimpleBulletin(
                    R.raw.chats_infotip,
                    title,
                    LocaleController.getString(R.string.OpexgramRestart),
                    8000,
                    () -> sa4.c(getParentActivity())
            );
        } else {
            bulletin = bf.createSimpleBulletin(
                    R.raw.chats_infotip,
                    title,
                    subtitle,
                    LocaleController.getString(R.string.OpexgramRestart),
                    () -> sa4.c(getParentActivity())
            ).setDuration(8000);
        }
        b = bulletin;
        bulletin.show();
    }

    @Override
    protected void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        sg4.b();
        String current = sg4.b;
        items.add(UItem.asHeader(LocaleController.getString(R.string.OpexgramFontChoose)));

        UItem sysItem = UItem.ofFactory(pg4.class);
        sysItem.id = 100;
        sysItem.object = "system";
        sysItem.text = LocaleController.getString(R.string.OpexgramFontSystem);
        sysItem.checked = "system".equals(current);
        items.add(sysItem);

        for (int i = 0; i < og4.h.length; i++) {
            og4 font = og4.h[i];
            UItem item = UItem.ofFactory(pg4.class);
            item.id = i + 101;
            item.object = font.a;
            item.text = font.b;
            item.checked = font.a.equals(current);
            items.add(item);
        }

        ArrayList<og4> customFonts = new ArrayList<>();
        sg4.b();
        for (rg4 custom : sg4.c) {
            if (og4.a(custom.a).isFile()) {
                customFonts.add(new og4(custom));
            }
        }
        for (int i = 0; i < customFonts.size(); i++) {
            og4 font = customFonts.get(i);
            UItem item = UItem.ofFactory(pg4.class);
            item.id = i + 1000;
            item.object = font.a;
            item.text = font.b;
            item.checked = font.a.equals(current);
            items.add(item);
        }

        items.add(UItem.asButton(1, R.drawable.msg_add, LocaleController.getString(R.string.OpexgramFontAdd)).accent());
        items.add(UItem.asShadow(LocaleController.getString(R.string.OpexgramFontInfo)));
    }

    public final void g(String fontId) {
        og4 active = bh4.d;
        String activeId = active == null ? "system" : active.a;
        if (fontId.equals(activeId)) {
            if (b != null) {
                b.hide();
                b = null;
            }
            return;
        }
        f(LocaleController.getString(R.string.OpexgramFontRestartHint), null);
    }

    @Override
    protected CharSequence getTitle() {
        return LocaleController.getString(R.string.OpexgramFont);
    }

    @Override
    public void onActivityResultFragment(int requestCode, int resultCode, Intent data) {
        super.onActivityResultFragment(requestCode, resultCode, data);
        if (requestCode == 0x1268 && resultCode == -1 && data != null && data.getData() != null) {
            Uri uri = data.getData();
            kc4 callback = new kc4(this, (byte) 1);
            int unused = xg4.a;
            Utilities.globalQueue.postRunnable(new ra4(uri, callback, (byte) 19));
        }
    }

    @Override
    protected void onClick(UItem item, View view, int position, float x, float y) {
        if (item.id == 1) {
            String title = LocaleController.getString(R.string.OpexgramFontAdd);
            int unused = xg4.a;
            try {
                Intent intent = new Intent("android.intent.action.GET_CONTENT");
                intent.addCategory("android.intent.category.OPENABLE");
                intent.setType("*/*");
                startActivityForResult(Intent.createChooser(intent, title), 0x1268);
            } catch (Throwable e) {
                FileLog.e("OpexgramFontImport: the file picker is not available", e);
            }
            return;
        }
        if (item.object instanceof String) {
            String fontId = (String) item.object;
            sg4.b();
            if (!fontId.equals(sg4.b)) {
                sg4.d(fontId);
                if (a != null) {
                    a.a(fontId, true);
                }
                if (listView != null) {
                    listView.adapter.update(true);
                }
                g(fontId);
            }
        }
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        synchronized (bh4.class) {
            bh4.h.clear();
        }
    }

    @Override
    protected boolean onLongClick(UItem item, View view, int position, float x, float y) {
        if (item.object instanceof String && listView != null) {
            og4 font = og4.b((String) item.object);
            if (font != null && font.c) {
                ItemOptions.makeOptions(this, listView, view)
                        .add(R.drawable.msg_delete, LocaleController.getString(R.string.Delete), true, new ra4(this, font, (byte) 21))
                        .show();
                return true;
            }
        }
        return false;
    }

    @Override
    public void onResume() {
        super.onResume();
        sg4.b();
        g(sg4.b);
    }
}
