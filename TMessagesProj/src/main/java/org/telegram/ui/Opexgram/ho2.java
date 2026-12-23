package org.telegram.ui.Opexgram;

public abstract class ho2 {
    public static final int a;

    static {
        String version = System.getProperty("java.version");
        int major;
        try {
            String[] parts = version.split("[._]", 3);
            major = Integer.parseInt(parts[0]);
            if (major == 1 && parts.length > 1) {
                major = Integer.parseInt(parts[1]);
            }
        } catch (NumberFormatException ignored) {
            major = -1;
        }
        if (major == -1) {
            try {
                StringBuilder prefix = new StringBuilder();
                for (int index = 0; index < version.length(); index++) {
                    char digit = version.charAt(index);
                    if (!Character.isDigit(digit)) {
                        break;
                    }
                    prefix.append(digit);
                }
                major = Integer.parseInt(prefix.toString());
            } catch (NumberFormatException ignored) {
                major = -1;
            }
        }
        a = major == -1 ? 6 : major;
    }
}
