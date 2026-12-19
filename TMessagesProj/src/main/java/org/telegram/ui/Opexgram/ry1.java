package org.telegram.ui.Opexgram;

public abstract class ry1 {
    final String mPropertyName;

    public ry1(String str) {
        this.mPropertyName = str;
    }

    public abstract float getValue(Object obj);

    public abstract void setValue(Object obj, float f);
}
