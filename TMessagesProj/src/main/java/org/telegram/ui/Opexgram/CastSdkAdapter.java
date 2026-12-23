package org.telegram.ui.Opexgram;

import android.os.Parcel;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

final class CastSdkAdapter {
    private CastSdkAdapter() {
    }

    static void call(p87 proxy, Parcel data, int code) throws android.os.RemoteException {
        proxy.t(data, code);
    }

    static Parcel query(p87 proxy, Parcel data, int code) throws android.os.RemoteException {
        return proxy.r(data, code);
    }

    static ra0 options(android.os.Parcelable options) {
        Parcel parcel = Parcel.obtain();
        try {
            options.writeToParcel(parcel, 0);
            parcel.setDataPosition(0);
            return ra0.CREATOR.createFromParcel(parcel);
        } finally {
            parcel.recycle();
        }
    }

    static String sessionDeviceId(CastDevice device) {
        Parcel parcel = Parcel.obtain();
        try {
            device.writeToParcel(parcel, 0);
            parcel.setDataPosition(0);
            int end = SafeParcelReader.validateObjectHeader(parcel);
            String id = null;
            while (parcel.dataPosition() < end) {
                int header = SafeParcelReader.readHeader(parcel);
                if (SafeParcelReader.getFieldId(header) == 12) {
                    id = SafeParcelReader.createString(parcel, header);
                } else {
                    SafeParcelReader.skipUnknownField(parcel, header);
                }
            }
            SafeParcelReader.ensureAtEnd(parcel, end);
            return id;
        } finally {
            parcel.recycle();
        }
    }

    static JSONArray imagesToJson(ArrayList images) {
        images.getClass();
        JSONArray json = new JSONArray();
        int size = images.size();
        for (int i = 0; i < size; i++) {
            d47 image = (d47) images.get(i);
            image.getClass();
            JSONObject object = new JSONObject();
            try {
                object.put("url", image.b.toString());
                object.put("width", image.c);
                object.put("height", image.d);
            } catch (JSONException unused) {
            }
            json.put(object);
        }
        return json;
    }

    static void imagesFromJson(ArrayList images, JSONArray json) {
        try {
            images.clear();
            for (int i = 0; i < json.length(); i++) {
                JSONObject object = json.getJSONObject(i);
                try {
                    images.add(new d47(object));
                } catch (IllegalArgumentException unused) {
                }
            }
        } catch (JSONException unused) {
        }
    }

    static MediaError mediaError(JSONObject json) {
        String type = json.optString("type", "ERROR");
        long requestId = json.optLong("requestId");
        Integer code = json.has("detailedErrorCode") ? Integer.valueOf(json.optInt("detailedErrorCode")) : null;
        String reason = ua0.a("reason", json);
        JSONObject customData = json.has("customData") ? json.optJSONObject("customData") : null;
        Parcel parcel = Parcel.obtain();
        try {
            int start = d09.r(parcel, 20293);
            d09.l(parcel, 2, type);
            d09.q(parcel, 3, 8);
            parcel.writeLong(requestId);
            d09.i(parcel, 4, code);
            d09.l(parcel, 5, reason);
            d09.l(parcel, 6, customData == null ? null : customData.toString());
            d09.s(parcel, start);
            parcel.setDataPosition(0);
            return MediaError.CREATOR.createFromParcel(parcel);
        } finally {
            parcel.recycle();
        }
    }
}
