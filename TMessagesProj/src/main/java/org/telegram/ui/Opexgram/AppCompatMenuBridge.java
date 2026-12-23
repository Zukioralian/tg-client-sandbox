package org.telegram.ui.Opexgram;

import android.content.Context;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.view.menu.SubMenuBuilder;
import java.lang.ref.WeakReference;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/** Keeps the recovered menu model authoritative while AndroidX owns its presentation. */
final class AppCompatMenuBridge extends MenuBuilder {
    private static final WeakHashMap<zl3, WeakReference<AppCompatMenuBridge>> menus = new WeakHashMap<>();
    final Node node;
    private final WeakHashMap<MenuItemImpl, em3> originals = new WeakHashMap<>();
    private final WeakHashMap<zl3, WeakReference<Node>> nodes = new WeakHashMap<>();
    private int sourceSyncDepth;
    private em3 actionItem;

    static AppCompatMenuBridge obtain(zl3 source) {
        WeakReference<AppCompatMenuBridge> reference = menus.get(source);
        AppCompatMenuBridge menu = reference != null ? reference.get() : null;
        if (menu == null) {
            menu = new AppCompatMenuBridge(source);
            menus.put(source, new WeakReference<>(menu));
        }
        return menu;
    }

    private AppCompatMenuBridge(zl3 source) {
        super(source.a);
        node = new Node(this, source, this);
    }

    static zl3 original(MenuBuilder menu) {
        return menu instanceof AppCompatMenuBridge ? ((AppCompatMenuBridge) menu).node.source
                : ((RenderedSubMenu) menu).node.source;
    }

    @Override public void addMenuPresenter(MenuPresenter presenter, Context context) {
        super.addMenuPresenter(node.wrap(presenter), context);
    }

    @Override public void removeMenuPresenter(MenuPresenter presenter) {
        MenuPresenter wrapped;
        while ((wrapped = node.unwrap(presenter)) != null) {
            super.removeMenuPresenter(wrapped);
        }
        super.removeMenuPresenter(presenter);
    }

    @Override public boolean performItemAction(MenuItem item, MenuPresenter preferred, int flags) {
        return node.perform(item, preferred, flags);
    }

    @Override public void close() {
        node.source.close();
    }

    @Override public boolean performShortcut(int keyCode, KeyEvent event, int flags) {
        return node.source.performShortcut(keyCode, event, flags);
    }

    @Override public boolean isShortcutKey(int keyCode, KeyEvent event) {
        return node.source.isShortcutKey(keyCode, event);
    }

    @Override public void changeMenuMode() {
        if (node.source.e != null) {
            node.source.e.i(node.source);
        }
    }

    @Override public boolean expandItemActionView(MenuItemImpl item) {
        return originals.get(item).expandActionView();
    }

    @Override public boolean collapseItemActionView(MenuItemImpl item) {
        return originals.get(item).collapseActionView();
    }

    private Node nodeFor(zl3 source) {
        WeakReference<Node> reference = nodes.get(source);
        return reference != null ? reference.get() : null;
    }

    private MenuItemImpl rendered(em3 original) {
        Node owner = nodeFor(original.n);
        MenuItemImpl item = owner != null ? owner.items.get(original) : null;
        if (item != null) {
            return item;
        }
        // A presenter may still own a removed, expanded item or an open submenu.
        for (Map.Entry<MenuItemImpl, em3> entry : originals.entrySet()) {
            if (entry.getValue() == original) {
                return entry.getKey();
            }
        }
        return null;
    }

    private boolean expandRendered(em3 original) {
        em3 previous = actionItem;
        actionItem = original;
        try {
            return super.expandItemActionView(rendered(original));
        } finally {
            actionItem = previous;
        }
    }

    private boolean collapseRendered(em3 original) {
        em3 previous = actionItem;
        actionItem = original;
        try {
            return super.collapseItemActionView(rendered(original));
        } finally {
            actionItem = previous;
        }
    }

