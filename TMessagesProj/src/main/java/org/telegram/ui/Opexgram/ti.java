package org.telegram.ui.Opexgram;

import java.io.IOException;
import java.lang.reflect.Array;

public final class ti extends zo6 {
    public static final si b = new si();
    public final bp6 a;

    public ti(fd2 gson, zo6 componentAdapter, Class componentType) {
        this.a = new bp6(gson, componentAdapter, componentType);
    }

    @Override
    public final void write(cq2 writer, Object array) throws IOException {
        if (array == null) {
            writer.i();
            return;
        }
        writer.b();
        int length = Array.getLength(array);
        for (int index = 0; index < length; index++) {
            Object value = Array.get(array, index);
            this.a.write(writer, value);
        }
        writer.e();
    }
}
