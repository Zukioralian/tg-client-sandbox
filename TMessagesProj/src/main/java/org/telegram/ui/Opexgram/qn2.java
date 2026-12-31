package org.telegram.ui.Opexgram;

import java.util.Iterator;
import java.util.NoSuchElementException;

public enum qn2 implements Iterator<Object> {
    INSTANCE;

    public static final qn2 a = INSTANCE;
    public static final qn2[] b = {a};

    @Override
    public boolean hasNext() {
        return false;
    }

    @Override
    public Object next() {
        throw new NoSuchElementException();
    }

    @Override
    public void remove() {
        wy8.o("no calls to next() since the last call to remove()", false);
    }
}