    private void synchronizeExpandedState() {
        if (sourceSyncDepth != 0 || node == null) {
            return;
        }
        em3 original = actionItem != null ? actionItem : node.source.v;
        if (original != null) {
            MenuItemImpl item = rendered(original);
            if (item != null && original.C != item.isActionViewExpanded()) {
                original.C = item.isActionViewExpanded();
                original.n.p(false);
            }
        }
    }

    @Override public void onItemsChanged(boolean structureChanged) {
        synchronizeExpandedState();
        super.onItemsChanged(structureChanged);
    }

    private static final class RenderedSubMenu extends SubMenuBuilder {
        final Node node;

        RenderedSubMenu(AppCompatMenuBridge root, Node parent, fa6 source, MenuItemImpl item) {
            super(source.a, parent.target, item);
            node = new Node(root, source, this);
        }

        @Override public void onItemsChanged(boolean structureChanged) {
            if (node != null) {
                node.root.synchronizeExpandedState();
            }
            super.onItemsChanged(structureChanged);
        }

        @Override public void addMenuPresenter(MenuPresenter presenter, Context context) {
            super.addMenuPresenter(node.wrap(presenter), context);
        }

        @Override public void removeMenuPresenter(MenuPresenter presenter) {
            MenuPresenter wrapped;
            while ((wrapped = node.unwrap(presenter)) != null) {
                super.removeMenuPresenter(wrapped);
            }
            super.removeMenuPresenter(presenter);
        }

        @Override public boolean performItemAction(MenuItem item, MenuPresenter preferred, int flags) {
            return node.perform(item, preferred, flags);
        }

        @Override public void close() {
            node.source.close();
        }

        @Override public boolean performShortcut(int keyCode, KeyEvent event, int flags) {
            return node.source.performShortcut(keyCode, event, flags);
        }

        @Override public boolean isShortcutKey(int keyCode, KeyEvent event) {
            return node.source.isShortcutKey(keyCode, event);
        }

        @Override public void changeMenuMode() {
            if (node.source.e != null) {
                node.source.e.i(node.source);
            }
        }
    }

    private static final class Node implements tm3 {
        final AppCompatMenuBridge root;
        final zl3 source;
        final MenuBuilder target;
        final IdentityHashMap<em3, MenuItemImpl> items = new IdentityHashMap<>();
        final CopyOnWriteArrayList<ForwardingPresenter> presenters = new CopyOnWriteArrayList<>();
        boolean updating;
        boolean actionItemsFlagged;
        sm3 callback;
        MenuPresenter preferred;

        Node(AppCompatMenuBridge root, zl3 source, MenuBuilder target) {
            this.root = root;
            this.source = source;
            this.target = target;
            root.nodes.put(source, new WeakReference<>(this));
            source.b(this, source.a);
        }

        MenuPresenter wrap(MenuPresenter presenter) {
            ForwardingPresenter wrapper = new ForwardingPresenter(this, presenter);
            presenters.add(wrapper);
            if (callback != null) {
                wrapper.setCallback(AppCompatWidgetBridge.presenterCallback(callback));
            }
            return wrapper;
        }

        MenuPresenter unwrap(MenuPresenter presenter) {
            for (int i = presenters.size() - 1; i >= 0; i--) {
                ForwardingPresenter wrapper = presenters.get(i);
                if (wrapper == presenter || wrapper.delegate.get() == presenter) {
                    presenters.remove(i);
                    return wrapper;
                }
            }
            return null;
        }

        boolean perform(MenuItem item, MenuPresenter presenter, int flags) {
            MenuPresenter previous = preferred;
            preferred = presenter;
            try {
                return source.q(item == null ? null : root.originals.get((MenuItemImpl) item), this, flags);
            } finally {
                preferred = previous;
            }
        }

        private RenderedSubMenu subMenu(fa6 source) {
            Node parent = root.nodeFor(source.z);
            parent.i();
            MenuItemImpl item = parent.items.get(source.A);
            return (RenderedSubMenu) item.getSubMenu();
        }

        @Override public boolean b(fa6 subMenu) {
            RenderedSubMenu rendered = subMenu(subMenu);
            if (preferred != null && preferred.onSubMenuSelected(rendered)) {
                return true;
            }
            for (ForwardingPresenter wrapper : presenters) {
                MenuPresenter presenter = wrapper.delegate.get();
                if (presenter != null && presenter != preferred && presenter.onSubMenuSelected(rendered)) {
                    return true;
                }
            }
            return false;
        }

