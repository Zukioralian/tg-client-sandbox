package org.telegram.ui.Opexgram;

import android.text.TextUtils;
import android.util.Log;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class se7 {
    public static final y03 a = new y03("MetadataUtils", null);
    public static final String[] b = {"Z", "+hh", "+hhmm", "+hh:mm"};
    public static final String c = "yyyyMMdd'T'HHmmss".concat(String.valueOf(b[0]));

    public static Calendar a(String input) {
        if (TextUtils.isEmpty(input)) {
            a.b("Input string is empty or null");
            return null;
        }
        String date = null;
        if (!TextUtils.isEmpty(input)) {
            try {
                date = input.substring(0, 8);
            } catch (IndexOutOfBoundsException failure) {
                Log.e(a.a, a.d("Error extracting the date"), failure);
            }
        } else {
            a.b("Input string is empty or null");
        }
        if (TextUtils.isEmpty(date)) {
            a.b("Invalid date format");
            return null;
        }
        String time = null;
        if (TextUtils.isEmpty(input)) {
            a.b("string is empty or null");
        } else {
            int delimiter = input.indexOf('T');
            if (delimiter != 8) {
                a.b("T delimeter is not found");
            } else {
                String extracted = null;
                try {
                    extracted = input.substring(delimiter + 1);
                } catch (IndexOutOfBoundsException failure) {
                    Log.e(a.a, a.d("Error extracting the time substring: %s"), failure);
                }
                if (extracted != null) {
                    if (extracted.length() == 6) {
                        time = extracted;
                    } else {
                        char timezone = extracted.charAt(6);
                        if (timezone == '+' || timezone == '-') {
                            int length = extracted.length();
                            if (length == 6 + b[1].length()
                                    || length == 6 + b[2].length()
                                    || length == 6 + b[3].length()) {
                                time = extracted.replaceAll("([\\+\\-]\\d\\d):(\\d\\d)", "$1$2");
                            }
                        } else if (timezone == 'Z' && extracted.length() == 6 + b[0].length()) {
                            time = extracted.substring(0, extracted.length() - 1).concat("+0000");
                        }
                    }
                }
            }
        }
        String pattern;
        if (!TextUtils.isEmpty(time)) {
            date = nv1.l(date, "T", time);
            pattern = time.length() == 6 ? "yyyyMMdd'T'HHmmss" : c;
        } else {
            pattern = "yyyyMMdd";
        }
        Calendar calendar = Calendar.getInstance();
        Date parsed;
        try {
            parsed = new SimpleDateFormat(pattern).parse(date);
        } catch (ParseException failure) {
            Log.e(a.a, a.d("Error parsing string"), failure);
            return null;
        }
        calendar.setTime(parsed);
        return calendar;
    }

    public static JSONArray b(ArrayList images) {
        images.getClass();
        JSONArray result = new JSONArray();
        int size = images.size();
        for (int i = 0; i < size; i++) {
            d47 image = (d47) images.get(i);
            image.getClass();
            JSONObject json = new JSONObject();
            try {
                json.put("url", image.b.toString());
                json.put("width", image.c);
                json.put("height", image.d);
            } catch (JSONException ignored) {
            }
            result.put(json);
        }
        return result;
    }

    public static void c(ArrayList images, JSONArray json) {
        try {
            images.clear();
            for (int i = 0; i < json.length(); i++) {
                JSONObject image = json.getJSONObject(i);
                try {
                    images.add(new d47(image));
                } catch (IllegalArgumentException ignored) {
                }
            }
        } catch (JSONException ignored) {
        }
    }
}
