package org.telegram.ui.Opexgram;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

public final class of7 extends zm7 {
    public final /* synthetic */ byte r;
    public final /* synthetic */ sb5 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public of7(sb5 sb5Var) {
        super(sb5Var, true);
        this.r = (byte) 4;
        this.s = sb5Var;
    }

    @Override // zm7
    public final void n() {
        byte b = this.r;
        sb5 sb5Var = this.s;
        switch (b) {
            case 0:
                ni7 ni7Var = sb5Var.c;
                ui7 o = o();
                ni7Var.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = ni7Var.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "GET_STATUS");
                    jl3 jl3Var = ni7Var.f;
                    if (jl3Var != null) {
                        jSONObject.put("mediaSessionId", jl3Var.b);
                    }
                } catch (JSONException unused) {
                }
                ni7Var.n(l, jSONObject.toString());
                ni7Var.p.a(l, o);
                break;
            case 1:
                sb5Var.c.a(o(), -1, null);
                break;
            case 2:
                sb5Var.c.a(o(), 1, null);
                break;
            case 3:
                sb5Var.c.a(o(), 0, 2);
                break;
            case 4:
                ni7 ni7Var2 = sb5Var.c;
                ui7 o2 = o();
                ni7Var2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l2 = ni7Var2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put(TeXSymbolParser.TYPE_ATTR, "QUEUE_GET_ITEM_IDS");
                    jSONObject2.put("mediaSessionId", ni7Var2.p());
                } catch (JSONException unused2) {
                }
                ni7Var2.n(l2, jSONObject2.toString());
                ni7Var2.r.a(l2, o2);
                break;
            case 5:
                ni7 ni7Var3 = sb5Var.c;
                ui7 o3 = o();
                ni7Var3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = ni7Var3.l();
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "PAUSE");
                    jSONObject3.put("mediaSessionId", ni7Var3.p());
                } catch (JSONException unused3) {
                }
                ni7Var3.n(l3, jSONObject3.toString());
                ni7Var3.k.a(l3, o3);
                break;
            default:
                ni7 ni7Var4 = sb5Var.c;
                ui7 o4 = o();
                ni7Var4.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l4 = ni7Var4.l();
                try {
                    jSONObject4.put("requestId", l4);
                    jSONObject4.put(TeXSymbolParser.TYPE_ATTR, "PLAY");
                    jSONObject4.put("mediaSessionId", ni7Var4.p());
                } catch (JSONException unused4) {
                }
                ni7Var4.n(l4, jSONObject4.toString());
                ni7Var4.l.a(l4, o4);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ of7(sb5 sb5Var, byte b) {
        super(sb5Var, false);
        this.r = b;
        this.s = sb5Var;
    }
}