        @Override public void c(zl3 menu, boolean all) {
            target.close(all);
        }

        @Override public boolean d() {
            target.flagActionItems();
            return actionItemsFlagged;
        }

        @Override public boolean f(em3 item) {
            boolean collapsed = root.collapseRendered(item);
            if (collapsed) {
                item.C = false;
                item.n.p(false);
            }
            return collapsed;
        }

        @Override public void g(sm3 callback) {
            this.callback = callback;
            for (ForwardingPresenter presenter : presenters) {
                presenter.setCallback(AppCompatWidgetBridge.presenterCallback(callback));
            }
        }

        @Override public boolean h(em3 item) {
            i();
            boolean expanded = root.expandRendered(item);
            if (expanded) {
                item.C = true;
                item.n.p(false);
            }
            return expanded;
        }

        @Override public void i() {
            if (updating) {
                return;
            }
            updating = true;
            actionItemsFlagged = false;
            root.sourceSyncDepth++;
            target.stopDispatchingItemsChanged();
            try {
                for (int index = target.size() - 1; index >= 0; index--) {
                    MenuItemImpl item = (MenuItemImpl) target.getItem(index);
                    em3 original = root.originals.get(item);
                    if (!source.f.contains(original)) {
                        target.removeItemAt(index);
                        items.remove(original);
                    }
                }
                for (int index = 0; index < source.size(); index++) {
                    em3 original = (em3) source.getItem(index);
                    MenuItemImpl item = items.get(original);
                    if (item == null) {
                        item = (MenuItemImpl) target.add(original.b, original.a, original.c, original.e);
                        items.put(original, item);
                        root.originals.put(item, original);
                    }
                    item.setTitle(original.getTitle());
                    item.setTitleCondensed(original.f);
                    item.setIcon(original.getIcon());
                    item.setIconTintList(original.getIconTintList());
                    item.setIconTintMode(original.getIconTintMode());
                    item.setCheckable(original.isCheckable());
                    item.setExclusiveCheckable((original.x & 4) != 0);
                    item.setChecked(original.isChecked());
                    item.setVisible(original.isVisible());
                    item.setEnabled(original.isEnabled());
                    item.setShortcut(original.h, original.j, original.i, original.k);
                    item.setContentDescription(original.q);
                    item.setTooltipText(original.r);
                    item.setShowAsAction(original.y);
                    if (original.A != null) {
                        androidx.core.view.ActionProvider provider = item.getSupportActionProvider();
                        if (!(provider instanceof Provider) || ((Provider) provider).source != original.A) {
                            item.setSupportActionProvider(new Provider(original));
                        }
                    } else if (item.getSupportActionProvider() != null || item.getActionView() != original.z) {
                        item.setActionView(original.z);
                    }
                    if (item.isActionViewExpanded() != original.C) {
                        item.setActionViewExpanded(original.C);
                    }
                    if (original.o != null) {
                        if (!item.hasSubMenu() || ((RenderedSubMenu) item.getSubMenu()).node.source != original.o) {
                            item.setSubMenu(new RenderedSubMenu(root, this, original.o, item));
                        }
                        RenderedSubMenu child = (RenderedSubMenu) item.getSubMenu();
                        child.clearHeader();
                        if (original.o.o != null) {
                            child.setHeaderView(original.o.o);
                        } else {
                            child.setHeaderTitle(original.o.m);
                            child.setHeaderIcon(original.o.n);
                        }
                        child.node.i();
                    }
                }
                target.setQwertyMode(source.n());
                target.setShortcutsVisible(source.o());
                target.setGroupDividerEnabled(source.m());
                target.setOverrideVisibleItems(source.x);
            } finally {
                root.sourceSyncDepth--;
                // Keep the reentrancy guard while presenters consume the newly published model.
                try {
                    target.startDispatchingItemsChanged();
                } finally {
                    updating = false;
                }
            }
        }

        @Override public void j(Context context, zl3 menu) {
            i();
        }

