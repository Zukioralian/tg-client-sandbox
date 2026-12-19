package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Shader;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.UserConfig;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.AvatarDrawable;

public final class dn4 {
    public final int a;
    public final ImageReceiver b;
    public final AvatarDrawable c;
    public final Matrix d;
    public final TLRPC.User e;
    public BitmapShader f;
    public Bitmap g;
    public int h;
    public float i;
    public float j;
    public Bitmap k;

    public dn4(View view, int i, e74 e74Var) {
        AvatarDrawable avatarDrawable = new AvatarDrawable();
        this.c = avatarDrawable;
        this.d = new Matrix();
        this.h = -1;
        this.a = i;
        avatarDrawable.setShapeCutByParent(true);
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.b = imageReceiver;
        imageReceiver.setInvalidateAll(true);
        if (e74Var != null) {
            imageReceiver.setDelegate(new xx3(e74Var, (byte) 24));
        }
        TLRPC.User currentUser = UserConfig.getInstance(i).getCurrentUser();
        this.e = currentUser;
        if (currentUser != null) {
            avatarDrawable.setInfo(i, currentUser);
            imageReceiver.setCurrentAccount(i);
            imageReceiver.setForUserOrChat(currentUser, avatarDrawable);
        }
    }

    public final BitmapShader a(float f, float f2, int i) {
        Bitmap bitmap = this.b.getBitmap();
        if (bitmap == null || bitmap.isRecycled() || bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
            Bitmap bitmap2 = this.k;
            if (bitmap2 == null || bitmap2.getWidth() != i) {
                this.k = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
                AvatarDrawable avatarDrawable = this.c;
                avatarDrawable.setBounds(0, 0, i, i);
                avatarDrawable.draw(new Canvas(this.k));
            }
            bitmap = this.k;
        }
        if (this.f == null || this.g != bitmap) {
            this.g = bitmap;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.f = new BitmapShader(bitmap, tileMode, tileMode);
            this.h = -1;
        }
        if (this.h != i || this.i != f || this.j != f2) {
            this.h = i;
            this.i = f;
            this.j = f2;
            float f3 = i;
            float max = Math.max(f3 / bitmap.getWidth(), f3 / bitmap.getHeight());
            Matrix matrix = this.d;
            matrix.setScale(max, max);
            matrix.postTranslate(((f3 - (bitmap.getWidth() * max)) / 2.0f) + f, ((f3 - (bitmap.getHeight() * max)) / 2.0f) + f2);
            this.f.setLocalMatrix(matrix);
        }
        return this.f;
    }
}
