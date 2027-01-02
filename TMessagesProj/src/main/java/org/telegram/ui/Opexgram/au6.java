package org.telegram.ui.Opexgram;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import androidx.car.app.navigation.model.Maneuver;
import java.io.IOException;
import java.util.ArrayDeque;
import org.telegram.tgnet.ConnectionsManager;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public final class au6 extends rt6 {
    public static final PorterDuff.Mode p = PorterDuff.Mode.SRC_IN;
    public yt6 b;
    public PorterDuffColorFilter c;
    public ColorFilter d;
    public boolean e;
    public boolean f;
    public final float[] h;
    public final Matrix l;
    public final Rect n;

    public au6() {
        this.f = true;
        this.h = new float[9];
        this.l = new Matrix();
        this.n = new Rect();
        yt6 yt6Var = new yt6();
        yt6Var.c = null;
        yt6Var.d = p;
        yt6Var.b = new xt6();
        this.b = yt6Var;
    }

    public static au6 a(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            au6 au6Var = new au6();
            ThreadLocal threadLocal = fe5.a;
            au6Var.a = resources.getDrawable(i, theme);
            new zt6(au6Var.a.getConstantState());
            return au6Var;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    au6 au6Var2 = new au6();
                    au6Var2.inflate(resources, xml, asAttributeSet, theme);
                    return au6Var2;
                }
            } while (next != 1);
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e) {
            Log.e("VectorDrawableCompat", "parser error", e);
            return null;
        } catch (XmlPullParserException e2) {
            Log.e("VectorDrawableCompat", "parser error", e2);
            return null;
        }
    }

    public final PorterDuffColorFilter b(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.a;
        if (drawable == null) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.n;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.d;
        if (colorFilter == null) {
            colorFilter = this.c;
        }
        Matrix matrix = this.l;
        canvas.getMatrix(matrix);
        float[] fArr = this.h;
        matrix.getValues(fArr);
        float abs = Math.abs(fArr[0]);
        float abs2 = Math.abs(fArr[4]);
        float abs3 = Math.abs(fArr[1]);
        float abs4 = Math.abs(fArr[3]);
        if (abs3 != 0.0f || abs4 != 0.0f) {
            abs = 1.0f;
            abs2 = 1.0f;
        }
        int width = (int) (rect.width() * abs);
        int min = Math.min(ConnectionsManager.RequestFlagListenAfterCancel, width);
        int min2 = Math.min(ConnectionsManager.RequestFlagListenAfterCancel, (int) (rect.height() * abs2));
        if (min <= 0 || min2 <= 0) {
            return;
        }
        int save = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && getLayoutDirection() == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        yt6 yt6Var = this.b;
        Bitmap bitmap = yt6Var.f;
        if (bitmap == null || min != bitmap.getWidth() || min2 != yt6Var.f.getHeight()) {
            yt6Var.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
            yt6Var.k = true;
        }
        boolean z = this.f;
        yt6 yt6Var2 = this.b;
        if (!z) {
            yt6Var2.f.eraseColor(0);
            Canvas canvas2 = new Canvas(yt6Var2.f);
            xt6 xt6Var = yt6Var2.b;
            xt6Var.a(xt6Var.g, xt6.p, canvas2, min, min2);
        } else if (yt6Var2.k || yt6Var2.g != yt6Var2.c || yt6Var2.h != yt6Var2.d || yt6Var2.j != yt6Var2.e || yt6Var2.i != yt6Var2.b.getRootAlpha()) {
            yt6 yt6Var3 = this.b;
            yt6Var3.f.eraseColor(0);
            Canvas canvas3 = new Canvas(yt6Var3.f);
            xt6 xt6Var2 = yt6Var3.b;
            xt6Var2.a(xt6Var2.g, xt6.p, canvas3, min, min2);
            yt6 yt6Var4 = this.b;
            yt6Var4.g = yt6Var4.c;
            yt6Var4.h = yt6Var4.d;
            yt6Var4.i = yt6Var4.b.getRootAlpha();
            yt6Var4.j = yt6Var4.e;
            yt6Var4.k = false;
        }
        yt6 yt6Var5 = this.b;
        if (yt6Var5.b.getRootAlpha() < 255 || colorFilter != null) {
            if (yt6Var5.l == null) {
                Paint paint2 = new Paint();
                yt6Var5.l = paint2;
                paint2.setFilterBitmap(true);
            }
            yt6Var5.l.setAlpha(yt6Var5.b.getRootAlpha());
            yt6Var5.l.setColorFilter(colorFilter);
            paint = yt6Var5.l;
        } else {
            paint = null;
        }
        canvas.drawBitmap(yt6Var5.f, (Rect) null, rect, paint);
        canvas.restoreToCount(save);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.a;
        return drawable != null ? drawable.getAlpha() : this.b.b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.b.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.a;
        return drawable != null ? drawable.getColorFilter() : this.d;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.a != null && Build.VERSION.SDK_INT >= 24) {
            return new zt6(this.a.getConstantState());
        }
        this.b.a = getChangingConfigurations();
        return this.b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.b.b.i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.b.b.h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        try {
        int i;
        int i2;
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        yt6 yt6Var = this.b;
        yt6Var.b = new xt6();
        TypedArray d = z29.d(resources, theme, attributeSet, q90.a);
        yt6 yt6Var2 = this.b;
        xt6 xt6Var = yt6Var2.b;
        int i3 = !z29.c(xmlPullParser, "tintMode") ? -1 : d.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (i3 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i3 != 5) {
            if (i3 != 9) {
                switch (i3) {
                    case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        yt6Var2.d = mode;
        ColorStateList colorStateList = null;
        int i4 = 1;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "tint") != null) {
            TypedValue typedValue = new TypedValue();
            d.getValue(1, typedValue);
            int i5 = typedValue.type;
            if (i5 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
            if (i5 < 28 || i5 > 31) {
                Resources resources2 = d.getResources();
                int resourceId = d.getResourceId(1, 0);
                try {
                    colorStateList = androidx.core.content.res.ColorStateListInflaterCompat.createFromXml(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
                }
            } else {
                colorStateList = ColorStateList.valueOf(typedValue.data);
            }
        }
        ColorStateList colorStateList2 = colorStateList;
        if (colorStateList2 != null) {
            yt6Var2.c = colorStateList2;
        }
        boolean z = yt6Var2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = d.getBoolean(5, z);
        }
        yt6Var2.e = z;
        float f = xt6Var.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = d.getFloat(7, f);
        }
        xt6Var.j = f;
        float f2 = xt6Var.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = d.getFloat(8, f2);
        }
        xt6Var.k = f2;
        if (xt6Var.j <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f2 <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        xt6Var.h = d.getDimension(3, xt6Var.h);
        float dimension = d.getDimension(2, xt6Var.i);
        xt6Var.i = dimension;
        if (xt6Var.h <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = xt6Var.getAlpha();
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
            alpha = d.getFloat(4, alpha);
        }
        xt6Var.setAlpha(alpha);
        String string = d.getString(0);
        if (string != null) {
            xt6Var.m = string;
            xt6Var.o.put(string, xt6Var);
        }
        d.recycle();
        yt6Var.a = getChangingConfigurations();
        yt6Var.k = true;
        yt6 yt6Var3 = this.b;
        xt6 xt6Var2 = yt6Var3.b;
        ArrayDeque arrayDeque = new ArrayDeque();
        ut6 ut6Var = xt6Var2.g;
        qi qiVar = xt6Var2.o;
        arrayDeque.push(ut6Var);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z2 = true;
        while (eventType != i4 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                ut6 ut6Var2 = (ut6) arrayDeque.peek();
                i = depth;
                if ("path".equals(name)) {
                    tt6 tt6Var = new tt6();
                    tt6Var.e = 0.0f;
                    tt6Var.g = 1.0f;
                    tt6Var.h = 1.0f;
                    tt6Var.i = 0.0f;
                    tt6Var.j = 1.0f;
                    tt6Var.k = 0.0f;
                    Paint.Cap cap = Paint.Cap.BUTT;
                    tt6Var.l = cap;
                    Paint.Join join = Paint.Join.MITER;
                    tt6Var.m = join;
                    tt6Var.n = 4.0f;
                    TypedArray d2 = z29.d(resources, theme, attributeSet, q90.c);
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        String string2 = d2.getString(0);
                        if (string2 != null) {
                            tt6Var.b = string2;
                        }
                        String string3 = d2.getString(2);
                        if (string3 != null) {
                            tt6Var.a = my8.c(string3);
                        }
                        tt6Var.f = z29.a(d2, xmlPullParser, theme, "fillColor", 1);
                        float f3 = tt6Var.h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                            f3 = d2.getFloat(12, f3);
                        }
                        tt6Var.h = f3;
                        int i6 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? d2.getInt(8, -1) : -1;
                        tt6Var.l = i6 != 0 ? i6 != 1 ? i6 != 2 ? tt6Var.l : Paint.Cap.SQUARE : Paint.Cap.ROUND : cap;
                        int i7 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? d2.getInt(9, -1) : -1;
                        tt6Var.m = i7 != 0 ? i7 != 1 ? i7 != 2 ? tt6Var.m : Paint.Join.BEVEL : Paint.Join.ROUND : join;
                        float f4 = tt6Var.n;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                            f4 = d2.getFloat(10, f4);
                        }
                        tt6Var.n = f4;
                        tt6Var.d = z29.a(d2, xmlPullParser, theme, "strokeColor", 3);
                        float f5 = tt6Var.g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                            f5 = d2.getFloat(11, f5);
                        }
                        tt6Var.g = f5;
                        float f6 = tt6Var.e;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                            f6 = d2.getFloat(4, f6);
                        }
                        tt6Var.e = f6;
                        float f7 = tt6Var.j;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                            f7 = d2.getFloat(6, f7);
                        }
                        tt6Var.j = f7;
                        float f8 = tt6Var.k;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                            f8 = d2.getFloat(7, f8);
                        }
                        tt6Var.k = f8;
                        float f9 = tt6Var.i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                            f9 = d2.getFloat(5, f9);
                        }
                        tt6Var.i = f9;
                        int i8 = tt6Var.c;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                            i8 = d2.getInt(13, i8);
                        }
                        tt6Var.c = i8;
                    }
                    d2.recycle();
                    ut6Var2.b.add(tt6Var);
                    if (tt6Var.getPathName() != null) {
                        qiVar.put(tt6Var.getPathName(), tt6Var);
                    }
                    yt6Var3.a = yt6Var3.a;
                    z2 = false;
                } else if ("clip-path".equals(name)) {
                    st6 st6Var = new st6();
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        TypedArray d3 = z29.d(resources, theme, attributeSet, q90.d);
                        String string4 = d3.getString(0);
                        if (string4 != null) {
                            st6Var.b = string4;
                        }
                        String string5 = d3.getString(1);
                        if (string5 != null) {
                            st6Var.a = my8.c(string5);
                        }
                        st6Var.c = !z29.c(xmlPullParser, "fillType") ? 0 : d3.getInt(2, 0);
                        d3.recycle();
                    }
                    ut6Var2.b.add(st6Var);
                    if (st6Var.getPathName() != null) {
                        qiVar.put(st6Var.getPathName(), st6Var);
                    }
                    yt6Var3.a = yt6Var3.a;
                } else if ("group".equals(name)) {
                    ut6 ut6Var3 = new ut6();
                    TypedArray d4 = z29.d(resources, theme, attributeSet, q90.b);
                    float f10 = ut6Var3.c;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                        f10 = d4.getFloat(5, f10);
                    }
                    ut6Var3.c = f10;
                    ut6Var3.d = d4.getFloat(1, ut6Var3.d);
                    ut6Var3.e = d4.getFloat(2, ut6Var3.e);
                    float f11 = ut6Var3.f;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                        f11 = d4.getFloat(3, f11);
                    }
                    ut6Var3.f = f11;
                    float f12 = ut6Var3.g;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                        f12 = d4.getFloat(4, f12);
                    }
                    ut6Var3.g = f12;
                    float f13 = ut6Var3.h;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                        f13 = d4.getFloat(6, f13);
                    }
                    ut6Var3.h = f13;
                    float f14 = ut6Var3.i;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                        f14 = d4.getFloat(7, f14);
                    }
                    ut6Var3.i = f14;
                    String string6 = d4.getString(0);
                    if (string6 != null) {
                        ut6Var3.k = string6;
                    }
                    ut6Var3.c();
                    d4.recycle();
                    ut6Var2.b.add(ut6Var3);
                    arrayDeque.push(ut6Var3);
                    if (ut6Var3.getGroupName() != null) {
                        qiVar.put(ut6Var3.getGroupName(), ut6Var3);
                    }
                    yt6Var3.a = yt6Var3.a;
                }
                i2 = 1;
            } else {
                i = depth;
                i2 = 1;
                if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                    arrayDeque.pop();
                }
            }
            eventType = xmlPullParser.next();
            i4 = i2;
            depth = i;
        }
        if (z2) {
            throw new XmlPullParserException("no path defined");
        }
        this.c = b(yt6Var.c, yt6Var.d);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.a;
        return drawable != null ? drawable.isAutoMirrored() : this.b.e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        yt6 yt6Var = this.b;
        if (yt6Var == null) {
            return false;
        }
        xt6 xt6Var = yt6Var.b;
        Boolean bool = xt6Var.n;
        if (bool == null) {
            bool = Boolean.valueOf(xt6Var.g.a());
            xt6Var.n = bool;
        }
        if (bool.booleanValue()) {
            return true;
        }
        ColorStateList colorStateList = this.b.c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.e && super.mutate() == this) {
            yt6 yt6Var = this.b;
            yt6 yt6Var2 = new yt6();
            yt6Var2.c = null;
            yt6Var2.d = p;
            if (yt6Var != null) {
                yt6Var2.a = yt6Var.a;
                xt6 xt6Var = new xt6(yt6Var.b);
                yt6Var2.b = xt6Var;
                if (yt6Var.b.e != null) {
                    xt6Var.e = new Paint(yt6Var.b.e);
                }
                if (yt6Var.b.d != null) {
                    yt6Var2.b.d = new Paint(yt6Var.b.d);
                }
                yt6Var2.c = yt6Var.c;
                yt6Var2.d = yt6Var.d;
                yt6Var2.e = yt6Var.e;
            }
            this.b = yt6Var2;
            this.e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        Drawable drawable = this.a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        yt6 yt6Var = this.b;
        ColorStateList colorStateList = yt6Var.c;
        if (colorStateList == null || (mode = yt6Var.d) == null) {
            z = false;
        } else {
            this.c = b(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        xt6 xt6Var = yt6Var.b;
        Boolean bool = xt6Var.n;
        if (bool == null) {
            bool = Boolean.valueOf(xt6Var.g.a());
            xt6Var.n = bool;
        }
        if (bool.booleanValue()) {
            boolean b = yt6Var.b.g.b(iArr);
            yt6Var.k |= b;
            if (b) {
                invalidateSelf();
                return true;
            }
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.b.b.getRootAlpha() != i) {
            this.b.b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.b.e = z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.d = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setTint(i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        yt6 yt6Var = this.b;
        if (yt6Var.c != colorStateList) {
            yt6Var.c = colorStateList;
            this.c = b(colorStateList, yt6Var.d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        yt6 yt6Var = this.b;
        if (yt6Var.d != mode) {
            yt6Var.d = mode;
            this.c = b(yt6Var.c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.a;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    public au6(yt6 yt6Var) {
        this.f = true;
        this.h = new float[9];
        this.l = new Matrix();
        this.n = new Rect();
        this.b = yt6Var;
        this.c = b(yt6Var.c, yt6Var.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        try {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
