package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaInfoJsonAdapter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class jl3 extends x2 {
    public static final Parcelable.Creator<jl3> CREATOR;
    public q6 E;
    public cv6 F;
    public ce3 G;
    public xe3 H;
    public boolean I;
    public MediaInfo a;
    public long b;
    public int c;
    public double d;
    public int e;
    public int f;
    public long h;
    public long l;
    public double n;
    public boolean p;
    public long[] r;
    public int s;
    public int t;
    public String v;
    public JSONObject w;
    public int x;
    public boolean z;
    public final ArrayList y = new ArrayList();
    public final SparseArray J = new SparseArray();

    static {
        vy8.g("MediaStatus", "The log tag cannot be null or empty.");
        CREATOR = new vp7((byte) 16);
    }

    public jl3(MediaInfo mediaInfo, long j, int i, double d, int i2, int i3, long j2, long j3, double d2, boolean z, long[] jArr, int i4, int i5, String str, int i6, ArrayList arrayList, boolean z2, q6 q6Var, cv6 cv6Var, ce3 ce3Var, xe3 xe3Var) {
        this.a = mediaInfo;
        this.b = j;
        this.c = i;
        this.d = d;
        this.e = i2;
        this.f = i3;
        this.h = j2;
        this.l = j3;
        this.n = d2;
        this.p = z;
        this.r = jArr;
        this.s = i4;
        this.t = i5;
        this.v = str;
        if (str != null) {
            try {
                this.w = new JSONObject(this.v);
            } catch (JSONException unused) {
                this.w = null;
                this.v = null;
            }
        } else {
            this.w = null;
        }
        this.x = i6;
        if (arrayList != null && !arrayList.isEmpty()) {
            c(arrayList);
        }
        this.z = z2;
        this.E = q6Var;
        this.F = cv6Var;
        this.G = ce3Var;
        this.H = xe3Var;
        boolean z3 = false;
        if (xe3Var != null && xe3Var.p) {
            z3 = true;
        }
        this.I = z3;
    }

    public final int b(int i, JSONObject json) throws JSONException {
        JSONObject status = json;
        JSONObject extendedStatus = json.optJSONObject("extendedStatus");
        if (extendedStatus != null) {
            try {
                ArrayList<String> names = new ArrayList<>();
                Iterator<String> keys = json.keys();
                while (keys.hasNext()) {
                    names.add(keys.next());
                }
                JSONObject merged = new JSONObject(json, names.toArray(new String[0]));
                Iterator<String> extendedKeys = extendedStatus.keys();
                while (extendedKeys.hasNext()) {
                    String key = extendedKeys.next();
                    merged.put(key, extendedStatus.get(key));
                }
                merged.remove("extendedStatus");
                status = merged;
            } catch (JSONException unused) {
            }
        }
        long sessionId = status.getLong("mediaSessionId");
        int changes = 0;
        if (sessionId != this.b) {
            this.b = sessionId;
            changes = 1;
        }
        if (status.has("playerState")) {
            String state = status.getString("playerState");
            int playerState = state.equals("IDLE") ? 1 : state.equals("PLAYING") ? 2 : state.equals("PAUSED") ? 3 : state.equals("BUFFERING") ? 4 : state.equals("LOADING") ? 5 : 0;
            if (playerState != this.e) {
                this.e = playerState;
                changes |= 2;
            }
            if (playerState == 1 && status.has("idleReason")) {
                String reason = status.getString("idleReason");
                int idleReason = reason.equals("CANCELLED") ? 2 : reason.equals("INTERRUPTED") ? 3 : reason.equals("FINISHED") ? 1 : reason.equals("ERROR") ? 4 : 0;
                if (idleReason != this.f) {
                    this.f = idleReason;
                    changes |= 2;
                }
            }
        }
        if (status.has("playbackRate")) {
            double rate = status.getDouble("playbackRate");
            if (this.d != rate) {
                this.d = rate;
                changes |= 2;
            }
        }
        if (status.has("currentTime")) {
            double time = status.getDouble("currentTime");
            Pattern pattern = ua0.a;
            long position = (long) (time * 1000.0d);
            if (position != this.h) {
                this.h = position;
                changes |= 2;
            }
            changes |= 128;
        }
        if (status.has("supportedMediaCommands")) {
            long commands = status.getLong("supportedMediaCommands");
            if (commands != this.l) {
                this.l = commands;
                changes |= 2;
            }
        }
        if (status.has("volume") && i == 0) {
            JSONObject volume = status.getJSONObject("volume");
            double level = volume.getDouble("level");
            if (level != this.n) {
                this.n = level;
                changes |= 2;
            }
            boolean muted = volume.getBoolean("muted");
            if (muted != this.p) {
                this.p = muted;
                changes |= 2;
            }
        }
        JSONArray activeTracks = status.has("activeTrackIds") ? status.getJSONArray("activeTrackIds") : null;
        Pattern pattern = ua0.a;
        long[] trackIds = null;
        if (activeTracks != null) {
            trackIds = new long[activeTracks.length()];
            for (int index = 0; index < activeTracks.length(); index++) {
                trackIds[index] = activeTracks.getLong(index);
            }
        }
        long[] oldTrackIds = this.r;
        boolean tracksChanged = false;
        if (trackIds != null) {
            if (oldTrackIds != null && oldTrackIds.length == trackIds.length) {
                for (int index = 0; index < trackIds.length; index++) {
                    if (this.r[index] != trackIds[index]) {
                        tracksChanged = true;
                        break;
                    }
                }
            } else {
                tracksChanged = true;
            }
        } else if (oldTrackIds != null) {
            tracksChanged = true;
        }
        if (tracksChanged) {
            this.r = trackIds;
            changes |= 2;
        }
        if (status.has("customData")) {
            this.w = status.getJSONObject("customData");
            this.v = null;
            changes |= 2;
        }
        if (status.has("media")) {
            JSONObject media = status.getJSONObject("media");
            MediaInfo mediaInfo = MediaInfoJsonAdapter.fromJson(media);
            MediaInfo oldMediaInfo = this.a;
            if (oldMediaInfo == null || !oldMediaInfo.equals(mediaInfo)) {
                this.a = mediaInfo;
                changes |= 2;
            }
            if (media.has("metadata")) {
                changes |= 4;
            }
        }
        if (status.has("currentItemId")) {
            int currentItemId = status.getInt("currentItemId");
            if (this.c != currentItemId) {
                this.c = currentItemId;
                changes |= 2;
            }
        }
        int preloadedItemId = status.optInt("preloadedItemId", 0);
        if (this.t != preloadedItemId) {
            this.t = preloadedItemId;
            changes |= 16;
        }
        int loadingItemId = status.optInt("loadingItemId", 0);
        if (this.s != loadingItemId) {
            this.s = loadingItemId;
            changes |= 2;
        } else {
            loadingItemId = this.s;
        }
        MediaInfo mediaInfo = this.a;
        int streamType = mediaInfo == null ? -1 : mediaInfo.getStreamType();
        boolean clearQueue = false;
        if (this.e == 1) {
            if (this.f == 1 || this.f == 3) {
                clearQueue = loadingItemId == 0;
            } else {
                clearQueue = this.f != 2 || streamType != 2;
            }
        }
        SparseArray positions = this.J;
        ArrayList items = this.y;
        if (clearQueue) {
            this.c = 0;
            this.s = 0;
            this.t = 0;
            if (!items.isEmpty()) {
                changes |= 8;
                this.x = 0;
                items.clear();
                positions.clear();
            }
        } else {
            boolean queueChanged = false;
            if (status.has("repeatMode")) {
                Integer repeatMode = iv8.a(status.getString("repeatMode"));
                int mode = repeatMode == null ? this.x : repeatMode.intValue();
                if (this.x != mode) {
                    this.x = mode;
                    queueChanged = true;
                }
            }
            if (status.has("items")) {
                JSONArray queueItems = status.getJSONArray("items");
                int length = queueItems.length();
                SparseArray<Integer> ids = new SparseArray<>();
                for (int index = 0; index < length; index++) {
                    ids.put(index, Integer.valueOf(queueItems.getJSONObject(index).getInt("itemId")));
                }
                ArrayList updatedItems = new ArrayList();
                for (int index = 0; index < length; index++) {
                    Integer id = ids.get(index);
                    JSONObject itemJson = queueItems.getJSONObject(index);
                    Integer oldPosition = (Integer) positions.get(id.intValue());
                    ye3 item = oldPosition == null ? null : (ye3) items.get(oldPosition.intValue());
                    if (item != null) {
                        queueChanged |= item.b(itemJson);
                        updatedItems.add(item);
                        if (index != ((Integer) positions.get(id.intValue())).intValue()) {
                            queueChanged = true;
                        }
                    } else {
                        if (id.intValue() == this.c && this.a != null) {
                            ye3 currentItem = new zd7(this.a).g();
                            currentItem.b(itemJson);
                            updatedItems.add(currentItem);
                        } else {
                            updatedItems.add(new ye3(itemJson));
                        }
                        queueChanged = true;
                    }
                }
                queueChanged |= items.size() != length;
                c(updatedItems);
            }
            if (queueChanged) {
                changes |= 8;
            }
        }
        JSONObject breakStatus = status.optJSONObject("breakStatus");
        Parcelable.Creator<q6> breakCreator = q6.CREATOR;
        q6 adBreak = null;
        if (breakStatus != null && breakStatus.has("currentBreakTime") && breakStatus.has("currentBreakClipTime")) {
            try {
                long breakTime = breakStatus.getLong("currentBreakTime");
                Pattern breakPattern = ua0.a;
                long breakPosition = breakTime * 1000;
                long clipPosition = breakStatus.getLong("currentBreakClipTime") * 1000;
                String breakId = ua0.a("breakId", breakStatus);
                String clipId = ua0.a("breakClipId", breakStatus);
                long skippable = breakStatus.optLong("whenSkippable", -1L);
                if (skippable != -1L) {
                    skippable *= 1000;
                }
                adBreak = new q6(breakPosition, clipPosition, breakId, clipId, skippable);
            } catch (JSONException exception) {
                y03 logger = q6.f;
                Log.e(logger.a, logger.d("Error while creating an AdBreakClipInfo from JSON", new Object[0]), exception);
            }
        }
        q6 oldAdBreak = this.E;
        if (oldAdBreak == null ? adBreak != null : !oldAdBreak.equals(adBreak)) {
            this.z = adBreak != null && (adBreak.c != null || adBreak.d != null);
            this.E = adBreak;
            changes |= 32;
        }
        JSONObject videoInfo = status.optJSONObject("videoInfo");
        y03 videoLogger = cv6.d;
        cv6 video = null;
        if (videoInfo != null) {
            try {
                String hdrType = videoInfo.getString("hdrType");
                int hdr;
                switch (hdrType) {
                    case "sdr":
                        hdr = 1;
                        break;
                    case "hdr10":
                        hdr = 2;
                        break;
                    case "dv":
                        hdr = 3;
                        break;
                    case "hdr":
                        hdr = 4;
                        break;
                    default:
                        videoLogger.b("Unknown HDR type: %s", new Object[]{hdrType});
                        hdr = 0;
                        break;
                }
                video = new cv6(videoInfo.getInt("width"), videoInfo.getInt("height"), hdr);
            } catch (JSONException exception) {
                videoLogger.a(exception, "Error while creating a VideoInfo instance from JSON", new Object[0]);
            }
        }
        cv6 oldVideo = this.F;
        if (oldVideo == null ? video != null : !oldVideo.equals(video)) {
            this.F = video;
            changes |= 64;
        }
        if (status.has("breakInfo") && this.a != null) {
            MediaInfoJsonAdapter.updateBreakInfo(this.a, status.getJSONObject("breakInfo"));
            changes |= 2;
        }
        if (status.has("queueData")) {
            xe3 queue = queueData(status.getJSONObject("queueData"));
            this.H = queue;
            if (this.I != queue.p) {
                this.I = queue.p;
                changes |= 8;
            }
        }
        if (status.has("liveSeekableRange")) {
            changes |= 2;
            JSONObject rangeJson = status.optJSONObject("liveSeekableRange");
            Parcelable.Creator<ce3> rangeCreator = ce3.CREATOR;
            ce3 range = null;
            if (rangeJson != null && rangeJson.has("start") && rangeJson.has("end")) {
                try {
                    double start = rangeJson.getDouble("start");
                    Pattern rangePattern = ua0.a;
                    range = new ce3((long) (start * 1000.0d), (long) (rangeJson.getDouble("end") * 1000.0d), rangeJson.optBoolean("isMovingWindow"), rangeJson.optBoolean("isLiveDone"));
                } catch (JSONException unused) {
                    y03 logger = ce3.e;
                    Log.e(logger.a, logger.d("Ignoring Malformed MediaLiveSeekableRange: ".concat(rangeJson.toString()), new Object[0]));
                }
            }
            this.G = range;
        } else {
            if (this.G != null) {
                changes |= 2;
            }
            this.G = null;
        }
        return changes;
    }

    private static xe3 queueData(JSONObject json) throws JSONException {
        String id = null;
        String entity = null;
        int type = 0;
        String name = null;
        we3 metadata = null;
        int repeat = 0;
        ArrayList items = null;
        int startIndex = 0;
        long startTime = -1L;
        boolean shuffle = false;
        if (json != null) {
            id = ua0.a("id", json);
            entity = ua0.a("entity", json);
            String queueType = json.optString("queueType");
            switch (queueType) {
                case "ALBUM": type = 1; break;
                case "PLAYLIST": type = 2; break;
                case "AUDIOBOOK": type = 3; break;
                case "RADIO_STATION": type = 4; break;
                case "PODCAST_SERIES": type = 5; break;
                case "TV_SERIES": type = 6; break;
                case "VIDEO_PLAYLIST": type = 7; break;
                case "LIVE_TV": type = 8; break;
                case "MOVIE": type = 9; break;
                default: break;
            }
            name = ua0.a("name", json);
            JSONObject container = json.has("containerMetadata") ? json.optJSONObject("containerMetadata") : null;
            if (container != null) {
                String containerType = container.optString("containerType", "");
                int metadataType;
                switch (containerType) {
                    case "AUDIOBOOK_CONTAINER": metadataType = 1; break;
                    default: metadataType = 0; break;
                }
                String title = ua0.a("title", container);
                JSONArray sectionsJson = container.optJSONArray("sections");
                ArrayList sections = null;
                if (sectionsJson != null) {
                    sections = new ArrayList();
                    for (int index = 0; index < sectionsJson.length(); index++) {
                        JSONObject sectionJson = sectionsJson.optJSONObject(index);
                        if (sectionJson != null) {
                            ge3 section = new ge3(0);
                            section.e(sectionJson);
                            sections.add(section);
                        }
                    }
                }
                JSONArray imagesJson = container.optJSONArray("containerImages");
                ArrayList images = null;
                if (imagesJson != null) {
                    images = new ArrayList();
                    CastSdkAdapter.imagesFromJson(images, imagesJson);
                }
                double duration = container.optDouble("containerDuration", 0.0d);
                metadata = new we3();
                metadata.a = metadataType;
                metadata.b = title;
                metadata.c = sections;
                metadata.d = images;
                metadata.e = duration;
            }
            Integer repeatMode = iv8.a(json.optString("repeatMode"));
            repeat = repeatMode == null ? 0 : repeatMode.intValue();
            JSONArray itemsJson = json.optJSONArray("items");
            if (itemsJson != null) {
                items = new ArrayList();
                for (int index = 0; index < itemsJson.length(); index++) {
                    JSONObject itemJson = itemsJson.optJSONObject(index);
                    if (itemJson != null) {
                        try {
                            items.add(new ye3(itemJson));
                        } catch (JSONException unused) {
                        }
                    }
                }
            }
            startIndex = json.optInt("startIndex", 0);
            startTime = json.has("startTime") ? (long) (json.optDouble("startTime", -1L) * 1000.0d) : -1L;
            shuffle = json.optBoolean("shuffle");
        }
        xe3 queue = new xe3();
        queue.a = id;
        queue.b = entity;
        queue.c = type;
        queue.d = name;
        queue.e = metadata;
        queue.f = repeat;
        queue.h = items;
        queue.l = startIndex;
        queue.n = startTime;
        queue.p = shuffle;
        return queue;
    }

    public final void c(ArrayList arrayList) {
        ArrayList arrayList2 = this.y;
        arrayList2.clear();
        SparseArray sparseArray = this.J;
        sparseArray.clear();
        for (int i = 0; i < arrayList.size(); i++) {
            ye3 ye3Var = (ye3) arrayList.get(i);
            arrayList2.add(ye3Var);
            sparseArray.put(ye3Var.b, Integer.valueOf(i));
        }
    }

    public final boolean equals(Object obj) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (this != obj) {
            if (obj instanceof jl3) {
                jl3 jl3Var = (jl3) obj;
                if ((this.w == null) != (jl3Var.w == null) || this.b != jl3Var.b || this.c != jl3Var.c || this.d != jl3Var.d || this.e != jl3Var.e || this.f != jl3Var.f || this.h != jl3Var.h || this.n != jl3Var.n || this.p != jl3Var.p || this.s != jl3Var.s || this.t != jl3Var.t || this.x != jl3Var.x || !Arrays.equals(this.r, jl3Var.r) || !ua0.d(Long.valueOf(this.l), Long.valueOf(jl3Var.l)) || !ua0.d(this.y, jl3Var.y) || !ua0.d(this.a, jl3Var.a) || (((jSONObject = this.w) != null && (jSONObject2 = jl3Var.w) != null && !zp2.a(jSONObject, jSONObject2)) || this.z != jl3Var.z || !ua0.d(this.E, jl3Var.E) || !ua0.d(this.F, jl3Var.F) || !ua0.d(this.G, jl3Var.G) || !rx8.a(this.H, jl3Var.H) || this.I != jl3Var.I)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Long.valueOf(this.b), Integer.valueOf(this.c), Double.valueOf(this.d), Integer.valueOf(this.e), Integer.valueOf(this.f), Long.valueOf(this.h), Long.valueOf(this.l), Double.valueOf(this.n), Boolean.valueOf(this.p), Integer.valueOf(Arrays.hashCode(this.r)), Integer.valueOf(this.s), Integer.valueOf(this.t), String.valueOf(this.w), Integer.valueOf(this.x), this.y, Boolean.valueOf(this.z), this.E, this.F, this.G, this.H});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        JSONObject jSONObject = this.w;
        this.v = jSONObject == null ? null : jSONObject.toString();
        int r = d09.r(parcel, 20293);
        d09.k(parcel, 2, this.a, i);
        long j = this.b;
        d09.q(parcel, 3, 8);
        parcel.writeLong(j);
        int i2 = this.c;
        d09.q(parcel, 4, 4);
        parcel.writeInt(i2);
        double d = this.d;
        d09.q(parcel, 5, 8);
        parcel.writeDouble(d);
        int i3 = this.e;
        d09.q(parcel, 6, 4);
        parcel.writeInt(i3);
        int i4 = this.f;
        d09.q(parcel, 7, 4);
        parcel.writeInt(i4);
        long j2 = this.h;
        d09.q(parcel, 8, 8);
        parcel.writeLong(j2);
        long j3 = this.l;
        d09.q(parcel, 9, 8);
        parcel.writeLong(j3);
        double d2 = this.n;
        d09.q(parcel, 10, 8);
        parcel.writeDouble(d2);
        boolean z = this.p;
        d09.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        d09.j(parcel, 12, this.r);
        int i5 = this.s;
        d09.q(parcel, 13, 4);
        parcel.writeInt(i5);
        int i6 = this.t;
        d09.q(parcel, 14, 4);
        parcel.writeInt(i6);
        d09.l(parcel, 15, this.v);
        int i7 = this.x;
        d09.q(parcel, 16, 4);
        parcel.writeInt(i7);
        d09.p(parcel, 17, this.y);
        boolean z2 = this.z;
        d09.q(parcel, 18, 4);
        parcel.writeInt(z2 ? 1 : 0);
        d09.k(parcel, 19, this.E, i);
        d09.k(parcel, 20, this.F, i);
        d09.k(parcel, 21, this.G, i);
        d09.k(parcel, 22, this.H, i);
        d09.s(parcel, r);
    }
}
