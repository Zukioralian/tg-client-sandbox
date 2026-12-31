package org.telegram.ui.Opexgram;

import java.io.IOException;
import java.util.List;

public abstract class z02 implements xs1 {
    private final xs1 delegate;

    public z02(fx3 delegate) {
        this.delegate = delegate;
    }

    @Override
    public List getSniffFailureDetails() {
        return delegate.getSniffFailureDetails();
    }

    @Override
    public xs1 getUnderlyingImplementation() {
        return delegate.getUnderlyingImplementation();
    }

    @Override
    public void init(zs1 output) {
        delegate.init(output);
    }

    @Override
    public int read(ys1 input, zy4 position) throws IOException {
        return delegate.read(input, position);
    }

    @Override
    public void release() {
        delegate.release();
    }

    @Override
    public void seek(long position, long timeUs) {
        delegate.seek(position, timeUs);
    }

    @Override
    public boolean sniff(ys1 input) throws IOException {
        return delegate.sniff(input);
    }
}
