package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.Paint.Painting;
import org.telegram.ui.Components.Paint.Path;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SelectAnimatedEmojiDialog;
import org.telegram.ui.Stories.StoriesController;
import org.telegram.ui.Stories.StoriesStorage;

public final /* synthetic */ class kj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ kj3(ProfileActivity profileActivity, TLRPC.User user, String str, boolean z, boolean z2) {
        this.a = (byte) 2;
        this.d = profileActivity;
        this.e = user;
        this.f = str;
        this.b = z;
        this.c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.f;
        boolean z = this.c;
        boolean z2 = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                rh3 rh3Var = (rh3) obj;
                wi3 wi3Var = ((pj3) ((lj3) obj3).d).i;
                wi3Var.t();
                ky4 ky4Var = wi3Var.t;
                uv8.b(ky4Var, (sh3) obj2);
                int g = ky4Var.g();
                if (z2) {
                    if (g == 1) {
                        if (ky4Var.f0(2)) {
                            ky4Var.a();
                        }
                    } else if (g == 4 && ky4Var.f0(4)) {
                        ky4Var.w();
                    }
                }
                if (z && ky4Var.f0(1)) {
                    ky4Var.play();
                }
                ux4 ux4Var = new ux4();
                ux4Var.a.d(31, 2);
                ux4Var.a(1, z);
                ux4Var.b();
                wi3Var.n(rh3Var);
                break;
            case 1:
                Painting.i((Painting) obj3, (Path) obj2, z2, z, (Runnable) obj);
                break;
            case 2:
                ProfileActivity.e0((ProfileActivity) obj3, (TLRPC.User) obj2, (String) obj, z2, z);
                break;
            case 3:
                SelectAnimatedEmojiDialog.F((SelectAnimatedEmojiDialog) obj3, (String) obj2, z2, z, (String[]) obj);
                break;
            case 4:
                StoriesController.v((StoriesController) obj3, z2, (TL_stories.TL_stories_getAllStories) obj2, (TLObject) obj, z);
                break;
            case 5:
                StoriesStorage.q((StoriesStorage) obj3, (ArrayList) obj2, z2, z, (Runnable) obj);
                break;
            default:
                Theme.m((String[]) obj3, (Theme.ThemeInfo) obj2, z2, z, (Runnable) obj);
                break;
        }
    }

    public /* synthetic */ kj3(Object obj, Object obj2, boolean z, boolean z2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
        this.f = obj3;
    }

    public /* synthetic */ kj3(StoriesController storiesController, boolean z, TL_stories.TL_stories_getAllStories tL_stories_getAllStories, TLObject tLObject, boolean z2) {
        this.a = (byte) 4;
        this.d = storiesController;
        this.b = z;
        this.e = tL_stories_getAllStories;
        this.f = tLObject;
        this.c = z2;
    }
}
