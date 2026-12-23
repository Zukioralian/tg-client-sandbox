package com.android.billingclient.api;

import org.json.JSONException;

public final class OpexgramProductDetailsFactory {
    private OpexgramProductDetailsFactory() {
    }

    public static ProductDetails fromJson(String json) throws JSONException {
        return new ProductDetails(json);
    }
}
