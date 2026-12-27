package org.telegram.ui.Opexgram;
import android.animation.ObjectAnimator;
import android.graphics.drawable.AnimationDrawable;

public final class ge extends iu7 {
    public final ObjectAnimator a;
    public final boolean b;

    public ge(AnimationDrawable animationDrawable, boolean z, boolean z2) {
        int i;
        int numberOfFrames = animationDrawable.getNumberOfFrames() - 1;
        if (z) {
            i = numberOfFrames;
            numberOfFrames = 0;
        } else {
            i = 0;
        }
        he heVar = new he();
        int numberOfFrames2 = animationDrawable.getNumberOfFrames();
        heVar.b = numberOfFrames2;
        int[] iArr = heVar.a;
        if (iArr == null || iArr.length < numberOfFrames2) {
            iArr = new int[numberOfFrames2];
            heVar.a = iArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < numberOfFrames2; i3++) {
            int duration = animationDrawable.getDuration(z ? (numberOfFrames2 - i3) - 1 : i3);
            iArr[i3] = duration;
            i2 += duration;
        }
        heVar.c = i2;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i, numberOfFrames);
        ofInt.setAutoCancel(true);
        ofInt.setDuration(heVar.c);
        ofInt.setInterpolator(heVar);
        this.b = z2;
        this.a = ofInt;
    }

    @Override // iu7
    public final boolean a() {
        return this.b;
    }

    @Override // iu7
    public final void b() {
        this.a.reverse();
    }

    @Override // iu7
    public final void c() {
        this.a.start();
    }

    @Override // iu7
    public final void d() {
        this.a.cancel();
    }
}
