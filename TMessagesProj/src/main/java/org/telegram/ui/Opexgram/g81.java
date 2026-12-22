package org.telegram.ui.Opexgram;

import java.io.Serializable;
import java.util.Iterator;

public final class g81 extends k21 {
    public Serializable a;
    public Iterator b;
    public Object c;
    public final wv3 d;
    public int e;

    public g81(wv3 owner, k21 completion) {
        super(completion);
        this.d = owner;
    }

    @Override
    public Object invokeSuspend(Object result) {
        this.c = result;
        this.e |= Integer.MIN_VALUE;
        return this.d.n(null, null, this);
    }
}
