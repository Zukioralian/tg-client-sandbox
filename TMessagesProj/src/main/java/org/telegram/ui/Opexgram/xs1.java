package org.telegram.ui.Opexgram;
import java.util.List;
import java.io.IOException;

public interface xs1 {
    List getSniffFailureDetails();

    xs1 getUnderlyingImplementation();

    void init(zs1 zs1Var);

    int read(ys1 ys1Var, zy4 zy4Var) throws IOException;

    void release();

    void seek(long j, long j2);

    boolean sniff(ys1 ys1Var) throws IOException;
}
