package org.telegram.ui.Opexgram;

import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

public final class a54 implements HostnameVerifier {
    public static final a54 a = new a54();
    public static final Pattern b = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    public static List<String> a(X509Certificate certificate, int type) {
        ArrayList<String> names = new ArrayList<>();
        try {
            Collection<List<?>> subjectAlternativeNames = certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return Collections.emptyList();
            }
            for (List<?> entry : subjectAlternativeNames) {
                if (entry == null || entry.size() < 2) {
                    continue;
                }
                Integer entryType = (Integer) entry.get(0);
                if (entryType == null || entryType.intValue() != type) {
                    continue;
                }
                String name = (String) entry.get(1);
                if (name != null) {
                    names.add(name);
                }
            }
            return names;
        } catch (CertificateParsingException ignored) {
            return Collections.emptyList();
        }
    }

    public static boolean b(String hostname, X509Certificate certificate) {
        if (b.matcher(hostname).matches()) {
            List<String> addresses = a(certificate, 7);
            for (int i = 0, size = addresses.size(); i < size; i++) {
                if (hostname.equalsIgnoreCase(addresses.get(i))) {
                    return true;
                }
            }
            return false;
        }

        hostname = hostname.toLowerCase(Locale.US);
        List<String> names = a(certificate, 2);
        for (int i = 0, size = names.size(); i < size; i++) {
            if (c(hostname, names.get(i))) {
                return true;
            }
        }
        if (!names.isEmpty()) {
            return false;
        }

        gk1 parser = new gk1(certificate.getSubjectX500Principal());
        parser.c = 0;
        parser.d = 0;
        parser.e = 0;
        parser.f = 0;
        String dn = parser.a;
        parser.g = dn.toCharArray();
        String attribute = parser.c();
        if (attribute == null) {
            return false;
        }
        while (parser.c != parser.b) {
            String value;
            char ch = parser.g[parser.c];
            if (ch == '"') {
                parser.c++;
                parser.d = parser.c;
                parser.e = parser.c;
                while (true) {
                    if (parser.c == parser.b) {
                        le6.f("Unexpected end of DN: ".concat(dn));
                        return false;
                    }
                    ch = parser.g[parser.c];
                    if (ch == '"') {
                        parser.c++;
                        while (parser.c < parser.b && parser.g[parser.c] == ' ') {
                            parser.c++;
                        }
                        value = new String(parser.g, parser.d, parser.e - parser.d);
                        break;
                    }
                    parser.g[parser.e] = ch == '\\' ? parser.b() : ch;
                    parser.c++;
                    parser.e++;
                }
            } else if (ch == '#') {
                if (parser.c + 4 >= parser.b) {
                    le6.f("Unexpected end of DN: ".concat(dn));
                    return false;
                }
                parser.d = parser.c;
                parser.c++;
                while (true) {
                    if (parser.c == parser.b || parser.g[parser.c] == '+'
                            || parser.g[parser.c] == ',' || parser.g[parser.c] == ';') {
                        parser.e = parser.c;
                        break;
                    }
                    ch = parser.g[parser.c];
                    if (ch == ' ') {
                        parser.e = parser.c;
                        parser.c++;
                        while (parser.c < parser.b && parser.g[parser.c] == ' ') {
                            parser.c++;
                        }
                        break;
                    }
                    if (ch >= 'A' && ch <= 'F') {
                        parser.g[parser.c] = (char) (ch + 32);
                    }
                    parser.c++;
                }
                int length = parser.e - parser.d;
                if (length < 5 || (length & 1) == 0) {
                    le6.f("Unexpected end of DN: ".concat(dn));
                    return false;
                }
                // Validate each encoded byte before retaining the source hex value.
                for (int i = parser.d + 1, count = 0; count < length / 2; i += 2, count++) {
                    parser.a(i);
                }
                value = new String(parser.g, parser.d, length);
            } else if (ch == '+' || ch == ',' || ch == ';') {
                value = "";
            } else {
                parser.d = parser.c;
                parser.e = parser.c;
                escapedValue:
                while (true) {
                    if (parser.c >= parser.b) {
                        value = new String(parser.g, parser.d, parser.e - parser.d);
                        break;
                    }
                    ch = parser.g[parser.c];
                    switch (ch) {
                        case '+':
                        case ',':
                        case ';':
                            value = new String(parser.g, parser.d, parser.e - parser.d);
                            break escapedValue;
                        case '\\':
                            int end = parser.e++;
                            parser.g[end] = parser.b();
                            parser.c++;
                            break;
                        case ' ':
                            parser.f = parser.e;
                            parser.c++;
                            parser.g[parser.e++] = ' ';
                            while (parser.c < parser.b && parser.g[parser.c] == ' ') {
                                parser.g[parser.e++] = ' ';
                                parser.c++;
                            }
                            if (parser.c == parser.b || parser.g[parser.c] == ','
                                    || parser.g[parser.c] == '+' || parser.g[parser.c] == ';') {
                                value = new String(parser.g, parser.d, parser.f - parser.d);
                                break escapedValue;
                            }
                            break;
                        default:
                            parser.g[parser.e++] = ch;
                            parser.c++;
                            break;
                    }
                }
            }
            if ("cn".equalsIgnoreCase(attribute)) {
                return c(hostname, value);
            }
            if (parser.c >= parser.b) {
                return false;
            }
            ch = parser.g[parser.c];
            if (ch != ',' && ch != ';' && ch != '+') {
                le6.f("Malformed DN: ".concat(dn));
                return false;
            }
            parser.c++;
            attribute = parser.c();
            if (attribute == null) {
                le6.f("Malformed DN: ".concat(dn));
                return false;
            }
        }
        return false;
    }

    public static boolean c(String hostname, String pattern) {
        if (hostname == null || hostname.length() == 0 || hostname.startsWith(".")
                || hostname.endsWith("..") || pattern == null || pattern.length() == 0
                || pattern.startsWith(".") || pattern.endsWith("..")) {
            return false;
        }
        if (!hostname.endsWith(".")) {
            hostname = hostname.concat(".");
        }
        if (!pattern.endsWith(".")) {
            pattern = pattern.concat(".");
        }
        pattern = pattern.toLowerCase(Locale.US);
        if (!pattern.contains("*")) {
            return hostname.equals(pattern);
        }
        if (!pattern.startsWith("*.") || pattern.indexOf('*', 1) != -1
                || hostname.length() < pattern.length() || "*.".equals(pattern)) {
            return false;
        }
        String suffix = pattern.substring(1);
        if (!hostname.endsWith(suffix)) {
            return false;
        }
        int length = hostname.length() - suffix.length();
        return length <= 0 || hostname.lastIndexOf('.', length - 1) == -1;
    }

    @Override
    public final boolean verify(String hostname, SSLSession session) {
        try {
            return b(hostname, (X509Certificate) session.getPeerCertificates()[0]);
        } catch (SSLException ignored) {
            return false;
        }
    }
}
