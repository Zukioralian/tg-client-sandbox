package org.telegram.ui.Opexgram;
import java.util.concurrent.CancellationException;

public interface io2 extends r21 {
    us0 attachChild(ys0 ys0Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    xq5 getChildren();

    ek1 invokeOnCompletion(v32 v32Var);

    ek1 invokeOnCompletion(boolean z, boolean z2, v32 v32Var);

    boolean isActive();

    Object join(j21 j21Var);

    boolean start();
}
