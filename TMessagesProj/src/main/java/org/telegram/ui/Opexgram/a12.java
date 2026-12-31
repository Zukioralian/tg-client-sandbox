package org.telegram.ui.Opexgram;

public abstract class a12 implements zs1 {
    private final zs1 output;

    public a12(zs1 output) {
        this.output = output;
    }

    @Override
    public void endTracks() {
        output.endTracks();
    }

    @Override
    public void seekMap(lm5 seekMap) {
        output.seekMap(seekMap);
    }

    @Override
    public fm6 track(int id, int type) {
        return output.track(id, type);
    }
}
