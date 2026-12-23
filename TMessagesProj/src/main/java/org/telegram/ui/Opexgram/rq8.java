package org.telegram.ui.Opexgram;

import java.util.ArrayList;

public abstract class rq8 {
    @SuppressWarnings("unchecked")
    public static final Object a(Object accumulated, Object element) {
        if (accumulated == null) {
            return element;
        }
        if (accumulated instanceof ArrayList) {
            ((ArrayList<Object>) accumulated).add(element);
            return accumulated;
        }
        final ArrayList<Object> elements = new ArrayList<>(4);
        elements.add(accumulated);
        elements.add(element);
        return elements;
    }
}
