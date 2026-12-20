package org.telegram.ui.Opexgram;
import java.util.List;

public interface xs1 {
    List getSniffFailureDetails();

    xs1 getUnderlyingImplementation();

    void init(zs1 zs1Var);

    int read(ys1 ys1Var, zy4 zy4Var);

    void release();

    void seek(long j, long j2);

    boolean sniff(ys1 ys1Var);
}
