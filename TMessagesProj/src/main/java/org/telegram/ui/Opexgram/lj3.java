package org.telegram.ui.Opexgram;

/** Result callback for a media-session request. */
public final class lj3 implements y42 {
    public boolean a;
    public boolean b;
    public Object c;
    public Object d;

    @Override
    public void k(Throwable throwable) {
    }

    @Override
    public void onSuccess(Object value) {
        sh3 result = (sh3) value;
        pj3 owner = (pj3) d;
        wi3 session = owner.i;
        rh3 state = (rh3) c;
        hj2 operation = session.m(state);
        operation.a(new kj3(this, result, a, b, state, (byte) 0), uj1.a);
    }
}
