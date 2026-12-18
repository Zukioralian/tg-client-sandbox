package org.telegram.ui.Opexgram;

public final class z84 {
    public final String a;
    public final String b;

    public z84(String title, String url) {
        a = title == null ? "" : title.trim();
        b = url == null ? "" : url.trim();
    }

    public String a() {
        String host = b;
        int idx = host.indexOf("://");
        if (idx >= 0) {
            host = host.substring(idx + 3);
        }
        idx = host.indexOf('/');
        if (idx > 0) {
            host = host.substring(0, idx);
        }
        idx = host.indexOf('?');
        if (idx > 0) {
            host = host.substring(0, idx);
        }
        if (host.startsWith("www.")) {
            host = host.substring(4);
        }
        return host;
    }
}
