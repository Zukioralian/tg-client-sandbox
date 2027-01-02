package org.telegram.messenger;

import static org.telegram.messenger.MessagesController.findUpdatesAndRemove;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Consumer;
import androidx.core.util.Pair;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingFlowParams;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ConsumeParams;
import com.android.billingclient.api.PendingPurchasesParams;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesResponseListener;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.QueryProductDetailsParams;
import com.android.billingclient.api.QueryPurchasesParams;

import org.telegram.messenger.utils.BillingUtilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.PremiumPreviewFragment;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Currency;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import android.text.TextUtils;
import org.telegram.ui.Opexgram.bq2;
import org.telegram.ui.Opexgram.br7;
import org.telegram.ui.Opexgram.d4;
import org.telegram.ui.Opexgram.d9;
import org.telegram.ui.Opexgram.dc9;
import org.telegram.ui.Opexgram.eo7;
import org.telegram.ui.Opexgram.ge7;
import org.telegram.ui.Opexgram.hc1;
import org.telegram.ui.Opexgram.hr4;
import org.telegram.ui.Opexgram.hw;
import org.telegram.ui.Opexgram.iw;
import org.telegram.ui.Opexgram.j53;
import org.telegram.ui.Opexgram.jw;
import org.telegram.ui.Opexgram.k01;
import org.telegram.ui.Opexgram.kw;
import org.telegram.ui.Opexgram.le6;
import org.telegram.ui.Opexgram.n01;
import org.telegram.ui.Opexgram.n15;
import org.telegram.ui.Opexgram.of4;
import org.telegram.ui.Opexgram.q65;
import org.telegram.ui.Opexgram.qo7;
import org.telegram.ui.Opexgram.r65;
import org.telegram.ui.Opexgram.w80;
import org.telegram.ui.Opexgram.wv;
import org.telegram.ui.Opexgram.x55;
import org.telegram.ui.Opexgram.xv;
import org.telegram.ui.Opexgram.yv;
import org.telegram.ui.Opexgram.z42;
import org.telegram.ui.Opexgram.zd7;
import org.telegram.ui.Opexgram.zr7;
import org.telegram.ui.Opexgram.zv;
import java.util.HashSet;
import org.json.JSONObject;
import org.telegram.messenger.BillingController;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Opexgram.aw;

public class BillingController implements PurchasesUpdatedListener, BillingClientStateListener {
    public final static String PREMIUM_PRODUCT_ID = "telegram_premium";
    public final static QueryProductDetailsParams.Product PREMIUM_PRODUCT = QueryProductDetailsParams.Product.newBuilder()
            .setProductType(BillingClient.ProductType.SUBS)
            .setProductId(PREMIUM_PRODUCT_ID)
            .build();

    @Nullable
    public static ProductDetails PREMIUM_PRODUCT_DETAILS;

    private static BillingController instance;

    public static boolean billingClientEmpty;

    private final Map<String, Consumer<BillingResult>> resultListeners = new HashMap<>();
    private final Set<String> requestingTokens = Collections.newSetFromMap(new ConcurrentHashMap<>());
    private final Map<String, Integer> currencyExpMap = new HashMap<>();
    private final BillingClient billingClient;
    private String lastPremiumTransaction;
    private String lastPremiumToken;
    private boolean isDisconnected;
    private Runnable onCanceled;

    public static BillingController getInstance() {
        if (instance == null) {
            instance = new BillingController(ApplicationLoader.applicationContext);
        }
        return instance;
    }

    private BillingController(Context ctx) {
        billingClient = BillingClient.newBuilder(ctx)
                .enablePendingPurchases(PendingPurchasesParams.newBuilder().enableOneTimeProducts().build())
                .setListener(this)
                .build();
    }

    public void setOnCanceled(Runnable onCanceled) {
        this.onCanceled = onCanceled;
    }

    public String getLastPremiumTransaction() {
        return lastPremiumTransaction;
    }

    public String getLastPremiumToken() {
        return lastPremiumToken;
    }

    public String formatCurrency(long amount, String currency) {
        return formatCurrency(amount, currency, getCurrencyExp(currency));
    }

