package org.telegram.ui.Opexgram;

import java.util.Map;

public abstract class w29 {
    public static ho6 a(ho6 style, String[] references, Map styles) {
        if (style == null) {
            if (references == null) {
                return null;
            }
            if (references.length == 1) {
                return (ho6) styles.get(references[0]);
            }
            if (references.length > 1) {
                style = new ho6();
                for (String reference : references) {
                    style.a((ho6) styles.get(reference));
                }
            }
        } else if (references != null) {
            if (references.length == 1) {
                style.a((ho6) styles.get(references[0]));
            } else if (references.length > 1) {
                for (String reference : references) {
                    style.a((ho6) styles.get(reference));
                }
            }
        }
        return style;
    }
}
