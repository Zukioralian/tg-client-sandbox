package org.telegram.ui.Opexgram;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)

public @interface ip2 {
    boolean nullSafe() default true;

    Class value();
}