    public String formatCurrency(long amount, String currency, int exp) {
        return formatCurrency(amount, currency, exp, false);
    }

    private static NumberFormat currencyInstance;
    private static NumberFormat currencyInstanceRounded;
    public String formatCurrency(long amount, String currency, int exp, boolean rounded) {
        if (currency == null || currency.isEmpty()) {
            return String.valueOf(amount);
        }
        if ("TON".equalsIgnoreCase(currency)) {
            return "TON " + (amount / 1_000_000_000.0);
        }
        if ("XTR".equalsIgnoreCase(currency)) {
            return "XTR " + LocaleController.formatNumber(amount, ',');
        }
        Currency cur = Currency.getInstance(currency);
        if (cur != null) {
            if (currencyInstance == null) {
                currencyInstance = NumberFormat.getCurrencyInstance();
            }
            currencyInstance.setCurrency(cur);
            if (rounded) {
                currencyInstance.setMaximumFractionDigits(0);
                currencyInstance.setMinimumFractionDigits(0);
                return currencyInstance.format(Math.round(amount / Math.pow(10, exp)));
            }
            final int defaultFractionDigits = cur.getDefaultFractionDigits();
            currencyInstance.setMinimumFractionDigits(defaultFractionDigits);
            currencyInstance.setMaximumFractionDigits(defaultFractionDigits);
            return currencyInstance.format(amount / Math.pow(10, exp));
        }
        return amount + " " + currency;
    }

    @SuppressWarnings("ConstantConditions")
    public int getCurrencyExp(String currency) {
        BillingUtilities.extractCurrencyExp(currencyExpMap);
        return currencyExpMap.getOrDefault(currency, 0);
    }

    public void startConnection() {
        if (isReady()) {
            return;
        }
        try {
            BillingUtilities.extractCurrencyExp(currencyExpMap);
            if (!BuildVars.useInvoiceBilling()) {
                billingClient.startConnection(this);
            }
        } catch (Exception e) {
            FileLog.e(e);
        }
    }

    private void switchToInvoice() {
        if (billingClientEmpty) {
            return;
        }
        billingClientEmpty = true;
        NotificationCenter.getGlobalInstance().postNotificationNameOnUIThread(NotificationCenter.billingProductDetailsUpdated);
    }

    private void switchBackFromInvoice() {
        if (!billingClientEmpty) {
            return;
        }
        billingClientEmpty = false;
        NotificationCenter.getGlobalInstance().postNotificationNameOnUIThread(NotificationCenter.billingProductDetailsUpdated);
    }

    public boolean isReady() {
        return billingClient.isReady();
    }

    public interface ProductDetailsResponseListenerLegacy {
        void onProductDetailsResponse(BillingResult billingResult, List<ProductDetails> list);
    }

    public static void deliverProductDetails(ProductDetailsResponseListenerLegacy responseListener, BillingResult billingResult, List<ProductDetails> productDetails) {
        responseListener.onProductDetailsResponse(billingResult, productDetails);
    }

    public static void deliverLegacyProductDetails(ProductDetailsResponseListenerLegacy responseListener, org.telegram.ui.Opexgram.kw billingResult, org.telegram.ui.Opexgram.r65 queryResult) throws org.json.JSONException {
        List<ProductDetails> productDetails = new ArrayList<>(queryResult.a.size());
        for (Object product : queryResult.a) {
            productDetails.add(com.android.billingclient.api.OpexgramProductDetailsFactory.fromJson(((org.telegram.ui.Opexgram.n15) product).a));
        }
        deliverLegacyProductDetails(responseListener, billingResult, productDetails);
    }

    public static void deliverLegacyProductDetails(ProductDetailsResponseListenerLegacy responseListener, org.telegram.ui.Opexgram.kw billingResult, List<ProductDetails> productDetails) {
        deliverProductDetails(responseListener, BillingResult.newBuilder()
            .setResponseCode(billingResult.a)
            .setDebugMessage(billingResult.c)
            .setOnPurchasesUpdatedSubResponseCode(billingResult.b)
            .build(), productDetails);
    }

