package org.telegram.ui.Opexgram;
import android.util.Log;
import com.google.android.gms.cast.MediaInfo;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

public final class dj7 extends zm7 {
    public final /* synthetic */ byte r;
    public final /* synthetic */ sb5 s;
    public final /* synthetic */ Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dj7(sb5 sb5Var, int[] iArr) {
        super(sb5Var, true);
        this.r = (byte) 0;
        this.s = sb5Var;
        this.t = iArr;
    }

    @Override // zm7
    public final void n() {
        JSONObject jSONObject;
        byte b = this.r;
        Object obj = this.t;
        sb5 sb5Var = this.s;
        boolean z = false;
        switch (b) {
            case 0:
                ni7 ni7Var = sb5Var.c;
                ui7 o = o();
                int[] iArr = (int[]) obj;
                ni7Var.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l = ni7Var.l();
                try {
                    jSONObject2.put("requestId", l);
                    jSONObject2.put(TeXSymbolParser.TYPE_ATTR, "QUEUE_GET_ITEMS");
                    jSONObject2.put("mediaSessionId", ni7Var.p());
                    JSONArray jSONArray = new JSONArray();
                    for (int i : iArr) {
                        jSONArray.put(i);
                    }
                    jSONObject2.put("itemIds", jSONArray);
                } catch (JSONException unused) {
                }
                ni7Var.n(l, jSONObject2.toString());
                ni7Var.s.a(l, o);
                break;
            case 1:
                ni7 ni7Var2 = sb5Var.c;
                ui7 o2 = o();
                ee3 ee3Var = (ee3) obj;
                ni7Var2.getClass();
                MediaInfo mediaInfo = ee3Var.a;
                xe3 xe3Var = ee3Var.b;
                if (mediaInfo != null || xe3Var != null) {
                    long[] jArr = ee3Var.f;
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        MediaInfo mediaInfo2 = ee3Var.a;
                        if (mediaInfo2 != null) {
                            jSONObject3.put("media", mediaInfo2.zza());
                        }
                        if (xe3Var != null) {
                            jSONObject3.put("queueData", xe3Var.b());
                        }
                        jSONObject3.putOpt("autoplay", ee3Var.c);
                        long j = ee3Var.d;
                        if (j != -1) {
                            Pattern pattern = ua0.a;
                            jSONObject3.put("currentTime", j / 1000.0d);
                        }
                        jSONObject3.put("playbackRate", ee3Var.e);
                        jSONObject3.putOpt("credentials", ee3Var.n);
                        jSONObject3.putOpt("credentialsType", ee3Var.p);
                        jSONObject3.putOpt("atvCredentials", ee3Var.r);
                        jSONObject3.putOpt("atvCredentialsType", ee3Var.s);
                        if (jArr != null) {
                            JSONArray jSONArray2 = new JSONArray();
                            for (int i2 = 0; i2 < jArr.length; i2++) {
                                jSONArray2.put(i2, jArr[i2]);
                            }
                            jSONObject3.put("activeTrackIds", jSONArray2);
                        }
                        jSONObject3.putOpt("customData", ee3Var.l);
                        jSONObject3.put("requestId", ee3Var.t);
                        jSONObject = jSONObject3;
                    } catch (JSONException e) {
                        y03 y03Var = ee3.v;
                        Log.e(y03Var.a, y03Var.d("Error transforming MediaLoadRequestData into JSONObject", e));
                        jSONObject = new JSONObject();
                    }
                    long l2 = ni7Var2.l();
                    try {
                        jSONObject.put("requestId", l2);
                        jSONObject.put(TeXSymbolParser.TYPE_ATTR, "LOAD");
                    } catch (JSONException unused2) {
                    }
                    ni7Var2.n(l2, jSONObject.toString());
                    ni7Var2.j.a(l2, o2);
                    break;
                } else {
                    bq2.j("MediaInfo and MediaQueueData should not be both null");
                    break;
                }
            default:
                ni7 ni7Var3 = sb5Var.c;
                ui7 o3 = o();
                ni7Var3.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l3 = ni7Var3.l();
                long j2 = ((mh3) obj).a;
                try {
                    jSONObject4.put("requestId", l3);
                    jSONObject4.put(TeXSymbolParser.TYPE_ATTR, "SEEK");
                    jSONObject4.put("mediaSessionId", ni7Var3.p());
                    Pattern pattern2 = ua0.a;
                    jSONObject4.put("currentTime", j2 / 1000.0d);
                } catch (JSONException unused3) {
                }
                ni7Var3.n(l3, jSONObject4.toString());
                ni7Var3.g = Long.valueOf(j2);
                ni7Var3.m.a(l3, new ph7(ni7Var3, o3, (byte) 0));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dj7(sb5 sb5Var, Object obj, byte b) {
        super(sb5Var, false);
        this.r = b;
        this.s = sb5Var;
        this.t = obj;
    }
}
