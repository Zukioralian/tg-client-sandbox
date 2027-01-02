package org.telegram.ui.Opexgram;
import java.util.Date;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

public abstract class k29 {
    public static ih6 a(String str) {
        try {
        JSONObject jSONObject = new JSONObject(str);
        String a = h19.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        String str2 = "card".equals(h19.a(jSONObject.getString(TeXSymbolParser.TYPE_ATTR))) ? "card" : null;
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        ea0 ea0Var = new ea0((String) null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), (String) null, h19.a(jSONObject2.optString("name")), h19.a(jSONObject2.optString("address_line1")), h19.a(jSONObject2.optString("address_line2")), h19.a(jSONObject2.optString("address_city")), h19.a(jSONObject2.optString("address_state")), h19.a(jSONObject2.optString("address_zip")), h19.a(jSONObject2.optString("address_country")), l19.a(h19.a(jSONObject2.optString("brand"))), h19.a(jSONObject2.optString("last4")), h19.a(jSONObject2.optString("fingerprint")), l19.b(h19.a(jSONObject2.optString("funding"))), h19.a(jSONObject2.optString("country")), h19.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new ih6(a, valueOf, ea0Var, str2);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