    public void queryProductDetails(List<QueryProductDetailsParams.Product> products, ProductDetailsResponseListenerLegacy responseListener) {
        if (!isReady()) {
            throw new IllegalStateException("Billing: Controller should be ready for this call!");
        }
        billingClient.queryProductDetailsAsync(QueryProductDetailsParams.newBuilder().setProductList(products).build(), (billingResult, queryProductDetailsResult) ->
            deliverProductDetails(responseListener, billingResult, queryProductDetailsResult.getProductDetailsList()));
    }

    /**
     * {@link BillingClient#queryPurchasesAsync} returns only active subscriptions and not consumed purchases.
     */
    public void queryPurchases(String productType, PurchasesResponseListener responseListener) {
        billingClient.queryPurchasesAsync(QueryPurchasesParams.newBuilder().setProductType(productType).build(), responseListener);
    }

    public boolean startManageSubscription(Context ctx, String productId) {
        try {
            ctx.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(String.format("https://play.google.com/store/account/subscriptions?sku=%s&package=%s", productId, ctx.getPackageName()))));
            return true;
        } catch (ActivityNotFoundException e) {
            return false;
        }
    }

    public void addResultListener(String productId, n01 listener) {
        addResultListener(productId, (Consumer<BillingResult>) result -> listener.accept(result));
    }

    public void addResultListener(String productId, Consumer<BillingResult> listener) {
        resultListeners.put(productId, listener);
    }

    public void launchBillingFlow(Activity activity, AccountInstance accountInstance, TLGen_InputStorePaymentPurpose paymentPurpose, List<BillingFlowParams.ProductDetailsParams> productDetails) {
        launchBillingFlow(activity, accountInstance, paymentPurpose, productDetails, null, false);
    }

    public void launchBillingFlow(Activity activity, AccountInstance accountInstance, TLGen_InputStorePaymentPurpose paymentPurpose, List<BillingFlowParams.ProductDetailsParams> productDetails, BillingFlowParams.SubscriptionUpdateParams subscriptionUpdateParams, boolean checkedConsume) {
        if (!isReady() || activity == null) {
            return;
        }

        if ((paymentPurpose instanceof TLGen_InputStorePaymentPurpose_inputStorePaymentGiftPremium || paymentPurpose instanceof TLGen_InputStorePaymentPurpose_inputStorePaymentStarsTopup || paymentPurpose instanceof TLGen_InputStorePaymentPurpose_inputStorePaymentStarsGift) && !checkedConsume) {
            FileLog.d("BillingController.launchBillingFlow, checking consumables");
            queryPurchases(BillingClient.ProductType.INAPP, (billingResult, list) -> {
                if (billingResult.getResponseCode() == BillingClient.BillingResponseCode.OK) {
                    FileLog.d("BillingController.launchBillingFlow, checked consumables: OK");
                    Runnable callback = () -> launchBillingFlow(activity, accountInstance, paymentPurpose, productDetails, subscriptionUpdateParams, true);

                    AtomicInteger productsToBeConsumed = new AtomicInteger(0);
                    List<String> productsConsumed = new ArrayList<>();
                    for (Purchase purchase : list) {
                        if (purchase.isAcknowledged()) {
                            for (BillingFlowParams.ProductDetailsParams params : productDetails) {
                                String productId = params.zza().getProductId();
                                if (purchase.getProducts().contains(productId)) {
                                    productsToBeConsumed.incrementAndGet();
                                    FileLog.d("BillingController.launchBillingFlow, consuming " + purchase.getPurchaseToken());
                                    billingClient.consumeAsync(
                                        ConsumeParams.newBuilder()
                                            .setPurchaseToken(purchase.getPurchaseToken())
                                            .build(),
                                        (billingResult1, s) -> {
                                            if (billingResult1.getResponseCode() == BillingClient.BillingResponseCode.OK) {
                                                FileLog.d("BillingController.launchBillingFlow, consumed " + purchase.getPurchaseToken() + ": OK");
                                                productsConsumed.add(productId);
                                                if (productsToBeConsumed.get() == productsConsumed.size()) {
                                                    callback.run();
                                                }
                                            } else {
                                                FileLog.d("BillingController.launchBillingFlow, consumed " + purchase.getPurchaseToken() + ": " + billingResult1.getResponseCode() + " " + billingResult1.getDebugMessage());
                                                productsConsumed.add(null);
                                                if (productsToBeConsumed.get() == productsConsumed.size()) {
                                                    callback.run();
                                                }
                                            }
                                        }
                                    );
                                    break;
                                }
                            }
                        } else {
                            productsToBeConsumed.incrementAndGet();
                            onPurchasesUpdatedInternal(BillingResult.newBuilder().setResponseCode(BillingClient.BillingResponseCode.OK).build(), Collections.singletonList(purchase), () -> {
                                productsConsumed.add(null);
                                if (productsToBeConsumed.get() == productsConsumed.size()) {
                                    callback.run();
                                }
                            });
                        }
                    }

                    if (productsToBeConsumed.get() == 0) {
                        callback.run();
                    }
                } else {
                    FileLog.d("BillingController.launchBillingFlow, checked consumables: " + billingResult.getResponseCode() + " " + billingResult.getDebugMessage());
                    launchBillingFlow(activity, accountInstance, paymentPurpose, productDetails, subscriptionUpdateParams, false);
                }
            });
            return;
        }
        if (checkedConsume) {
            FileLog.d("BillingController.launchBillingFlow, consumables checked, launching flow...");
        }

        Pair<String, String> payload = BillingUtilities.createDeveloperPayload(paymentPurpose, accountInstance);
        String obfuscatedAccountId = payload.first;
        String obfuscatedData = payload.second;

        BillingFlowParams.Builder flowParams = BillingFlowParams.newBuilder()
                .setObfuscatedAccountId(obfuscatedAccountId)
                .setObfuscatedProfileId(obfuscatedData)
                .setProductDetailsParamsList(productDetails);
        if (subscriptionUpdateParams != null) {
            flowParams.setSubscriptionUpdateParams(subscriptionUpdateParams);
        }
        final BillingResult result = billingClient.launchBillingFlow(activity, flowParams.build());
        int responseCode = result.getResponseCode();
        if (responseCode != BillingClient.BillingResponseCode.OK) {
            FileLog.d("Billing: Launch Error: " + responseCode + ", " + obfuscatedAccountId + ", " + obfuscatedData);
        }
    }

    public static void i(BillingController controller, Activity activity, AccountInstance accountInstance, TLRPC.InputStorePaymentPurpose paymentPurpose, List<?> products, iw replacement) {
        if (!controller.isReady() || activity == null) {
            return;
        }
        // The legacy consumables callback captures hw/iw instead of the SDK parameter objects.
        List<BillingFlowParams.ProductDetailsParams> productDetails = new ArrayList<>(products.size());
        for (Object product : products) {
            if (product instanceof hw) {
                hw legacy = (hw) product;
                BillingFlowParams.ProductDetailsParams.Builder builder = BillingFlowParams.ProductDetailsParams.newBuilder()
                        .setProductDetails(com.android.billingclient.api.OpexgramProductDetailsFactory.fromJsonUnchecked(legacy.a.a));
                if (legacy.b != null) {
                    builder.setOfferToken(legacy.b);
                }
                productDetails.add(builder.build());
            } else {
                productDetails.add((BillingFlowParams.ProductDetailsParams) product);
            }
        }
        BillingFlowParams.SubscriptionUpdateParams updateParams = null;
        if (replacement != null) {
            BillingFlowParams.SubscriptionUpdateParams.Builder builder = BillingFlowParams.SubscriptionUpdateParams.newBuilder()
                    .setOldPurchaseToken(replacement.a);
            if (replacement.b != 0) {
                builder.setSubscriptionReplacementMode(replacement.b);
            }
            updateParams = builder.build();
        }
        controller.launchBillingFlow(activity, accountInstance, paymentPurpose, productDetails, updateParams, true);
    }

    @Override
    public void onPurchasesUpdated(@NonNull BillingResult billing, @Nullable List<Purchase> list) {
        onPurchasesUpdatedInternal(billing, list, null);
    }

    public void onPurchasesUpdatedInternal(@NonNull BillingResult billing, @Nullable List<Purchase> list, @Nullable Runnable onDone) {
        FileLog.d("Billing: Purchases updated: " + billing + ", " + list);
        if (billing.getResponseCode() != BillingClient.BillingResponseCode.OK) {
            if (billing.getResponseCode() == BillingClient.BillingResponseCode.USER_CANCELED) {
                PremiumPreviewFragment.sentPremiumBuyCanceled();
            }
            if (onCanceled != null) {
                onCanceled.run();
                onCanceled = null;
            }
            if (onDone != null) {
                onDone.run();
            }
            return;
        }
        if (list == null || list.isEmpty()) {
            if (onDone != null) {
                onDone.run();
            }
            return;
        }
        AtomicInteger awaitingCount = new AtomicInteger(0);
        AtomicInteger doneCount = new AtomicInteger(0);
        lastPremiumTransaction = null;
        for (Purchase purchase : list) {
            if (purchase.getProducts().contains(PREMIUM_PRODUCT_ID)) {
                lastPremiumTransaction = purchase.getOrderId();
                lastPremiumToken = purchase.getPurchaseToken();
            }

            if (!requestingTokens.contains(purchase.getPurchaseToken())) {
                if (purchase.getPurchaseState() == Purchase.PurchaseState.PURCHASED) {
                    Pair<AccountInstance, TLGen_InputStorePaymentPurpose> opayload = BillingUtilities.extractDeveloperPayload(purchase);
                    if (opayload == null || opayload.first == null || opayload.second == null) {
                        FileLog.d("BillingController.onPurchasesUpdatedInternal: " + purchase.getOrderId() + " purchase is purchased, but failed to extract saved payload");
                        continue;
                    }
                    if (!purchase.isAcknowledged()) {
                        FileLog.d("BillingController.onPurchasesUpdatedInternal: " + purchase.getOrderId() + " purchase is purchased and not acknowledged: assigning (accountId=" + opayload.first.getCurrentAccount() + ") (purpose=" + opayload.second + ")");
                        requestingTokens.add(purchase.getPurchaseToken());

                        TLMethod_payments_assignPlayMarketTransaction req = new TLMethod_payments_assignPlayMarketTransaction();
                        req.receipt = new TLGen_DataJSON();
                        req.receipt.data = purchase.getOriginalJson();
                        req.purpose = opayload.second;

                        final AlertDialog[] progressDialog = new AlertDialog[1];
                        AndroidUtilities.runOnUIThread(() -> {
                            progressDialog[0] = new AlertDialog(ApplicationLoader.applicationContext, AlertDialog.ALERT_TYPE_SPINNER);
                            progressDialog[0].showDelayed(500);
                        });

                        awaitingCount.incrementAndGet();
                        AccountInstance acc = opayload.first;
                        int requestFlags = ConnectionsManager.RequestFlagFailOnServerErrorsExceptFloodWait | ConnectionsManager.RequestFlagInvokeAfter;
                        if (req.purpose instanceof TLGen_InputStorePaymentPurpose_inputStorePaymentAuthCode) {
                            requestFlags |= ConnectionsManager.RequestFlagWithoutLogin;
                        }
                        acc.getConnectionsManager().sendRequest(req, (response, error) -> {
                            AndroidUtilities.runOnUIThread(() -> {
                                if (progressDialog[0] != null) {
                                    progressDialog[0].dismiss();
                                }
                            });

                            requestingTokens.remove(purchase.getPurchaseToken());

                            if (response instanceof TLGen_Updates) {
                                FileLog.d("BillingController.onPurchasesUpdatedInternal: " + purchase.getOrderId() + " purchase is purchased and now assigned");

                                if (req.purpose instanceof TLGen_InputStorePaymentPurpose_inputStorePaymentAuthCode) {
                                    for (TLGen_Update_updateSentPhoneCode u : findUpdatesAndRemove((TLGen_Updates) response, TLGen_Update_updateSentPhoneCode.class)) {
                                        AndroidUtilities.runOnUIThread(() -> {
                                            LoginActivity fragment = LaunchActivity.findFragment(LoginActivity.class);
                                            if (fragment == null) {
                                                fragment = new LoginActivity(acc.getCurrentAccount());
                                                BaseFragment lastFragment = LaunchActivity.getSafeLastFragment();
                                                if (lastFragment != null) {
                                                    lastFragment.presentFragment(fragment);
                                                }
                                            }
                                            fragment.open(((TLGen_InputStorePaymentPurpose_inputStorePaymentAuthCode) req.purpose).phone_number, u.sent_code);
                                        });
                                    }
                                }

                                acc.getMessagesController().processUpdates((TLGen_Updates) response, false);

                                for (String productId : purchase.getProducts()) {
                                    Consumer<BillingResult> listener = resultListeners.remove(productId);
                                    if (listener != null) {
                                        listener.accept(billing);
                                    }
                                }

                                consumeGiftPurchase(purchase, req.purpose, () -> {
                                    if (doneCount.incrementAndGet() == awaitingCount.get() && onDone != null) {
                                        onDone.run();
                                    }
                                });
                                BillingUtilities.cleanupPurchase(purchase);
                            } else {
                                FileLog.d("BillingController.onPurchasesUpdatedInternal: " + purchase.getOrderId() + " purchase is purchased and failed to assign: " + (error == null ? null : error.text));

                                if (onCanceled != null) {
                                    onCanceled.run();
                                    onCanceled = null;
                                }
                                if (error != null) {
                                    NotificationCenter.getGlobalInstance().postNotificationNameOnUIThread(NotificationCenter.billingConfirmPurchaseError, req, error);
                                }

                                AndroidUtilities.runOnUIThread(() -> {
                                    if (doneCount.incrementAndGet() == awaitingCount.get() && onDone != null) {
                                        onDone.run();
                                    }
                                });
                            }
                        }, requestFlags);
                    } else {
                        FileLog.d("BillingController.onPurchasesUpdatedInternal: " + purchase.getOrderId() + " purchase is purchased and acknowledged: consuming");
                        awaitingCount.incrementAndGet();
                        consumeGiftPurchase(purchase, opayload.second, () -> {
                            if (doneCount.incrementAndGet() == awaitingCount.get() && onDone != null) {
                                onDone.run();
                            }
                        });
                    }
                } else {
                    FileLog.d("BillingController.onPurchasesUpdatedInternal: " + purchase.getOrderId() + " purchase is (state=" + purchase.getPurchaseState() + "), (isAcknowledged=" + purchase.isAcknowledged() + ")");
                }
            } else {
                FileLog.d("BillingController.onPurchasesUpdatedInternal: " + purchase.getOrderId() + " purchase is already requesting...");
            }
        }
        if (awaitingCount.get() == 0 && onDone != null) {
            onDone.run();
        }
    }

    /**
     * All consumable purchases must be consumed. For us it is a gift.
     * Without confirmation the user will not be able to buy the product again.
     */
    public void consumeGiftPurchase(Purchase purchase, TLGen_InputStorePaymentPurpose purpose, Runnable onDone) {
        if (purpose instanceof TLGen_InputStorePaymentPurpose_inputStorePaymentGiftPremium ||
            purpose instanceof TLGen_InputStorePaymentPurpose_inputStorePaymentPremiumGiftCode ||
            purpose instanceof TLGen_InputStorePaymentPurpose_inputStorePaymentStarsTopup ||
            purpose instanceof TLGen_InputStorePaymentPurpose_inputStorePaymentStarsGift ||
            purpose instanceof TLGen_InputStorePaymentPurpose_inputStorePaymentPremiumGiveaway ||
            purpose instanceof TLGen_InputStorePaymentPurpose_inputStorePaymentStarsGiveaway ||
            purpose instanceof TLGen_InputStorePaymentPurpose_inputStorePaymentAuthCode
        ) {
            FileLog.d("BillingController consumeGiftPurchase " + purpose + " " + purchase.getOrderId() + " " + purchase.getPurchaseToken());
            billingClient.consumeAsync(
                ConsumeParams.newBuilder()
                    .setPurchaseToken(purchase.getPurchaseToken())
                    .build(),
                (r, s) -> {
                    FileLog.d("BillingController consumeGiftPurchase " + purpose + " " + purchase.getOrderId() + " " + purchase.getPurchaseToken() + " done: " + (r.getResponseCode() == BillingClient.BillingResponseCode.OK ? "OK" : r.getResponseCode()) + " " + r.getDebugMessage());
                    if (onDone != null) {
                        onDone.run();
                    }
                }
            );
        }
    }

    /**
     * May occur in extremely rare cases.
     * For example when Google Play decides to update.
     */
    @SuppressWarnings("Convert2MethodRef")
    @Override
    public void onBillingServiceDisconnected() {
        FileLog.d("Billing: Service disconnected");
        int delay = isDisconnected ? 15000 : 5000;
        isDisconnected = true;
        AndroidUtilities.runOnUIThread(() -> startConnection(), delay);
    }

    private ArrayList<Runnable> setupListeners = new ArrayList<>();
    public void whenSetuped(Runnable listener) {
        setupListeners.add(listener);
    }

    private int triesLeft = 0;

    @Override
    public void onBillingSetupFinished(@NonNull BillingResult setupBillingResult) {
        FileLog.d("Billing: Setup finished with result " + setupBillingResult);
        if (setupBillingResult.getResponseCode() == BillingClient.BillingResponseCode.OK) {
            isDisconnected = false;
            triesLeft = 3;
            try {
                queryProductDetails(Collections.singletonList(PREMIUM_PRODUCT), this::onQueriedPremiumProductDetails);
            } catch (Exception e) {
                FileLog.e(e);
            }
            queryPurchases(BillingClient.ProductType.INAPP, this::onPurchasesUpdated);
            queryPurchases(BillingClient.ProductType.SUBS, this::onPurchasesUpdated);
            if (!setupListeners.isEmpty()) {
                for (int i = 0; i < setupListeners.size(); ++i) {
                    AndroidUtilities.runOnUIThread(setupListeners.get(i));
                }
                setupListeners.clear();
            }
        } else {
            if (!isDisconnected) {
                switchToInvoice();
            }
        }
    }

    private void onQueriedPremiumProductDetails(BillingResult billingResult, List<ProductDetails> list) {
        FileLog.d("Billing: Query product details finished " + billingResult + ", " + list);
        if (billingResult.getResponseCode() == BillingClient.BillingResponseCode.OK) {
            for (ProductDetails details : list) {
                if (details.getProductId().equals(PREMIUM_PRODUCT_ID)) {
                    PREMIUM_PRODUCT_DETAILS = details;
                }
            }
            if (PREMIUM_PRODUCT_DETAILS == null) {
                switchToInvoice();
            } else {
                switchBackFromInvoice();
                NotificationCenter.getGlobalInstance().postNotificationNameOnUIThread(NotificationCenter.billingProductDetailsUpdated);
            }
        } else {
            switchToInvoice();
            triesLeft--;
            if (triesLeft > 0) {
                long delay;
                if (triesLeft == 2) {
                    delay = 1000;
                } else {
                    delay = 10000;
                }
                AndroidUtilities.runOnUIThread(() -> {
                    try {
                        queryProductDetails(Collections.singletonList(PREMIUM_PRODUCT), this::onQueriedPremiumProductDetails);
                    } catch (Exception e) {
                        FileLog.e(e);
                    }
                }, delay);
            }
        }
    }

    public static String getResponseCodeString(int code) {
        switch (code) {
            case BillingClient.BillingResponseCode.SERVICE_TIMEOUT:       return "SERVICE_TIMEOUT";
            case BillingClient.BillingResponseCode.FEATURE_NOT_SUPPORTED: return "FEATURE_NOT_SUPPORTED";
            case BillingClient.BillingResponseCode.SERVICE_DISCONNECTED:  return "SERVICE_DISCONNECTED";
            case BillingClient.BillingResponseCode.OK:                    return "OK";
            case BillingClient.BillingResponseCode.USER_CANCELED:         return "USER_CANCELED";
            case BillingClient.BillingResponseCode.SERVICE_UNAVAILABLE:   return "SERVICE_UNAVAILABLE";
            case BillingClient.BillingResponseCode.BILLING_UNAVAILABLE:   return "BILLING_UNAVAILABLE";
            case BillingClient.BillingResponseCode.ITEM_UNAVAILABLE:      return "ITEM_UNAVAILABLE";
            case BillingClient.BillingResponseCode.DEVELOPER_ERROR:       return "DEVELOPER_ERROR";
            case BillingClient.BillingResponseCode.ERROR:                 return "ERROR";
            case BillingClient.BillingResponseCode.ITEM_ALREADY_OWNED:    return "ITEM_ALREADY_OWNED";
            case BillingClient.BillingResponseCode.ITEM_NOT_OWNED:        return "ITEM_NOT_OWNED";
            case BillingClient.BillingResponseCode.NETWORK_ERROR:         return "NETWORK_ERROR";
        }
        return "BILLING_UNKNOWN_ERROR";
    }


    public static void opex_lambda$consumeGiftPurchase$12(TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, Purchase purchase, Runnable runnable, kw kwVar, String str) {
        StringBuilder sb = new StringBuilder("BillingController consumeGiftPurchase ");
        sb.append(inputStorePaymentPurpose);
        sb.append(" ");
        sb.append(purchase.getOrderId());
        sb.append(" ");
        sb.append(purchase.getPurchaseToken());
        sb.append(" done: ");
        int i = kwVar.a;
        sb.append(i == 0 ? "OK" : Integer.valueOf(i));
        sb.append(" ");
        of4.u(kwVar.c, sb);
        if (runnable != null) {
            runnable.run();
        }
    }


    public static /* synthetic */ void opex_lambda$onPurchasesUpdatedInternal$5(AlertDialog[] alertDialogArr) {
        AlertDialog alertDialog = new AlertDialog(ApplicationLoader.applicationContext, 3);
        alertDialogArr[0] = alertDialog;
        alertDialog.showDelayed(500L);
    }


    public static /* synthetic */ void opex_lambda$onPurchasesUpdatedInternal$6(AlertDialog[] alertDialogArr) {
        AlertDialog alertDialog = alertDialogArr[0];
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }


