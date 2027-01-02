package org.telegram.ui.Opexgram;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes.dex */
public @interface pf1 {
    int objectTypeIndication() default -1;

    int[] tags();
}
