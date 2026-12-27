package org.telegram.ui.Opexgram;

public final class ta9 extends IllegalArgumentException {
    public ta9(int i, int i2) {
        super(new StringBuilder(54).append("Unpaired surrogate at index ")
                .append(i).append(" of ").append(i2).toString());
    }
}