public static void l(java.util.ArrayList p0, java.util.concurrent.atomic.AtomicInteger p1, org.telegram.ui.Opexgram.dw p2) {
        org.telegram.messenger.BillingController.opex_lambda$launchBillingFlow$3(p0, p1, p2);
    }


public static void a(org.telegram.messenger.AccountInstance p0, org.telegram.tgnet.TLRPC.TL_payments_assignPlayMarketTransaction p1, org.telegram.tgnet.tl.TL_update.TL_updateSentPhoneCode p2) {
        org.telegram.messenger.BillingController.opex_lambda$onPurchasesUpdatedInternal$7(p0, p1, p2);
    }


    public static /* synthetic */ void opex_lambda$launchBillingFlow$3(List list, AtomicInteger atomicInteger, Runnable runnable) {
        list.add(null);
        if (atomicInteger.get() == list.size()) {
            runnable.run();
        }
    }


    public static /* synthetic */ void opex_lambda$onPurchasesUpdatedInternal$7(AccountInstance accountInstance, TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction, TL_update.TL_updateSentPhoneCode tL_updateSentPhoneCode) {
        LoginActivity loginActivity = (LoginActivity) LaunchActivity.findFragment(LoginActivity.class);
        if (loginActivity == null) {
            loginActivity = new LoginActivity(accountInstance.getCurrentAccount());
            BaseFragment safeLastFragment = LaunchActivity.getSafeLastFragment();
            if (safeLastFragment != null) {
                safeLastFragment.presentFragment(loginActivity);
            }
        }
        loginActivity.opex_lambda$open$22(((TLRPC.TL_inputStorePaymentAuthCode) tL_payments_assignPlayMarketTransaction.purpose).phone_number, tL_updateSentPhoneCode.sent_code);
    }


}
