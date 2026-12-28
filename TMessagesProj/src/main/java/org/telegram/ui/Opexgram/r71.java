package org.telegram.ui.Opexgram;

import android.net.Uri;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class r71 implements xr4 {
    public static final Pattern a = Pattern.compile("(.+?)(Z|((\\+|-|\u2212)(\\d\\d)(:?(\\d\\d))?))");

    @Override
    public final Object j(Uri uri, w81 input) throws IOException {
        String line = new BufferedReader(new InputStreamReader(input, StandardCharsets.UTF_8)).readLine();
        try {
            Matcher matcher = a.matcher(line);
            if (!matcher.matches()) {
                throw wr4.b("Couldn't parse timestamp: " + line, null);
            }
            String date = matcher.group(1);
            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
            format.setTimeZone(TimeZone.getTimeZone("UTC"));
            long time = format.parse(date).getTime();
            if (!"Z".equals(matcher.group(2))) {
                long sign = "+".equals(matcher.group(4)) ? 1L : -1L;
                long hours = Long.parseLong(matcher.group(5));
                String minutes = matcher.group(7);
                long offset = hours * 60L + (TextUtils.isEmpty(minutes) ? 0L : Long.parseLong(minutes));
                time -= offset * 60000L * sign;
            }
            return Long.valueOf(time);
        } catch (ParseException error) {
            throw wr4.b(null, error);
        }
    }
}