        boolean firstPresenter(ForwardingPresenter presenter) {
            for (ForwardingPresenter candidate : presenters) {
                if (candidate.delegate.get() != null) {
                    return candidate == presenter;
                }
            }
            return false;
        }
    }

    private static final class Provider extends androidx.core.view.ActionProvider {
        final em3 item;
        final fm3 source;

        Provider(em3 item) {
            super(item.n.a);
            this.item = item;
            source = item.A;
        }

        @Override public View onCreateActionView() { return item.getActionView(); }
        @Override public View onCreateActionView(MenuItem ignored) { return item.getActionView(); }
        @Override public boolean onPerformDefaultAction() { return source.a.onPerformDefaultAction(); }
        @Override public boolean hasSubMenu() { return source.a.hasSubMenu(); }
        @Override public boolean overridesItemVisibility() { return source.a.overridesItemVisibility(); }
        @Override public boolean isVisible() { return source.a.isVisible(); }
        @Override public void onPrepareSubMenu(android.view.SubMenu menu) {
            source.a.onPrepareSubMenu((android.view.SubMenu) original((MenuBuilder) menu));
        }
    }

    private static final class ForwardingPresenter implements MenuPresenter {
        final Node node;
        final WeakReference<MenuPresenter> delegate;

        ForwardingPresenter(Node node, MenuPresenter presenter) {
            this.node = node;
            delegate = new WeakReference<>(presenter);
        }

        private MenuPresenter presenter() {
            MenuPresenter presenter = delegate.get();
            if (presenter == null) {
                node.target.removeMenuPresenter(this);
            }
            return presenter;
        }

        @Override public void initForMenu(Context context, MenuBuilder menu) {
            MenuPresenter presenter = presenter();
            if (presenter != null) presenter.initForMenu(context, menu);
        }
        @Override public MenuView getMenuView(ViewGroup root) {
            MenuPresenter presenter = presenter();
            return presenter != null ? presenter.getMenuView(root) : null;
        }
        @Override public void updateMenuView(boolean cleared) {
            MenuPresenter presenter = presenter();
            if (presenter != null) presenter.updateMenuView(cleared);
        }
        @Override public void setCallback(Callback callback) {
            MenuPresenter presenter = presenter();
            if (presenter != null) presenter.setCallback(callback);
        }
        @Override public boolean onSubMenuSelected(SubMenuBuilder subMenu) {
            MenuPresenter presenter = presenter();
            return presenter != null && presenter.onSubMenuSelected(subMenu);
        }
        @Override public void onCloseMenu(MenuBuilder menu, boolean all) {
            if (node.firstPresenter(this)) {
                node.source.c(all);
            }
            MenuPresenter presenter = presenter();
            if (presenter != null) presenter.onCloseMenu(menu, all);
        }
        @Override public boolean flagActionItems() {
            MenuPresenter presenter = presenter();
            boolean flagged = presenter != null && presenter.flagActionItems();
            node.actionItemsFlagged |= flagged;
            if (flagged) {
                for (Map.Entry<em3, MenuItemImpl> entry : node.items.entrySet()) {
                    entry.getKey().f(entry.getValue().isActionButton());
                }
                node.source.k = true;
            }
            return flagged;
        }
        @Override public boolean expandItemActionView(MenuBuilder menu, MenuItemImpl item) {
            MenuPresenter presenter = presenter();
            return presenter != null && presenter.expandItemActionView(menu, item);
        }
        @Override public boolean collapseItemActionView(MenuBuilder menu, MenuItemImpl item) {
            MenuPresenter presenter = presenter();
            return presenter != null && presenter.collapseItemActionView(menu, item);
        }
        @Override public int getId() {
            MenuPresenter presenter = presenter();
            return presenter != null ? presenter.getId() : 0;
        }
        @Override public Parcelable onSaveInstanceState() {
            MenuPresenter presenter = presenter();
            return presenter != null ? presenter.onSaveInstanceState() : null;
        }
        @Override public void onRestoreInstanceState(Parcelable state) {
            MenuPresenter presenter = presenter();
            if (presenter != null) presenter.onRestoreInstanceState(state);
        }
    }
}
