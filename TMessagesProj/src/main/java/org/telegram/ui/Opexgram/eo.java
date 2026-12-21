package org.telegram.ui.Opexgram;

public final class eo extends Exception {
    public eo(String str, ao aoVar) {
        super(str + " " + aoVar);
    }

    public eo(ao aoVar) {
        this("Unhandled input format:", aoVar);
    }
}
