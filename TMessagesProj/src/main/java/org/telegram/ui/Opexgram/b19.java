package org.telegram.ui.Opexgram;

public abstract class b19 {
    public static String a(String first, String second) {
        int difference = first.length() - second.length();
        if (difference < 0 || difference > 1) {
            bq2.j("Invalid input received");
            return null;
        }
        StringBuilder result = new StringBuilder(first.length() + second.length());
        for (int index = 0; index < first.length(); index++) {
            result.append(first.charAt(index));
            if (index < second.length()) {
                result.append(second.charAt(index));
            }
        }
        return result.toString();
    }
}
