package org.telegram.ui.Opexgram;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)

public @interface hr5 {
    String[] alternate() default {};

    String value();
}
