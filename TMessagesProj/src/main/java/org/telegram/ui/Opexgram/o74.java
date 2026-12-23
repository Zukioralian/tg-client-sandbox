package org.telegram.ui.Opexgram;

import android.text.TextUtils;
import android.util.Base64;

import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.BuildVars;
import org.telegram.messenger.DispatchQueue;
import org.telegram.messenger.FileLog;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.zip.GZIPInputStream;

/** Network helpers for the Opexgram AI features. */
public abstract class o74 {
    public static final DispatchQueue a = new DispatchQueue("opexgram_ai");

    public static void a(ArrayList<z84> list, z84 source) {
        String url = source.b;
        if (!url.startsWith("http://") && !url.startsWith("https://")) {
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).b.equals(url)) {
                return;
            }
        }
        list.add(source);
    }

    public static w03 c(String endpoint, String key, boolean gemini, String body, n74 cancel) {
        w03 res = new w03();
        HttpURLConnection connection = null;
        try {
            connection = m(endpoint, key, gemini);
            if (cancel != null) {
                cancel.b = connection;
                if (cancel.a) {
                    HttpURLConnection old = cancel.b;
                    if (old != null) {
                        cancel.b = null;
                        try {
                            old.disconnect();
                        } catch (Throwable ignored) {
                        }
                    }
                }
            }
            connection.setRequestProperty("Content-Type", "application/json");
            connection.setDoOutput(true);
            OutputStream output = connection.getOutputStream();
            try {
                output.write(body.getBytes("UTF-8"));
            } finally {
                output.close();
            }
            g(connection, res);
            if (cancel != null) {
                cancel.b = null;
            }
            connection.disconnect();
            return res;
        } catch (Throwable t) {
            FileLog.e(t, false);
            res.c = t.getMessage() == null ? t.getClass().getSimpleName() : t.getMessage();
            if (cancel != null) {
                cancel.b = null;
            }
            if (connection != null) {
                connection.disconnect();
            }
            return res;
        }
    }

    public static n74 d(final ed1 request, final l74 callback) {
        final n74 cancel = new n74();
        final String endpoint = p74.q();
        final String key = p74.a();
        final String model = p74.l();
        if (TextUtils.isEmpty(endpoint) || TextUtils.isEmpty(key) || TextUtils.isEmpty(model)) {
            callback.a(null, "not configured");
            return cancel;
        }
        final boolean gemini = p74.o() == 1;
        final int search = request.a ? p74.s() : 0;
        a.postRunnable(() -> runRequest(cancel, search, endpoint, key, gemini, model, request, callback));
        return cancel;
    }

    public static n74 e(String system, String user, m74 callback) {
        ed1 request = new ed1();
        request.c = system;
        request.b(user);
        return d(request, (result, error) -> {
            if (callback != null) {
                callback.d(result == null ? null : result.c, error);
            }
        });
    }

    public static void g(HttpURLConnection connection, w03 res) {
        try {
            res.a = connection.getResponseCode();
        } catch (Throwable t) {
            FileLog.e(t, false);
            res.c = t.getMessage() == null ? t.getClass().getSimpleName() : t.getMessage();
            return;
        }
        boolean gzip = "gzip".equalsIgnoreCase(connection.getContentEncoding());
        int code = res.a;
        if (code / 100 == 2) {
            try {
                res.b = q(connection.getInputStream(), gzip);
            } catch (Throwable t) {
                FileLog.e(t, false);
                res.c = t.getMessage() == null ? t.getClass().getSimpleName() : t.getMessage();
            }
            return;
        }
        String errorBody = null;
        try {
            errorBody = q(connection.getErrorStream(), gzip);
        } catch (Throwable t) {
            FileLog.e(t, false);
        }
        String message = null;
        if (!TextUtils.isEmpty(errorBody)) {
            try {
                JSONObject error = new JSONObject(errorBody).optJSONObject("error");
                if (error != null) {
                    message = r("message", error);
                }
            } catch (Throwable ignored) {
            }
            if (TextUtils.isEmpty(message)) {
                if (errorBody.length() > 200) {
                    errorBody = errorBody.substring(0, 200);
                }
                message = errorBody;
            }
        }
        if (TextUtils.isEmpty(message)) {
            res.c = "HTTP " + code;
        } else {
            res.c = "HTTP " + code + ": " + message;
        }
    }

    public static String i(ed1 request, int searchMode) {
        try {
            ArrayList<k84> messages = (ArrayList<k84>) request.d;
            JSONArray contents = new JSONArray();
            for (int i = 0; i < messages.size(); i++) {
                k84 message = messages.get(i);
                JSONArray parts = new JSONArray();
                parts.put(new JSONObject().put("text", message.b));
                if (message.a && i == 0 && request.e != null) {
                    JSONObject inline = new JSONObject();
                    inline.put("inline_data", new JSONObject()
                            .put("mime_type", request.f)
                            .put("data", Base64.encodeToString((byte[]) request.e, Base64.NO_WRAP)));
                    parts.put(inline);
                }
                JSONObject content = new JSONObject();
                content.put("role", message.a ? "user" : "model");
                content.put("parts", parts);
                contents.put(content);
            }
            JSONObject root = new JSONObject();
            if (!TextUtils.isEmpty((String) request.c)) {
                root.put("system_instruction", new JSONObject().put("parts",
                        new JSONArray().put(new JSONObject().put("text", request.c))));
            }
            root.put("contents", contents);
            if (searchMode == 1) {
                root.put("tools", new JSONArray().put(new JSONObject().put("google_search", new JSONObject())));
            } else if (request.b) {
                root.put("generationConfig", new JSONObject().put("response_mime_type", "application/json"));
            }
            return root.toString();
        } catch (Throwable t) {
            throw new RuntimeException(t);
        }
    }

    public static JSONObject j(String body) {
        try {
            JSONArray candidates = new JSONObject(body).optJSONArray("candidates");
            if (candidates == null || candidates.length() == 0) {
                return null;
            }
            return candidates.optJSONObject(0);
        } catch (Throwable t) {
            throw new RuntimeException(t);
        }
    }

    public static String k(String body) {
        if (TextUtils.isEmpty(body)) {
            return null;
        }
        try {
            JSONObject candidate = j(body);
            JSONObject content = candidate == null ? null : candidate.optJSONObject("content");
            if (content == null) {
                return null;
            }
            return p(content.optJSONArray("parts"));
        } catch (Throwable t) {
            FileLog.e(t, false);
            return null;
        }
    }

    public static HttpURLConnection m(String endpoint, String key, boolean gemini) throws Exception {
        HttpURLConnection connection = (HttpURLConnection) new URL(endpoint).openConnection();
        connection.setRequestMethod("POST");
        connection.setConnectTimeout(15000);
        connection.setReadTimeout(90000);
        connection.setRequestProperty("Accept", "application/json");
        connection.setRequestProperty("User-Agent", "Opexgram/" + BuildVars.BUILD_VERSION_STRING);
        if (gemini) {
            connection.setRequestProperty("x-goog-api-key", key);
        } else {
            connection.setRequestProperty("Authorization", "Bearer " + key);
        }
        return connection;
    }

    public static String n(String model, ed1 request, int searchMode) {
        try {
            JSONArray messages = new JSONArray();
            if (!TextUtils.isEmpty((String) request.c)) {
                messages.put(new JSONObject().put("role", "system").put("content", request.c));
            }
            ArrayList<k84> requestMessages = (ArrayList<k84>) request.d;
            for (int i = 0; i < requestMessages.size(); i++) {
                k84 message = requestMessages.get(i);
                JSONObject item = new JSONObject();
                item.put("role", message.a ? "user" : "assistant");
                if (message.a && i == 0 && request.e != null) {
                    JSONArray content = new JSONArray();
                    content.put(new JSONObject().put("type", "text").put("text", message.b));
                    content.put(new JSONObject()
                            .put("type", "image_url")
                            .put("image_url", new JSONObject().put("url",
                                    "data:" + request.f + ";base64," + Base64.encodeToString((byte[]) request.e, Base64.NO_WRAP))));
                    item.put("content", content);
                } else {
                    item.put("content", message.b);
                }
                messages.put(item);
            }
            JSONObject root = new JSONObject();
            root.put("model", model);
            root.put("stream", false);
            root.put("messages", messages);
            if (searchMode == 2) {
                root.put("web_search_options", new JSONObject());
            } else if (searchMode == 3) {
                root.put("plugins", new JSONArray().put(new JSONObject()
                        .put("id", "web")
                        .put("max_results", 5)));
            }
            return root.toString();
        } catch (Throwable t) {
            throw new RuntimeException(t);
        }
    }

    public static JSONObject o(String body) {
        try {
            JSONArray choices = new JSONObject(body).optJSONArray("choices");
            if (choices == null || choices.length() == 0) {
                return null;
            }
            JSONObject choice = choices.optJSONObject(0);
            if (choice == null) {
                return null;
            }
            return choice.optJSONObject("message");
        } catch (Throwable t) {
            throw new RuntimeException(t);
        }
    }

    public static String p(JSONArray parts) {
        if (parts == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < parts.length(); i++) {
            JSONObject part = parts.optJSONObject(i);
            if (part != null) {
                sb.append(r("text", part));
            }
        }
        return sb.toString().trim();
    }

    public static String q(InputStream input, boolean gzip) {
        if (input == null) {
            return null;
        }
        try {
            if (gzip) {
                input = new GZIPInputStream(input);
            }
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buffer = new byte[16384];
            int total = 0;
            while (true) {
                int read = input.read(buffer);
                if (read == -1 || (total += read) > 2097152) {
                    break;
                }
                out.write(buffer, 0, read);
            }
            String result = new String(out.toByteArray(), "UTF-8");
            input.close();
            return result;
        } catch (Throwable t) {
            FileLog.e(t, false);
            return null;
        }
    }

    public static String r(String key, JSONObject object) {
        if (object.isNull(key)) {
            return "";
        }
        return object.optString(key, "");
    }

    private static void runRequest(n74 cancel, int search, String endpoint, String key,
                                   boolean gemini, String model, ed1 request, l74 callback) {
        if (cancel.a) {
            return;
        }
        boolean hasSearch = search != 0;
        String body;
        try {
            body = gemini ? i(request, search) : n(model, request, search);
        } catch (Throwable t) {
            FileLog.e(t, false);
            body = "{}";
        }
        w03 res = c(endpoint, key, gemini, body, cancel);
        if (cancel.a) {
            return;
        }
        boolean retried = false;
        if (hasSearch) {
            int code = res.a;
            if (code == 400 || code == 403 || code == 429) {
                try {
                    body = gemini ? i(request, 0) : n(model, request, 0);
                } catch (Throwable t) {
                    FileLog.e(t, false);
                    body = "{}";
                }
                res = c(endpoint, key, gemini, body, cancel);
                if (cancel.a) {
                    return;
                }
                retried = true;
            }
        }

        String answer;
        ArrayList<z84> sources;
        String error;
        if (res.c != null) {
            answer = null;
            sources = null;
            error = res.c;
        } else {
            String responseBody = res.b;
            if (gemini) {
                answer = k(responseBody);
            } else {
                answer = null;
                if (!TextUtils.isEmpty(responseBody)) {
                    try {
                        JSONObject message = o(responseBody);
                        if (message != null) {
                            Object content = message.opt("content");
                            if (content instanceof JSONArray) {
                                answer = p((JSONArray) content);
                            } else if (content != null && content != JSONObject.NULL) {
                                answer = String.valueOf(content).trim();
                            }
                        }
                    } catch (Throwable t) {
                        FileLog.e(t, false);
                        answer = null;
                    }
                }
            }
            sources = new ArrayList<>();
            if (gemini) {
                if (!TextUtils.isEmpty(responseBody)) {
                    try {
                        JSONObject candidate = j(responseBody);
                        JSONObject grounding = candidate == null ? null : candidate.optJSONObject("groundingMetadata");
                        JSONArray chunks = grounding == null ? null : grounding.optJSONArray("groundingChunks");
                        if (chunks != null) {
                            for (int i = 0; i < chunks.length(); i++) {
                                JSONObject chunk = chunks.optJSONObject(i);
                                JSONObject web = chunk == null ? null : chunk.optJSONObject("web");
                                if (web != null) {
                                    a(sources, new z84(r("title", web), r("uri", web)));
                                }
                            }
                        }
                    } catch (Throwable t) {
                        FileLog.e(t, false);
                    }
                }
            } else {
                if (!TextUtils.isEmpty(responseBody)) {
                    try {
                        JSONObject message = o(responseBody);
                        JSONArray annotations = message == null ? null : message.optJSONArray("annotations");
                        if (annotations != null) {
                            for (int i = 0; i < annotations.length(); i++) {
                                JSONObject annotation = annotations.optJSONObject(i);
                                JSONObject citation = annotation == null ? null : annotation.optJSONObject("url_citation");
                                if (citation != null) {
                                    a(sources, new z84(r("title", citation), r("url", citation)));
                                }
                            }
                        }
                    } catch (Throwable t) {
                        FileLog.e(t, false);
                    }
                }
            }
            error = null;
            if (TextUtils.isEmpty(answer)) {
                String reason = null;
                String refusal = null;
                String rb = res.b;
                if (!TextUtils.isEmpty(rb)) {
                    if (gemini) {
                        try {
                            JSONObject root = new JSONObject(rb);
                            JSONObject feedback = root.optJSONObject("promptFeedback");
                            reason = feedback == null ? null : r("blockReason", feedback);
                            if (TextUtils.isEmpty(reason)) {
                                JSONObject candidate = j(rb);
                                String finish = candidate == null ? null : r("finishReason", candidate);
                                reason = "STOP".equalsIgnoreCase(finish) ? null : finish;
                            }
                        } catch (Throwable t) {
                            FileLog.e(t, false);
                            reason = null;
                        }
                    } else {
                        try {
                            JSONObject message = o(rb);
                            String text = message == null ? null : r("refusal", message).trim();
                            if (!TextUtils.isEmpty(text)) {
                                refusal = text;
                            } else {
                                JSONObject root = new JSONObject(rb);
                                JSONArray choices = root.optJSONArray("choices");
                                JSONObject choice = choices == null ? null : choices.optJSONObject(0);
                                String finish = choice == null ? null : r("finish_reason", choice);
                                reason = "stop".equalsIgnoreCase(finish) ? null : finish;
                            }
                        } catch (Throwable t) {
                            FileLog.e(t, false);
                            reason = null;
                        }
                    }
                }
                if (refusal != null) {
                    error = refusal;
                } else if (TextUtils.isEmpty(reason)) {
                    error = "empty answer";
                } else {
                    error = "empty answer: " + reason;
                }
            }
        }

        boolean hasSources = hasSearch && sources != null && !sources.isEmpty();
        lj3 result = null;
        if (error == null) {
            result = new lj3();
            result.c = answer;
            result.d = sources == null ? new ArrayList<>() : sources;
            result.a = hasSources;
            result.b = retried;
        }
        final lj3 finalResult = result;
        final String finalError = error;
        AndroidUtilities.runOnUIThread(() -> {
            if (!cancel.a) {
                callback.a(finalResult, finalError);
            }
        });
    }
}
