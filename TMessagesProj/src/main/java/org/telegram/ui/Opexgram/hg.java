package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

public class hg extends ImageView {
    public final gf a;
    public final gg b;
    public boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hg(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        rg6.a(context);
        this.c = false;
        qf6.a(getContext(), this);
        gf gfVar = new gf(this);
        this.a = gfVar;
        gfVar.f(attributeSet, i);
        gg ggVar = new gg(this);
        this.b = ggVar;
        ggVar.r(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        gf gfVar = this.a;
        if (gfVar != null) {
            gfVar.b();
        }
        gg ggVar = this.b;
        if (ggVar != null) {
            ggVar.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        gf gfVar = this.a;
        if (gfVar != null) {
            return gfVar.d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        gf gfVar = this.a;
        if (gfVar != null) {
            return gfVar.e();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        lj3 lj3Var;
        gg ggVar = this.b;
        if (ggVar == null || (lj3Var = (lj3) ggVar.d) == null) {
            return null;
        }
        return (ColorStateList) lj3Var.c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        lj3 lj3Var;
        gg ggVar = this.b;
        if (ggVar == null || (lj3Var = (lj3) ggVar.d) == null) {
            return null;
        }
        return (PorterDuff.Mode) lj3Var.d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.b.c).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        gf gfVar = this.a;
        if (gfVar != null) {
            gfVar.g();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        gf gfVar = this.a;
        if (gfVar != null) {
            gfVar.h(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        gg ggVar = this.b;
        if (ggVar != null) {
            ggVar.b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        gg ggVar = this.b;
        if (ggVar != null && drawable != null && !this.c) {
            ggVar.b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (ggVar != null) {
            ggVar.b();
            if (this.c) {
                return;
            }
            ImageView imageView = (ImageView) ggVar.c;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(ggVar.b);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        gg ggVar = this.b;
        if (ggVar != null) {
            ImageView imageView = (ImageView) ggVar.c;
            if (i != 0) {
                Drawable a = ev7.a(imageView.getContext(), i);
                if (a != null) {
                    zk1.a(a);
                }
                imageView.setImageDrawable(a);
            } else {
                imageView.setImageDrawable(null);
            }
            ggVar.b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        gg ggVar = this.b;
        if (ggVar != null) {
            ggVar.b();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        gf gfVar = this.a;
        if (gfVar != null) {
            gfVar.l(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        gf gfVar = this.a;
        if (gfVar != null) {
            gfVar.m(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        gg ggVar = this.b;
        if (ggVar != null) {
            lj3 lj3Var = (lj3) ggVar.d;
            if (lj3Var == null) {
                lj3Var = new lj3();
                ggVar.d = lj3Var;
            }
            lj3Var.c = colorStateList;
            lj3Var.b = true;
            ggVar.b();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        gg ggVar = this.b;
        if (ggVar != null) {
            lj3 lj3Var = (lj3) ggVar.d;
            if (lj3Var == null) {
                lj3Var = new lj3();
                ggVar.d = lj3Var;
            }
            lj3Var.d = mode;
            lj3Var.a = true;
            ggVar.b();
        }
    }
}
