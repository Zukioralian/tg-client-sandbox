package org.telegram.ui.Opexgram;

import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.R;
import org.telegram.messenger.UserObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.*;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.LaunchActivity;

import java.util.ArrayList;

public final class om4 {
    public static final int[] g = {60, 300, 900, 3600};
    public static final om4[] h = new om4[5];
    public static SharedPreferences i;
    public final int a;
    public final String b;
    public final ArrayList<mm4> c = new ArrayList<>();
    public final ArrayList<nm4> d = new ArrayList<>();
    public final e74 e = new e74(this, (byte) 21);
    public boolean f;

    public om4(int i2) {
        this.a = i2;
        String str = "jobs_" + i2;
        this.b = str;
        this.c.clear();
        String string = i().getString(str, null);
        if (string != null) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                if (jSONObject.optInt("version") == 1) {
                    JSONArray optJSONArray = jSONObject.optJSONArray("jobs");
                    for (int i3 = 0; optJSONArray != null && i3 < optJSONArray.length(); i3++) {
                        mm4 c = c(optJSONArray.optJSONObject(i3));
                        if (c != null) {
                            this.c.add(c);
                        }
                    }
                }
            } catch (Exception e) {
                FileLog.e(e);
            }
        }
    }

    public static String a(mm4 mm4Var) {
        String str = mm4Var.n;
        String upperCase = str == null ? "" : str.toUpperCase();
        if (upperCase.contains("BALANCE_TOO_LOW")) {
            return LocaleController.getString(R.string.OpexgramScheduledGiftErrorBalance);
        }
        if (upperCase.contains("USER_USAGE_LIMITED")) {
            return LocaleController.getString(R.string.OpexgramScheduledGiftErrorUserLimit);
        }
        if (upperCase.contains("SOLD_OUT") || upperCase.contains("USAGE_LIMITED")) {
            return LocaleController.getString(R.string.OpexgramScheduledGiftErrorSoldOut);
        }
        if ("PRICE_INCREASED".equals(upperCase)) {
            return LocaleController.formatString(R.string.OpexgramScheduledGiftErrorPrice, LocaleController.formatNumber(mm4Var.f, ','), LocaleController.formatNumber(mm4Var.o, ','));
        }
        if ("MISSED".equals(upperCase)) {
            return LocaleController.getString(R.string.OpexgramScheduledGiftErrorMissed);
        }
        if ("NO_RECIPIENT".equals(upperCase)) {
            return LocaleController.getString(R.string.OpexgramScheduledGiftErrorRecipient);
        }
        if ("NO_PAYMENT_FORM".equals(upperCase)) {
            return LocaleController.getString(R.string.OpexgramScheduledGiftErrorForm);
        }
        if ("PAYMENT_UNVERIFIED".equals(upperCase)) {
            return LocaleController.getString(R.string.OpexgramScheduledGiftErrorUnverified);
        }
        if (!"FAILED_SEND_STARS".equals(upperCase) && !upperCase.isEmpty()) {
            return mm4Var.n;
        }
        return LocaleController.getString(R.string.OpexgramScheduledGiftErrorPayment);
    }

    public static mm4 c(JSONObject jSONObject) {
        TL_stars.StarGift starGift = null;
        TLRPC.TL_textWithEntities tL_textWithEntities = null;
        if (jSONObject == null) {
            return null;
        }
        mm4 mm4Var = new mm4();
        mm4Var.a = jSONObject.optString("id");
        mm4Var.b = jSONObject.optLong("dialog_id");
        mm4Var.c = jSONObject.optLong("gift_id");
        mm4Var.d = jSONObject.optBoolean("anonymous");
        mm4Var.e = jSONObject.optBoolean("upgrade");
        mm4Var.f = jSONObject.optLong("stars");
        mm4Var.g = jSONObject.optInt("created_at");
        mm4Var.h = jSONObject.optBoolean("when_online");
        mm4Var.i = jSONObject.optInt("due_at");
        mm4Var.j = jSONObject.optInt("next_attempt", mm4Var.i);
        mm4Var.k = jSONObject.optInt("attempts");
        mm4Var.l = jSONObject.optInt("status");
        mm4Var.n = jSONObject.optString("error", "");
        mm4Var.o = jSONObject.optLong("error_stars");
        String optString = jSONObject.optString("gift", "");
        if (optString != null && !optString.isEmpty()) {
            try {
                SerializedData serializedData = new SerializedData(Utilities.hexToBytes(optString));
                starGift = TL_stars.StarGift.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                serializedData.cleanup();
            } catch (Exception e) {
                FileLog.e(e);
            }
            mm4Var.p = starGift;
            String optString2 = jSONObject.optString("message", "");
            if (optString2 != null && !optString2.isEmpty()) {
                try {
                    SerializedData serializedData2 = new SerializedData(Utilities.hexToBytes(optString2));
                    tL_textWithEntities = TLRPC.TL_textWithEntities.TLdeserialize(serializedData2, serializedData2.readInt32(true), true);
                    serializedData2.cleanup();
                } catch (Exception e2) {
                    FileLog.e(e2);
                }
                mm4Var.q = tL_textWithEntities;
                if (mm4Var.a != null || mm4Var.a.isEmpty() || mm4Var.c == 0 || mm4Var.i == 0) {
                    return null;
                }
                boolean optBoolean = jSONObject.optBoolean("paying", mm4Var.l == 1);
                int i2 = mm4Var.l;
                if ((i2 == 1 && optBoolean) || (i2 == 0 && "FAILED_SEND_STARS".equals(mm4Var.n))) {
                    mm4Var.l = 2;
                    mm4Var.n = "PAYMENT_UNVERIFIED";
                    mm4Var.j = mm4Var.i;
                } else if (mm4Var.l == 1) {
                    mm4Var.l = 0;
                } else if (mm4Var.l != 0 && mm4Var.l != 2) {
                    mm4Var.l = 2;
                }
                return mm4Var;
            }
            tL_textWithEntities = null;
            mm4Var.q = tL_textWithEntities;
            if (mm4Var.a != null) {
            }
            return null;
        }
        starGift = null;
        mm4Var.p = starGift;
        String optString22 = jSONObject.optString("message", "");
        if (optString22 != null) {
            SerializedData serializedData22 = new SerializedData(Utilities.hexToBytes(optString22));
            tL_textWithEntities = TLRPC.TL_textWithEntities.TLdeserialize(serializedData22, serializedData22.readInt32(true), true);
            serializedData22.cleanup();
            mm4Var.q = tL_textWithEntities;
            if (mm4Var.a != null) {
            }
            return null;
        }
        tL_textWithEntities = null;
        mm4Var.q = tL_textWithEntities;
        if (mm4Var.a != null) {
        }
        return null;
    }

    public static synchronized om4 d(int i2) {
        om4 om4Var;
        synchronized (om4.class) {
            om4[] om4VarArr = h;
            if (om4VarArr[i2] == null) {
                om4VarArr[i2] = new om4(i2);
            }
            om4Var = om4VarArr[i2];
        }
        return om4Var;
    }

    public static boolean g(String str) {
        String upperCase = str == null ? "" : str.toUpperCase();
        if (upperCase.contains("SOLD_OUT") || upperCase.contains("USAGE_LIMITED") || upperCase.contains("BALANCE_TOO_LOW")) {
            return true;
        }
        String upperCase2 = upperCase.toUpperCase();
        return !("NO_PAYMENT_FORM".equals(upperCase2) || "FAILED_SEND_STARS".equals(upperCase2) || upperCase2.contains("NETWORK") || upperCase2.contains("TIMEOUT") || upperCase2.contains("CONNECTION") || upperCase2.contains("INTERNAL") || upperCase2.contains("FLOOD_WAIT") || upperCase2.contains("FLOOD_PREMIUM_WAIT") || upperCase2.contains("FORM_EXPIRED") || upperCase2.contains("RPC_CALL_FAIL") || upperCase2.contains("WORKER_BUSY") || upperCase2.contains("TEMPORARY"));
    }

    public static synchronized SharedPreferences i() {
        SharedPreferences sharedPreferences;
        synchronized (om4.class) {
            if (i == null) {
                i = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_scheduled_gifts", 0);
            }
            sharedPreferences = i;
        }
        return sharedPreferences;
    }

    public static String l(TLObject tLObject) {
        if (tLObject == null) {
            return "";
        }
        try {
            SerializedData serializedData = new SerializedData(tLObject.getObjectSize());
            tLObject.serializeToStream(serializedData);
            String bytesToHex = Utilities.bytesToHex(serializedData.toByteArray());
            serializedData.cleanup();
            return bytesToHex;
        } catch (Exception e) {
            FileLog.e(e);
            return "";
        }
    }

    public static JSONObject m(mm4 mm4Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", mm4Var.a);
            jSONObject.put("dialog_id", mm4Var.b);
            jSONObject.put("gift_id", mm4Var.c);
            jSONObject.put("anonymous", mm4Var.d);
            jSONObject.put("upgrade", mm4Var.e);
            jSONObject.put("stars", mm4Var.f);
            jSONObject.put("created_at", mm4Var.g);
            jSONObject.put("when_online", mm4Var.h);
            jSONObject.put("due_at", mm4Var.i);
            jSONObject.put("next_attempt", mm4Var.j);
            jSONObject.put("attempts", mm4Var.k);
            jSONObject.put("status", mm4Var.l);
            jSONObject.put("paying", mm4Var.m);
            String str = mm4Var.n;
            if (str == null) {
                str = "";
            }
            jSONObject.put("error", str);
            jSONObject.put("error_stars", mm4Var.o);
            jSONObject.put("gift", l(mm4Var.p));
            jSONObject.put("message", l(mm4Var.q));
            return jSONObject;
        } catch (Exception e) {
            FileLog.e(e);
            return new JSONObject();
        }
    }

    public final void b(mm4 mm4Var, String str, boolean z) {
        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
        mm4Var.k++;
        mm4Var.m = false;
        mm4Var.n = str;
        boolean z2 = z || g(str) || currentTime - mm4Var.i > 86400;
        if (z2) {
            mm4Var.l = 2;
            mm4Var.j = mm4Var.i;
        } else {
            mm4Var.l = 0;
            int[] iArr = g;
            mm4Var.j = currentTime + iArr[Math.min(mm4Var.k - 1, iArr.length - 1)];
        }
        k(false);
        h();
        if (z2 && LaunchActivity.isActive) {
            BulletinFactory.global().createErrorBulletin(LocaleController.formatString(R.string.OpexgramScheduledGiftFailed, a(mm4Var))).show();
        }
        this.f = false;
        j();
    }

    public final mm4 e(String str) {
        int i2 = 0;
        while (true) {
            ArrayList<mm4> arrayList = this.c;
            if (i2 >= arrayList.size()) {
                return null;
            }
            if (arrayList.get(i2).a.equals(str)) {
                return arrayList.get(i2);
            }
            i2++;
        }
    }

    public final boolean f(long j) {
        if (j <= 0) {
            return false;
        }
        int i2 = this.a;
        TLGen_User user = MessagesController.getInstance(i2).getUser(Long.valueOf(j));
        if (user == null || user.bot || UserObject.isUserSelf(user)) {
            return false;
        }
        if (MessagesController.getInstance(i2).onlinePrivacy.containsKey(Long.valueOf(user.id))) {
            return true;
        }
        TLGen_UserStatus userStatus = user.status;
        return userStatus != null && userStatus.expires > ConnectionsManager.getInstance(i2).getCurrentTime();
    }

    public final void h() {
        int i2 = 0;
        while (true) {
            ArrayList<nm4> arrayList = this.d;
            if (i2 >= arrayList.size()) {
                return;
            }
            UniversalAdapter universalAdapter = ((gk5) arrayList.get(i2)).c;
            if (universalAdapter != null) {
                universalAdapter.update(true);
            }
            i2++;
        }
    }

    public final void j() {
        e74 e74Var = this.e;
        AndroidUtilities.cancelRunOnUIThread(e74Var);
        if (this.f) {
            return;
        }
        ArrayList<mm4> arrayList = this.c;
        if (arrayList.isEmpty() || !uf4.x()) {
            return;
        }
        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            mm4 mm4Var = arrayList.get(i2);
            if (mm4Var.l == 0) {
                long max = Math.max(0L, (Math.max(mm4Var.i, mm4Var.j) - currentTime) * 1000L);
                if (mm4Var.h) {
                    if (!f(mm4Var.b)) {
                        max = 60000L;
                    }
                    j = Math.min(j, max);
                } else {
                    j = Math.min(j, max);
                }
            }
        }
        if (j != Long.MAX_VALUE) {
            AndroidUtilities.runOnUIThread(e74Var, Math.min(60000L, j));
        }
    }

    public final boolean k(boolean z) {
        ArrayList<mm4> arrayList = this.c;
        try {
            JSONArray jSONArray = new JSONArray();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                jSONArray.put(m(arrayList.get(i2)));
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("version", 1);
            jSONObject.put("jobs", jSONArray);
            SharedPreferences.Editor putString = i().edit().putString(this.b, jSONObject.toString());
            if (z) {
                return putString.commit();
            }
            putString.apply();
            return true;
        } catch (Exception e) {
            FileLog.e(e);
            return false;
        }
    }
}
