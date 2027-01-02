package org.telegram.ui.Stars;
import org.telegram.ui.Opexgram.o16;

import org.telegram.ui.Opexgram.s16;

import static org.telegram.messenger.AndroidUtilities.dp;
import static org.telegram.messenger.LocaleController.formatPluralString;
import static org.telegram.messenger.LocaleController.formatPluralStringComma;
import static org.telegram.messenger.LocaleController.formatString;
import static org.telegram.messenger.LocaleController.getString;
import static org.telegram.messenger.MediaDataController.calcHash;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.Gravity;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.BillingFlowParams;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.QueryProductDetailsParams;

import org.json.JSONObject;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.AccountInstance;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.AppGlobalConfig;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.BillingController;
import org.telegram.messenger.BirthdayController;
import org.telegram.messenger.BuildVars;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.ContactsController;
import org.telegram.messenger.DialogObject;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.FileRefController;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.TopicsController;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.UserObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.utils.tlutils.AmountUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ActionBar.ThemeBind;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.Bulletin;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.SharedMediaLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PaymentFormActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TON.TONIntroActivity;
import org.telegram.ui.bots.BotWebViewSheet;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import java.util.Iterator;
import org.telegram.ui.Opexgram.b70;
import org.telegram.ui.Opexgram.ce;
import org.telegram.ui.Opexgram.k15;
import org.telegram.ui.Opexgram.kw;
import org.telegram.ui.Opexgram.m16;
import org.telegram.ui.Opexgram.n15;
import org.telegram.ui.Opexgram.qz;
import org.telegram.ui.Opexgram.x93;
import android.content.DialogInterface;
import android.text.SpannableStringBuilder;
import androidx.car.app.hardware.info.EnergyProfile;
import org.telegram.ui.Opexgram.a7;
import org.telegram.ui.Opexgram.b25;
import org.telegram.ui.Opexgram.bl0;
import org.telegram.ui.Opexgram.c16;
import org.telegram.ui.Opexgram.cx0;
import org.telegram.ui.Opexgram.d4;
import org.telegram.ui.Opexgram.fl5;
import org.telegram.ui.Opexgram.gn3;
import org.telegram.ui.Opexgram.h12;
import org.telegram.ui.Opexgram.js5;
import org.telegram.ui.Opexgram.nb4;
import org.telegram.ui.Opexgram.hw;
import org.telegram.ui.Opexgram.ni3;
import org.telegram.ui.Opexgram.nv1;
import org.telegram.ui.Opexgram.of4;
import org.telegram.ui.Opexgram.oj5;
import org.telegram.ui.Opexgram.p20;
import org.telegram.ui.Opexgram.q65;
import org.telegram.ui.Opexgram.qg5;
import org.telegram.ui.Opexgram.rh1;
import org.telegram.ui.Opexgram.rj;
import org.telegram.ui.Opexgram.th1;
import org.telegram.ui.Opexgram.u65;
import org.telegram.ui.Opexgram.v65;
import org.telegram.ui.Opexgram.v92;
import org.telegram.ui.Opexgram.w15;
import org.telegram.ui.Opexgram.w80;
import org.telegram.ui.Opexgram.y26;
import org.telegram.ui.Opexgram.yj;
import org.telegram.ui.Opexgram.z10;
import java.lang.reflect.Array;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.utils.tlutils.AmountUtils.Amount;
import org.telegram.messenger.utils.tlutils.AmountUtils.Currency;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tlgen.*;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.Stars.StarsIntroActivity;
import org.telegram.ui.Opexgram.n20;
import org.telegram.ui.Opexgram.n7;
import org.telegram.ui.Opexgram.rg1;
import org.telegram.ui.Opexgram.tz;
import org.telegram.messenger.utils.tlutils.AmountUtils.Amount;
import org.telegram.messenger.utils.tlutils.AmountUtils.Currency;
import org.telegram.messenger.utils.tlutils.AmountUtils.Amount;
import org.telegram.messenger.utils.tlutils.AmountUtils.Currency;
import org.telegram.ui.Opexgram.d20;
import org.telegram.ui.Opexgram.w70;
import org.telegram.messenger.utils.tlutils.AmountUtils.Amount;
import org.telegram.messenger.utils.tlutils.AmountUtils.Currency;
import org.telegram.ui.Opexgram.gg0;
import org.telegram.ui.Opexgram.l26;
import org.telegram.ui.Opexgram.nc5;
import org.telegram.ui.Opexgram.xz5;
import org.telegram.messenger.R.drawable;
import org.telegram.messenger.R.raw;
import org.telegram.messenger.R.string;
import org.telegram.ui.Opexgram.y16;

public class StarsController {
    public static void S(StarsController owner, int requestId) {
        org.telegram.tgnet.ConnectionsManager.getInstance(owner.currentAccount).cancelRequest(requestId, true);
    }

    public static void b0(StarsController owner, int index, TLObject response, TLRPC.TL_error error) {
        org.telegram.messenger.AndroidUtilities.runOnUIThread(new org.telegram.ui.Opexgram.b25(owner, index, response, (byte) 14));
    }

    public static void f(StarsController owner, Runnable done, TLObject response, TLRPC.TL_error error) {
        org.telegram.messenger.AndroidUtilities.runOnUIThread(new org.telegram.ui.Opexgram.fl5(owner, response, done, (byte) 18));
    }

    public static void r(Utilities.Callback callback, TLObject response, TLRPC.TL_error error, StarsController owner) {
        org.telegram.messenger.AndroidUtilities.runOnUIThread(new org.telegram.ui.Opexgram.js5(owner, response, error, callback, (byte) 10));
    }

    /** Bulletin.TimerView remembering its color, so that a ThemeBind binding can follow theme changes */
    private static class ThemedTimerView extends Bulletin.TimerView {
        private int appliedColor; // no initializer: set from the super constructor

        public ThemedTimerView(Context context, Theme.ResourcesProvider resourcesProvider) {
            super(context, resourcesProvider);
        }

        @Override
        public void setColor(int color) {
            super.setColor(color);
            appliedColor = color;
            invalidate();
        }

        private static int getAppliedColor(ThemedTimerView view) {
            return view.appliedColor;
        }

        private static void setAppliedColor(ThemedTimerView view, int color) {
            view.setColor(color);
        }

        public static void bindColor(ThemedTimerView view, int key, Theme.ResourcesProvider resourcesProvider) {
            ThemeBind.custom(view, 101, key, resourcesProvider, ThemedTimerView::getAppliedColor, ThemedTimerView::setAppliedColor);
        }
    }

    public static final String currency = "XTR";

    public static final int PERIOD_MONTHLY = 2592000;
    // test backend only:
    public static final int PERIOD_MINUTE = 60;
    public static final int PERIOD_5MINUTES = 300;

    private static volatile StarsController[][] Instance = new StarsController[2][UserConfig.MAX_ACCOUNT_COUNT];
    private static final Object[][] lockObjects = new Object[2][UserConfig.MAX_ACCOUNT_COUNT];
    static {
        for (int a = 0; a < 2; ++a) {
            for (int i = 0; i < UserConfig.MAX_ACCOUNT_COUNT; i++) {
                lockObjects[a][i] = new Object();
            }
        }
    }

    public static StarsController getTonInstance(int num) {
        return getInstance(num, true);
    }

    public static StarsController getInstance(int num) {
        return getInstance(num, false);
    }

    public static StarsController getInstance(int num, AmountUtils.Currency currency) {
        return getInstance(num, currency == AmountUtils.Currency.TON);
    }

    public static StarsController getInstance(int num, boolean ton) {
        StarsController localInstance = Instance[ton ? 1 : 0][num];
        if (localInstance == null) {
            synchronized (lockObjects[ton ? 1 : 0][num]) {
                localInstance = Instance[ton ? 1 : 0][num];
                if (localInstance == null) {
                    Instance[ton ? 1 : 0][num] = localInstance = new StarsController(num, ton);
                }
            }
        }
        return localInstance;
    }

    public final int currentAccount;
    public final boolean ton;

    private StarsController(int account, boolean ton) {
        this.currentAccount = account;
        this.ton = ton;
    }

    // ===== STAR BALANCE =====

    private long lastBalanceLoaded;
    private boolean balanceLoading, balanceLoaded;
    @NonNull
    public TL_stars.StarsAmount balance = TL_stars.StarsAmount.ofStars(0);
    public long minus;

    public TL_stars.StarsAmount getBalance() {
        return getBalance(null);
    }

    @NonNull
    public AmountUtils.Amount getBalanceAmount() {
        AmountUtils.Amount amount = AmountUtils.Amount.of(getBalance());
        if (amount == null) {
            amount = AmountUtils.Amount.fromNano(0, ton ? AmountUtils.Currency.TON : AmountUtils.Currency.STARS);
        }

        return amount;
    }

    public long getBalance(boolean withMinus) {
        return getBalance(withMinus, null, false).amount;
    }

    public TL_stars.StarsAmount getBalance(Runnable loaded) {
        return getBalance(true, loaded, false);
    }

    public TL_stars.StarsAmount getBalance(boolean withMinus, Runnable loaded, boolean force) {
        if ((!balanceLoaded || System.currentTimeMillis() - lastBalanceLoaded > 1000 * 60) && !balanceLoading || force) {
            balanceLoading = true;
            TLMethod_payments_getStarsStatus req = new TLMethod_payments_getStarsStatus();
            req.ton = ton;
            req.peer = new TLGen_InputPeer_inputPeerSelf();
            ConnectionsManager.getInstance(currentAccount).sendRequest(req, (res, err) -> AndroidUtilities.runOnUIThread(() -> {
                boolean updatedTransactions = false;
                boolean updatedSubscriptions = false;
                boolean updatedBalance = !balanceLoaded;
                lastBalanceLoaded = System.currentTimeMillis();
                if (res instanceof TLGen_payments_StarsStatus) {
                    TLGen_payments_StarsStatus r = (TLGen_payments_StarsStatus) res;
                    MessagesController.getInstance(currentAccount).putUsers(r.users, false);
                    MessagesController.getInstance(currentAccount).putChats(r.chats, false);

                    // a page request in flight would add the same transactions again
                    if (transactions[ALL_TRANSACTIONS].isEmpty() && !loading[ALL_TRANSACTIONS]) {
                        for (TL_stars.StarsTransaction t : r.history) {
                            transactions[ALL_TRANSACTIONS].add(t);
                            transactions[t.amount.amount > 0 ? INCOMING_TRANSACTIONS : OUTGOING_TRANSACTIONS].add(t);
                        }
                        for (int i = 0; i < 3; ++i) {
                            transactionsExist[i] = !transactions[i].isEmpty() || transactionsExist[i];
                            endReached[i] = (r.flags & 1) == 0;
                            if (endReached[i]) {
                                loading[i] = false;
                            }
                            offset[i] = endReached[i] ? null : r.next_offset;
                        }
                        updatedTransactions = true;
                    }

                    if (subscriptions.isEmpty()) {
                        subscriptions.addAll(r.subscriptions);
                        subscriptionsLoading = false;
                        subscriptionsOffset = r.subscriptions_next_offset;
                        subscriptionsEndReached = (r.flags & 4) == 0;
                        updatedSubscriptions = true;
                    }

                    if (this.balance.amount != r.balance.amount) {
                        updatedBalance = true;
                    }
                    this.balance = r.balance;
                    this.minus = 0;
                }
                balanceLoading = false;
                balanceLoaded = true;
                if (updatedBalance) {
                    NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.starBalanceUpdated);
                }
                if (updatedTransactions) {
                    NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.starTransactionsLoaded);
                }
                if (updatedSubscriptions) {
                    NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.starSubscriptionsLoaded);
                }

                if (loaded != null) {
                    loaded.run();
                }
            }));
        }
        if (withMinus && minus > 0) {
            AmountUtils.Amount b = AmountUtils.Amount.ofSafe(balance);
            return AmountUtils.Amount.fromDecimal(Math.max(0, b.asDecimal() - minus), b.currency).toTl();
        }
        return balance;
    }

    public boolean canUseTon() {
        if (!ton) {
            return false;
        }
        if (TONIntroActivity.allowTopUp()) {
            return true;
        }
        TL_stars.StarsAmount amount = getBalance();
        return amount.nanos != 0 || amount.amount != 0;
    }

    public void invalidateBalance() {
        balanceLoaded = false;
        getBalance();
        balanceLoaded = true;
    }

    public void invalidateBalance(Runnable loaded) {
        balanceLoaded = false;
        getBalance(false, loaded, true);
        balanceLoaded = true;
    }

    public void updateBalance(TL_stars.StarsAmount balance) {
        if (!this.balance.equals(balance)) {
            this.balance = balance;
            this.minus = 0;
            NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.starBalanceUpdated);
        } else if (this.minus != 0) {
            this.minus = 0;
            NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.starBalanceUpdated);
        }
    }

    public boolean balanceAvailable() {
        return balanceLoaded;
    }

    private boolean optionsLoading, optionsLoaded;
    private ArrayList<TLGen_StarsTopupOption> options;
    public ArrayList<TLGen_StarsTopupOption> getOptionsCached() {
        return options;
    }

    public ArrayList<TLGen_StarsTopupOption> getOptions() {
        if (optionsLoading || optionsLoaded) {
            return options;
        }
        optionsLoading = true;
        ConnectionsManager.getInstance(currentAccount).sendRequest(new TLMethod_payments_getStarsTopupOptions(), (res, err) -> AndroidUtilities.runOnUIThread(() -> {
            ArrayList<TLGen_StarsTopupOption> loadedOptions = new ArrayList<>();
            ArrayList<TLGen_StarsTopupOption> toLoadStorePrice = new ArrayList<>();
            if (res instanceof Vector) {
                for (Object object : ((Vector) res).objects) {
                    if (object instanceof TLGen_StarsTopupOption) {
                        TLGen_StarsTopupOption option = (TLGen_StarsTopupOption) object;
                        loadedOptions.add(option);
                        if (option.store_product != null && !BuildVars.useInvoiceBilling()) {
                            toLoadStorePrice.add(option);
                            option.loadingStorePrice = true;
                        }
                    }
                }
                optionsLoaded = true;
            }
            options = loadedOptions;
            optionsLoading = false;
            NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.starOptionsLoaded);
            if (!toLoadStorePrice.isEmpty()) {
                Runnable fetchStorePrices = () -> {
                    ArrayList<QueryProductDetailsParams.Product> productQueries = new ArrayList<>();
                    for (int i = 0; i < toLoadStorePrice.size(); ++i) {
                        productQueries.add(
                            QueryProductDetailsParams.Product.newBuilder()
                                .setProductType(BillingClient.ProductType.INAPP)
                                .setProductId(toLoadStorePrice.get(i).store_product)
                                .build()
                        );
                    }
                    BillingController.getInstance().queryProductDetails(productQueries, (result, list) -> AndroidUtilities.runOnUIThread(() -> {
                        if (result.getResponseCode() != BillingClient.BillingResponseCode.OK) {
                            bulletinError("BILLING_" + BillingController.getResponseCodeString(result.getResponseCode()));
                            return;
                        }
                        if (list != null) {
                            for (int i = 0; i < list.size(); ++i) {
                                ProductDetails productDetails = list.get(i);
                                TLGen_StarsTopupOption option = null;
                                for (int j = 0; j < toLoadStorePrice.size(); ++j) {
                                    if (toLoadStorePrice.get(j).store_product.equals(productDetails.getProductId())) {
                                        option = toLoadStorePrice.get(j);
                                        break;
                                    }
                                }
                                if (option == null) continue;

                                ProductDetails.OneTimePurchaseOfferDetails offerDetails = productDetails.getOneTimePurchaseOfferDetails();
                                if (offerDetails != null) {
                                    option.currency = offerDetails.getPriceCurrencyCode();
                                    option.amount = (long) ((offerDetails.getPriceAmountMicros() / Math.pow(10, 6)) * Math.pow(10, BillingController.getInstance().getCurrencyExp(option.currency)));
                                    option.loadingStorePrice = false;
                                }
                            }
                        }
                        if (options != null) {
                            for (int i = 0; i < options.size(); ++i) {
                                TLGen_StarsTopupOption option = options.get(i);
                                if (option != null && option.loadingStorePrice) {
                                    option.missingStorePrice = true;
                                }
                            }
                        }
                        NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.starOptionsLoaded);
                    }));
                };
                if (!BillingController.getInstance().isReady()) {
                    BillingController.getInstance().whenSetuped(fetchStorePrices);
                } else {
                    fetchStorePrices.run();
                }
            }
        }));
        return options;
    }

    private boolean giftOptionsLoading, giftOptionsLoaded;
    private ArrayList<TLGen_StarsGiftOption> giftOptions;
    public ArrayList<TLGen_StarsGiftOption> getGiftOptionsCached() {
        return giftOptions;
    }
    public ArrayList<TLGen_StarsGiftOption> getGiftOptions() {
        if (giftOptionsLoading || giftOptionsLoaded) {
            return giftOptions;
        }
        giftOptionsLoading = true;
        TLMethod_payments_getStarsGiftOptions req = new TLMethod_payments_getStarsGiftOptions();
        ConnectionsManager.getInstance(currentAccount).sendRequest(req, (res, err) -> AndroidUtilities.runOnUIThread(() -> {
            ArrayList<TLGen_StarsGiftOption> loadedOptions = new ArrayList<>();
            ArrayList<TLGen_StarsGiftOption> toLoadStorePrice = new ArrayList<>();
            if (res instanceof Vector) {
                for (Object object : ((Vector) res).objects) {
                    if (object instanceof TLGen_StarsGiftOption) {
                        TLGen_StarsGiftOption option = (TLGen_StarsGiftOption) object;
                        loadedOptions.add(option);
                        if (option.store_product != null && !BuildVars.useInvoiceBilling()) {
                            toLoadStorePrice.add(option);
                            option.loadingStorePrice = true;
                        }
                    }
                }
                giftOptionsLoaded = true;
            }
            giftOptions = loadedOptions;
            giftOptionsLoading = false;
            NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.starGiftOptionsLoaded);
            if (!toLoadStorePrice.isEmpty()) {
                Runnable fetchStorePrices = () -> {
                    ArrayList<QueryProductDetailsParams.Product> productQueries = new ArrayList<>();
                    for (int i = 0; i < toLoadStorePrice.size(); ++i) {
                        productQueries.add(
                                QueryProductDetailsParams.Product.newBuilder()
                                        .setProductType(BillingClient.ProductType.INAPP)
                                        .setProductId(toLoadStorePrice.get(i).store_product)
                                        .build()
                        );
                    }
                    BillingController.getInstance().queryProductDetails(productQueries, (result, list) -> AndroidUtilities.runOnUIThread(() -> {
                        if (result.getResponseCode() != BillingClient.BillingResponseCode.OK) {
                            bulletinError("BILLING_" + BillingController.getResponseCodeString(result.getResponseCode()));
                            return;
                        }
                        if (list != null) {
                            for (int i = 0; i < list.size(); ++i) {
                                ProductDetails productDetails = list.get(i);
                                TLGen_StarsGiftOption option = null;
                                for (int j = 0; j < toLoadStorePrice.size(); ++j) {
                                    if (toLoadStorePrice.get(j).store_product.equals(productDetails.getProductId())) {
                                        option = toLoadStorePrice.get(j);
                                        break;
                                    }
                                }
                                if (option == null) continue;

                                ProductDetails.OneTimePurchaseOfferDetails offerDetails = productDetails.getOneTimePurchaseOfferDetails();
                                if (offerDetails != null) {
                                    option.currency = offerDetails.getPriceCurrencyCode();
                                    option.amount = (long) ((offerDetails.getPriceAmountMicros() / Math.pow(10, 6)) * Math.pow(10, BillingController.getInstance().getCurrencyExp(option.currency)));
                                    option.loadingStorePrice = false;
                                }
                            }
                        }
                        if (giftOptions != null) {
                            for (int i = 0; i < giftOptions.size(); ++i) {
                                TLGen_StarsGiftOption option = giftOptions.get(i);
                                if (option != null && option.loadingStorePrice) {
                                    option.missingStorePrice = true;
                                }
                            }
                        }
                        NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.starGiftOptionsLoaded);
                    }));
                };
                if (!BillingController.getInstance().isReady()) {
                    BillingController.getInstance().whenSetuped(fetchStorePrices);
                } else {
                    fetchStorePrices.run();
                }
            }
        }));
        return giftOptions;
    }

    private boolean giveawayOptionsLoading, giveawayOptionsLoaded;
    private ArrayList<TLGen_StarsGiveawayOption> giveawayOptions;
    public ArrayList<TLGen_StarsGiveawayOption> getGiveawayOptionsCached() {
        return giveawayOptions;
    }
    public ArrayList<TLGen_StarsGiveawayOption> getGiveawayOptions() {
        if (giveawayOptionsLoading || giveawayOptionsLoaded) {
            return giveawayOptions;
        }
        giveawayOptionsLoading = true;
        TLMethod_payments_getStarsGiveawayOptions req = new TLMethod_payments_getStarsGiveawayOptions();
        ConnectionsManager.getInstance(currentAccount).sendRequest(req, (res, err) -> AndroidUtilities.runOnUIThread(() -> {
            ArrayList<TLGen_StarsGiveawayOption> loadedOptions = new ArrayList<>();
            ArrayList<TLGen_StarsGiveawayOption> toLoadStorePrice = new ArrayList<>();
            if (res instanceof Vector) {
                for (Object object : ((Vector) res).objects) {
                    if (object instanceof TLGen_StarsGiveawayOption) {
                        TLGen_StarsGiveawayOption option = (TLGen_StarsGiveawayOption) object;
                        loadedOptions.add(option);
                        if (option.store_product != null && !BuildVars.useInvoiceBilling()) {
                            toLoadStorePrice.add(option);
                            option.loadingStorePrice = true;
                        }
                    }
                }
                giveawayOptionsLoaded = true;
            }
            giveawayOptions = loadedOptions;
            giveawayOptionsLoading = false;
            NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.starGiveawayOptionsLoaded);
            if (!toLoadStorePrice.isEmpty()) {
                Runnable fetchStorePrices = () -> {
                    ArrayList<QueryProductDetailsParams.Product> productQueries = new ArrayList<>();
                    for (int i = 0; i < toLoadStorePrice.size(); ++i) {
                        productQueries.add(
                            QueryProductDetailsParams.Product.newBuilder()
                                .setProductType(BillingClient.ProductType.INAPP)
                                .setProductId(toLoadStorePrice.get(i).store_product)
                                .build()
                        );
                    }
                    BillingController.getInstance().queryProductDetails(productQueries, (result, list) -> AndroidUtilities.runOnUIThread(() -> {
                        if (result.getResponseCode() != BillingClient.BillingResponseCode.OK) {
                            bulletinError("BILLING_" + BillingController.getResponseCodeString(result.getResponseCode()));
                            return;
                        }
                        if (list != null) {
                            for (int i = 0; i < list.size(); ++i) {
                                ProductDetails productDetails = list.get(i);
                                TLGen_StarsGiveawayOption option = null;
                                for (int j = 0; j < toLoadStorePrice.size(); ++j) {
                                    if (toLoadStorePrice.get(j).store_product.equals(productDetails.getProductId())) {
                                        option = toLoadStorePrice.get(j);
                                        break;
                                    }
                                }
                                if (option == null) continue;

                                ProductDetails.OneTimePurchaseOfferDetails offerDetails = productDetails.getOneTimePurchaseOfferDetails();
                                if (offerDetails != null) {
                                    option.currency = offerDetails.getPriceCurrencyCode();
                                    option.amount = (long) ((offerDetails.getPriceAmountMicros() / Math.pow(10, 6)) * Math.pow(10, BillingController.getInstance().getCurrencyExp(option.currency)));
                                    option.loadingStorePrice = false;
                                }
                            }
                        }
                        if (giveawayOptions != null) {
                            for (int i = 0; i < giveawayOptions.size(); ++i) {
                                TLGen_StarsGiveawayOption option = giveawayOptions.get(i);
                                if (option != null && option.loadingStorePrice) {
                                    option.missingStorePrice = true;
                                }
                            }
                        }
                        NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.starGiveawayOptionsLoaded);
                    }));
                };
                if (!BillingController.getInstance().isReady()) {
                    BillingController.getInstance().whenSetuped(fetchStorePrices);
                } else {
                    fetchStorePrices.run();
                }
            }
        }));
        return giveawayOptions;
    }

    private void bulletinError(TLRPC.TL_error err, String str) {
        bulletinError(err == null ? str : err.text);
    }
    private void bulletinError(String err) {
        BaseFragment fragment = LaunchActivity.getLastFragment();
        BulletinFactory b = fragment != null && fragment.visibleDialog == null ? BulletinFactory.of(fragment) : BulletinFactory.global();
        b.createSimpleBulletin(R.raw.error, BulletinFactory.errorText(err)).show();
    }

    // ===== STAR TRANSACTIONS =====

    public static final int ALL_TRANSACTIONS = 0;
    public static final int INCOMING_TRANSACTIONS = 1;
    public static final int OUTGOING_TRANSACTIONS = 2;

    public final ArrayList<TL_stars.StarsTransaction>[] transactions = new ArrayList[] { new ArrayList<>(), new ArrayList<>(), new ArrayList<>() };
    public final boolean[] transactionsExist = new boolean[3];
    private final String[] offset = new String[3];
    private final boolean[] loading = new boolean[3];
    private final boolean[] endReached = new boolean[3];

    public void invalidateTransactions(boolean load) {
        for (int i = 0; i < 3; ++i) {
            if (loading[i]) continue;
            transactions[i].clear();
            offset[i] = null;
            loading[i] = false;
            endReached[i] = false;
            if (load)
                loadTransactions(i);
        }
    }
    public void preloadTransactions() {
        for (int i = 0; i < 3; ++i) {
            if (!loading[i] && !endReached[i] && offset[i] == null) {
                loadTransactions(i);
            }
        }
    }
    public void loadTransactions(int type) {
        if (loading[type] || endReached[type]) {
            return;
        }

        loading[type] = true;

        TLMethod_payments_getStarsTransactions req = new TLMethod_payments_getStarsTransactions();
        req.ton = ton;
        req.peer = new TLGen_InputPeer_inputPeerSelf();
        req.inbound = type == INCOMING_TRANSACTIONS;
        req.outbound = type == OUTGOING_TRANSACTIONS;
        req.offset = offset[type];
        if (req.offset == null) {
            req.offset = "";
        }
        ConnectionsManager.getInstance(currentAccount).sendRequest(req, (res, err) -> AndroidUtilities.runOnUIThread(() -> {
            loading[type] = false;
            if (res instanceof TLGen_payments_StarsStatus) {
                TLGen_payments_StarsStatus r = (TLGen_payments_StarsStatus) res;
                MessagesController.getInstance(currentAccount).putUsers(r.users, false);
                MessagesController.getInstance(currentAccount).putChats(r.chats, false);

                transactions[type].addAll(r.history);
                transactionsExist[type] = !transactions[type].isEmpty() || transactionsExist[type];
                endReached[type] = (r.flags & 1) == 0;
                offset[type] = endReached[type] ? null : r.next_offset;

                updateBalance(r.balance);
                NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.starTransactionsLoaded);
            }
        }));
    }
    public boolean isLoadingTransactions(int type) {
        return loading[type];
    }
    public boolean didFullyLoadTransactions(int type) {
        return endReached[type];
    }
    public boolean hasTransactions() {
        return hasTransactions(ALL_TRANSACTIONS);
    }
    public boolean hasTransactions(int type) {
        return balanceAvailable() && !transactions[type].isEmpty();
    }

    // ===== STAR SUBSCRIPTIONS =====

    public final ArrayList<TLGen_StarsSubscription> subscriptions = new ArrayList<>();
    public String subscriptionsOffset;
    public boolean subscriptionsLoading, subscriptionsEndReached;

    public boolean hasSubscriptions() {
        return balanceAvailable() && !subscriptions.isEmpty();
    }

    public void invalidateSubscriptions(boolean load) {
        if (subscriptionsLoading) return;
        subscriptions.clear();
        subscriptionsOffset = null;
        subscriptionsLoading = false;
        subscriptionsEndReached = false;
        if (load) loadSubscriptions();
    }

    public void loadSubscriptions() {
        if (ton || subscriptionsLoading || subscriptionsEndReached) return;
        subscriptionsLoading = true;
        final TLMethod_payments_getStarsSubscriptions req = new TLMethod_payments_getStarsSubscriptions();
        req.peer = new TLGen_InputPeer_inputPeerSelf();
        req.offset = subscriptionsOffset;
        if (req.offset == null) {
            req.offset = "";
        }
        ConnectionsManager.getInstance(currentAccount).sendRequest(req, (res, err) -> AndroidUtilities.runOnUIThread(() -> {
            subscriptionsLoading = false;
            if (res instanceof TLGen_payments_StarsStatus) {
                TLGen_payments_StarsStatus r = (TLGen_payments_StarsStatus) res;
                MessagesController.getInstance(currentAccount).putUsers(r.users, false);
                MessagesController.getInstance(currentAccount).putChats(r.chats, false);

                subscriptions.addAll(r.subscriptions);
                subscriptionsEndReached = (r.flags & 4) == 0;
                subscriptionsOffset = r.subscriptions_next_offset;

                updateBalance(r.balance);
                NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.starSubscriptionsLoaded);
            }
        }));
    }
    public boolean isLoadingSubscriptions() {
        return subscriptionsLoading;
    }
    public boolean didFullyLoadSubscriptions() {
        return subscriptionsEndReached;
    }

    public final ArrayList<TLGen_StarsSubscription> insufficientSubscriptions = new ArrayList<>();
    private boolean insufficientSubscriptionsLoading;
    public void loadInsufficientSubscriptions() {
        if (insufficientSubscriptionsLoading) return;
        insufficientSubscriptionsLoading = true;
        TLMethod_payments_getStarsSubscriptions req = new TLMethod_payments_getStarsSubscriptions();
        req.peer = new TLGen_InputPeer_inputPeerSelf();
        req.missing_balance = true;
        req.offset = "";
        ConnectionsManager.getInstance(currentAccount).sendRequest(req, (res, err) -> AndroidUtilities.runOnUIThread(() -> {
            insufficientSubscriptionsLoading = false;
            if (res instanceof TLGen_payments_StarsStatus) {
                TLGen_payments_StarsStatus r = (TLGen_payments_StarsStatus) res;
                MessagesController.getInstance(currentAccount).putUsers(r.users, false);
                MessagesController.getInstance(currentAccount).putChats(r.chats, false);
                insufficientSubscriptions.addAll(r.subscriptions);
                updateBalance(r.balance);
                NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.starSubscriptionsLoaded);
            }
        }));
    }
    public void invalidateInsufficientSubscriptions(boolean load) {
        if (insufficientSubscriptionsLoading) return;
        insufficientSubscriptions.clear();
        insufficientSubscriptionsLoading = false;
        if (load) loadInsufficientSubscriptions();
    }
    public boolean hasInsufficientSubscriptions() {
        return !insufficientSubscriptions.isEmpty();
    }

    public Theme.ResourcesProvider getResourceProvider() {
        BaseFragment lastFragment = LaunchActivity.getSafeLastFragment();
        if (lastFragment != null) {
            return lastFragment.getResourceProvider();
        }
        return null;
    }

    public void showStarsTopup(Activity activity, long amount, String purpose) {
        if (!balanceAvailable()) {
            getBalance(() -> {
                showStarsTopupInternal(activity, amount, purpose);
            });
            return;
        }
        showStarsTopupInternal(activity, amount, purpose);
    }

    private void showStarsTopupInternal(Activity activity, long amount, String purpose) {
        if (getBalance().amount >= amount || amount <= 0) {
            BaseFragment lastFragment = LaunchActivity.getSafeLastFragment();
            if (lastFragment == null) return;
            BulletinFactory.of(lastFragment).createSimpleBulletin(R.raw.stars_topup, getString(R.string.StarsTopupLinkEnough), getString(R.string.StarsTopupLinkTopupAnyway), () -> {
                BaseFragment lastFragment2 = LaunchActivity.getSafeLastFragment();
                if (lastFragment2 == null) return;
                lastFragment2.presentFragment(new StarsIntroActivity());
            }).setDuration(Bulletin.DURATION_PROLONG).show(true);
            return;
        }
        new StarsIntroActivity.StarsNeededSheet(activity, null, amount, StarsIntroActivity.StarsNeededSheet.TYPE_LINK, purpose, () -> {

        }, 0).show();
    }

    private boolean isInvoiceBillingDisabled(TLGen_InputPeer purposePeer) {
        return AppGlobalConfig.getInstance(currentAccount).starsSpendTopUpInvoiceDisabled.get() && purposePeer != null;
    }

    public boolean canBuy(TLGen_InputPeer purposePeer) {
        if (purposePeer != null && isInvoiceBillingDisabled(purposePeer)) {
            return BillingController.getInstance().isReady();
        }

        return true;
    }

    public static void b1(Utilities.Callback2<Boolean, String> whenDone) {
        whenDone.run(false, "PRODUCT_NOT_FOUND");
    }

    public static void l(Utilities.Callback2<Boolean, String> whenDone) {
        whenDone.run(false, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
    }

    public static void H1(Utilities.Callback2<Boolean, String> whenDone) {
        whenDone.run(false, null);
    }

    public static void l0(Utilities.Callback2<Boolean, String> whenDone) {
        FileLog.d("StarsController.buy onCanceled");
        AndroidUtilities.runOnUIThread(new b70(whenDone, (byte) 5));
    }

    public void buy(
        Activity activity,
        TLGen_StarsTopupOption option,
        Utilities.Callback2<Boolean, String> whenDone,
        TLGen_InputPeer purposePeer
    ) {
        if (activity == null) {
            return;
        }

        if (!MessagesController.getInstance(currentAccount).starsPurchaseAvailable()) {
            BaseFragment lastFragment = LaunchActivity.getLastFragment();
            if (lastFragment != null && lastFragment.getContext() != null) {
                showNoSupportDialog(lastFragment.getContext(), lastFragment.getResourceProvider());
            } else {
                showNoSupportDialog(activity, null);
            }
            return;
        }

        final boolean isInvoiceBillingDisabled = isInvoiceBillingDisabled(purposePeer);
        if ((BuildVars.useInvoiceBilling() || !BillingController.getInstance().isReady()) && !isInvoiceBillingDisabled) {
            final TLGen_InputStorePaymentPurpose_inputStorePaymentStarsTopup purpose = new TLGen_InputStorePaymentPurpose_inputStorePaymentStarsTopup();
            purpose.stars = option.stars;
            purpose.amount = option.amount;
            purpose.currency = option.currency;
            purpose.spend_purpose_peer = purposePeer;

            TLGen_InputInvoice_inputInvoiceStars invoice = new TLGen_InputInvoice_inputInvoiceStars();
            invoice.purpose = purpose;

            TLMethod_payments_getPaymentForm req = new TLMethod_payments_getPaymentForm();
            final JSONObject themeParams = BotWebViewSheet.makeThemeParams(getResourceProvider());
            if (themeParams != null) {
                req.theme_params = new TLGen_DataJSON();
                req.theme_params.data = themeParams.toString();
                req.flags |= 1;
            }
            req.invoice = invoice;

            ConnectionsManager.getInstance(currentAccount).sendRequest(req, (response, error) -> AndroidUtilities.runOnUIThread(() -> {
                if (error != null) {
                    if (whenDone != null) {
                        whenDone.run(false, error.text);
                    }
                    return;
                }
                PaymentFormActivity paymentFormActivity = null;
                if (response instanceof TLGen_payments_PaymentForm) {
                    TLGen_payments_PaymentForm form = (TLGen_payments_PaymentForm) response;
                    form.invoice.recurring = true;
                    MessagesController.getInstance(currentAccount).putUsers(form.users, false);
                    paymentFormActivity = new PaymentFormActivity(form, invoice, null);
                } else if (response instanceof TLGen_payments_PaymentReceipt) {
                    paymentFormActivity = new PaymentFormActivity((TLGen_payments_PaymentReceipt) response);
                }
                if (paymentFormActivity != null) {
                    paymentFormActivity.setPaymentFormCallback(status -> {
                        if (status == PaymentFormActivity.InvoiceStatus.PAID) {
                            if (whenDone != null) {
                                whenDone.run(true, null);
                            }
                        } else if (status != PaymentFormActivity.InvoiceStatus.PENDING) {
                            if (whenDone != null) {
                                whenDone.run(false, null);
                            }
                        }
                    });
                    BaseFragment lastFragment = LaunchActivity.getLastFragment();
                    if (lastFragment == null) return;
                    if (AndroidUtilities.hasDialogOnTop(lastFragment)) {
                        BaseFragment.BottomSheetParams bottomSheetParams = new BaseFragment.BottomSheetParams();
                        bottomSheetParams.transitionFromLeft = true;
                        bottomSheetParams.allowNestedScroll = false;
                        lastFragment.showAsSheet(paymentFormActivity, bottomSheetParams);
                    } else {
                        lastFragment.presentFragment(paymentFormActivity);
                    }
                } else {
                    if (whenDone != null) {
                        whenDone.run(false, "UNKNOWN_RESPONSE");
                    }
                }
            }));

            return;
        }

        if (!BillingController.getInstance().isReady()) {
            if (whenDone != null) {
                whenDone.run(false, "INVOICE DISABLED");
            }
            return;
        }

        final TLGen_InputStorePaymentPurpose_inputStorePaymentStarsTopup payload = new TLGen_InputStorePaymentPurpose_inputStorePaymentStarsTopup();
        payload.stars = option.stars;
        payload.currency = option.currency;
        payload.amount = option.amount;
        QueryProductDetailsParams.Product product = QueryProductDetailsParams.Product.newBuilder()
                .setProductType(BillingClient.ProductType.INAPP)
                .setProductId(option.store_product)
                .build();
        FileLog.d("StarsController.buy starts queryProductDetails");
        BillingController.getInstance().queryProductDetails(Arrays.asList(product), (billingResult, list) -> AndroidUtilities.runOnUIThread(() -> {
            if (list.isEmpty()) {
                FileLog.d("StarsController.buy queryProductDetails done: no products");
                AndroidUtilities.runOnUIThread(new b70(whenDone, (byte) 13));
                return;
            }

            ProductDetails productDetails = list.get(0);
            ProductDetails.OneTimePurchaseOfferDetails offerDetails = productDetails.getOneTimePurchaseOfferDetails();
            if (offerDetails == null) {
                FileLog.d("StarsController.buy queryProductDetails done: no details");
                AndroidUtilities.runOnUIThread(new b70(whenDone, (byte) 14));
                return;
            }

            payload.currency = offerDetails.getPriceCurrencyCode();
            payload.amount = (long) ((offerDetails.getPriceAmountMicros() / Math.pow(10, 6)) * Math.pow(10, BillingController.getInstance().getCurrencyExp(option.currency)));

            BillingController.getInstance().addResultListener(productDetails.getProductId(), (BillingResult billingResult1) -> {
                final boolean success = billingResult1.getResponseCode() == BillingClient.BillingResponseCode.OK;
                final String error = success ? null : BillingController.getResponseCodeString(billingResult1.getResponseCode());
                FileLog.d("StarsController.buy onResult " + success + " " + error);
                AndroidUtilities.runOnUIThread(() -> whenDone.run(success, error));
            });
            BillingController.getInstance().setOnCanceled(new b70(whenDone, (byte) 15));
            FileLog.d("StarsController.buy launchBillingFlow");
            BillingController.getInstance().launchBillingFlow(
                    activity, AccountInstance.getInstance(UserConfig.selectedAccount), payload,
                    Collections.singletonList(BillingFlowParams.ProductDetailsParams.newBuilder()
                            .setProductDetails(list.get(0))
                            .build())
            );
        }));
    }

    public static void o(Utilities.Callback2<Boolean, String> whenDone) {
        whenDone.run(false, "PRODUCT_NOT_FOUND");
    }

    public static void Y(Utilities.Callback2<Boolean, String> whenDone) {
        whenDone.run(false, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
    }

    public static void i1(Utilities.Callback2<Boolean, String> whenDone) {
        whenDone.run(false, null);
    }

    public static void d1(Utilities.Callback2<Boolean, String> whenDone) {
        AndroidUtilities.runOnUIThread(new b70(whenDone, (byte) 11));
    }

    public void buyGift(Activity activity, TLGen_StarsGiftOption option, long user_id, Utilities.Callback2<Boolean, String> whenDone) {
        if (activity == null) {
            return;
        }

        if (!MessagesController.getInstance(currentAccount).starsPurchaseAvailable()) {
            BaseFragment lastFragment = LaunchActivity.getLastFragment();
            if (lastFragment != null && lastFragment.getContext() != null) {
                showNoSupportDialog(lastFragment.getContext(), lastFragment.getResourceProvider());
            } else {
                showNoSupportDialog(activity, null);
            }
            return;
        }

        if (BuildVars.useInvoiceBilling() || !BillingController.getInstance().isReady()) {
            TLGen_InputStorePaymentPurpose_inputStorePaymentStarsGift purpose = new TLGen_InputStorePaymentPurpose_inputStorePaymentStarsGift();
            purpose.stars = option.stars;
            purpose.amount = option.amount;
            purpose.currency = option.currency;
            purpose.user_id = MessagesController.getInstance(currentAccount).getInputUser(user_id);

            TLGen_InputInvoice_inputInvoiceStars invoice = new TLGen_InputInvoice_inputInvoiceStars();
            invoice.purpose = purpose;

            TLMethod_payments_getPaymentForm req = new TLMethod_payments_getPaymentForm();
            final JSONObject themeParams = BotWebViewSheet.makeThemeParams(getResourceProvider());
            if (themeParams != null) {
                req.theme_params = new TLGen_DataJSON();
                req.theme_params.data = themeParams.toString();
                req.flags |= 1;
            }
            req.invoice = invoice;

            ConnectionsManager.getInstance(currentAccount).sendRequest(req, (response, error) -> AndroidUtilities.runOnUIThread(() -> {
                if (error != null) {
                    if (whenDone != null) {
                        whenDone.run(false, error.text);
                    }
                    return;
                }
                PaymentFormActivity paymentFormActivity = null;
                if (response instanceof TLGen_payments_PaymentForm) {
                    TLGen_payments_PaymentForm form = (TLGen_payments_PaymentForm) response;
                    form.invoice.recurring = true;
                    MessagesController.getInstance(currentAccount).putUsers(form.users, false);
                    paymentFormActivity = new PaymentFormActivity(form, invoice, null);
                } else if (response instanceof TLGen_payments_PaymentReceipt) {
                    paymentFormActivity = new PaymentFormActivity((TLGen_payments_PaymentReceipt) response);
                }
                if (paymentFormActivity != null) {
                    paymentFormActivity.setPaymentFormCallback(status -> {
                        if (status == PaymentFormActivity.InvoiceStatus.PAID) {
                            if (whenDone != null) {
                                whenDone.run(true, null);
                            }
                        } else if (status != PaymentFormActivity.InvoiceStatus.PENDING) {
                            if (whenDone != null) {
                                whenDone.run(false, null);
                            }
                        }
                    });
                    BaseFragment lastFragment = LaunchActivity.getLastFragment();
                    if (lastFragment == null) return;
                    if (AndroidUtilities.hasDialogOnTop(lastFragment)) {
                        BaseFragment.BottomSheetParams bottomSheetParams = new BaseFragment.BottomSheetParams();
                        bottomSheetParams.transitionFromLeft = true;
                        bottomSheetParams.allowNestedScroll = false;
                        lastFragment.showAsSheet(paymentFormActivity, bottomSheetParams);
                    } else {
                        lastFragment.presentFragment(paymentFormActivity);
                    }
                } else {
                    if (whenDone != null) {
                        whenDone.run(false, "UNKNOWN_RESPONSE");
                    }
                }
            }));

            return;
        }

        TLGen_InputStorePaymentPurpose_inputStorePaymentStarsGift payload = new TLGen_InputStorePaymentPurpose_inputStorePaymentStarsGift();
        payload.stars = option.stars;
        payload.currency = option.currency;
        payload.amount = option.amount;
        payload.user_id = MessagesController.getInstance(currentAccount).getInputUser(user_id);

        QueryProductDetailsParams.Product product = QueryProductDetailsParams.Product.newBuilder()
                .setProductType(BillingClient.ProductType.INAPP)
                .setProductId(option.store_product)
                .build();
        BillingController.getInstance().queryProductDetails(Arrays.asList(product), (billingResult, list) -> AndroidUtilities.runOnUIThread(() -> {
            if (list.isEmpty()) {
                AndroidUtilities.runOnUIThread(new b70(whenDone, (byte) 6));
                return;
            }

            ProductDetails productDetails = list.get(0);
            ProductDetails.OneTimePurchaseOfferDetails offerDetails = productDetails.getOneTimePurchaseOfferDetails();
            if (offerDetails == null) {
                AndroidUtilities.runOnUIThread(new b70(whenDone, (byte) 7));
                return;
            }

            payload.currency = offerDetails.getPriceCurrencyCode();
            payload.amount = (long) ((offerDetails.getPriceAmountMicros() / Math.pow(10, 6)) * Math.pow(10, BillingController.getInstance().getCurrencyExp(option.currency)));

            TLMethod_payments_canPurchaseStore checkReq = new TLMethod_payments_canPurchaseStore();
            checkReq.purpose = payload;
            ConnectionsManager.getInstance(currentAccount).sendRequest(checkReq, (res, err) -> AndroidUtilities.runOnUIThread(() -> {
                if (TLGen_Bool.boolTrue.is(res)) {
                    BillingController.getInstance().addResultListener(productDetails.getProductId(), (BillingResult billingResult1) -> {
                        final boolean success = billingResult.getResponseCode() == BillingClient.BillingResponseCode.OK;
                        final String error = success ? null : BillingController.getResponseCodeString(billingResult.getResponseCode());
                        AndroidUtilities.runOnUIThread(() -> whenDone.run(success, error));
                    });
                    BillingController.getInstance().setOnCanceled(new b70(whenDone, (byte) 10));
                    BillingController.getInstance().launchBillingFlow(
                            activity, AccountInstance.getInstance(UserConfig.selectedAccount), payload,
                            Collections.singletonList(BillingFlowParams.ProductDetailsParams.newBuilder()
                                    .setProductDetails(list.get(0))
                                    .build())
                    );
                } else if (TLGen_Bool.boolFalse.is(res)) {
                    if (whenDone != null) {
                        whenDone.run(false, "PURCHASE_FORBIDDEN");
                    }
                } else {
                    if (whenDone != null) {
                        whenDone.run(false, err != null ? err.text : "SERVER_ERROR");
                    }
                }
            }));
        }));
    }

    public static void U1(Utilities.Callback2<Boolean, String> whenDone) {
        whenDone.run(false, "PRODUCT_NOT_FOUND");
    }

    public static void a0(Utilities.Callback2<Boolean, String> whenDone) {
        whenDone.run(false, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
    }

    public static void N1(Utilities.Callback2<Boolean, String> whenDone) {
        whenDone.run(false, null);
    }

    public static void U(Utilities.Callback2<Boolean, String> whenDone) {
        AndroidUtilities.runOnUIThread(new b70(whenDone, (byte) 12));
    }

    public void buyGiveaway(
            Activity activity,
            TLGen_Chat chat, List<TLObject> chats,
            TLGen_StarsGiveawayOption option, int users,
            List<TLObject> countries,
            int date,
            boolean winnersVisible,
            boolean onlyNewSubscribers,
            boolean withAdditionPrize, String prizeDescription,
            Utilities.Callback2<Boolean, String> whenDone
    ) {
        if (activity == null) {
            return;
        }

        if (!MessagesController.getInstance(currentAccount).starsPurchaseAvailable()) {
            BaseFragment lastFragment = LaunchActivity.getLastFragment();
            if (lastFragment != null && lastFragment.getContext() != null) {
                showNoSupportDialog(lastFragment.getContext(), lastFragment.getResourceProvider());
            } else {
                showNoSupportDialog(activity, null);
            }
            return;
        }

        TLGen_InputStorePaymentPurpose_inputStorePaymentStarsGiveaway payload = new TLGen_InputStorePaymentPurpose_inputStorePaymentStarsGiveaway();
        payload.only_new_subscribers = onlyNewSubscribers;
        payload.winners_are_visible = winnersVisible;
        payload.stars = option.stars;
        payload.boost_peer = MessagesController.getInstance(currentAccount).getInputPeer(chat);
        if (chats != null && !chats.isEmpty()) {
            payload.flags |= 2;
            for (TLObject obj : chats) {
                payload.additional_peers.add(MessagesController.getInstance(currentAccount).getInputPeer(obj));
            }
        }
        for (TLObject object : countries) {
            TLGen_help_Country country = (TLGen_help_Country) object;
            payload.countries_iso2.add(country.iso2);
        }
        if (!payload.countries_iso2.isEmpty()) {
            payload.flags |= 4;
        }
        if (withAdditionPrize) {
            payload.flags |= 16;
            payload.prize_description = prizeDescription;
        }
        payload.random_id = SendMessagesHelper.getInstance(currentAccount).getNextRandomId();
        payload.until_date = date;
        payload.currency = option.currency;
        payload.amount = option.amount;
        payload.users = users;

        if (BuildVars.useInvoiceBilling() || !BillingController.getInstance().isReady() || option.store_product == null) {

            TLGen_InputInvoice_inputInvoiceStars invoice = new TLGen_InputInvoice_inputInvoiceStars();
            invoice.purpose = payload;

            TLMethod_payments_getPaymentForm req = new TLMethod_payments_getPaymentForm();
            final JSONObject themeParams = BotWebViewSheet.makeThemeParams(getResourceProvider());
            if (themeParams != null) {
                req.theme_params = new TLGen_DataJSON();
                req.theme_params.data = themeParams.toString();
                req.flags |= 1;
            }
            req.invoice = invoice;

            ConnectionsManager.getInstance(currentAccount).sendRequest(req, (response, error) -> AndroidUtilities.runOnUIThread(() -> {
                if (error != null) {
                    if (whenDone != null) {
                        whenDone.run(false, error.text);
                    }
                    return;
                }
                PaymentFormActivity paymentFormActivity = null;
                if (response instanceof TLGen_payments_PaymentForm) {
                    TLGen_payments_PaymentForm form = (TLGen_payments_PaymentForm) response;
                    form.invoice.recurring = true;
                    MessagesController.getInstance(currentAccount).putUsers(form.users, false);
                    paymentFormActivity = new PaymentFormActivity(form, invoice, null);
                } else if (response instanceof TLGen_payments_PaymentReceipt) {
                    paymentFormActivity = new PaymentFormActivity((TLGen_payments_PaymentReceipt) response);
                }
                if (paymentFormActivity != null) {
                    paymentFormActivity.setPaymentFormCallback(status -> {
                        if (status == PaymentFormActivity.InvoiceStatus.PAID) {
                            if (whenDone != null) {
                                whenDone.run(true, null);
                            }
                        } else if (status != PaymentFormActivity.InvoiceStatus.PENDING) {
                            if (whenDone != null) {
                                whenDone.run(false, null);
                            }
                        }
                    });
                    BaseFragment lastFragment = LaunchActivity.getLastFragment();
                    if (lastFragment == null) return;
                    if (AndroidUtilities.hasDialogOnTop(lastFragment)) {
                        BaseFragment.BottomSheetParams bottomSheetParams = new BaseFragment.BottomSheetParams();
                        bottomSheetParams.transitionFromLeft = true;
                        bottomSheetParams.allowNestedScroll = false;
                        lastFragment.showAsSheet(paymentFormActivity, bottomSheetParams);
                    } else {
                        lastFragment.presentFragment(paymentFormActivity);
                    }
                } else {
                    if (whenDone != null) {
                        whenDone.run(false, "UNKNOWN_RESPONSE");
                    }
                }
            }));

            return;
        }

        QueryProductDetailsParams.Product product = QueryProductDetailsParams.Product.newBuilder()
                .setProductType(BillingClient.ProductType.INAPP)
                .setProductId(option.store_product)
                .build();
        BillingController.getInstance().queryProductDetails(Arrays.asList(product), (billingResult, list) -> AndroidUtilities.runOnUIThread(() -> {
            if (list.isEmpty()) {
                AndroidUtilities.runOnUIThread(new b70(whenDone, (byte) 8));
                return;
            }

            ProductDetails productDetails = list.get(0);
            ProductDetails.OneTimePurchaseOfferDetails offerDetails = productDetails.getOneTimePurchaseOfferDetails();
            if (offerDetails == null) {
                AndroidUtilities.runOnUIThread(new b70(whenDone, (byte) 9));
                return;
            }

            TLMethod_payments_canPurchaseStore checkReq = new TLMethod_payments_canPurchaseStore();
            checkReq.purpose = payload;
            ConnectionsManager.getInstance(currentAccount).sendRequest(checkReq, (res, err) -> AndroidUtilities.runOnUIThread(() -> {
                if (TLGen_Bool.boolTrue.is(res)) {
                    BillingController.getInstance().addResultListener(productDetails.getProductId(), (BillingResult billingResult1) -> {
                        final boolean success = billingResult.getResponseCode() == BillingClient.BillingResponseCode.OK;
                        final String error = success ? null : BillingController.getResponseCodeString(billingResult.getResponseCode());
                        AndroidUtilities.runOnUIThread(() -> whenDone.run(success, error));
                    });
                    BillingController.getInstance().setOnCanceled(new b70(whenDone, (byte) 4));
                    BillingController.getInstance().launchBillingFlow(
                            activity, AccountInstance.getInstance(UserConfig.selectedAccount), payload,
                            Collections.singletonList(BillingFlowParams.ProductDetailsParams.newBuilder()
                                    .setProductDetails(list.get(0))
                                    .build())
                    );
                } else if (TLGen_Bool.boolFalse.is(res)) {
                    if (whenDone != null) {
                        whenDone.run(false, "PURCHASE_FORBIDDEN");
                    }
                } else {
                    if (whenDone != null) {
                        whenDone.run(false, err != null ? err.text : "SERVER_ERROR");
                    }
                }
            }));
        }));
    }

    public static void D0(kw billingResult, Activity activity, List<n15> products, Utilities.Callback2<Boolean, String> whenDone,
            TLGen_InputStorePaymentPurpose_inputStorePaymentStarsGiveaway payload, StarsController controller) {
        controller.onGiveawayProductsLoaded(products, whenDone, payload, billingResult, activity);
    }

    private void onGiveawayProductsLoaded(List<n15> products, Utilities.Callback2<Boolean, String> whenDone,
            TLGen_InputStorePaymentPurpose_inputStorePaymentStarsGiveaway payload, kw billingResult, Activity activity) {
        if (products.isEmpty()) {
            AndroidUtilities.runOnUIThread(new b70(whenDone, (byte) 8));
            return;
        }
        n15 product = products.get(0);
        if (product.a() == null) {
            AndroidUtilities.runOnUIThread(new b70(whenDone, (byte) 9));
            return;
        }
        TLMethod_payments_canPurchaseStore checkReq = new TLMethod_payments_canPurchaseStore();
        checkReq.purpose = payload;
        ConnectionsManager.getInstance(currentAccount).sendRequest(checkReq,
                new qz(product, billingResult, whenDone, activity, payload, products, (byte) 6));
    }

    public Runnable pay(MessageObject messageObject, Runnable whenShown) {
        final Context context = LaunchActivity.instance != null ? LaunchActivity.instance : ApplicationLoader.applicationContext;
        final Theme.ResourcesProvider resourcesProvider = getResourceProvider();

        if (messageObject == null || context == null) {
            return null;
        }

//        if (!(MessageObject.getMedia(messageObject) instanceof TLRPC.TL_messageMediaInvoice)) {
//            return;
//        }

        long did = messageObject.getDialogId();
        int msg_id = messageObject.getId();
//        if (messageObject.messageOwner != null && messageObject.messageOwner.fwd_from != null && messageObject.messageOwner.fwd_from.from_id != null) {
//            did = DialogObject.getPeerDialogId(messageObject.messageOwner.fwd_from.from_id);
//        }

        TLGen_InputInvoice_inputInvoiceMessage inputInvoice = new TLGen_InputInvoice_inputInvoiceMessage();
        inputInvoice.peer = MessagesController.getInstance(currentAccount).getInputPeer(did);
        inputInvoice.msg_id = msg_id;

        TLMethod_payments_getPaymentForm req = new TLMethod_payments_getPaymentForm();
        final JSONObject themeParams = BotWebViewSheet.makeThemeParams(resourcesProvider);
        if (themeParams != null) {
            req.theme_params = new TLGen_DataJSON();
            req.theme_params.data = themeParams.toString();
            req.flags |= 1;
        }
        req.invoice = inputInvoice;

        final int reqId = ConnectionsManager.getInstance(currentAccount).sendRequest(req, (res, err) -> AndroidUtilities.runOnUIThread(
                () -> onPaymentFormReceived(res, messageObject, inputInvoice, whenShown, err)));

        return () -> ConnectionsManager.getInstance(currentAccount).cancelRequest(reqId, true);
    }

    public static void G1(Runnable whenShown, MessageObject messageObject, TLObject res, TLRPC.TL_error err,
            TLGen_InputInvoice_inputInvoiceMessage inputInvoice, StarsController controller) {
        controller.onPaymentFormReceived(res, messageObject, inputInvoice, whenShown, err);
    }

    private void onPaymentFormReceived(TLObject res, MessageObject messageObject, TLGen_InputInvoice_inputInvoiceMessage inputInvoice,
            Runnable whenShown, TLRPC.TL_error err) {
        if (res instanceof TLGen_payments_PaymentForm_paymentFormStars) {
            openPaymentForm(messageObject, inputInvoice, (TLGen_payments_PaymentForm_paymentFormStars) res, whenShown, null);
        } else {
            bulletinError(err, "NO_PAYMENT_FORM");
        }
        if (whenShown != null) {
            whenShown.run();
        }
    }

    public static void E0(StarsController controller, Runnable whenShown, MessageObject messageObject,
            TLGen_InputInvoice inputInvoice, TLGen_payments_PaymentForm_paymentFormStars form, Utilities.Callback<String> whenAllDone) {
        controller.onPaymentBalanceLoaded(whenShown, messageObject, inputInvoice, form, whenAllDone);
    }

    private void onPaymentBalanceLoaded(Runnable whenShown, MessageObject messageObject, TLGen_InputInvoice inputInvoice,
            TLGen_payments_PaymentForm_paymentFormStars form, Utilities.Callback<String> whenAllDone) {
        if (!balanceAvailable()) {
            bulletinError("NO_BALANCE");
            if (whenShown != null) {
                whenShown.run();
            }
            return;
        }
        openPaymentForm(messageObject, inputInvoice, form, whenShown, whenAllDone);
    }

    private boolean paymentFormOpened;

    public void openPaymentForm(MessageObject messageObject, TLGen_InputInvoice inputInvoice, TLGen_payments_PaymentForm_paymentFormStars form, Runnable whenShown, Utilities.Callback<String> whenAllDone) {
        if (form == null || form.invoice == null || paymentFormOpened) return;
        MessagesController.getInstance(currentAccount).putUsers(form.users, false);

        final Context context = LaunchActivity.instance != null ? LaunchActivity.instance : ApplicationLoader.applicationContext;
        final Theme.ResourcesProvider resourcesProvider = getResourceProvider();

        if (context == null) return;

        if (!balanceAvailable()) {
            getBalance(() -> onPaymentBalanceLoaded(whenShown, messageObject, inputInvoice, form, whenAllDone));
            return;
        }

        long _stars = 0;
        for (TLGen_LabeledPrice price : form.invoice.prices) {
            _stars += price.amount;
        }
        final long stars = _stars;
        final long dialogId = messageObject != null && messageObject.type == MessageObject.TYPE_PAID_MEDIA ? (
            (messageObject.messageOwner.fwd_from != null && messageObject.messageOwner.fwd_from.from_id != null) ?
                DialogObject.getPeerDialogId(messageObject.messageOwner.fwd_from.from_id) :
                messageObject.getDialogId()
        ) : form.bot_id;
        final String bot;
        final boolean isBot, isBiz;
        if (dialogId >= 0) {
            TLGen_User user = MessagesController.getInstance(currentAccount).getUser(dialogId);
            bot = UserObject.getUserName(user);
            isBot = UserObject.isBot(user);
            isBiz = !UserObject.isBot(user);
        } else {
            TLGen_Chat chat = MessagesController.getInstance(currentAccount).getChat(-dialogId);
            bot = chat == null ? "" : chat.title;
            isBot = false;
            isBiz = false;
        }
        final String product = form.title;

        if (whenShown != null) {
            whenShown.run();
        }

        final int subscription_period = form.invoice.subscription_period;
        final boolean[] allDone = new boolean[] { false };
        StarsIntroActivity.openConfirmPurchaseSheet(context, resourcesProvider, currentAccount, messageObject, dialogId, product, stars, form.photo, subscription_period, whenDone -> {
            if (balance.amount < stars) {
                if (!MessagesController.getInstance(currentAccount).starsPurchaseAvailable()) {
                    paymentFormOpened = false;
                    if (whenDone != null) {
                        whenDone.run(false);
                    }
                    if (!allDone[0] && whenAllDone != null) {
                        whenAllDone.run("cancelled");
                        allDone[0] = true;
                    }
                    showNoSupportDialog(context, resourcesProvider);
                    return;
                }
                final boolean[] purchased = new boolean[] { false };
                StarsIntroActivity.StarsNeededSheet sheet = new StarsIntroActivity.StarsNeededSheet(context, resourcesProvider, stars, isBiz ? StarsIntroActivity.StarsNeededSheet.TYPE_BIZ : StarsIntroActivity.StarsNeededSheet.TYPE_BOT, bot, () -> {
                    purchased[0] = true;
                    payAfterConfirmed(messageObject, inputInvoice, form, success -> {
                        allDone[0] = true;
                        if (subscription_period > 0) {
                            invalidateSubscriptions(true);
                        }
                        if (whenAllDone != null) {
                            whenAllDone.run(success ? "paid" : "failed");
                        }
                        if (whenDone != null) {
                            whenDone.run(true);
                        }
                    });
                }, dialogId);
                sheet.setOnDismissListener(d -> {
                    if (whenDone != null && !purchased[0]) {
                        whenDone.run(false);
                        paymentFormOpened = false;
                        if (!allDone[0] && whenAllDone != null) {
                            whenAllDone.run("cancelled");
                            allDone[0] = true;
                        }
                    }
                });
                sheet.show();
            } else {
                payAfterConfirmed(messageObject, inputInvoice, form, success -> {
                    if (subscription_period > 0) {
                        invalidateSubscriptions(true);
                    }
                    if (whenDone != null) {
                        whenDone.run(true);
                    }
                    allDone[0] = true;
                    if (whenAllDone != null) {
                        whenAllDone.run(success ? "paid" : "failed");
                    }
                });
            }
        }, () -> {
            paymentFormOpened = false;
            if (!allDone[0] && whenAllDone != null) {
                whenAllDone.run("cancelled");
                allDone[0] = true;
            }
        });
    }

    public void subscribeTo(String hash, TLGen_ChatInvite chatInvite, Utilities.Callback2<String, Long> whenAllDone) {
        if (chatInvite == null || chatInvite.subscription_pricing == null) return;

        final Context context = LaunchActivity.instance != null ? LaunchActivity.instance : ApplicationLoader.applicationContext;
        final Theme.ResourcesProvider resourcesProvider = getResourceProvider();
        final long stars = chatInvite.subscription_pricing.amount;

        if (context == null) return;

        final int currentAccount = UserConfig.selectedAccount;

        final boolean[] allDone = new boolean[] { false };
        StarsIntroActivity.openStarsChannelInviteSheet(context, resourcesProvider, currentAccount, chatInvite, whenDone -> {
            if (balance.amount < stars) {
                if (!MessagesController.getInstance(currentAccount).starsPurchaseAvailable()) {
                    paymentFormOpened = false;
                    if (whenDone != null) {
                        whenDone.run(false);
                    }
                    if (!allDone[0] && whenAllDone != null) {
                        whenAllDone.run("cancelled", 0L);
                        allDone[0] = true;
                    }
                    showNoSupportDialog(context, resourcesProvider);
                    return;
                }
                final boolean[] purchased = new boolean[] { false };
                StarsIntroActivity.StarsNeededSheet sheet = new StarsIntroActivity.StarsNeededSheet(context, resourcesProvider, stars, StarsIntroActivity.StarsNeededSheet.TYPE_SUBSCRIPTION_BUY, chatInvite.title, () -> {
                    purchased[0] = true;
                    payAfterConfirmed(hash, chatInvite, (did, success) -> {
                        allDone[0] = true;
                        if (whenAllDone != null) {
                            whenAllDone.run(success ? "paid" : "failed", did);
                        }
                        if (whenDone != null) {
                            whenDone.run(true);
                        }
                    });
                }, 0); // TODO: purpose peer for chat invite?
                sheet.setOnDismissListener(d -> {
                    if (whenDone != null && !purchased[0]) {
                        whenDone.run(false);
                        paymentFormOpened = false;
                        if (!allDone[0] && whenAllDone != null) {
                            whenAllDone.run("cancelled", 0L);
                            allDone[0] = true;
                        }
                    }
                });
                sheet.show();
            } else {
                payAfterConfirmed(hash, chatInvite, (did, success) -> {
                    if (whenDone != null) {
                        whenDone.run(true);
                    }
                    allDone[0] = true;
                    if (whenAllDone != null) {
                        whenAllDone.run(success ? "paid" : "failed", did);
                    }
                });
            }
        }, () -> {
            paymentFormOpened = false;
            if (!allDone[0] && whenAllDone != null) {
                whenAllDone.run("cancelled", 0L);
                allDone[0] = true;
            }
        });
    }

    public static void showNoSupportDialog(Context context, Theme.ResourcesProvider resourcesProvider) {
        new AlertDialog.Builder(context, resourcesProvider)
            .setTitle(getString(R.string.StarsNotAvailableTitle))
            .setMessage(getString(R.string.StarsNotAvailableText))
            .setPositiveButton(getString(R.string.OK), null)
            .show();
    }

    public static void t1(StarsController controller, boolean[] purchased, MessageObject messageObject,
            TLGen_InputInvoice inputInvoice, TLGen_payments_PaymentForm_paymentFormStars form, Utilities.Callback<Boolean> whenDone) {
        controller.onStarsPurchased(purchased, messageObject, inputInvoice, form, whenDone);
    }

    private void onStarsPurchased(boolean[] purchased, MessageObject messageObject, TLGen_InputInvoice inputInvoice,
            TLGen_payments_PaymentForm_paymentFormStars form, Utilities.Callback<Boolean> whenDone) {
        purchased[0] = true;
        payAfterConfirmed(messageObject, inputInvoice, form, success -> {
            if (whenDone != null) {
                whenDone.run(success);
            }
        });
    }

    public void payAfterConfirmed(MessageObject messageObject, TLGen_InputInvoice inputInvoice, TLGen_payments_PaymentForm_paymentFormStars form, Utilities.Callback<Boolean> whenDone) {
        if (form == null) {
            return;
        }

        final Context context = ApplicationLoader.applicationContext;
        final Theme.ResourcesProvider resourcesProvider = getResourceProvider();

        if (context == null) {
            return;
        }

        long _stars = 0;
        for (TLGen_LabeledPrice price : form.invoice.prices) {
            _stars += price.amount;
        }
        final long stars = _stars;
        final long dialogId;
        if (messageObject != null) {
            long did;
            if (messageObject.messageOwner != null && messageObject.messageOwner.fwd_from != null && messageObject.messageOwner.fwd_from.from_id != null) {
                did = DialogObject.getPeerDialogId(messageObject.messageOwner.fwd_from.from_id);
            } else {
                did = messageObject.getDialogId();
            }
            if (did < 0 && messageObject.getFromChatId() > 0) {
                final TLGen_User _user = MessagesController.getInstance(currentAccount).getUser(messageObject.getFromChatId());
                if (_user != null && _user.bot) {
                    did = _user.id;
                }
            }
            dialogId = did;
        } else {
            dialogId = form.bot_id;
        }
        final String bot;
        if (dialogId >= 0) {
            bot = UserObject.getUserName(MessagesController.getInstance(currentAccount).getUser(dialogId));
        } else {
            TLGen_Chat chat = MessagesController.getInstance(currentAccount).getChat(-dialogId);
            bot = chat == null ? "" : chat.title;
        }
        final String product = form.title;
        final int subscription_period = form.invoice.subscription_period;

        TLMethod_payments_sendStarsForm req2 = new TLMethod_payments_sendStarsForm();
        req2.form_id = form.form_id;
        req2.invoice = inputInvoice;
        ConnectionsManager.getInstance(currentAccount).sendRequest(req2, (res2, err2) -> AndroidUtilities.runOnUIThread(() -> {
            paymentFormOpened = false;
            BaseFragment fragment = LaunchActivity.getLastFragment();
            BulletinFactory b = fragment != null && fragment.visibleDialog == null ? BulletinFactory.of(fragment) : BulletinFactory.global();
            if (res2 instanceof TLGen_payments_PaymentResult_paymentResult) {
                if (whenDone != null) {
                    whenDone.run(true);
                }

                TLGen_payments_PaymentResult_paymentResult result = (TLGen_payments_PaymentResult_paymentResult) res2;
                Utilities.stageQueue.postRunnable(() -> {
                    MessagesController.getInstance(currentAccount).processUpdates(result.updates, false);
                });

                final boolean media = messageObject != null && messageObject.messageOwner != null && messageObject.messageOwner.media instanceof TLRPC.TL_messageMediaPaidMedia;
                if (media) {
                    Drawable starDrawable = context.getResources().getDrawable(R.drawable.star_small_inner).mutate();
                    b.createSimpleBulletin(starDrawable, getString(R.string.StarsMediaPurchaseCompleted), AndroidUtilities.replaceTags(formatPluralString("StarsMediaPurchaseCompletedInfo", (int) stars, bot))).show();
                } else if (subscription_period > 0) {
                    b.createSimpleBulletin(R.raw.stars_send, getString(R.string.StarsBotSubscriptionCompleted), AndroidUtilities.replaceTags(formatPluralString("StarsBotSubscriptionCompletedInfo", (int) stars, product, bot))).show();
                } else {
                    b.createSimpleBulletin(R.raw.stars_send, getString(R.string.StarsPurchaseCompleted), AndroidUtilities.replaceTags(formatPluralString("StarsPurchaseCompletedInfo", (int) stars, product, bot))).show();
                }
                if (LaunchActivity.instance != null && LaunchActivity.instance.getFireworksOverlay() != null) {
                    LaunchActivity.instance.getFireworksOverlay().start(true);
                }

                final boolean isStarsGift = inputInvoice instanceof TLGen_InputInvoice_inputInvoiceStars && ((TLGen_InputInvoice_inputInvoiceStars) inputInvoice).purpose instanceof TLGen_InputStorePaymentPurpose_inputStorePaymentStarsGift;
                if (!isStarsGift) {
                    invalidateTransactions(true);
                }

                if (messageObject != null) {
                    TLMethod_messages_getExtendedMedia req = new TLMethod_messages_getExtendedMedia();
                    req.peer = MessagesController.getInstance(currentAccount).getInputPeer(dialogId);
                    req.id.add(messageObject.getId());
                    ConnectionsManager.getInstance(currentAccount).sendRequest(req, null);
                }
            } else if (err2 != null && "BALANCE_TOO_LOW".equals(err2.text)) {
                if (!MessagesController.getInstance(currentAccount).starsPurchaseAvailable()) {
                    if (whenDone != null) {
                        whenDone.run(false);
                    }
                    showNoSupportDialog(context, resourcesProvider);
                    return;
                }
                final boolean[] purchased = new boolean[] { false };
                StarsIntroActivity.StarsNeededSheet sheet = new StarsIntroActivity.StarsNeededSheet(context, resourcesProvider, stars, StarsIntroActivity.StarsNeededSheet.TYPE_BOT, bot,
                        () -> onStarsPurchased(purchased, messageObject, inputInvoice, form, whenDone), dialogId);
                sheet.setOnDismissListener(d -> {
                    if (whenDone != null && !purchased[0]) {
                        whenDone.run(false);
                    }
                });
                sheet.show();
            } else if (err2 != null && "FORM_EXPIRED".equals(err2.text)) {
                TLMethod_payments_getPaymentForm req = new TLMethod_payments_getPaymentForm();
                final JSONObject themeParams = BotWebViewSheet.makeThemeParams(resourcesProvider);
                if (themeParams != null) {
                    req.theme_params = new TLGen_DataJSON();
                    req.theme_params.data = themeParams.toString();
                    req.flags |= 1;
                }
                req.invoice = inputInvoice;
                ConnectionsManager.getInstance(currentAccount).sendRequest(req, (res3, err3) -> AndroidUtilities.runOnUIThread(() -> {
                    if (res3 instanceof TLGen_payments_PaymentForm_paymentFormStars) {
                        payAfterConfirmed(messageObject, inputInvoice, (TLGen_payments_PaymentForm_paymentFormStars) res3, whenDone);
                    } else {
                        if (whenDone != null) {
                            whenDone.run(false);
                        }
                        b.createSimpleBulletin(R.raw.error, formatString(R.string.UnknownErrorCode, err3 != null ? err3.text : "FAILED_GETTING_FORM")).show();
                    }
                }));
            } else {
                if (whenDone != null) {
                    whenDone.run(false);
                }
                b.createSimpleBulletin(R.raw.error, formatString(R.string.UnknownErrorCode, err2 != null ? err2.text : "FAILED_SEND_STARS")).show();

                if (messageObject != null) {
                    TLMethod_messages_getExtendedMedia req = new TLMethod_messages_getExtendedMedia();
                    req.peer = MessagesController.getInstance(currentAccount).getInputPeer(dialogId);
                    req.id.add(messageObject.getId());
                    ConnectionsManager.getInstance(currentAccount).sendRequest(req, null);
                }
            }
        }));
    }

    private void payAfterConfirmed(String hash, TLGen_ChatInvite chatInvite, Utilities.Callback2<Long, Boolean> whenDone) {
        if (chatInvite == null || chatInvite.subscription_pricing == null) {
            return;
        }

        final Context context = ApplicationLoader.applicationContext;
        final Theme.ResourcesProvider resourcesProvider = getResourceProvider();

        if (context == null) {
            return;
        }

        final long stars = chatInvite.subscription_pricing.amount;
        final String channel = chatInvite.title;

        TLGen_InputInvoice_inputInvoiceChatInviteSubscription inputInvoice = new TLGen_InputInvoice_inputInvoiceChatInviteSubscription();
        inputInvoice.hash = hash;

        TLMethod_payments_sendStarsForm req2 = new TLMethod_payments_sendStarsForm();
        req2.form_id = chatInvite.subscription_form_id;
        req2.invoice = inputInvoice;
        ConnectionsManager.getInstance(currentAccount).sendRequest(req2, (res2, err2) -> AndroidUtilities.runOnUIThread(() -> {
            paymentFormOpened = false;
            BaseFragment fragment = LaunchActivity.getLastFragment();
            BulletinFactory b = !AndroidUtilities.hasDialogOnTop(fragment) ? BulletinFactory.of(fragment) : BulletinFactory.global();
            if (res2 instanceof TLGen_payments_PaymentResult_paymentResult) {
                TLGen_payments_PaymentResult_paymentResult result = (TLGen_payments_PaymentResult_paymentResult) res2;
                Utilities.stageQueue.postRunnable(() -> {
                    MessagesController.getInstance(currentAccount).processUpdates(result.updates, false);
                });

                long dialogId = 0;
                if (result.updates.update instanceof TLGen_Update_updateChannel) {
                    TLGen_Update_updateChannel upd = (TLGen_Update_updateChannel) result.updates.update;
                    dialogId = -upd.channel_id;
                }
                if (result.updates.updates != null) {
                    for (int i = 0; i < result.updates.updates.size(); ++i) {
                        if (result.updates.updates.get(i) instanceof TLGen_Update_updateChannel) {
                            TLGen_Update_updateChannel upd = (TLGen_Update_updateChannel) result.updates.updates.get(i);
                            dialogId = -upd.channel_id;
                        }
                    }
                }

                if (whenDone != null) {
                    whenDone.run(dialogId, true);
                }

                if (dialogId == 0) {
                    b.createSimpleBulletin(R.raw.stars_send, getString(R.string.StarsSubscriptionCompleted), AndroidUtilities.replaceTags(formatPluralString("StarsSubscriptionCompletedText", (int) stars, channel))).show();
                }
                if (LaunchActivity.instance != null && LaunchActivity.instance.getFireworksOverlay() != null) {
                    LaunchActivity.instance.getFireworksOverlay().start(true);
                }

                invalidateTransactions(true);
                invalidateSubscriptions(true);
            } else if (err2 != null && "BALANCE_TOO_LOW".equals(err2.text)) {
                if (!MessagesController.getInstance(currentAccount).starsPurchaseAvailable()) {
                    if (whenDone != null) {
                        whenDone.run(0L, false);
                    }
                    showNoSupportDialog(context, resourcesProvider);
                    return;
                }
                final boolean[] purchased = new boolean[] { false };
                StarsIntroActivity.StarsNeededSheet sheet = new StarsIntroActivity.StarsNeededSheet(context, resourcesProvider, stars, StarsIntroActivity.StarsNeededSheet.TYPE_SUBSCRIPTION_BUY, chatInvite.title, () -> {
                    purchased[0] = true;
                    payAfterConfirmed(hash, chatInvite, (did, success) -> {
                        if (whenDone != null) {
                            whenDone.run(did, success);
                        }
                    });
                }, 0); // TODO: purpose peer for chat invite?
                sheet.setOnDismissListener(d -> {
                    if (whenDone != null && !purchased[0]) {
                        whenDone.run(0L, false);
                    }
                });
                sheet.show();
            } else {
                if (whenDone != null) {
                    whenDone.run(0L, false);
                }
                b.createSimpleBulletin(R.raw.error, formatString(R.string.UnknownErrorCode, err2 != null ? err2.text : "FAILED_SEND_STARS")).show();
            }
        }));
    }

    public void updateMediaPrice(MessageObject msg, long price, Runnable done) {
        updateMediaPrice(msg, price, done, false);
    }

    private void updateMediaPrice(MessageObject msg, long price, Runnable done, boolean afterFileRef) {
        if (msg == null) {
            done.run();
            return;
        }

        final long dialog_id = msg.getDialogId();
        final int msg_id = msg.getId();

        TLRPC.TL_messageMediaPaidMedia paidMedia = (TLRPC.TL_messageMediaPaidMedia) msg.messageOwner.media;

        TLMethod_messages_editMessage req = new TLMethod_messages_editMessage();
        req.peer = MessagesController.getInstance(currentAccount).getInputPeer(dialog_id);
        req.flags |= 32768;
        req.schedule_date = msg.messageOwner.date;
        req.id = msg_id;
        req.flags |= 16384;

        TLRPC.TL_inputMediaPaidMedia media = new TLRPC.TL_inputMediaPaidMedia();
        media.stars_amount = price;
        for (int i = 0; i < paidMedia.extended_media.size(); ++i) {
            TLGen_MessageExtendedMedia emedia = paidMedia.extended_media.get(i);
            if (!(emedia instanceof TLGen_MessageExtendedMedia_messageExtendedMedia)) {
                done.run();
                return;
            }
            TLRPC.MessageMedia imedia = ((TLGen_MessageExtendedMedia_messageExtendedMedia) emedia).media;
            if (imedia instanceof TLRPC.TL_messageMediaPhoto) {
                TLRPC.TL_messageMediaPhoto mediaPhoto = (TLRPC.TL_messageMediaPhoto) imedia;
                TLRPC.TL_inputMediaPhoto inputMedia = new TLRPC.TL_inputMediaPhoto();
                TLGen_InputPhoto_inputPhoto photo = new TLGen_InputPhoto_inputPhoto();
                photo.id = mediaPhoto.photo.id;
                photo.access_hash = mediaPhoto.photo.access_hash;
                photo.file_reference = mediaPhoto.photo.file_reference;
                inputMedia.id = photo;
                media.extended_media.add(inputMedia);
            } else if (imedia instanceof TLRPC.TL_messageMediaDocument) {
                TLRPC.TL_messageMediaDocument mediaDocument = (TLRPC.TL_messageMediaDocument) imedia;
                TLRPC.TL_inputMediaDocument inputMedia = new TLRPC.TL_inputMediaDocument();
                TLGen_InputDocument_inputDocument doc = new TLGen_InputDocument_inputDocument();
                doc.id = mediaDocument.document.id;
                doc.access_hash = mediaDocument.document.access_hash;
                doc.file_reference = mediaDocument.document.file_reference;
                inputMedia.id = doc;
                media.extended_media.add(inputMedia);
            }
        }
        req.media = media;

        ConnectionsManager.getInstance(currentAccount).sendRequest(req, (res, err) -> AndroidUtilities.runOnUIThread(() -> {
            if (res instanceof TLGen_Updates) {
                Utilities.stageQueue.postRunnable(() -> {
                    MessagesController.getInstance(currentAccount).processUpdates((TLGen_Updates) res, false);
                });
                done.run();
            } else if (err != null && FileRefController.isFileRefError(err.text) && !afterFileRef) {
                TLMethod_messages_getScheduledMessages req2 = new TLMethod_messages_getScheduledMessages();
                req2.peer = MessagesController.getInstance(currentAccount).getInputPeer(dialog_id);
                req2.id.add(msg_id);
                ConnectionsManager.getInstance(currentAccount).sendRequest(req2, (res2, err2) -> AndroidUtilities.runOnUIThread(() -> {
                    if (res2 instanceof TLGen_messages_Messages_messages) {
                        TLGen_messages_Messages_messages m = (TLGen_messages_Messages_messages) res2;
                        MessagesController.getInstance(currentAccount).putUsers(m.users, false);
                        MessagesController.getInstance(currentAccount).putChats(m.chats, false);

                        if (m.messages.size() == 1 && m.messages.get(0) instanceof TLRPC.TL_message && m.messages.get(0).media instanceof TLRPC.TL_messageMediaPaidMedia) {
                            msg.messageOwner = m.messages.get(0);
                            updateMediaPrice(msg, price, done, true);
                        } else {
                            done.run();
                        }
                    } else {
                        done.run();
                    }
                }));
            } else {
                done.run();
            }
        }));
    }

    // ===== STAR REACTIONS =====

    public static final long REACTIONS_TIMEOUT = 5_000;
    public PendingPaidReactions currentPendingReactions;

    public static class MessageId {
        public long did;
        public int mid;
        private MessageId(long did, int mid) {
            this.did = did;
            this.mid = mid;
        }
        public static MessageId from(long did, int mid) {
            return new MessageId(did, mid);
        }
        public static MessageId from(MessageObject msg) {
            if (msg == null) return null;
            if (msg.messageOwner != null && (msg.messageOwner.isThreadMessage || msg.isForwardedChannelPost()) && msg.messageOwner.fwd_from != null) {
                return new MessageId(msg.getFromChatId(), msg.messageOwner.fwd_from.saved_from_msg_id);
            } else {
                return new MessageId(msg.getDialogId(), msg.getId());
            }
        }
        @Override
        public int hashCode() {
            return Objects.hash(did, mid);
        }

        @Override
        public boolean equals(@Nullable Object obj) {
            if (obj instanceof MessageId) {
                MessageId id = (MessageId) obj;
                return id.did == did && id.mid == mid;
            }
            return false;
        }
    }

    public long getPaidReactionsDialogId(MessageObject messageObject) {
        if (currentPendingReactions != null && currentPendingReactions.message.equals(MessageId.from(messageObject)) && currentPendingReactions.peer != null) {
            return currentPendingReactions.peer;
        }
        Long messageSettings = messageObject == null ? null : messageObject.getMyPaidReactionPeer();
        if (messageSettings != null) {
            return messageSettings;
        }
        final MessagesController messagesController = MessagesController.getInstance(currentAccount);
        Long peer = messagesController.getPaidReactionsDialogId();
        return peer != null ? peer : 0;
    }

    public long getPaidReactionsDialogId(MessageId id, TLGen_MessageReactions reactions) {
        if (currentPendingReactions != null && currentPendingReactions.message.equals(id) && currentPendingReactions.peer != null) {
            return currentPendingReactions.peer;
        }
        Long messageSettings = MessageObject.getMyPaidReactionPeer(reactions);
        if (messageSettings != null) {
            return messageSettings;
        }
        final MessagesController messagesController = MessagesController.getInstance(currentAccount);
        Long peer = messagesController.getPaidReactionsDialogId();
        return peer != null ? peer : 0;
    }

    public class PendingPaidReactions {

        public MessageId message;
        public MessageObject messageObject;
        public ChatActivity chatActivity;
        public Bulletin bulletin;
        public Bulletin.TwoLineAnimatedLottieLayout bulletinLayout;
        public Bulletin.UndoButton bulletinButton;
        public Bulletin.TimerView timerView;

        public boolean wasChosen;

        public long amount;
        public long lastTime;
        public boolean committed = false;
        public boolean cancelled = false;

        public long not_added;
        public boolean applied;
        public boolean shownBulletin;

        public Long peer = null;
        public long getPeerId() {
            if (peer != null) return peer;
            return getPaidReactionsDialogId(messageObject);
        }

        public boolean isAnonymous() {
            return getPeerId() == UserObject.ANONYMOUS;
        }

        public StarReactionsOverlay overlay;
        public void setOverlay(StarReactionsOverlay overlay) {
            this.overlay = overlay;
        }

        public String getToastTitle() {
            if (isAnonymous()) {
                return getString(R.string.StarsSentAnonymouslyTitle);
            } else if (getPeerId() != 0 && getPeerId() != UserConfig.getInstance(currentAccount).getClientUserId()) {
                return formatString(R.string.StarsSentTitleChannel, DialogObject.getShortName(getPeerId()));
            } else {
                return getString(R.string.StarsSentTitle);
            }
        }

        public PendingPaidReactions(
            MessageId message,
            MessageObject messageObject,
            ChatActivity chatActivity,
            long currentTime,
            boolean affect
        ) {
            this.message = message;
            this.messageObject = messageObject;
            this.chatActivity = chatActivity;

            final Context context = getContext(chatActivity);
            bulletinLayout = new Bulletin.TwoLineAnimatedLottieLayout(context, chatActivity.themeDelegate);
            bulletinLayout.setAnimation(R.raw.stars_topup);
            bulletinLayout.titleTextView.setText(getToastTitle());
            bulletinButton = new Bulletin.UndoButton(context, true, false, chatActivity.themeDelegate);
            bulletinButton.setText(LocaleController.getString(R.string.StarsSentUndo));
            bulletinButton.setUndoAction(this::cancel);
            timerView = new ThemedTimerView(context, chatActivity.themeDelegate);
            timerView.timeLeft = REACTIONS_TIMEOUT;
            ThemedTimerView.bindColor((ThemedTimerView) timerView, Theme.key_undo_cancelColor, chatActivity.themeDelegate);
            bulletinButton.addView(timerView, LayoutHelper.createFrame(20, 20, Gravity.RIGHT | Gravity.CENTER_VERTICAL, 0, 0, 12, 0));
            bulletinButton.undoTextView.setPadding(dp(12), dp(8), dp(20 + 10), dp(8));
            bulletinLayout.setButton(bulletinButton);
            bulletin = BulletinFactory.of(chatActivity).create(bulletinLayout, -1);
            bulletin.hideAfterBottomSheet = false;
            if (affect) {
                bulletin.show(true);
                shownBulletin = true;
            }
            bulletin.setOnHideListener(closeRunnable);

            this.amount = 0;
            this.lastTime = System.currentTimeMillis();

            wasChosen = messageObject.isPaidReactionChosen();
        }

        public void add(long amount, boolean affect) {
            if (committed || cancelled) {
                if (BuildVars.DEBUG_PRIVATE_VERSION) {
                    throw new RuntimeException("adding more amount to committed reactions");
                } else {
                    return;
                }
            }
            this.amount += amount;
            this.lastTime = System.currentTimeMillis();

            bulletinLayout.subtitleTextView.cancelAnimation();
            bulletinLayout.subtitleTextView.setText(AndroidUtilities.replaceTags(LocaleController.formatPluralString("StarsSentText", (int) this.amount)), true);

            if (shownBulletin) {
                timerView.timeLeft = REACTIONS_TIMEOUT;
                AndroidUtilities.cancelRunOnUIThread(closeRunnable);
                AndroidUtilities.runOnUIThread(closeRunnable, REACTIONS_TIMEOUT);
            }

            if (affect) {
                applied = true;
                messageObject.addPaidReactions((int) +amount, true, getPeerId());
                minus += amount;
                NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.didUpdateReactions, messageObject.getDialogId(), messageObject.getId(), messageObject.messageOwner.reactions);
                NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.starBalanceUpdated);
            } else {
                applied = false;
                if (messageObject.ensurePaidReactionsExist(true)) {
                    not_added--;
                }
                NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.didUpdateReactions, messageObject.getDialogId(), messageObject.getId(), messageObject.messageOwner.reactions);
                not_added += amount;
            }

            bulletinLayout.titleTextView.setText(getToastTitle());
        }

        public void apply() {
            if (!applied) {
                applied = true;
                messageObject.addPaidReactions((int) +not_added, true, getPeerId());
                minus += not_added;
                NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.starBalanceUpdated);
                not_added = 0;
                NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.didUpdateReactions, messageObject.getDialogId(), messageObject.getId(), messageObject.messageOwner.reactions);
            }
            if (!shownBulletin) {
                shownBulletin = true;

                timerView.timeLeft = REACTIONS_TIMEOUT;
                AndroidUtilities.cancelRunOnUIThread(closeRunnable);
                AndroidUtilities.runOnUIThread(closeRunnable, REACTIONS_TIMEOUT);

                bulletin.show(true);
                bulletin.setOnHideListener(closeRunnable);
            }

            bulletinLayout.titleTextView.setText(getToastTitle());
        }

        public final Runnable closeRunnable = this::close;
        public void close() {
            AndroidUtilities.cancelRunOnUIThread(closeRunnable);

            if (applied) {
                commit();
            } else {
                cancelled = true;
                messageObject.addPaidReactions((int) -amount, wasChosen, getPeerId());
                minus -= amount;
                NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.starBalanceUpdated);
            }
            bulletin.hide();
            if (overlay != null && overlay.isShowing(messageObject)) {
                overlay.hide();
            }

            if (currentPendingReactions == this) {
                currentPendingReactions = null;
            }
        }

        public final Runnable cancelRunnable = this::cancel;
        public void cancel() {
            AndroidUtilities.cancelRunOnUIThread(closeRunnable);

            cancelled = true;
            bulletin.hide();
            if (overlay != null) {
                overlay.hide();
            }

            messageObject.addPaidReactions((int) -amount, wasChosen, getPeerId());
            minus -= amount;
            NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.starBalanceUpdated);
            NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.didUpdateReactions, messageObject.getDialogId(), messageObject.getId(), messageObject.messageOwner.reactions);

            if (currentPendingReactions == this) {
                currentPendingReactions = null;
            }
        }

        public void commit() {
            if (committed || cancelled) {
                return;
            }

            final StarsController starsController = StarsController.getInstance(currentAccount);
            final MessagesController messagesController = MessagesController.getInstance(currentAccount);
            final ConnectionsManager connectionsManager = ConnectionsManager.getInstance(currentAccount);

            final long totalStars = amount;
            if (starsController.balanceAvailable() && starsController.getBalance(false) < totalStars) {
                cancelled = true;

                messageObject.addPaidReactions((int) -amount, wasChosen, getPeerId());
                minus = 0;
                NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.starBalanceUpdated);
                NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.didUpdateReactions, messageObject.getDialogId(), messageObject.getId(), messageObject.messageOwner.reactions);

                String name;
                if (message.did >= 0) {
                    TLGen_User user = chatActivity.getMessagesController().getUser(message.did);
                    name = UserObject.getForcedFirstName(user);
                } else {
                    TLGen_Chat chat = chatActivity.getMessagesController().getChat(-message.did);
                    name = chat == null ? "" : chat.title;
                }
                Context context = chatActivity.getContext();
                if (context == null) context = LaunchActivity.instance;
                if (context == null) context = ApplicationLoader.applicationContext;
                new StarsIntroActivity.StarsNeededSheet(context, chatActivity.getResourceProvider(), totalStars, StarsIntroActivity.StarsNeededSheet.TYPE_REACTIONS, name, () -> {
                    sendPaidReaction(messageObject, chatActivity, totalStars, true, true, peer);
                }, 0).show();

                return;
            }

            committed = true;

            final TLMethod_messages_sendPaidReaction req = new TLMethod_messages_sendPaidReaction();
            req.peer = messagesController.getInputPeer(message.did);
            req.msg_id = message.mid;
            req.random_id = Utilities.random.nextLong() & 0xFFFFFFFFL | ((long) connectionsManager.getCurrentTime() << 32L);
            req.count = (int) amount;
            req.flags |= 1;
            final long privacyDialogId = getPeerId();
            if (privacyDialogId == 0 || privacyDialogId == UserConfig.getInstance(currentAccount).getClientUserId()) {
                req.privacy = new TL_stars.paidReactionPrivacyDefault();
            } else if (privacyDialogId == UserObject.ANONYMOUS) {
                req.privacy = new TL_stars.paidReactionPrivacyAnonymous();
            } else {
                req.privacy = new TL_stars.paidReactionPrivacyPeer();
                req.privacy.peer = messagesController.getInputPeer(privacyDialogId);
            }

            invalidateBalance();

            connectionsManager.sendRequest(req, (response, error) -> AndroidUtilities.runOnUIThread(() -> b(totalStars, messagesController, response, error, this)));
        }

        public static void b(long totalStars, MessagesController messagesController, TLObject response, TLRPC.TL_error error, PendingPaidReactions pending) {
            pending.onCommitResult(response, messagesController, error, totalStars);
        }

        private void onCommitResult(TLObject response, MessagesController messagesController, TLRPC.TL_error error, long totalStars) {
            if (response != null) {
                Utilities.stageQueue.postRunnable(() -> {
                    messagesController.processUpdates((TLGen_Updates) response, false);
                });
            } else if (error != null) {
                messageObject.addPaidReactions((int) -amount, wasChosen, getPeerId());
                NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.didUpdateReactions, messageObject.getDialogId(), messageObject.getId(), messageObject.messageOwner.reactions);

                if ("BALANCE_TOO_LOW".equals(error.text)) {
                    String name;
                    if (message.did >= 0) {
                        TLGen_User user = chatActivity.getMessagesController().getUser(message.did);
                        name = UserObject.getForcedFirstName(user);
                    } else {
                        TLGen_Chat chat = chatActivity.getMessagesController().getChat(-message.did);
                        name = chat == null ? "" : chat.title;
                    }
                    Context context = chatActivity.getContext();
                    if (context == null) context = LaunchActivity.instance;
                    if (context == null) context = ApplicationLoader.applicationContext;
                    new StarsIntroActivity.StarsNeededSheet(context, chatActivity.getResourceProvider(), totalStars, StarsIntroActivity.StarsNeededSheet.TYPE_REACTIONS, name, () -> {
                        sendPaidReaction(messageObject, chatActivity, totalStars, true, true, peer);
                    }, 0).show();
                }

                invalidateTransactions(false);
                invalidateBalance();
            }
        }
    }

    public StarsController.PendingPaidReactions sendPaidReaction(MessageObject messageObject, ChatActivity chatActivity) {
        return sendPaidReaction(messageObject, chatActivity, +1, true, true, null);
    }

    public Context getContext(BaseFragment fragment) {
        if (fragment != null && fragment.getContext() != null)
            return fragment.getContext();
        if (LaunchActivity.instance != null && !LaunchActivity.instance.isFinishing())
            return LaunchActivity.instance;
        if (ApplicationLoader.applicationContext != null)
            return ApplicationLoader.applicationContext;
        return null;
    }

    public StarsController.PendingPaidReactions sendPaidReaction(
        MessageObject messageObject,
        ChatActivity chatActivity,
        long amount,
        boolean affect,
        boolean checkBalance,
        Long peer
    ) {
        final MessageId key = MessageId.from(messageObject);
        final StarsController s = StarsController.getInstance(currentAccount);
        final long totalStars = amount;
        final Context context = getContext(chatActivity);
        if (context == null) return null;
        if (checkBalance && s.balanceAvailable() && s.getBalance(false) <= 0) {
            final long dialogId = chatActivity.getDialogId();
            String name;
            if (dialogId >= 0) {
                TLGen_User user = chatActivity.getMessagesController().getUser(dialogId);
                name = UserObject.getForcedFirstName(user);
            } else {
                TLGen_Chat chat = chatActivity.getMessagesController().getChat(-dialogId);
                name = chat == null ? "" : chat.title;
            }
            if (context == null) return null;
            new StarsIntroActivity.StarsNeededSheet(context, chatActivity.getResourceProvider(), totalStars, StarsIntroActivity.StarsNeededSheet.TYPE_REACTIONS, name, () -> {
                sendPaidReaction(messageObject, chatActivity, totalStars, true, true, peer);
            }, 0).show();
            return null;
        }
        if (currentPendingReactions == null || !currentPendingReactions.message.equals(key)) {
            if (currentPendingReactions != null) {
                currentPendingReactions.close();
            }
            currentPendingReactions = new PendingPaidReactions(key, messageObject, chatActivity, ConnectionsManager.getInstance(currentAccount).getCurrentTime(), affect);
            currentPendingReactions.peer = peer;
        }
        if (currentPendingReactions.amount + amount > MessagesController.getInstance(currentAccount).config.starsPaidReactionAmountMax.get()) {
            currentPendingReactions.close();
            currentPendingReactions = new PendingPaidReactions(key, messageObject, chatActivity, ConnectionsManager.getInstance(currentAccount).getCurrentTime(), affect);
        }
        final long totalStars2 = currentPendingReactions.amount + amount;
        if (checkBalance && s.balanceAvailable() && s.getBalance(false) < totalStars2) {
            currentPendingReactions.cancel();
            final long dialogId = chatActivity.getDialogId();
            String name;
            if (dialogId >= 0) {
                TLGen_User user = chatActivity.getMessagesController().getUser(dialogId);
                name = UserObject.getForcedFirstName(user);
            } else {
                TLGen_Chat chat = chatActivity.getMessagesController().getChat(-dialogId);
                name = chat == null ? "" : chat.title;
            }
            new StarsIntroActivity.StarsNeededSheet(context, chatActivity.getResourceProvider(), totalStars2, StarsIntroActivity.StarsNeededSheet.TYPE_REACTIONS, name, () -> {
                sendPaidReaction(messageObject, chatActivity, totalStars2, true, true, peer);
            }, 0).show();
            return null;
        }
        currentPendingReactions.add(amount, (messageObject != null && !messageObject.doesPaidReactionExist()) || affect);
        currentPendingReactions.peer = peer;
        return currentPendingReactions;
    }

    public void undoPaidReaction() {
        if (currentPendingReactions != null) {
            currentPendingReactions.cancel();
        }
    }

    public void commitPaidReaction() {
        if (currentPendingReactions != null) {
            currentPendingReactions.close();
        }
    }

    public boolean hasPendingPaidReactions(MessageObject messageObject) {
        if (currentPendingReactions == null) return false;
        if (messageObject == null) return false;
        final MessageId key = MessageId.from(messageObject);
        if (currentPendingReactions.message.did != key.did || currentPendingReactions.message.mid != key.mid) return false;
        if (!currentPendingReactions.applied) return false;
        return true;
    }

    public long getPendingPaidReactions(MessageObject messageObject) {
        if (messageObject == null || messageObject.messageOwner == null) return 0;
        if ((messageObject.messageOwner.isThreadMessage || messageObject.isForwardedChannelPost()) && messageObject.messageOwner.fwd_from != null) {
            return getPendingPaidReactions(messageObject.getFromChatId(), messageObject.messageOwner.fwd_from.saved_from_msg_id);
        } else {
            return getPendingPaidReactions(messageObject.getDialogId(), messageObject.getId());
        }
    }

    public long getPendingPaidReactions(long dialogId, int messageId) {
        if (currentPendingReactions == null) return 0;
        if (currentPendingReactions.message.did != dialogId || currentPendingReactions.message.mid != messageId) return 0;
        if (!currentPendingReactions.applied) return 0;
        return currentPendingReactions.amount;
    }

    // ===== STAR GIFTS =====

    public boolean giftsLoading, giftsLoaded;
    private boolean giftsCacheLoaded;
    public int giftsHash;
    public long giftsRemoteTime;
    public final ArrayList<TL_stars.StarGift> gifts = new ArrayList<>();
    public final ArrayList<TL_stars.StarGift> sortedGifts = new ArrayList<>();
    public final ArrayList<TL_stars.StarGift> birthdaySortedGifts = new ArrayList<>();

    public void invalidateStarGifts() {
        giftsLoaded = false;
        giftsCacheLoaded = true;
        giftsRemoteTime = 0;
        loadStarGifts();
    }

    public static int y0(TL_stars.StarGift gift) {
        return gift.sold_out ? 1 : 0;
    }

    public static int e0(TL_stars.StarGift gift) {
        return gift.birthday ? -1 : 0;
    }

    public static int A(TL_stars.StarGift gift) {
        return gift.sold_out ? 1 : 0;
    }

    public static int j0(TL_stars.StarGift gift) {
        return gift.sold_out ? 1 : 0;
    }

    public static int S0(TL_stars.StarGift gift) {
        return gift.birthday ? -1 : 0;
    }

    public static int v(TL_stars.StarGift gift) {
        return gift.sold_out ? 1 : 0;
    }

    public void loadStarGifts() {
        if (giftsLoading || giftsLoaded && (System.currentTimeMillis() - giftsRemoteTime) < 1000 * 60) return;
        giftsLoading = true;

        if (!giftsCacheLoaded) {
            getStarGiftsCached((giftsCached, hash, time, users, chats) -> {
                MessagesController.getInstance(currentAccount).putUsers(users, true);
                MessagesController.getInstance(currentAccount).putChats(chats, true);

                giftsCacheLoaded = true;
                gifts.clear();
                gifts.addAll(giftsCached);
                birthdaySortedGifts.clear();
                birthdaySortedGifts.addAll(gifts);
                Collections.sort(birthdaySortedGifts, Comparator.comparingInt(StarsController::y0).thenComparingInt(StarsController::e0));
                sortedGifts.clear();
                sortedGifts.addAll(gifts);
                Collections.sort(sortedGifts, Comparator.comparingInt(StarsController::A));
                giftsHash = hash;
                giftsRemoteTime = time;
                giftsLoading = false;
                NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.starGiftsLoaded);

                loadStarGifts();
            });
        } else {
            getStarGiftsRemote(giftsHash, giftsRemote -> {
                giftsLoading = false;
                giftsLoaded = true;
                if (giftsRemote instanceof TLGen_payments_StarGifts_starGifts) {
                    final TLGen_payments_StarGifts_starGifts res = (TLGen_payments_StarGifts_starGifts) giftsRemote;
                    MessagesController.getInstance(currentAccount).putUsers(res.users, false);
                    MessagesController.getInstance(currentAccount).putChats(res.chats, false);
                    MessagesStorage.getInstance(currentAccount).putUsersAndChats(res.users, res.chats, true, true);
                    gifts.clear();
                    gifts.addAll(res.gifts);
                    birthdaySortedGifts.clear();
                    birthdaySortedGifts.addAll(gifts);
                    Collections.sort(birthdaySortedGifts, Comparator.comparingInt(StarsController::j0).thenComparingInt(StarsController::S0));
                    sortedGifts.clear();
                    sortedGifts.addAll(gifts);
                    Collections.sort(sortedGifts, Comparator.comparingInt(StarsController::v));
                    giftsHash = res.hash;
                    giftsRemoteTime = System.currentTimeMillis();
                    NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.starGiftsLoaded);
                    saveStarGiftsCached(res.gifts, giftsHash, giftsRemoteTime);
                } else if (giftsRemote instanceof TLGen_payments_StarGifts_starGiftsNotModified) {
                    saveStarGiftsCached(gifts, giftsHash, giftsRemoteTime = System.currentTimeMillis());
                }
            });
        }
    }

    public void makeStarGiftSoldOut(TL_stars.StarGift starGift) {
        if (starGift == null || !giftsLoaded) return;
        starGift.availability_remains = 0;
        saveStarGiftsCached(gifts, giftsHash, giftsRemoteTime);
        NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.starGiftSoldOut, starGift);
    }

    private void getStarGiftsCached(Utilities.Callback5<ArrayList<TL_stars.StarGift>, Integer, Long, ArrayList<TLGen_User>, ArrayList<TLGen_Chat>> whenDone) {
        if (whenDone == null) return;
        final ArrayList<TLGen_User> users = new ArrayList<>();
        final ArrayList<TLGen_Chat> chats = new ArrayList<>();
        final ArrayList<TL_stars.StarGift> result = new ArrayList<>();
        final MessagesStorage storage = MessagesStorage.getInstance(currentAccount);
        storage.getStorageQueue().postRunnable(() -> I0(storage, result, chats, users, whenDone));
    }
    private void saveStarGiftsCached(ArrayList<TL_stars.StarGift> gifts, int hash, long time) {
        final MessagesStorage storage = MessagesStorage.getInstance(currentAccount);
        storage.getStorageQueue().postRunnable(() -> {
            final SQLiteDatabase db = storage.getDatabase();
            SQLitePreparedStatement state = null;
            try {
                db.executeFast("DELETE FROM star_gifts2").stepThis().dispose();
                if (gifts != null) {
                    state = db.executeFast("REPLACE INTO star_gifts2 VALUES(?, ?, ?, ?, ?)");
                    for (int i = 0; i < gifts.size(); ++i) {
                        final TL_stars.StarGift gift = gifts.get(i);
                        state.requery();
                        state.bindLong(1, gift.id);
                        NativeByteBuffer data = new NativeByteBuffer(gift.getObjectSize());
                        gift.serializeToStream(data);
                        state.bindByteBuffer(2, data);
                        state.bindLong(3, hash);
                        state.bindLong(4, time);
                        state.bindInteger(5, i);
                        state.step();
                        data.reuse();
                    }
                }
            } catch (Exception e) {
                FileLog.e(e);
            } finally {
                if (state != null) {
                    state.dispose();
                }
            }
        });
    }
    private void getStarGiftsRemote(int hash, Utilities.Callback<TLGen_payments_StarGifts> whenDone) {
        if (whenDone == null) return;
        TLMethod_payments_getStarGifts req = new TLMethod_payments_getStarGifts();
        req.hash = hash;
        ConnectionsManager.getInstance(currentAccount).sendRequest(req, (res, err) -> AndroidUtilities.runOnUIThread(() -> {
           if (res instanceof TLGen_payments_StarGifts) {
               whenDone.run((TLGen_payments_StarGifts) res);
           } else {
               whenDone.run(null);
           }
        }));
    }

    @Nullable
    public TL_stars.StarGift getStarGift(long gift_id) {
        loadStarGifts();
        for (int i = 0; i < gifts.size(); ++i) {
            final TL_stars.StarGift gift = gifts.get(i);
            if (gift.id == gift_id)
                return gift;
        }
        return null;
    }

    public Runnable getStarGift(long gift_id, Utilities.Callback<TL_stars.StarGift> whenDone) {
//        final AlertDialog progressDialog = new AlertDialog(ApplicationLoader.applicationContext, AlertDialog.ALERT_TYPE_SPINNER);
//        progressDialog.showDelayed(500);

        final boolean[] done = new boolean[] { false };
        NotificationCenter.NotificationCenterDelegate[] observer = new NotificationCenter.NotificationCenterDelegate[1];
        observer[0] = (id, account, args) -> {
            if (done[0]) return;
            if (id == NotificationCenter.starGiftsLoaded) {
                TL_stars.StarGift gift = getStarGift(gift_id);
                if (gift != null) {
//                    progressDialog.dismissUnless(500);
                    done[0] = true;
                    NotificationCenter.getInstance(currentAccount).removeObserver(observer[0], NotificationCenter.starGiftsLoaded);
                    whenDone.run(gift);
                }
            }
        };
        NotificationCenter.getInstance(currentAccount).addObserver(observer[0], NotificationCenter.starGiftsLoaded);
        TL_stars.StarGift gift = getStarGift(gift_id);
        if (gift != null) {
            done[0] = true;
//            progressDialog.dismissUnless(500);
            NotificationCenter.getInstance(currentAccount).removeObserver(observer[0], NotificationCenter.starGiftsLoaded);
            whenDone.run(gift);
        }
        return () -> {
            done[0] = true;
//            progressDialog.dismissUnless(500);
            NotificationCenter.getInstance(currentAccount).removeObserver(observer[0], NotificationCenter.starGiftsLoaded);
        };
    }

    public void buyPremiumGift(long dialogId, Object option, TLRPC.TL_textWithEntities text, Utilities.Callback2<Boolean, String> whenDone) {
        final Context context = LaunchActivity.instance != null ? LaunchActivity.instance : ApplicationLoader.applicationContext;
        final Theme.ResourcesProvider resourcesProvider = getResourceProvider();

        if (!(option instanceof TLRPC.TL_premiumGiftOption || option instanceof TLGen_PremiumGiftCodeOption) || context == null) {
            return;
        }

        if (!balanceAvailable()) {
            getBalance(() -> {
                if (!balanceAvailable()) {
                    bulletinError("NO_BALANCE");
                    if (whenDone != null) {
                        whenDone.run(false, null);
                    }
                    return;
                }
                buyPremiumGift(dialogId, option, text, whenDone);
            });
            return;
        }

        final int months;

        if (option instanceof TLRPC.TL_premiumGiftOption) {
            final TLRPC.TL_premiumGiftOption o = (TLRPC.TL_premiumGiftOption) option;
            months = o.months;
        } else if (option instanceof TLGen_PremiumGiftCodeOption) {
            final TLGen_PremiumGiftCodeOption o = (TLGen_PremiumGiftCodeOption) option;
            months = o.months;
        } else return;

        final String name = DialogObject.getName(currentAccount, dialogId);

        final TLGen_InputInvoice_inputInvoicePremiumGiftStars inputInvoice = new TLGen_InputInvoice_inputInvoicePremiumGiftStars();
        inputInvoice.user_id = MessagesController.getInstance(currentAccount).getInputUser(dialogId);
        inputInvoice.months = months;
        if (text != null && !TextUtils.isEmpty(text.text)) {
            inputInvoice.flags |= 1;
            inputInvoice.message = text;
        }

        final TLMethod_payments_getPaymentForm req = new TLMethod_payments_getPaymentForm();
        final JSONObject themeParams = BotWebViewSheet.makeThemeParams(resourcesProvider);
        if (themeParams != null) {
            req.theme_params = new TLGen_DataJSON();
            req.theme_params.data = themeParams.toString();
            req.flags |= 1;
        }
        req.invoice = inputInvoice;

        final int reqId = ConnectionsManager.getInstance(currentAccount).sendRequest(req, (res, err) -> AndroidUtilities.runOnUIThread(() -> {
            if (!(res instanceof TLGen_payments_PaymentForm_paymentFormStars)) {
                bulletinError(err, "NO_PAYMENT_FORM");
                whenDone.run(false, null);
                return;
            }

            final TLGen_payments_PaymentForm_paymentFormStars form = (TLGen_payments_PaymentForm_paymentFormStars) res;
            TLMethod_payments_sendStarsForm req2 = new TLMethod_payments_sendStarsForm();
            req2.form_id = form.form_id;
            req2.invoice = inputInvoice;
            long _stars = 0;
            for (TLGen_LabeledPrice price : form.invoice.prices) {
                _stars += price.amount;
            }
            final long stars = _stars;
            ConnectionsManager.getInstance(currentAccount).sendRequest(req2, (res2, err2) -> AndroidUtilities.runOnUIThread(() -> {
                final BaseFragment fragment = LaunchActivity.getLastFragment();
                BulletinFactory b = fragment != null && fragment.visibleDialog == null ? BulletinFactory.of(fragment) : BulletinFactory.global();

                if (!(res2 instanceof TLGen_payments_PaymentResult_paymentResult)) {
                    if (err2 != null && "BALANCE_TOO_LOW".equals(err2.text)) {
                        if (!MessagesController.getInstance(currentAccount).starsPurchaseAvailable()) {
                            if (whenDone != null) {
                                whenDone.run(false, null);
                            }
                            showNoSupportDialog(context, resourcesProvider);
                            return;
                        }
                        final boolean[] purchased = new boolean[] { false };
                        StarsIntroActivity.StarsNeededSheet sheet = new StarsIntroActivity.StarsNeededSheet(context, resourcesProvider, stars, StarsIntroActivity.StarsNeededSheet.TYPE_STAR_GIFT_BUY, name, () -> {
                            purchased[0] = true;
                            buyPremiumGift(dialogId, option, text, whenDone);
                        }, 0);
                        sheet.setOnDismissListener(d -> {
                            if (whenDone != null && !purchased[0]) {
                                whenDone.run(false, null);
                            }
                        });
                        sheet.show();
                    } else if (err2 != null && "STARGIFT_USAGE_LIMITED".equals(err2.text)) {
                        if (whenDone != null) {
                            whenDone.run(false, "STARGIFT_USAGE_LIMITED");
                        }
                    } else {
                        if (whenDone != null) {
                            whenDone.run(false, null);
                        }
                        b.createSimpleBulletin(R.raw.error, formatString(R.string.UnknownErrorCode, err2 != null ? err2.text : "FAILED_SEND_STARS")).show();
                    }
                    return;
                }

                final TLGen_payments_PaymentResult_paymentResult result = (TLGen_payments_PaymentResult_paymentResult) res2;
                Utilities.stageQueue.postRunnable(() -> {
                    MessagesController.getInstance(currentAccount).processUpdates(result.updates, false);
                });

                invalidateTransactions(true);

                if (whenDone != null) {
                    whenDone.run(true, null);
                }

                if (BirthdayController.getInstance(currentAccount).contains(dialogId)) {
                    MessagesController.getInstance(currentAccount).getMainSettings().edit().putBoolean(Calendar.getInstance().get(Calendar.YEAR) + "bdayhint_" + dialogId, false).apply();
                }

                if (dialogId < 0) {
//                    TLGen_ChatFull chatFull = MessagesController.getInstance(currentAccount).getChatFull(-dialogId);
//                    if (chatFull != null) {
//                        chatFull.stargifts_count++;
//                        chatFull.flags2 |= 262144;
//                        MessagesController.getInstance(currentAccount).putChatFull(chatFull);
//                    }
//                    if (fragment instanceof ProfileActivity && ((ProfileActivity) fragment).getDialogId() == dialogId) {
//                        if (((ProfileActivity) fragment).sharedMediaLayout != null) {
//                            ((ProfileActivity) fragment).sharedMediaLayout.updateTabs(true);
//                            ((ProfileActivity) fragment).sharedMediaLayout.scrollToPage(SharedMediaLayout.TAB_GIFTS);
//                            ((ProfileActivity) fragment).scrollToSharedMedia();
//                        }
//                        BulletinFactory.of(fragment).createEmojiBulletin(gift.sticker, getString(R.string.StarsGiftCompleted), AndroidUtilities.replaceTags(formatPluralString("StarsGiftCompletedChannelText", (int) stars, name))).show(false);
//                    } else {
//                        final Bundle args = new Bundle();
//                        args.putLong("chat_id", -dialogId);
//                        args.putBoolean("open_gifts", true);
//                        final ProfileActivity profileActivity = new ProfileActivity(args);
//                        profileActivity.whenFullyVisible(() -> {
//                            AndroidUtilities.runOnUIThread(() -> {
//                                if (profileActivity.sharedMediaLayout != null) {
//                                    profileActivity.sharedMediaLayout.scrollToPage(SharedMediaLayout.TAB_GIFTS);
//                                    profileActivity.scrollToSharedMedia();
//                                }
//                            }, 200);
//                            BulletinFactory.of(profileActivity).createEmojiBulletin(gift.sticker, getString(R.string.StarsGiftCompleted), AndroidUtilities.replaceTags(formatPluralString("StarsGiftCompletedChannelText", (int) stars, name))).show(false);
//                        });
//                        fragment.presentFragment(profileActivity);
//                    }
                } else {
//                    if (fragment instanceof ChatActivity && ((ChatActivity) fragment).getDialogId() == dialogId) {
//                        BulletinFactory.of(fragment).createEmojiBulletin(gift.sticker, getString(R.string.StarsGiftCompleted), AndroidUtilities.replaceTags(formatPluralString("StarsGiftCompletedText", (int) stars/*, UserObject.getForcedFirstName(user)*/))).show(true);
//                    } else {
//                        final ChatActivity chatActivity = ChatActivity.of(dialogId);
//                        chatActivity.whenFullyVisible(() -> {
//                            BulletinFactory.of(chatActivity).createEmojiBulletin(gift.sticker, getString(R.string.StarsGiftCompleted), AndroidUtilities.replaceTags(formatPluralString("StarsGiftCompletedText", (int) stars/*, UserObject.getForcedFirstName(user)*/))).show(true);
//                        });
//                        fragment.presentFragment(chatActivity);
//                    }
                }

                MessagesController.getInstance(currentAccount).getMainSettings().edit()
                    .putBoolean("show_gift_for_" + dialogId, true)
                    .putBoolean(Calendar.getInstance().get(Calendar.YEAR) + "show_gift_for_" + dialogId, true)
                    .apply();
                if (LaunchActivity.instance != null && LaunchActivity.instance.getFireworksOverlay() != null) {
                    LaunchActivity.instance.getFireworksOverlay().start(true);
                }
            }));
        }));
    }

    public static void f0(ChatActivity chatActivity, TL_stars.StarGift gift, SpannableStringBuilder subtitle, long stars) {
        BulletinFactory.of(chatActivity).createEmojiBulletin(gift.sticker, getString(R.string.StarsGiftCompleted),
                subtitle != null ? subtitle : AndroidUtilities.replaceTags(formatPluralString("StarsGiftCompletedText", (int) stars))).show(true);
    }

    public void buyStarGift(TL_stars.StarGift gift, boolean anonymous, boolean upgraded, long dialogId, TLRPC.TL_textWithEntities text, Utilities.Callback2<Boolean, String> whenDone) {
        final Context context = LaunchActivity.instance != null ? LaunchActivity.instance : ApplicationLoader.applicationContext;
        final Theme.ResourcesProvider resourcesProvider = getResourceProvider();

        if (gift == null || context == null) {
            return;
        }

        if (!balanceAvailable()) {
            getBalance(() -> {
                if (!balanceAvailable()) {
                    bulletinError("NO_BALANCE");
                    if (whenDone != null) {
                        whenDone.run(false, null);
                    }
                    return;
                }
                buyStarGift(gift, anonymous, upgraded, dialogId, text, whenDone);
            });
            return;
        }

        final String name = DialogObject.getName(currentAccount, dialogId);

        final TLGen_InputInvoice_inputInvoiceStarGift inputInvoice = new TLGen_InputInvoice_inputInvoiceStarGift();
        inputInvoice.hide_name = anonymous;
        inputInvoice.peer = MessagesController.getInstance(currentAccount).getInputPeer(dialogId);
        inputInvoice.gift_id = gift.id;
        inputInvoice.include_upgrade = upgraded;
        if (text != null && !TextUtils.isEmpty(text.text)) {
            inputInvoice.flags |= 2;
            inputInvoice.message = text;
        }

        final TLMethod_payments_getPaymentForm req = new TLMethod_payments_getPaymentForm();
        final JSONObject themeParams = BotWebViewSheet.makeThemeParams(resourcesProvider);
        if (themeParams != null) {
            req.theme_params = new TLGen_DataJSON();
            req.theme_params.data = themeParams.toString();
            req.flags |= 1;
        }
        req.invoice = inputInvoice;

        final int reqId = ConnectionsManager.getInstance(currentAccount).sendRequest(req, (res, err) -> AndroidUtilities.runOnUIThread(() -> {
            if (!(res instanceof TLGen_payments_PaymentForm_paymentFormStarGift)) {
                bulletinError(err, "NO_PAYMENT_FORM");
                whenDone.run(false, null);
                return;
            }

            final TLGen_payments_PaymentForm_paymentFormStarGift form = (TLGen_payments_PaymentForm_paymentFormStarGift) res;
            TLMethod_payments_sendStarsForm req2 = new TLMethod_payments_sendStarsForm();
            req2.form_id = form.form_id;
            req2.invoice = inputInvoice;
            long _stars = 0;
            for (TLGen_LabeledPrice price : form.invoice.prices) {
                _stars += price.amount;
            }
            final long stars = _stars;
            ConnectionsManager.getInstance(currentAccount).sendRequest(req2, (res2, err2) -> AndroidUtilities.runOnUIThread(() -> {
                final BaseFragment fragment = LaunchActivity.getLastFragment();
                BulletinFactory b = fragment != null && fragment.visibleDialog == null ? BulletinFactory.of(fragment) : BulletinFactory.global();

                if (!(res2 instanceof TLGen_payments_PaymentResult_paymentResult)) {
                    if (err2 != null && "BALANCE_TOO_LOW".equals(err2.text)) {
                        if (!MessagesController.getInstance(currentAccount).starsPurchaseAvailable()) {
                            if (whenDone != null) {
                                whenDone.run(false, null);
                            }
                            showNoSupportDialog(context, resourcesProvider);
                            return;
                        }
                        final boolean[] purchased = new boolean[] { false };
                        StarsIntroActivity.StarsNeededSheet sheet = new StarsIntroActivity.StarsNeededSheet(context, resourcesProvider, stars, StarsIntroActivity.StarsNeededSheet.TYPE_STAR_GIFT_BUY, name, () -> {
                            purchased[0] = true;
                            buyStarGift(gift, anonymous, upgraded, dialogId, text, whenDone);
                        }, 0);
                        sheet.setOnDismissListener(d -> {
                            if (whenDone != null && !purchased[0]) {
                                whenDone.run(false, null);
                            }
                        });
                        sheet.show();
                    } else if (err2 != null && "STARGIFT_USAGE_LIMITED".equals(err2.text)) {
                        if (whenDone != null) {
                            whenDone.run(false, "STARGIFT_USAGE_LIMITED");
                        }
                    } else if (err2 != null && "STARGIFT_USER_USAGE_LIMITED".equals(err2.text)) {
                        if (whenDone != null) {
                            whenDone.run(false, "STARGIFT_USER_USAGE_LIMITED");
                        }
                    } else {
                        if (whenDone != null) {
                            whenDone.run(false, null);
                        }
                        b.createSimpleBulletin(R.raw.error, formatString(R.string.UnknownErrorCode, err2 != null ? err2.text : "FAILED_SEND_STARS")).show();
                    }
                    return;
                }

                final TLGen_payments_PaymentResult_paymentResult result = (TLGen_payments_PaymentResult_paymentResult) res2;
                Utilities.stageQueue.postRunnable(() -> {
                    MessagesController.getInstance(currentAccount).processUpdates(result.updates, false);
                });

                invalidateStarGifts();
                invalidateProfileGifts(dialogId);
                invalidateTransactions(true);

                if (whenDone != null) {
                    whenDone.run(true, null);
                }

                if (BirthdayController.getInstance(currentAccount).contains(dialogId)) {
                    MessagesController.getInstance(currentAccount).getMainSettings().edit().putBoolean(Calendar.getInstance().get(Calendar.YEAR) + "bdayhint_" + dialogId, false).apply();
                }

                SpannableStringBuilder _overrideToastSubtitle = null;
                if (gift != null && gift.limited_per_user) {
                    gift.per_user_remains--;
                    _overrideToastSubtitle = AndroidUtilities.replaceTags(formatPluralStringComma("Gift2SentRemainsLimit", Math.max(0, gift.per_user_remains)));
                }
                final SpannableStringBuilder overrideToastSubtitle = _overrideToastSubtitle;

                if (dialogId < 0) {
                    TLGen_ChatFull chatFull = MessagesController.getInstance(currentAccount).getChatFull(-dialogId);
                    if (chatFull != null) {
                        chatFull.stargifts_count++;
                        chatFull.flags2 |= 262144;
                        MessagesController.getInstance(currentAccount).putChatFull(chatFull);
                    }
                    if (fragment instanceof ProfileActivity && ((ProfileActivity) fragment).getDialogId() == dialogId) {
                        if (((ProfileActivity) fragment).sharedMediaLayout != null) {
                            ((ProfileActivity) fragment).sharedMediaLayout.updateTabs(true);
                            ((ProfileActivity) fragment).sharedMediaLayout.scrollToPage(SharedMediaLayout.TAB_GIFTS);
                            ((ProfileActivity) fragment).scrollToSharedMedia();
                        }
                        BulletinFactory.of(fragment).createEmojiBulletin(gift.sticker, getString(R.string.StarsGiftCompleted), overrideToastSubtitle != null ? overrideToastSubtitle : AndroidUtilities.replaceTags(formatPluralString("StarsGiftCompletedChannelText", (int) stars, name))).show(false);
                    } else {
                        final Bundle args = new Bundle();
                        args.putLong("chat_id", -dialogId);
                        args.putBoolean("open_gifts", true);
                        final ProfileActivity profileActivity = new ProfileActivity(args);
                        profileActivity.whenFullyVisible(() -> {
                            AndroidUtilities.runOnUIThread(() -> {
                                if (profileActivity.sharedMediaLayout != null) {
                                    profileActivity.sharedMediaLayout.scrollToPage(SharedMediaLayout.TAB_GIFTS);
                                    profileActivity.scrollToSharedMedia();
                                }
                            }, 200);
                            BulletinFactory.of(profileActivity).createEmojiBulletin(gift.sticker, getString(R.string.StarsGiftCompleted), overrideToastSubtitle != null ? overrideToastSubtitle : AndroidUtilities.replaceTags(formatPluralString("StarsGiftCompletedChannelText", (int) stars, name))).show(false);
                        });
                        fragment.presentFragment(profileActivity);
                    }
                } else {
                    if (fragment instanceof ChatActivity && ((ChatActivity) fragment).getDialogId() == dialogId) {
                        f0((ChatActivity) fragment, gift, overrideToastSubtitle, stars);
                    } else {
                        NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.closeProfileActivity, dialogId, false);
                        NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.closeChatActivity, dialogId, false);
                        final ChatActivity chatActivity = ChatActivity.of(dialogId);
                        chatActivity.whenFullyVisible(() -> f0(chatActivity, gift, overrideToastSubtitle, stars));
                        fragment.presentFragment(chatActivity);
                    }
                }

                MessagesController.getInstance(currentAccount).getMainSettings().edit()
                    .putBoolean("show_gift_for_" + dialogId, true)
                    .putBoolean(Calendar.getInstance().get(Calendar.YEAR) + "show_gift_for_" + dialogId, true)
                    .apply();
                if (LaunchActivity.instance != null && LaunchActivity.instance.getFireworksOverlay() != null) {
                    LaunchActivity.instance.getFireworksOverlay().start(true);
                }
            }));
        }));
    }

    @Deprecated
    public void getResellingGiftForm(TL_stars.StarGift gift, long dialogId, Utilities.Callback<TLGen_payments_PaymentForm_paymentFormStarGift> whenDone) {
        getResellingGiftForm(gift, dialogId, null, true, whenDone);
    }

    public void getResellingGiftForm(TL_stars.StarGift gift, long dialogId, TLRPC.TL_textWithEntities message, boolean hideMyName, Utilities.Callback<TLGen_payments_PaymentForm_paymentFormStarGift> whenDone) {
        final Context context = LaunchActivity.instance != null ? LaunchActivity.instance : ApplicationLoader.applicationContext;
        final Theme.ResourcesProvider resourcesProvider = getResourceProvider();

        if (gift == null || context == null) {
            return;
        }

        if (!balanceAvailable()) {
            getBalance(() -> {
                if (!balanceAvailable()) {
                    bulletinError("NO_BALANCE");
                    if (whenDone != null) {
                        whenDone.run(null);
                    }
                    return;
                }
                // with the same message and name choice: the short overload would drop them
                getResellingGiftForm(gift, dialogId, message, hideMyName, whenDone);
            });
            return;
        }

        final TLGen_InputInvoice_inputInvoiceStarGiftResale inputInvoice = new TLGen_InputInvoice_inputInvoiceStarGiftResale();
        inputInvoice.slug = gift.slug;
        inputInvoice.to_id = MessagesController.getInstance(currentAccount).getInputPeer(dialogId);
        inputInvoice.ton = ton;
        inputInvoice.message = message;
        inputInvoice.show_name = !hideMyName;

        final TLMethod_payments_getPaymentForm req = new TLMethod_payments_getPaymentForm();
        final JSONObject themeParams = BotWebViewSheet.makeThemeParams(resourcesProvider);
        if (themeParams != null) {
            req.theme_params = new TLGen_DataJSON();
            req.theme_params.data = themeParams.toString();
            req.flags |= 1;
        }
        req.invoice = inputInvoice;

        final int reqId = ConnectionsManager.getInstance(currentAccount).sendRequest(req, (res, err) -> AndroidUtilities.runOnUIThread(() -> {
            if (!(res instanceof TLGen_payments_PaymentForm_paymentFormStarGift)) {
                bulletinError(err, "NO_PAYMENT_FORM");
                whenDone.run(null);
            } else {
                whenDone.run((TLGen_payments_PaymentForm_paymentFormStarGift) res);
            }
        }));
    }

    public static long getFormStarsPrice(TLGen_payments_PaymentForm form) {
        long stars = 0;
        if (form != null) {
            for (TLGen_LabeledPrice price : form.invoice.prices) {
                stars += price.amount;
            }
        }
        return stars;
    }

    @Deprecated
    public void buyResellingGift(TLGen_payments_PaymentForm_paymentFormStarGift form, TL_stars.StarGift gift, long dialogId, Utilities.Callback2<Boolean, String> whenDone) {
        buyResellingGift(form, gift, dialogId, null, true, whenDone);
    }

    public void buyResellingGift(TLGen_payments_PaymentForm_paymentFormStarGift form, TL_stars.StarGift gift, long dialogId, TLRPC.TL_textWithEntities message, boolean hideMyName, Utilities.Callback2<Boolean, String> whenDone) {
        final Context context = LaunchActivity.instance != null ? LaunchActivity.instance : ApplicationLoader.applicationContext;
        final Theme.ResourcesProvider resourcesProvider = getResourceProvider();

        if (gift == null || context == null) {
            return;
        }

        if (!balanceAvailable()) {
            getBalance(() -> {
                if (!balanceAvailable()) {
                    bulletinError("NO_BALANCE");
                    if (whenDone != null) {
                        whenDone.run(false, null);
                    }
                    return;
                }
                buyResellingGift(form, gift, dialogId, message, hideMyName, whenDone);
            });
            return;
        }

        final String name = DialogObject.getName(currentAccount, dialogId);

        final TLGen_InputInvoice_inputInvoiceStarGiftResale inputInvoice = new TLGen_InputInvoice_inputInvoiceStarGiftResale();
        inputInvoice.slug = gift.slug;
        inputInvoice.to_id = MessagesController.getInstance(currentAccount).getInputPeer(dialogId);
        inputInvoice.ton = ton;
        inputInvoice.message = message;
        inputInvoice.show_name = !hideMyName;

        final TLMethod_payments_getPaymentForm req = new TLMethod_payments_getPaymentForm();
        final JSONObject themeParams = BotWebViewSheet.makeThemeParams(resourcesProvider);
        if (themeParams != null) {
            req.theme_params = new TLGen_DataJSON();
            req.theme_params.data = themeParams.toString();
            req.flags |= 1;
        }
        req.invoice = inputInvoice;

        TLMethod_payments_sendStarsForm req2 = new TLMethod_payments_sendStarsForm();
        req2.form_id = form.form_id;
        req2.invoice = inputInvoice;
        long _stars = 0;
        for (TLGen_LabeledPrice price : form.invoice.prices) {
            _stars += price.amount;
        }
        final long stars = _stars;
        ConnectionsManager.getInstance(currentAccount).sendRequest(req2, (res2, err2) -> AndroidUtilities.runOnUIThread(() -> {
            final BaseFragment fragment = LaunchActivity.getLastFragment();
            BulletinFactory b = fragment != null && fragment.visibleDialog == null ? BulletinFactory.of(fragment) : BulletinFactory.global();

            if (!(res2 instanceof TLGen_payments_PaymentResult_paymentResult)) {
                if (err2 != null && "BALANCE_TOO_LOW".equals(err2.text)) {
                    if (!MessagesController.getInstance(currentAccount).starsPurchaseAvailable()) {
                        if (whenDone != null) {
                            whenDone.run(false, null);
                        }
                        showNoSupportDialog(context, resourcesProvider);
                        return;
                    }
                    final boolean[] purchased = new boolean[] { false };
                    StarsIntroActivity.StarsNeededSheet sheet = new StarsIntroActivity.StarsNeededSheet(context, resourcesProvider, stars, StarsIntroActivity.StarsNeededSheet.TYPE_STAR_GIFT_BUY, name, () -> {
                        purchased[0] = true;
                        // after the top-up, with the same message and name choice
                        buyResellingGift(form, gift, dialogId, message, hideMyName, whenDone);
                    }, 0);
                    sheet.setOnDismissListener(d -> {
                        if (whenDone != null && !purchased[0]) {
                            whenDone.run(false, null);
                        }
                    });
                    sheet.show();
                } else if (err2 != null && "STARGIFT_USAGE_LIMITED".equals(err2.text)) {
                    if (whenDone != null) {
                        whenDone.run(false, "STARGIFT_USAGE_LIMITED");
                    }
                } else {
                    if (whenDone != null) {
                        whenDone.run(false, null);
                    }
                    b.createSimpleBulletin(R.raw.error, formatString(R.string.UnknownErrorCode, err2 != null ? err2.text : "FAILED_SEND_STARS")).show();
                }
                return;
            }

            final TLGen_payments_PaymentResult_paymentResult result = (TLGen_payments_PaymentResult_paymentResult) res2;
            Utilities.stageQueue.postRunnable(() -> {
                MessagesController.getInstance(currentAccount).processUpdates(result.updates, false);
            });

            invalidateStarGifts();
            invalidateProfileGifts(dialogId);
            invalidateTransactions(true);

            if (whenDone != null) {
                whenDone.run(true, null);
            }

            if (BirthdayController.getInstance(currentAccount).contains(dialogId)) {
                MessagesController.getInstance(currentAccount).getMainSettings().edit().putBoolean(Calendar.getInstance().get(Calendar.YEAR) + "bdayhint_" + dialogId, false).apply();
            }

            MessagesController.getInstance(currentAccount).getMainSettings().edit()
                .putBoolean("show_gift_for_" + dialogId, true)
                .putBoolean(Calendar.getInstance().get(Calendar.YEAR) + "show_gift_for_" + dialogId, true)
                .apply();
            if (LaunchActivity.instance != null && LaunchActivity.instance.getFireworksOverlay() != null) {
                LaunchActivity.instance.getFireworksOverlay().start(true);
            }
        }));
    }

    public final LongSparseArray<GiftsCollections> giftCollections = new LongSparseArray<>();
    public final LongSparseArray<GiftsList> giftLists = new LongSparseArray<>();
    public GiftsList getProfileGiftsList(long dialogId) {
        return getProfileGiftsList(dialogId, true);
    }
    public GiftsList getProfileGiftsList(long dialogId, boolean create) {
        GiftsList list = giftLists.get(dialogId);
        if (list == null && create) {
            giftLists.put(dialogId, list = new GiftsList(currentAccount, dialogId));
        }
        return list;
    }
    public GiftsCollections getProfileGiftCollectionsList(long dialogId, boolean create) {
        GiftsCollections list = giftCollections.get(dialogId);
        if (list == null && create) {
            giftCollections.put(dialogId, list = new GiftsCollections(currentAccount, dialogId));
        }
        return list;
    }

    public void invalidateProfileGifts(long dialogId) {
        GiftsList list = getProfileGiftsList(dialogId, false);
        if (list != null) {
            list.invalidate(false);
        }
        GiftsCollections collections = giftCollections.get(dialogId);
        if (collections != null) {
            collections.invalidate(false);
        }
    }

    /**
     * Reloads every loaded profile list that shows this unique gift: once it is bought, the seller's profile, from
     * which it was opened, would keep showing it on sale until reopened.
     */
    public void invalidateProfileGiftsWith(String slug) {
        if (TextUtils.isEmpty(slug)) return;
        final ArrayList<Long> dialogIds = new ArrayList<>();
        for (int i = 0; i < giftLists.size(); ++i) {
            if (giftLists.valueAt(i).hasUniqueGift(slug)) dialogIds.add(giftLists.keyAt(i));
        }
        for (int i = 0; i < giftCollections.size(); ++i) {
            final GiftsCollections collections = giftCollections.valueAt(i);
            boolean has = collections.all != null && collections.all.hasUniqueGift(slug);
            for (final GiftsList list : collections.gifts.values()) {
                has = has || list.hasUniqueGift(slug);
            }
            if (has && !dialogIds.contains(giftCollections.keyAt(i))) dialogIds.add(giftCollections.keyAt(i));
        }
        for (int i = 0; i < dialogIds.size(); ++i) {
            invalidateProfileGifts(dialogIds.get(i));
        }
    }

    /**
     * Puts a fresh copy of a unique gift into every loaded profile list without reloading them, e.g. once the server
     * reports a Fragment listing made from the wallet.
     */
    public void replaceUniqueGiftLocally(TL_stars.TL_starGiftUnique gift) {
        if (gift == null || TextUtils.isEmpty(gift.slug)) return;
        for (int i = 0; i < giftLists.size(); ++i) {
            giftLists.valueAt(i).replaceUniqueGiftLocally(gift);
        }
        for (int i = 0; i < giftCollections.size(); ++i) {
            final GiftsCollections collections = giftCollections.valueAt(i);
            if (collections.all != null) {
                collections.all.replaceUniqueGiftLocally(gift);
            }
            for (final GiftsList list : collections.gifts.values()) {
                list.replaceUniqueGiftLocally(gift);
            }
        }
    }

    // removes a deleted gift from the loaded lists without reloading them (which would reset the scroll)
    public void removeProfileGiftLocally(long dialogId, TLGen_SavedStarGift gift) {
        if (gift == null) return;
        final GiftsList list = getProfileGiftsList(dialogId, false);
        if (list != null) {
            list.removeGiftLocally(gift);
        }
        final GiftsCollections collections = giftCollections.get(dialogId);
        if (collections != null) {
            collections.removeGiftLocally(gift);
        }
    }

    public void invalidateProfileGifts(TLGen_UserFull userFull) {
        if (userFull == null) return;
        long dialogId = userFull.id;
        GiftsList list = getProfileGiftsList(dialogId, false);
        if (list != null && list.totalCount != userFull.stargifts_count) {
            list.invalidate(false);
        }
        GiftsCollections collections = giftCollections.get(dialogId);
        if (collections != null) {
            collections.invalidate(false);
        }
    }

    public static class GiftsCollections {

        public final int currentAccount;
        public final long dialogId;

        public GiftsCollections(int currentAccount, long dialogId) {
            this(currentAccount, dialogId, true);
        }
        public GiftsCollections(int currentAccount, long dialogId, boolean load) {
            this.currentAccount = currentAccount;
            this.dialogId = dialogId;
            if (load) load();
        }

        public boolean loading;
        public boolean loaded;
        private ArrayList<TLGen_StarGiftCollection> collections = new ArrayList<>();
        private ArrayList<TLGen_StarGiftCollection> filteredCollections = new ArrayList<>();
        public GiftsList all;
        public HashMap<Integer, GiftsList> gifts = new HashMap<>();
        public int currentRequestId = -1;

        public boolean isMine() {
            if (dialogId >= 0)
                return dialogId == 0 || dialogId == UserConfig.getInstance(currentAccount).getClientUserId();
            return ChatObject.canUserDoAction(MessagesController.getInstance(currentAccount).getChat(-dialogId), ChatObject.ACTION_POST);
        }

        public ArrayList<TLGen_StarGiftCollection> getCollections() {
            return isMine() ? collections : filteredCollections;
        }

        private void refilterCollections() {
            filteredCollections.clear();
            for (int i = 0; i < collections.size(); ++i) {
                final TLGen_StarGiftCollection collection = collections.get(i);
                if (collection.gifts_count <= 0)
                    continue;
                filteredCollections.add(collection);
            }
        }

        public void updateGiftsCollections(TLGen_SavedStarGift gift, int collection_id, boolean included) {
            for (GiftsList list : gifts.values()) {
                list.updateGiftsCollections(gift, collection_id, included);
            }
            if (all != null) {
                all.updateGiftsCollections(gift, collection_id, included);
            }
        }

        public void updateGiftsUnsaved(TLGen_SavedStarGift gift, boolean unsaved) {
            for (GiftsList list : gifts.values()) {
                list.updateGiftsUnsaved(gift, unsaved);
            }
            if (all != null) {
                all.updateGiftsUnsaved(gift, unsaved);
            }
        }

        public void removeGiftLocally(TLGen_SavedStarGift gift) {
            boolean changed = false;
            for (final TLGen_StarGiftCollection collection : collections) {
                final GiftsList list = getListById(collection.collection_id);
                final boolean removed = list != null && list.removeGiftLocally(gift);
                if (removed || gift.collection_id.contains(collection.collection_id)) {
                    collection.gifts_count = Math.max(0, collection.gifts_count - 1);
                    changed = true;
                }
                if (removed) {
                    updateIcon(collection.collection_id);
                }
            }
            if (all != null) {
                all.removeGiftLocally(gift);
            }
            if (changed) {
                refilterCollections();
                NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.starUserGiftCollectionsLoaded, dialogId, this);
            }
        }

        private long getHash(ArrayList<TLGen_StarGiftCollection> array) {
            long hash = 0;
            for (TLGen_StarGiftCollection collection : array) {
                hash = calcHash(hash, collection.hash);
            }
            return hash;
        }

        public GiftsList getListByIndex(int index) {
            if (index < 0 || index >= getCollections().size())
                return null;
            final TLGen_StarGiftCollection collection = getCollections().get(index);
            return getListById(collection.collection_id);
        }

        public GiftsList getListById(int collection_id) {
            return gifts.get(collection_id);
        }

        public void load() {
            if (loading || loaded) return;

            loading = true;

            final TLMethod_payments_getStarGiftCollections req = new TLMethod_payments_getStarGiftCollections();
            req.peer = MessagesController.getInstance(currentAccount).getInputPeer(dialogId);
            req.hash = getHash(collections);
            currentRequestId = ConnectionsManager.getInstance(currentAccount).sendRequest(req, (res, err) -> AndroidUtilities.runOnUIThread(() -> {
                if (res instanceof TLGen_payments_StarGiftCollections_starGiftCollections) {
                    final TLGen_payments_StarGiftCollections_starGiftCollections r = (TLGen_payments_StarGiftCollections_starGiftCollections) res;

                    collections.clear();
                    collections.addAll(r.collections);
                    refilterCollections();

                    for (TLGen_StarGiftCollection collection : collections) {
                        GiftsList list = getListById(collection.collection_id);
                        if (list != null) continue;
                        list = new GiftsList(currentAccount, dialogId, false);
                        list.setCollectionId(collection.collection_id);
                        gifts.put(collection.collection_id, list);
                    }

                    loaded = true;
                    loading = false;

                    NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.starUserGiftCollectionsLoaded, dialogId, GiftsCollections.this);

                } else if (res instanceof TLGen_payments_StarGiftCollections_starGiftCollectionsNotModified) {
                    refilterCollections();

                    loaded = true;
                    loading = false;

                    NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.starUserGiftCollectionsLoaded, dialogId, GiftsCollections.this);
                }
            }));
        }

        public boolean shown;

        public void invalidate(boolean load) {
            if (currentRequestId != -1) {
                ConnectionsManager.getInstance(currentAccount).cancelRequest(currentRequestId, true);
                currentRequestId = -1;
            }
            loading = false;
            loaded = false;
            if (load || shown) load();
        }

        public boolean creating;
        public void createCollection(String title, Utilities.Callback<TLGen_StarGiftCollection> created) {
            if (creating) return;

            creating = true;

            final TLGen_StarGiftCollection tempCollection = new TLGen_StarGiftCollection();
            tempCollection.collection_id = -1;
            tempCollection.title = title;
            collections.add(tempCollection);
            refilterCollections();

            final GiftsList list = new GiftsList(currentAccount, dialogId, false);
            list.setCollectionId(-1);
            list.totalCount = 0;
            list.endReached = true;
            gifts.put(-1, list);

            final TLMethod_payments_createStarGiftCollection req = new TLMethod_payments_createStarGiftCollection();
            req.peer = MessagesController.getInstance(currentAccount).getInputPeer(dialogId);
            req.title = title;
            ConnectionsManager.getInstance(currentAccount).sendRequest(req, (res, err) -> AndroidUtilities.runOnUIThread(
                    () -> onCollectionCreated(res, tempCollection, list, created, err)));
        }

        public static void d(Utilities.Callback<TLGen_StarGiftCollection> created, TLObject res, TLRPC.TL_error err,
                TLGen_StarGiftCollection tempCollection, GiftsCollections owner, GiftsList list) {
            AndroidUtilities.runOnUIThread(() -> f(created, res, err, tempCollection, owner, list));
        }

        public static void f(Utilities.Callback<TLGen_StarGiftCollection> created, TLObject res, TLRPC.TL_error err,
                TLGen_StarGiftCollection tempCollection, GiftsCollections owner, GiftsList list) {
            owner.onCollectionCreated(res, tempCollection, list, created, err);
        }

        private void onCollectionCreated(TLObject res, TLGen_StarGiftCollection tempCollection, GiftsList list,
                Utilities.Callback<TLGen_StarGiftCollection> created, TLRPC.TL_error err) {
            creating = false;
            if (res instanceof TLGen_StarGiftCollection) {
                final TLGen_StarGiftCollection loaded = (TLGen_StarGiftCollection) res;
                collections.remove(tempCollection);
                collections.add(loaded);
                gifts.remove(-1);
                list.collectionId = loaded.collection_id;
                gifts.put(loaded.collection_id, list);
                refilterCollections();

                NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.starUserGiftCollectionsLoaded, dialogId, this);

                if (created != null) {
                    created.run(loaded);
                }
            } else {
                if (err != null) {
                    BaseFragment lastFragment = LaunchActivity.getSafeLastFragment();
                    if (lastFragment != null) {
                        BulletinFactory.of(lastFragment).showForError(err);
                    }
                }
                collections.remove(tempCollection);
                gifts.remove(-1);
                refilterCollections();

                NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.starUserGiftCollectionsLoaded, dialogId, this);
            }
        }

        public TLGen_StarGiftCollection findById(int id) {
            for (int i = 0; i < collections.size(); ++i) {
                TLGen_StarGiftCollection collection = collections.get(i);
                if (id == collection.collection_id) {
                    return collection;
                }
            }
            return null;
        }

        public int indexOf(int id) {
            for (int i = 0; i < collections.size(); ++i) {
                final TLGen_StarGiftCollection collection = collections.get(i);
                if (id == collection.collection_id) {
                    return i;
                }
            }
            return -1;
        }

        public void removeCollection(int id) {
            final int index = indexOf(id);
            if (index == -1) return;

            final TLGen_StarGiftCollection collection = collections.remove(index);
            gifts.remove(collection.collection_id);

            final TLMethod_payments_deleteStarGiftCollection req = new TLMethod_payments_deleteStarGiftCollection();
            req.peer = MessagesController.getInstance(currentAccount).getInputPeer(dialogId);
            req.collection_id = collection.collection_id;
            ConnectionsManager.getInstance(currentAccount).sendRequest(req, null);
        }

        public void updateIcon(int id) {
            final GiftsList list = getListById(id);
            final TLGen_StarGiftCollection collection = findById(id);
            if (list == null || collection == null) return;
            final TLGen_SavedStarGift firstGift = list.gifts.isEmpty() ? null : list.gifts.get(0);
            if (firstGift == null) {
                collection.flags &=~ 1;
                collection.icon = null;
            } else {
                collection.flags |= 1;
                collection.icon = firstGift.gift.getDocument();
            }
            NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.starUserGiftCollectionsLoaded, dialogId, this);
        }

        public void rename(int id, String newName) {
            final TLMethod_payments_updateStarGiftCollection req = new TLMethod_payments_updateStarGiftCollection();
            req.peer = MessagesController.getInstance(currentAccount).getInputPeer(dialogId);
            req.collection_id = id;
            req.flags |= 1;
            req.title = newName;
            ConnectionsManager.getInstance(currentAccount).sendRequest(req, null);
        }

        public void addGift(int id, TLGen_SavedStarGift gift, boolean insert) {
            final ArrayList<TLGen_SavedStarGift> gifts = new ArrayList<>();
            gifts.add(gift);
            addGifts(id, gifts, insert);
        }

        public void addGifts(int id, ArrayList<TLGen_SavedStarGift> gifts, boolean insert) {
            if (gifts.isEmpty()) return;
            final GiftsList list = getListById(id);
            if (list != null && insert) {
                list.gifts.addAll(0, gifts);
                list.totalCount += gifts.size();
                NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.starUserGiftsLoaded, dialogId, list);
                updateIcon(id);
            }
            final TLMethod_payments_updateStarGiftCollection req = new TLMethod_payments_updateStarGiftCollection();
            req.peer = MessagesController.getInstance(currentAccount).getInputPeer(dialogId);
            req.collection_id = id;
            req.flags |= 4;
            for (TLGen_SavedStarGift gift : gifts) {
                updateGiftsCollections(gift, id, true);
                if (gift.msg_id > 0) {
                    final TLGen_InputSavedStarGift_inputSavedStarGiftUser inputGift = new TLGen_InputSavedStarGift_inputSavedStarGiftUser();
                    inputGift.msg_id = gift.msg_id;
                    req.add_stargift.add(inputGift);
                } else if (gift.saved_id != 0) {
                    final TLGen_InputSavedStarGift_inputSavedStarGiftChat inputGift = new TLGen_InputSavedStarGift_inputSavedStarGiftChat();
                    inputGift.peer = MessagesController.getInstance(currentAccount).getInputPeer(dialogId);
                    inputGift.saved_id = gift.saved_id;
                    req.add_stargift.add(inputGift);
                } else {
                    FileLog.w("can't convert gift to inputgift to add into the collection");
                }
            }
            ConnectionsManager.getInstance(currentAccount).sendRequest(req, (res, err) -> AndroidUtilities.runOnUIThread(() -> {
                if (res instanceof TLGen_StarGiftCollection) {
                    final TLGen_StarGiftCollection loaded = (TLGen_StarGiftCollection) res;
                    int index = indexOf(loaded.collection_id);
                    if (index >= 0) {
                        collections.set(index, loaded);
                    }
                }
            }));
        }

        public void removeGift(int id, final TLGen_SavedStarGift gift) {
            final ArrayList<TLGen_SavedStarGift> gifts = new ArrayList<>();
            gifts.add(gift);
            removeGifts(id, gifts);
        }

        public void removeGifts(int id, final ArrayList<TLGen_SavedStarGift> gifts) {
            if (gifts.isEmpty()) return;
            final GiftsList list = getListById(id);
            if (list != null && !list.gifts.isEmpty()) {
                for (int i = 0; i < list.gifts.size(); ++i) {
                    final TLGen_SavedStarGift g = list.gifts.get(i);
                    boolean remove = false;
                    for (int j = 0; j < gifts.size(); ++j) {
                        if (eq(g, gifts.get(j))) {
                            remove = true;
                            break;
                        }
                    }
                    if (remove) {
                        list.gifts.remove(i);
                        list.totalCount = Math.max(0, list.totalCount - 1);
                        i--;
                    }
                }
            }
            updateIcon(id);
            final TLMethod_payments_updateStarGiftCollection req = new TLMethod_payments_updateStarGiftCollection();
            req.peer = MessagesController.getInstance(currentAccount).getInputPeer(dialogId);
            req.collection_id = id;
            req.flags |= 2;
            for (TLGen_SavedStarGift gift : gifts) {
                updateGiftsCollections(gift, id, false);
                if (gift.msg_id > 0) {
                    final TLGen_InputSavedStarGift_inputSavedStarGiftUser inputGift = new TLGen_InputSavedStarGift_inputSavedStarGiftUser();
                    inputGift.msg_id = gift.msg_id;
                    req.delete_stargift.add(inputGift);
                } else if (gift.saved_id != 0) {
                    final TLGen_InputSavedStarGift_inputSavedStarGiftChat inputGift = new TLGen_InputSavedStarGift_inputSavedStarGiftChat();
                    inputGift.peer = MessagesController.getInstance(currentAccount).getInputPeer(dialogId);
                    inputGift.saved_id = gift.saved_id;
                    req.delete_stargift.add(inputGift);
                } else {
                    FileLog.w("can't convert gift to inputgift to add into the collection");
                }
            }
            final int count = req.delete_stargift.size();
            ConnectionsManager.getInstance(currentAccount).sendRequest(req, (res, err) -> AndroidUtilities.runOnUIThread(() -> {
                if (res instanceof TLGen_StarGiftCollection) {
                    final TLGen_StarGiftCollection loaded = (TLGen_StarGiftCollection) res;
                    int index = indexOf(loaded.collection_id);
                    if (index >= 0) {
                        collections.set(index, loaded);
                    }
                }
            }));
            NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.starUserGiftsLoaded, dialogId, list);
        }

        public void reorder(ArrayList<Integer> collectionIds) {
            final HashMap<Integer, TLGen_StarGiftCollection> map = new HashMap<>();
            for (final TLGen_StarGiftCollection collection : collections) {
                map.put(collection.collection_id, collection);
            }
            final ArrayList<TLGen_StarGiftCollection> newCollections = new ArrayList<>();
            for (final int id : collectionIds) {
                final TLGen_StarGiftCollection collection = map.get(id);
                if (collection != null) {
                    newCollections.add(collection);
                }
            }

            collections.clear();
            collections.addAll(newCollections);
            refilterCollections();
        }

        public void sendOrder() {
            final TLMethod_payments_reorderStarGiftCollections req = new TLMethod_payments_reorderStarGiftCollections();
            req.peer = MessagesController.getInstance(currentAccount).getInputPeer(dialogId);
            for (final TLGen_StarGiftCollection collection : collections) {
                req.order.add(collection.collection_id);
            }
            ConnectionsManager.getInstance(currentAccount).sendRequest(req, null);
            refilterCollections();
        }
    }

    public interface IGiftsList {
        void notifyUpdate();

        int getLoadedCount();
        void set(int index, Object obj);
        Object get(int index);
        int indexOf(Object object);
        int getTotalCount();
        void load();

        int findGiftToUpgrade(int from);
    }

    public static class GiftsList implements IGiftsList {

        public final int currentAccount;
        public final long dialogId;

        public GiftsList(int currentAccount, long dialogId) {
            this(currentAccount, dialogId, true);
        }
        public GiftsList(int currentAccount, long dialogId, boolean load) {
            this.currentAccount = currentAccount;
            this.dialogId = dialogId;
            if (load) load();
        }

        public boolean isCollection = false;
        public int collectionId;
        public void setCollectionId(int collection_id) {
            isCollection = true;
            collectionId = collection_id;
        }

        @Override
        public void notifyUpdate() {
            NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.starUserGiftsLoaded, dialogId, GiftsList.this);
        }

        public void updateGiftsCollections(TLGen_SavedStarGift gift, int collection_id, boolean included) {
            for (final TLGen_SavedStarGift g : gifts) {
                if (StarsController.eq(g, gift)) {
                    if (included) {
                        if (!g.collection_id.contains(collection_id))
                            g.collection_id.add((Integer) collection_id);
                    } else {
                        g.collection_id.remove((Integer) collection_id);
                    }
                }
            }
        }

        public void replaceUniqueGiftLocally(TL_stars.TL_starGiftUnique gift) {
            boolean changed = false;
            for (final TLGen_SavedStarGift g : gifts) {
                if (g.gift instanceof TL_stars.TL_starGiftUnique && g.gift != gift && TextUtils.equals(((TL_stars.TL_starGiftUnique) g.gift).slug, gift.slug)) {
                    g.gift = gift;
                    changed = true;
                }
            }
            if (changed) {
                notifyUpdate();
            }
        }

        public boolean hasUniqueGift(String slug) {
            for (int i = 0; i < gifts.size(); ++i) {
                final TLGen_SavedStarGift saved = gifts.get(i);
                if (saved != null && saved.gift instanceof TL_stars.TL_starGiftUnique && TextUtils.equals(saved.gift.slug, slug)) {
                    return true;
                }
            }
            return false;
        }

        public boolean removeGiftLocally(TLGen_SavedStarGift gift) {
            for (int i = 0; i < gifts.size(); ++i) {
                if (StarsController.eq(gifts.get(i), gift)) {
                    gifts.remove(i);
                    totalCount = Math.max(0, totalCount - 1);
                    NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.starUserGiftsLoaded, dialogId, GiftsList.this);
                    return true;
                }
            }
            return false;
        }

        public void updateGiftsUnsaved(TLGen_SavedStarGift gift, boolean unsaved) {
            boolean changed = false;
            for (final TLGen_SavedStarGift g : gifts) {
                if (StarsController.eq(g, gift) && g.unsaved != unsaved) {
                    g.unsaved = unsaved;
                    changed = true;
                }
            }
            if (changed) {
                NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.starUserGiftsLoaded, dialogId, GiftsList.this);
            }
        }

        public int findGiftToUpgrade(int fromIndex) {
            if (!StarGiftSheet.isMineWithActions(currentAccount, dialogId)) return -1;
            for (int index = fromIndex + 1; index < gifts.size(); ++index) {
                final TLGen_SavedStarGift gift = gifts.get(index);
                if (gift.can_upgrade) {
                    return index;
                }
            }
            for (int index = fromIndex - 1; index >= 0; --index) {
                final TLGen_SavedStarGift gift = gifts.get(index);
                if (gift.can_upgrade) {
                    return index;
                }
            }
            return -1;
        }

        public void set(int index, Object obj) {
            if (obj instanceof TLGen_SavedStarGift) {
                try {
                    this.gifts.set(index, (TLGen_SavedStarGift) obj);
                } catch (Exception e) {
                    FileLog.e(e);
                }
            }
        }

        public boolean sort_by_date = true; // false => sort_by_value
        public boolean peer_color_available = false;

        public static final int INCLUDE_TYPE_UNLIMITED_FLAG = 1;
        public static final int INCLUDE_TYPE_LIMITED_FLAG = 1 << 1;
        public static final int INCLUDE_TYPE_UPGRADABLE_FLAG = 1 << 2;
        public static final int INCLUDE_TYPE_UNIQUE_FLAG = 1 << 3;
        private static final int INCLUDE_TYPE_MASK = INCLUDE_TYPE_UNLIMITED_FLAG | INCLUDE_TYPE_LIMITED_FLAG | INCLUDE_TYPE_UPGRADABLE_FLAG | INCLUDE_TYPE_UNIQUE_FLAG;

        public static final int INCLUDE_VISIBILITY_DISPLAYED_FLAG = 1 << 8;
        public static final int INCLUDE_VISIBILITY_HIDDEN_FLAG = 1 << 9;
        private static final int INCLUDE_VISIBILITY_MASK = INCLUDE_VISIBILITY_DISPLAYED_FLAG | INCLUDE_VISIBILITY_HIDDEN_FLAG;

        private int includeFlags = INCLUDE_TYPE_MASK | INCLUDE_VISIBILITY_MASK;

        private int getMask(int flag) {
            if ((flag & INCLUDE_TYPE_MASK) != 0) {
                return INCLUDE_TYPE_MASK;
            }
            if ((flag & INCLUDE_VISIBILITY_MASK) != 0) {
                return INCLUDE_VISIBILITY_MASK;
            }
            return 0;
        }

        public void forceTypeIncludeFlag(int flag, boolean invalidate) {
            final int mask = getMask(flag);

            int newFlags = includeFlags & ~mask | flag;
            if (this.includeFlags != newFlags) {
                this.includeFlags = newFlags;
                if (invalidate) {
                    invalidate(true);
                }
            }
        }

        public void toggleTypeIncludeFlag(int flag) {
            final int mask = getMask(flag);

            int flags = includeFlags & mask;
            flags = TLObject.setFlag(flags, flag, !TLObject.hasFlag(flags, flag));
            if (flags == 0) {
                flags = mask & ~flag;
            }

            int newFlags = includeFlags & ~mask | flags;

            if (this.includeFlags != newFlags) {
                this.includeFlags = newFlags;
                invalidate(true);
            }
        }

        public Boolean chat_notifications_enabled;

        public void resetFilters() {
            if (!hasFilters()) return;
            includeFlags = INCLUDE_TYPE_MASK | INCLUDE_VISIBILITY_MASK;
            sort_by_date = true;
            invalidate(true);
        }

        public void setFilters(int flags) {
            includeFlags = flags;
            sort_by_date = true;
            invalidate(true);
        }

        public boolean hasFilters() {
            return !(sort_by_date && includeFlags == (INCLUDE_TYPE_MASK | INCLUDE_VISIBILITY_MASK));
        }

        public boolean isInclude_unlimited() {
            return TLObject.hasFlag(includeFlags, INCLUDE_TYPE_UNLIMITED_FLAG);
        }

        public boolean isInclude_limited() {
            return TLObject.hasFlag(includeFlags, INCLUDE_TYPE_LIMITED_FLAG);
        }

        public boolean isInclude_upgradable() {
            return TLObject.hasFlag(includeFlags, INCLUDE_TYPE_UPGRADABLE_FLAG);
        }

        public boolean isInclude_unique() {
            return TLObject.hasFlag(includeFlags, INCLUDE_TYPE_UNIQUE_FLAG);
        }

        public boolean isInclude_displayed() {
            return TLObject.hasFlag(includeFlags, INCLUDE_VISIBILITY_DISPLAYED_FLAG);
        }

        public boolean isInclude_hidden() {
            return TLObject.hasFlag(includeFlags, INCLUDE_VISIBILITY_HIDDEN_FLAG);
        }

        public boolean loading;
        public boolean endReached;
        public String lastOffset;
        public ArrayList<TLGen_SavedStarGift> gifts = new ArrayList<>();
        public int currentRequestId = -1;
        public int totalCount;

        public int getTotalCount() {
            return totalCount;
        }

        public int getLoadedCount() {
            return gifts.size();
        }

        public Object get(int index) {
            if (index < 0 || index >= gifts.size())
                return null;
            return gifts.get(index);
        }

        public int indexOf(Object object) {
            return gifts.indexOf(object);
        }

        public boolean shown;

        public void invalidate(boolean load) {
            if (currentRequestId != -1) {
                ConnectionsManager.getInstance(currentAccount).cancelRequest(currentRequestId, true);
                currentRequestId = -1;
            }
            loading = false;
            gifts.clear();
            lastOffset = null;
            endReached = false;
            if (load || shown) load();
        }

        private long craftingGiftId = 0;
        public void forCrafting(long gift_id) {
            craftingGiftId = gift_id;
        }

        public void load() {
            if (loading || endReached) return;

            boolean first = lastOffset == null;
            loading = true;
            final TLObject request;
            if (craftingGiftId != 0) {
                final TLMethod_payments_getCraftStarGifts req = new TLMethod_payments_getCraftStarGifts();
                req.gift_id = craftingGiftId;
                req.offset = first ? "" : lastOffset;
                req.limit = first ? 15 : 30;
                request = req;
            } else {
                final TLMethod_payments_getSavedStarGifts req = new TLMethod_payments_getSavedStarGifts();
                req.sort_by_value = !sort_by_date;
                req.exclude_unupgradable = !isInclude_limited();
                req.exclude_upgradable = !isInclude_upgradable();
                req.exclude_unlimited = !isInclude_unlimited();
                req.exclude_unique = !isInclude_unique();
                req.exclude_saved = !isInclude_displayed();
                req.exclude_unsaved = !isInclude_hidden();
                req.peer_color_available = peer_color_available;
                if (dialogId == 0) {
                    req.peer = new TLGen_InputPeer_inputPeerSelf();
                } else {
                    req.peer = MessagesController.getInstance(currentAccount).getInputPeer(dialogId);
                }
                req.offset = first ? "" : lastOffset;
                req.limit = first ? Math.max(MessagesController.getInstance(currentAccount).config.stargiftsPinnedToTopLimit.get(), 15) : 30;
                if (isCollection) {
                    req.flags |= 64;
                    req.collection_id = collectionId;
                }
                request = req;
            }
            final int[] reqId = new int[1];
            // the own user, the owner of the gifts, may come as it was before an own change on its way meanwhile
            final int selfStateVersion = MessagesController.getInstance(currentAccount).getSelfStateVersion();
            reqId[0] = currentRequestId = ConnectionsManager.getInstance(currentAccount).sendRequest(request, (res, err) -> AndroidUtilities.runOnUIThread(() -> e(this, reqId, res, selfStateVersion, first)));
        }

        public void cancel() {
            if (currentRequestId != -1) {
                ConnectionsManager.getInstance(currentAccount).cancelRequest(currentRequestId, true);
                currentRequestId = -1;
            }
            loading = false;
        }

        public static void d(GiftsList owner, TLObject res, TLRPC.TL_error error) {
            AndroidUtilities.runOnUIThread(() -> b(owner, res));
        }

        public static void e(GiftsList owner, int[] reqId, TLObject res, int selfStateVersion, boolean first) {
            if (reqId[0] != owner.currentRequestId) return;
            owner.loading = false;
            owner.currentRequestId = -1;
            if (res instanceof TLGen_payments_SavedStarGifts) {
                final TLGen_payments_SavedStarGifts result = (TLGen_payments_SavedStarGifts) res;
                MessagesController.getInstance(owner.currentAccount).putUsers(result.users, false, selfStateVersion);
                MessagesController.getInstance(owner.currentAccount).putChats(result.chats, false);
                if (first) {
                    owner.gifts.clear();
                }
                owner.gifts.addAll(result.gifts);
                owner.lastOffset = result.next_offset;
                owner.totalCount = result.count;
                owner.chat_notifications_enabled = (result.flags & 2) != 0 ? result.chat_notifications_enabled : null;
                owner.endReached = owner.gifts.size() > owner.totalCount || owner.lastOffset == null;
            } else {
                owner.endReached = true;
            }
            NotificationCenter.getInstance(owner.currentAccount).postNotificationName(NotificationCenter.starUserGiftsLoaded, owner.dialogId, owner);
        }
        public static void b(GiftsList owner, TLObject res) {
            if (res instanceof TLGen_payments_SavedStarGifts) {
                final TLGen_payments_SavedStarGifts r = (TLGen_payments_SavedStarGifts) res;
                MessagesController.getInstance(owner.currentAccount).putUsers(r.users, false);
                MessagesController.getInstance(owner.currentAccount).putChats(r.chats, false);
                if (r.gifts.size() > 0) {
                    final TLGen_SavedStarGift savedGift = r.gifts.get(0);
                    int index = 0;
                    while (index < owner.gifts.size() && owner.gifts.get(index).pinned_to_top) index++;
                    owner.gifts.add(index, savedGift);
                    NotificationCenter.getInstance(owner.currentAccount).postNotificationName(NotificationCenter.starUserGiftsLoaded, owner.dialogId, owner);
                }
            }
        }

        public void processCrafting(ArrayList<TL_stars.StarGift> giftsToRemove, TL_stars.StarGift giftToAdd) {
            if (giftsToRemove != null && !giftsToRemove.isEmpty()) {
                boolean changed = false;
                for (final TL_stars.StarGift gift : giftsToRemove) {
                    for (int i = 0; i < gifts.size(); ++i) {
                        final TLGen_SavedStarGift savedGift = gifts.get(i);
                        if (savedGift.gift != null && savedGift.gift.id == gift.id) {
                            gifts.remove(i);
                            totalCount = Math.max(0, totalCount - 1);
                            changed = true;
                            break;
                        }
                    }
                }
                if (changed) {
                    NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.starUserGiftsLoaded, dialogId, GiftsList.this);
                }
            }
            if (giftToAdd != null) {
                final TLMethod_payments_getSavedStarGift req = new TLMethod_payments_getSavedStarGift();
                final TLGen_InputSavedStarGift_inputSavedStarGiftSlug input = new TLGen_InputSavedStarGift_inputSavedStarGiftSlug();
                input.slug = giftToAdd.slug;
                req.stargift.add(input);
                ConnectionsManager.getInstance(currentAccount).sendRequest(req, (res, err) -> AndroidUtilities.runOnUIThread(() -> b(this, res)));
            }
        }

        public int getCount() {
            return totalCount;
        }

        public ArrayList<TLGen_SavedStarGift> getPinned() {
            final ArrayList<TLGen_SavedStarGift> pinned = new ArrayList<>();
            for (int i = 0; i < gifts.size(); ++i) {
                final TLGen_SavedStarGift gift = gifts.get(i);
                if (gift.pinned_to_top && !gift.unsaved) {
                    pinned.add(gift);
                }
            }
            return pinned;
        }

        public boolean eq(ArrayList<TLGen_SavedStarGift> a, ArrayList<TLGen_SavedStarGift> b) {
            if (a == null && b == null) return true;
            if (a == null || b == null) return false;
            if (a.size() != b.size()) return false;
            for (int i = 0; i < a.size(); ++i) {
                if (a.get(i) != b.get(i)) return false;
            }
            return true;
        }

        public TLGen_InputSavedStarGift getInput(TLGen_SavedStarGift gift) {
            if (gift == null) return null;
            if ((gift.flags & 8) != 0) {
                TLGen_InputSavedStarGift_inputSavedStarGiftUser input = new TLGen_InputSavedStarGift_inputSavedStarGiftUser();
                input.msg_id = gift.msg_id;
                return input;
            } else {
                TLGen_InputSavedStarGift_inputSavedStarGiftChat input = new TLGen_InputSavedStarGift_inputSavedStarGiftChat();
                input.peer = MessagesController.getInstance(currentAccount).getInputPeer(dialogId);
                input.saved_id = gift.saved_id;
                return input;
            }
        }

        public void setPinned(ArrayList<TLGen_SavedStarGift> newPinned) {
            gifts.removeAll(newPinned);
            if (sort_by_date && !isCollection) {
                Collections.sort(gifts, (a, b) -> b.date - a.date);
            }
            gifts.addAll(0, newPinned);
            NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.starUserGiftsLoaded, dialogId, GiftsList.this);
            sendPinnedOrder();
        }

        public boolean togglePinned(TLGen_SavedStarGift gift, boolean pin, boolean fixLimit) {
            if (gift == null) {
                return false;
            }
            boolean hitLimit = false;
            final ArrayList<TLGen_SavedStarGift> pinned = getPinned();
            if (pinned.contains(gift)) {
                if (pin) {
                    return false;
                }
                pinned.remove(gift);
            } else {
                if (!pin) {
                    return false;
                }
                if (pinned.size() + 1 > MessagesController.getInstance(currentAccount).config.stargiftsPinnedToTopLimit.get()) {
                    if (fixLimit) {
                        hitLimit = true;
                        while (pinned.size() > 0 && pinned.size() + 1 > MessagesController.getInstance(currentAccount).config.stargiftsPinnedToTopLimit.get()) {
                            TLGen_SavedStarGift pinnedGift = pinned.remove(pinned.size() - 1);
                            pinnedGift.pinned_to_top = false;
                        }
                    } else {
                        return true;
                    }
                }
                pinned.add(gift);
            }
            gift.pinned_to_top = pin;
            gifts.removeAll(pinned);
            if (sort_by_date && !isCollection) {
                Collections.sort(gifts, (a, b) -> b.date - a.date);
            }
            gifts.addAll(0, pinned);
            NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.starUserGiftsLoaded, dialogId, GiftsList.this);
            sendPinnedOrder();
            return hitLimit;
        }

        private ArrayList<TLGen_SavedStarGift> savedPinnedState;

        public void reorderPinned(int fromPosition, int toPosition) {
            if (savedPinnedState == null) {
                savedPinnedState = getPinned();
            }
            reorder(fromPosition, toPosition);
        }

        public void reorder(int fromPosition, int toPosition) {
            fromPosition = Utilities.clamp(fromPosition, gifts.size() - 1, 0);
            if (fromPosition < 0 || fromPosition >= gifts.size()) return;

            final TLGen_SavedStarGift g = gifts.remove(fromPosition);

            toPosition = Utilities.clamp(toPosition, gifts.size() - 1, 0);
            if (toPosition < 0 || toPosition >= gifts.size()) return;

            gifts.add(toPosition, g);
        }

        /** The order to bring back if the reordering is discarded: the gifts as they are now. */
        public ArrayList<TLGen_SavedStarGift> getOrderSnapshot() {
            return new ArrayList<>(gifts);
        }

        /** Whether the gifts that were in {@code snapshot} are in another order now (more pages may have loaded since). */
        public boolean isOrderChanged(ArrayList<TLGen_SavedStarGift> snapshot) {
            if (snapshot == null) {
                return false;
            }
            for (int i = 0, n = Math.min(snapshot.size(), gifts.size()); i < n; ++i) {
                if (!StarsController.eq(snapshot.get(i), gifts.get(i))) {
                    return true;
                }
            }
            return false;
        }

        /** Puts the gifts back in the order of {@code snapshot}, locally only; gifts loaded after it stay after them. */
        public void restoreOrder(ArrayList<TLGen_SavedStarGift> snapshot) {
            savedPinnedState = null;
            if (snapshot == null) {
                return;
            }
            final ArrayList<TLGen_SavedStarGift> rest = new ArrayList<>(gifts);
            final ArrayList<TLGen_SavedStarGift> restored = new ArrayList<>(gifts.size());
            for (final TLGen_SavedStarGift old : snapshot) {
                for (int i = 0; i < rest.size(); ++i) {
                    if (StarsController.eq(old, rest.get(i))) {
                        restored.add(rest.remove(i));
                        break;
                    }
                }
            }
            restored.addAll(rest);
            gifts.clear();
            gifts.addAll(restored);
        }

        /** Sends the order of a finished reordering when it differs from {@code snapshot}. */
        public void sendReorder(ArrayList<TLGen_SavedStarGift> snapshot) {
            savedPinnedState = null;
            if (snapshot == null || isOrderChanged(snapshot)) {
                sendPinnedOrder();
            }
        }

        public void reorderDone() {
            if (savedPinnedState == null || eq(savedPinnedState, getPinned())) {
                savedPinnedState = null;
                return;
            }
            sendPinnedOrder();
            savedPinnedState = null;
        }

        public void sendPinnedOrder() {
            if (isCollection) {
                final TLMethod_payments_updateStarGiftCollection req = new TLMethod_payments_updateStarGiftCollection();
                req.peer = MessagesController.getInstance(currentAccount).getInputPeer(dialogId);
                req.collection_id = collectionId;
                req.flags |= 8;
                for (TLGen_SavedStarGift g : gifts) {
                    req.order.add(getInput(g));
                }
                ConnectionsManager.getInstance(currentAccount).sendRequest(req, null, ConnectionsManager.RequestFlagInvokeAfter);
            } else {
                final TLMethod_payments_toggleStarGiftsPinnedToTop req = new TLMethod_payments_toggleStarGiftsPinnedToTop();
                req.peer = MessagesController.getInstance(currentAccount).getInputPeer(dialogId);
                for (TLGen_SavedStarGift pinnedGift : getPinned()) {
                    req.stargift.add(getInput(pinnedGift));
                }
                ConnectionsManager.getInstance(currentAccount).sendRequest(req, (res, err) -> {

                }, ConnectionsManager.RequestFlagInvokeAfter);
            }
        }

        public boolean contains(final TLGen_SavedStarGift gift) {
            for (final TLGen_SavedStarGift g : gifts) {
                if (StarsController.eq(g, gift)) {
                    return true;
                }
            }
            return false;
        }
    }

    public static boolean eq(final TLGen_SavedStarGift a, final TLGen_SavedStarGift b) {
        return (
            (a.flags & 2048) != 0 && (b.flags & 2048) != 0 && a.saved_id == b.saved_id ||
            (a.flags & 8) != 0 && (b.flags & 8) != 0 && a.msg_id == b.msg_id
        );
    }

    public TLGen_SavedStarGift findUserStarGift(long collection_id) {
        for (int i = 0; i < giftLists.size(); ++i) {
            final GiftsList list = giftLists.valueAt(i);
            for (int j = 0; j < list.gifts.size(); ++j) {
                final TLGen_SavedStarGift gift = list.gifts.get(j);
                if (gift != null && gift.gift != null && gift.gift.id == collection_id) {
                    return gift;
                }
            }
        }
        return null;
    }

    public static <T extends TLGen_StarGiftAttribute> T findAttribute(ArrayList<TLGen_StarGiftAttribute> attributes, Class<T> clazz) {
        if (attributes == null) {
            return null;
        }
        for (TLGen_StarGiftAttribute attribute : attributes) {
            if (clazz.isInstance(attribute)) {
                return clazz.cast(attribute);
            }
        }
        return null;
    }

    public static <T extends TLGen_StarGiftAttribute> ArrayList<T> findAttributes(ArrayList<TLGen_StarGiftAttribute> attributes, Class<T> clazz) {
        final ArrayList<T> result = new ArrayList<>();
        for (TLGen_StarGiftAttribute attribute : attributes) {
            if (clazz.isInstance(attribute)) {
                result.add(clazz.cast(attribute));
            }
        }
        return result;
    }

    private ConcurrentHashMap<Long, TLGen_payments_StarGiftUpgradePreview> giftPreviews = new ConcurrentHashMap<>();

    public static void V1(StarsController owner, TLObject res, long gift_id, Utilities.Callback<TLGen_payments_StarGiftUpgradePreview> got) {
        if (res instanceof TLGen_payments_StarGiftUpgradePreview) {
            owner.giftPreviews.put(gift_id, (TLGen_payments_StarGiftUpgradePreview) res);
            got.run((TLGen_payments_StarGiftUpgradePreview) res);
        } else {
            got.run(null);
        }
    }

    public void getStarGiftPreview(long gift_id, Utilities.Callback<TLGen_payments_StarGiftUpgradePreview> got) {
        if (got == null) return;
        TLGen_payments_StarGiftUpgradePreview cached = giftPreviews.get(gift_id);
        if (cached != null) {
            got.run(cached);
            return;
        }

        TLMethod_payments_getStarGiftUpgradePreview req = new TLMethod_payments_getStarGiftUpgradePreview();
        req.gift_id = gift_id;
        ConnectionsManager.getInstance(currentAccount).sendRequest(req, (res, err) -> AndroidUtilities.runOnUIThread(() -> V1(this, res, gift_id, got)));
    }

    public void getUserStarGift(TLGen_InputSavedStarGift inputSavedStarGift, Utilities.Callback<TLGen_SavedStarGift> got) {
        if (got == null) return;
        final AlertDialog progressDialog = new AlertDialog(ApplicationLoader.applicationContext, AlertDialog.ALERT_TYPE_SPINNER);
        progressDialog.showDelayed(200);
        final TLMethod_payments_getSavedStarGift req = new TLMethod_payments_getSavedStarGift();
        req.stargift.add(inputSavedStarGift);
        ConnectionsManager.getInstance(currentAccount).sendRequest(req, (res, err) -> AndroidUtilities.runOnUIThread(() -> {
            progressDialog.dismiss();
            TLGen_SavedStarGift upgradedGift = null;
            if (res instanceof TLGen_payments_SavedStarGifts) {
                TLGen_payments_SavedStarGifts r = (TLGen_payments_SavedStarGifts) res;
                MessagesController.getInstance(currentAccount).putUsers(r.users, false);
                MessagesController.getInstance(currentAccount).putChats(r.chats, false);
                for (int i = 0; i < r.gifts.size(); ++i) {
                    TLGen_SavedStarGift savedStarGift = r.gifts.get(i);
                    if (
                        inputSavedStarGift instanceof TLGen_InputSavedStarGift_inputSavedStarGiftUser && ((TLGen_InputSavedStarGift_inputSavedStarGiftUser) inputSavedStarGift).msg_id == savedStarGift.msg_id ||
                        inputSavedStarGift instanceof TLGen_InputSavedStarGift_inputSavedStarGiftChat && ((TLGen_InputSavedStarGift_inputSavedStarGiftChat) inputSavedStarGift).saved_id == savedStarGift.saved_id
                    ) {
                        upgradedGift = savedStarGift;
                        break;
                    }
                }
            }
            got.run(upgradedGift);
        }));
    }

    public void getPaidRevenue(long user_id, long parent_id, Utilities.Callback<Long> got) {
        final TLMethod_account_getPaidMessagesRevenue req = new TLMethod_account_getPaidMessagesRevenue();
        req.user_id = MessagesController.getInstance(currentAccount).getInputUser(user_id);
        if (parent_id != 0) {
            req.parent_peer = MessagesController.getInstance(currentAccount).getInputPeer(parent_id);
        }
        ConnectionsManager.getInstance(currentAccount).sendRequest(req, (res, err) -> AndroidUtilities.runOnUIThread(() -> {
            if (res instanceof TLGen_account_PaidMessagesRevenue) {
                got.run(((TLGen_account_PaidMessagesRevenue) res).stars_amount);
            } else {
                got.run(0L);
            }
        }));
    }

    public void stopPaidMessages(long user_id, long parent_id, boolean refund, boolean stop) {
        final TLMethod_account_toggleNoPaidMessagesException req = new TLMethod_account_toggleNoPaidMessagesException();
        req.user_id = MessagesController.getInstance(currentAccount).getInputUser(user_id);
        if (parent_id != 0) {
            req.parent_peer = MessagesController.getInstance(currentAccount).getInputPeer(parent_id);
        }
        req.refund_charged = refund;
        req.require_payment = !stop;
        ConnectionsManager.getInstance(currentAccount).sendRequest(req, (res, err) -> AndroidUtilities.runOnUIThread(() -> {
            if (TLGen_Bool.boolTrue.is(res)) {
                if (parent_id != 0) {
                    processUpdateMonoForumNoPaidException(-parent_id, user_id, stop);
                } else {
                    TLGen_UserFull userFull = MessagesController.getInstance(currentAccount).getUserFull(user_id);
                    if (userFull != null && userFull.settings != null) {
                        userFull.settings.flags &= ~16384;
                        userFull.settings.charge_paid_message_stars = 0;
                    }
                    MessagesController.getNotificationsSettings(currentAccount).edit().putLong("dialog_bar_paying_" + user_id, 0L).apply();
                    MessagesController.getInstance(currentAccount).loadPeerSettings(
                        MessagesController.getInstance(currentAccount).getUser(user_id),
                        MessagesController.getInstance(currentAccount).getChat(-user_id),
                        true
                    );
                    ContactsController.getInstance(currentAccount).loadPrivacySettings(true);
                    NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.messagesFeeUpdated, user_id);
                }
            }
        }));
    }

    public void processUpdateMonoForumNoPaidException(long channelId, long userId, boolean nopaidMessagesException) {
        TopicsController topicsController = MessagesController.getInstance(currentAccount).getTopicsController();
        TLRPC.TL_forumTopic topic = topicsController.findTopic(channelId, userId);
        if (topic != null) {
            topic.nopaid_messages_exception = nopaidMessagesException;
            topicsController.saveTopics(channelId);

            NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.messagesFeeUpdated, userId);
        }
    }

    public static final long PAID_MESSAGES_TIMEOUT = 3_000;
    private class PaidMessagesToast {

        public final BaseFragment fragment;
        public final long dialogId;

        public final Bulletin bulletin;
        public final Bulletin.TwoLineAnimatedLottieLayout bulletinLayout;
        public final Bulletin.UndoButton bulletinButton;
        public final Bulletin.TimerView timerView;

        public int totalMessagesCount;
        public long totalStars;
        public Utilities.Callback<HashSet<MessageObject>> undoListener;
        public final ArrayList<Runnable> totalSendListeners = new ArrayList<>();
        public final HashSet<MessageObject> messages = new HashSet<>();

        public long startTime = System.currentTimeMillis();
        public boolean undoRunning = true;

        public PaidMessagesToast(
            BaseFragment fragment,
            long dialogId
        ) {
            this.fragment = fragment;
            this.dialogId = dialogId;

            final Context context = getContext(fragment);
            bulletinLayout = new Bulletin.TwoLineAnimatedLottieLayout(context, fragment.getResourceProvider());
            bulletinLayout.setAnimation(R.raw.stars_topup);

            timerView = new ThemedTimerView(context, fragment.getResourceProvider());
            timerView.timeLeft = PAID_MESSAGES_TIMEOUT;
            ThemedTimerView.bindColor((ThemedTimerView) timerView, Theme.key_undo_cancelColor, fragment.getResourceProvider());
            bulletinButton = new Bulletin.UndoButton(context, true, false, fragment.getResourceProvider());
            bulletinButton.setText(LocaleController.getString(R.string.StarsSentUndo));
            bulletinButton.setUndoAction(this::undo);
            bulletinButton.addView(timerView, LayoutHelper.createFrame(20, 20, Gravity.RIGHT | Gravity.CENTER_VERTICAL, 0, 0, 12, 0));
            bulletinButton.undoTextView.setPadding(dp(12), dp(8), dp(20 + 10), dp(8));
            bulletinLayout.setButton(bulletinButton);

            bulletin = BulletinFactory.of(fragment).create(bulletinLayout, -1);
            bulletin.hideAfterBottomSheet = false;
            bulletin.show(true);
            bulletin.setOnHideListener(this::send);

            AndroidUtilities.cancelRunOnUIThread(sendRunnable);
            AndroidUtilities.runOnUIThread(sendRunnable, PAID_MESSAGES_TIMEOUT);
        }

        public CharSequence getTitle() {
            if (totalMessagesCount == 1) {
                return LocaleController.getString(R.string.PaidMessageSentTitleOne);
            } else {
                return LocaleController.formatPluralString("PaidMessageSentTitle", totalMessagesCount);
            }
        }

        public CharSequence getSubtitle() {
            return AndroidUtilities.replaceTags(LocaleController.formatPluralStringComma("PaidMessageSentSubtitle", Math.max(0, (int) totalStars)));
        }

        public boolean isUndoRunning() {
            return totalMessagesCount > 0 && undoRunning;
        }

        public boolean isVisible() {
            return !undone && !sent;
        }

        public boolean push(MessageObject messageObject, long payStars, Utilities.Callback<HashSet<MessageObject>> undo, Runnable send, boolean needsUndo) {
            if (undone || sent) return false;

            totalMessagesCount += 1;
            messages.add(messageObject);

            totalStars += payStars;
            undoListener = undo;
            if (send != null) totalSendListeners.add(send);

            if (undoRunning && !needsUndo) {
                undoRunning = false;
                AndroidUtilities.cancelRunOnUIThread(sendRunnable);
                bulletin.setDuration(Bulletin.DURATION_PROLONG);
                bulletin.setCanHide(true);

                if (System.currentTimeMillis() - startTime > 500) {
                    bulletinButton.animate().alpha(0.0f).scaleX(0.3f).scaleY(0.3f).start();
                } else {
                    bulletinButton.setAlpha(0.0f);
                    bulletinButton.setVisibility(View.GONE);
                }
            }

            if (timerView != null && undoRunning) {
                timerView.timeLeft = PAID_MESSAGES_TIMEOUT;
                AndroidUtilities.cancelRunOnUIThread(sendRunnable);
                AndroidUtilities.runOnUIThread(sendRunnable, PAID_MESSAGES_TIMEOUT);
            }

            bulletinLayout.titleTextView.setText(getTitle());
            bulletinLayout.subtitleTextView.setText(getSubtitle());
            bulletinLayout.imageView.playAnimation();

            return true;
        }

        public boolean pop(int messageId) {
            if (undone || sent) return false;

            MessageObject removedMessageObject = null;
            for (MessageObject messageObject : messages) {
                if (messageObject.getId() == messageId) {
                    messages.remove(removedMessageObject = messageObject);
                    break;
                }
            }

            if (messages.isEmpty()) {
                undone = true;
                bulletin.hide();
                return true;
            }

            totalMessagesCount--;
            if (removedMessageObject != null && removedMessageObject.messageOwner != null) {
                totalStars -= removedMessageObject.messageOwner.paid_message_stars;
            }

            if (timerView != null) {
                timerView.timeLeft = PAID_MESSAGES_TIMEOUT;
                AndroidUtilities.cancelRunOnUIThread(sendRunnable);
                AndroidUtilities.runOnUIThread(sendRunnable, PAID_MESSAGES_TIMEOUT);
            }

            bulletinLayout.titleTextView.setText(getTitle());
            bulletinLayout.subtitleTextView.setText(getSubtitle());
            bulletinLayout.imageView.playAnimation();

            return false;
        }

        private boolean undone, sent;

        public void undo() {
            if (undone || sent || !undoRunning) return;
            undone = true;

            if (undoListener != null) {
                undoListener.run(messages);
            }
            if (bulletinButton != null) {
                bulletin.hide();
            }
        }

        private final Runnable sendRunnable = this::send;
        public void send() {
            if (undone || sent) return;
            sent = true;

            for (Runnable listener : totalSendListeners) {
                listener.run();
            }
            if (bulletinButton != null) {
                bulletin.hide();
            }
        }
    }
    private PaidMessagesToast currentPaidMessagesToast;

    public void showPaidMessageToast(
        long dialogId,
        MessageObject messageObject,
        long payStars,
        Utilities.Callback<HashSet<MessageObject>> undo,
        Runnable send,
        boolean needsUndo
    ) {
        final BaseFragment fragment = LaunchActivity.getSafeLastFragment();
        if (currentPaidMessagesToast != null && (currentPaidMessagesToast.sent || currentPaidMessagesToast.undone)) {
            currentPaidMessagesToast = null;
        }
        if (currentPaidMessagesToast != null) {
            if (fragment == null || fragment.isRemovingFromStack() || currentPaidMessagesToast.dialogId != dialogId || currentPaidMessagesToast.fragment != fragment) {
                currentPaidMessagesToast.send();
                currentPaidMessagesToast = null;
            }
        }
        if (fragment == null || fragment.isRemovingFromStack()) {
            if (send != null) {
                send.run();
            }
            return;
        }

        if (currentPaidMessagesToast == null) {
            currentPaidMessagesToast = new PaidMessagesToast(fragment, dialogId);
        }
        if (!currentPaidMessagesToast.push(messageObject, payStars, undo, send, needsUndo)) {
            if (send != null) {
                send.run();
            }
        }
    }

    public void hidePaidMessageToast(MessageObject messageObject) {
        if (messageObject == null) return;
        if (currentPaidMessagesToast != null && currentPaidMessagesToast.dialogId == messageObject.getDialogId()) {
            if (currentPaidMessagesToast.pop(messageObject.getId())) {
                currentPaidMessagesToast = null;
            }
        }
    }

    public final ConcurrentHashMap<Long, Long> justAgreedToNotAskDialogs = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Long, Integer> sendingMessagesCount = new ConcurrentHashMap<>();

    private final Set<Integer> sendingPaidMessagesIds = Collections.newSetFromMap(new ConcurrentHashMap<>());
    private final ConcurrentHashMap<Integer, Runnable> postponedPaidMessages = new ConcurrentHashMap<>();

    private boolean needsUndoButton(MessageObject msg, long payStars) {
        if (currentPaidMessagesToast != null && currentPaidMessagesToast.isUndoRunning() && currentPaidMessagesToast.isVisible()) {
            // toast with undo already ticking
            return true;
        }

        if (AlertsCreator.needsPaidMessageAlert(currentAccount, msg.getDialogId())) {
            // we already shown an alert
            return false;
        }
        final Long agreedTime = justAgreedToNotAskDialogs.get(msg.getDialogId());
        if (agreedTime != null && System.currentTimeMillis() - agreedTime > 1000 * 5) {
            // we already shown an alert: and agreed to not show it again
            return false;
        }

        final Integer count = sendingMessagesCount.get(msg.getDialogId());
        if (count != null && count >= 3) {
            return true;
        }

        if (payStars < 100) {
            return false;
        }

        return true;
    }

    public void beforeSendingMessage(MessageObject msg) {
        if (msg == null) return;
        if (msg.messageOwner == null) return;
        final long price = msg.messageOwner.paid_message_stars;
        if (price <= 0 || msg.isEphemeral()) return;

        final boolean needsUndo = needsUndoButton(msg, price);

        final int id = msg.getId();
        if (needsUndo) {
            sendingPaidMessagesIds.add(id);
        }
        showPaidMessageToast(
            msg.getDialogId(),
            msg,
            price,
            /* undo */ (messages) -> {
                if (!needsUndo) {
                    return;
                }
                SendMessagesHelper.getInstance(currentAccount).cancelSendingMessage(new ArrayList<>(messages));
            },
            /* send */ () -> {
                if (!needsUndo) {
                    return;
                }
                sendingPaidMessagesIds.remove(id);
                Runnable send = postponedPaidMessages.remove(id);
                if (send != null) {
                    send.run();
                }
            },
            needsUndo
        );
    }

    // returns true if request should be sent
    public boolean beforeSendingFinalRequest(TLObject req, MessageObject msg, Runnable send) {
        if (msg == null) return true;
        if (msg.messageOwner == null) return true;

        final int id = msg.getId();
        final long requestPrice = getAllowedPaidStars(req);

        if (requestPrice <= 0) return true;

        if (sendingPaidMessagesIds.remove(id)) {
            postponedPaidMessages.put(id, send);
            return false;
        }

        return true;
    }

    public boolean beforeSendingFinalRequest(TLObject req, ArrayList<MessageObject> messages, Runnable send) {
        if (messages == null || messages.isEmpty()) return true;

        final long requestPrice = getAllowedPaidStars(req);
        if (requestPrice <= 0) return true;

        final HashSet<Integer> finalIds = new HashSet<>();

        boolean postponing = false;
        for (MessageObject msg : messages) {
            final int id = msg.getId();
            finalIds.add(id);
            if (sendingPaidMessagesIds.remove(id)) {
                postponedPaidMessages.put(id, () -> {
                    for (int id2 : finalIds) {
                        sendingPaidMessagesIds.remove(id2);
                        postponedPaidMessages.remove(id2);
                    }
                    send.run();
                });
                postponing = true;
            }
        }
        return !postponing;
    }

    public static long getAllowedPaidStars(TLObject req) {
        if (req instanceof TLRPC.TL_messages_sendMessage) {
            return ((TLRPC.TL_messages_sendMessage) req).allow_paid_stars;
        } else if (req instanceof TLMethod_messages_sendMultiMedia) {
            return ((TLMethod_messages_sendMultiMedia) req).allow_paid_stars;
        } else if (req instanceof TLMethod_messages_sendInlineBotResult) {
            return ((TLMethod_messages_sendInlineBotResult) req).allow_paid_stars;
        } else if (req instanceof TLMethod_messages_forwardMessages) {
            return ((TLMethod_messages_forwardMessages) req).allow_paid_stars / ((TLMethod_messages_forwardMessages) req).id.size();
        } else if (req instanceof TLRPC.TL_messages_sendMedia) {
            return ((TLRPC.TL_messages_sendMedia) req).allow_paid_stars;
        }
        return 0;
    }

    public static long getPeer(TLObject req) {
        if (req instanceof TLRPC.TL_messages_sendMessage) {
            return DialogObject.getPeerDialogId(((TLRPC.TL_messages_sendMessage) req).peer);
        } else if (req instanceof TLMethod_messages_sendMultiMedia) {
            return DialogObject.getPeerDialogId(((TLMethod_messages_sendMultiMedia) req).peer);
        } else if (req instanceof TLMethod_messages_sendInlineBotResult) {
            return DialogObject.getPeerDialogId(((TLMethod_messages_sendInlineBotResult) req).peer);
        } else if (req instanceof TLMethod_messages_forwardMessages) {
            return DialogObject.getPeerDialogId(((TLMethod_messages_forwardMessages) req).to_peer);
        } else if (req instanceof TLRPC.TL_messages_sendMedia) {
            return DialogObject.getPeerDialogId(((TLRPC.TL_messages_sendMedia) req).peer);
        }
        return 0;
    }

    public void showPriceChangedToast(List<MessageObject> msgs) {
        if (msgs == null || msgs.isEmpty()) return;
        final MessageObject msg = msgs.get(0);
        final long dialogId = msg.getDialogId();
        if (dialogId >= 0) {
            MessagesController.getInstance(currentAccount).loadFullUser(MessagesController.getInstance(currentAccount).getUser(dialogId), 0, true);
        } else {
            MessagesController.getInstance(currentAccount).loadFullChat(-dialogId, 0, true);
        }
        final CharSequence text = StarsIntroActivity.replaceStars(TextUtils.concat(
            LocaleController.formatPluralString("PaidMessagesSendErrorToast1", (int) msg.messageOwner.errorAllowedPriceStars),
            " ",
            LocaleController.formatPluralString("PaidMessagesSendErrorToast2", (int) msg.messageOwner.errorNewPriceStars)
        ));
        BulletinFactory.of(LaunchActivity.getSafeLastFragment())
            .createSimpleBulletin(R.raw.error, text)
            .show();
    }

    public static boolean isEnoughAmount(int currentAccount, AmountUtils.Amount amount) {
        if (amount == null) {
            return true;
        }

        AmountUtils.Amount balance = getInstance(currentAccount, amount.currency).getBalanceAmount();
        return balance.asNano() >= amount.asNano();
    }

    public static void N0(StarsController owner, boolean[] zArr, String str, TLGen_ChatInvite chatInvite, boolean[] zArr2, Utilities.Callback2 callback2, Utilities.Callback callback) {
        owner.dispatchSubscribeToN0(zArr, str, chatInvite, zArr2, callback2, callback);
    }

    private void dispatchSubscribeToN0(boolean[] zArr, String str, TLGen_ChatInvite chatInvite, boolean[] zArr2, Utilities.Callback2 callback2, Utilities.Callback callback) {
        zArr[0] = true;
        payAfterConfirmed(str, chatInvite, new m16(zArr2, callback2, callback));
    }

        public void opex_lambda$buyGift$48(List list, Utilities.Callback2 callback2, TLGen_InputStorePaymentPurpose_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift, TLGen_StarsGiftOption tL_starsGiftOption, kw kwVar, Activity activity) {
        if (list.isEmpty()) {
            AndroidUtilities.runOnUIThread(new b70(callback2, (byte) 6));
            return;
        }
        n15 n15Var = (n15) list.get(0);
        k15 a = n15Var.a();
        if (a == null) {
            AndroidUtilities.runOnUIThread(new b70(callback2, (byte) 7));
            return;
        }
        tL_inputStorePaymentStarsGift.currency = a.c;
        tL_inputStorePaymentStarsGift.amount = (long) (Math.pow(10.0d, BillingController.getInstance().getCurrencyExp(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
        TLMethod_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLMethod_payments_canPurchaseStore();
        tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentStarsGift;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_canPurchaseStore, new qz(n15Var, kwVar, callback2, activity, (TLGen_InputStorePaymentPurpose) tL_inputStorePaymentStarsGift, list, (byte) 5));
    }

    public static void q0(StarsController owner, boolean[] zArr, NotificationCenter.NotificationCenterDelegate[] notificationCenterDelegateArr) {
        owner.dispatchGetStarGiftq0(zArr, notificationCenterDelegateArr);
    }

    private void dispatchGetStarGiftq0(boolean[] zArr, NotificationCenter.NotificationCenterDelegate[] notificationCenterDelegateArr) {
        zArr[0] = true;
        NotificationCenter.getInstance(this.currentAccount).removeObserver(notificationCenterDelegateArr[0], NotificationCenter.starGiftsLoaded);
    }

    public static void o1(StarsController owner, TLObject tLObject, MessageObject messageObject, TLGen_InputInvoice inputInvoice, Utilities.Callback callback, BulletinFactory bulletinFactory, TLRPC.TL_error tL_error) {
        owner.dispatchPayAfterConfirmedo1(tLObject, messageObject, inputInvoice, callback, bulletinFactory, tL_error);
    }

    private void dispatchPayAfterConfirmedo1(TLObject tLObject, MessageObject messageObject, TLGen_InputInvoice inputInvoice, Utilities.Callback callback, BulletinFactory bulletinFactory, TLRPC.TL_error tL_error) {
        if (tLObject instanceof TLGen_payments_PaymentForm_paymentFormStars) {
            payAfterConfirmed(messageObject, inputInvoice, (TLGen_payments_PaymentForm_paymentFormStars) tLObject, callback);
            return;
        }
        if (callback != null) {
            callback.run(Boolean.FALSE);
        }
        x93.u(R.string.UnknownErrorCode, new Object[]{tL_error != null ? tL_error.text : "FAILED_GETTING_FORM"}, bulletinFactory, R.raw.error);
    }

    public static void A0(StarsController owner, boolean[] zArr, Utilities.Callback2 callback2) {
        owner.dispatchSubscribeToA0(zArr, callback2);
    }

    private void dispatchSubscribeToA0(boolean[] zArr, Utilities.Callback2 callback2) {
        this.paymentFormOpened = false;
        if (zArr[0] || callback2 == null) {
            return;
        }
        callback2.run("cancelled", 0L);
        zArr[0] = true;
    }

    public static void j1(StarsController owner, TLObject tLObject) {
        owner.dispatchUpdateMediaPricej1(tLObject);
    }

    private void dispatchUpdateMediaPricej1(TLObject tLObject) {
        MessagesController.getInstance(this.currentAccount).opex_lambda$processUpdates$396((TLGen_Updates) tLObject, false);
    }

    public static void K0(StarsController owner, TLObject tLObject, Runnable runnable) {
        owner.dispatchGetBalanceK0(tLObject, runnable);
    }

    private void dispatchGetBalanceK0(TLObject tLObject, Runnable runnable) {
        boolean z;
        boolean z2;
        boolean z3 = !this.balanceLoaded;
        this.lastBalanceLoaded = System.currentTimeMillis();
        if (tLObject instanceof TLGen_payments_StarsStatus) {
            TLGen_payments_StarsStatus starsStatus = (TLGen_payments_StarsStatus) tLObject;
            MessagesController.getInstance(this.currentAccount).putUsers(starsStatus.users, false);
            MessagesController.getInstance(this.currentAccount).putChats(starsStatus.chats, false);
            if (!this.transactions[0].isEmpty() || this.loading[0]) {
                z = false;
            } else {
                ArrayList<TL_stars.StarsTransaction> arrayList = starsStatus.history;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    TL_stars.StarsTransaction starsTransaction = arrayList.get(i);
                    i++;
                    TL_stars.StarsTransaction starsTransaction2 = starsTransaction;
                    this.transactions[0].add(starsTransaction2);
                    this.transactions[starsTransaction2.amount.amount > 0 ? (char) 1 : (char) 2].add(starsTransaction2);
                }
                for (int i2 = 0; i2 < 3; i2++) {
                    this.transactionsExist[i2] = !this.transactions[i2].isEmpty() || this.transactionsExist[i2];
                    boolean[] zArr = this.endReached;
                    boolean z4 = (starsStatus.flags & 1) == 0;
                    zArr[i2] = z4;
                    if (z4) {
                        this.loading[i2] = false;
                    }
                    this.offset[i2] = zArr[i2] ? null : starsStatus.next_offset;
                }
                z = true;
            }
            if (this.subscriptions.isEmpty()) {
                this.subscriptions.addAll(starsStatus.subscriptions);
                this.subscriptionsLoading = false;
                this.subscriptionsOffset = starsStatus.subscriptions_next_offset;
                this.subscriptionsEndReached = (starsStatus.flags & 4) == 0;
                z2 = true;
            } else {
                z2 = false;
            }
            long j = this.balance.amount;
            TL_stars.StarsAmount starsAmount = starsStatus.balance;
            if (j != starsAmount.amount) {
                z3 = true;
            }
            this.balance = starsAmount;
            this.minus = 0L;
        } else {
            z = false;
            z2 = false;
        }
        this.balanceLoading = false;
        this.balanceLoaded = true;
        if (z3) {
            NotificationCenter.getInstance(this.currentAccount).opex_lambda$postNotificationNameOnUIThread$1(NotificationCenter.starBalanceUpdated, new Object[0]);
        }
        if (z) {
            NotificationCenter.getInstance(this.currentAccount).opex_lambda$postNotificationNameOnUIThread$1(NotificationCenter.starTransactionsLoaded, new Object[0]);
        }
        if (z2) {
            NotificationCenter.getInstance(this.currentAccount).opex_lambda$postNotificationNameOnUIThread$1(NotificationCenter.starSubscriptionsLoaded, new Object[0]);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public static void M0(StarsController owner, int i, TLObject tLObject) {
        owner.dispatchLoadTransactionsM0(i, tLObject);
    }

    private void dispatchLoadTransactionsM0(int i, TLObject tLObject) {
        this.loading[i] = false;
        if (tLObject instanceof TLGen_payments_StarsStatus) {
            TLGen_payments_StarsStatus starsStatus = (TLGen_payments_StarsStatus) tLObject;
            MessagesController.getInstance(this.currentAccount).putUsers(starsStatus.users, false);
            MessagesController.getInstance(this.currentAccount).putChats(starsStatus.chats, false);
            this.transactions[i].addAll(starsStatus.history);
            this.transactionsExist[i] = !this.transactions[i].isEmpty() || this.transactionsExist[i];
            boolean[] zArr = this.endReached;
            boolean z = (starsStatus.flags & 1) == 0;
            zArr[i] = z;
            this.offset[i] = z ? null : starsStatus.next_offset;
            updateBalance(starsStatus.balance);
            NotificationCenter.getInstance(this.currentAccount).opex_lambda$postNotificationNameOnUIThread$1(NotificationCenter.starTransactionsLoaded, new Object[0]);
        }
    }

    public static void m(StarsController owner, ArrayList arrayList, Integer num, Long l, ArrayList arrayList2, ArrayList arrayList3) {
        owner.dispatchLoadStarGiftsm(arrayList, num, l, arrayList2, arrayList3);
    }

    private void dispatchLoadStarGiftsm(ArrayList arrayList, Integer num, Long l, ArrayList arrayList2, ArrayList arrayList3) {
        MessagesController.getInstance(this.currentAccount).putUsers(arrayList2, true);
        MessagesController.getInstance(this.currentAccount).putChats(arrayList3, true);
        this.giftsCacheLoaded = true;
        this.gifts.clear();
        this.gifts.addAll(arrayList);
        this.birthdaySortedGifts.clear();
        this.birthdaySortedGifts.addAll(this.gifts);
        Collections.sort(this.birthdaySortedGifts, Comparator.comparingInt(new ce((byte) 12)).thenComparingInt(new ce((byte) 13)));
        this.sortedGifts.clear();
        this.sortedGifts.addAll(this.gifts);
        Collections.sort(this.sortedGifts, Comparator.comparingInt(new ce((byte) 14)));
        this.giftsHash = num.intValue();
        this.giftsRemoteTime = l.longValue();
        this.giftsLoading = false;
        NotificationCenter.getInstance(this.currentAccount).opex_lambda$postNotificationNameOnUIThread$1(NotificationCenter.starGiftsLoaded, new Object[0]);
        loadStarGifts();
    }

    public static void n1(Utilities.Callback callback, TLObject tLObject, TLRPC.TL_error tL_error, StarsController owner) {
        owner.dispatchGetResellingGiftFormn1(tLObject, tL_error, callback);
    }

    private void dispatchGetResellingGiftFormn1(TLObject tLObject, TLRPC.TL_error tL_error, Utilities.Callback callback) {
        if (tLObject instanceof TLGen_payments_PaymentForm_paymentFormStarGift) {
            callback.run((TLGen_payments_PaymentForm_paymentFormStarGift) tLObject);
        } else {
            bulletinError(tL_error, "NO_PAYMENT_FORM");
            callback.run(null);
        }
    }

    public static void h1(StarsController owner, boolean[] zArr, Utilities.Callback callback) {
        owner.dispatchOpenPaymentFormh1(zArr, callback);
    }

    private void dispatchOpenPaymentFormh1(boolean[] zArr, Utilities.Callback callback) {
        this.paymentFormOpened = false;
        if (zArr[0] || callback == null) {
            return;
        }
        callback.run("cancelled");
        zArr[0] = true;
    }

    public static void p0(StarsController owner, HashSet hashSet, Runnable runnable) {
        owner.dispatchBeforeSendingFinalRequestp0(hashSet, runnable);
    }

    private void dispatchBeforeSendingFinalRequestp0(HashSet hashSet, Runnable runnable) {
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            num.intValue();
            this.sendingPaidMessagesIds.remove(num);
            this.postponedPaidMessages.remove(num);
        }
        runnable.run();
    }


    public static void G(List list, Utilities.Callback2 callback2, TLGen_InputStorePaymentPurpose_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup, TLGen_StarsTopupOption tL_starsTopupOption, Activity activity) {
        if (list.isEmpty()) {
            FileLog.d("StarsController.buy queryProductDetails done: no products");
            AndroidUtilities.runOnUIThread(new b70(callback2, (byte) 13));
            return;
        }
        boolean z = false;
        n15 n15Var = (n15) list.get(0);
        k15 a = n15Var.a();
        if (a == null) {
            FileLog.d("StarsController.buy queryProductDetails done: no details");
            AndroidUtilities.runOnUIThread(new b70(callback2, (byte) 14));
            return;
        }
        tL_inputStorePaymentStarsTopup.currency = a.c;
        tL_inputStorePaymentStarsTopup.amount = (long) (Math.pow(10.0d, BillingController.getInstance().getCurrencyExp(tL_starsTopupOption.currency)) * (a.b / 1000000.0d));
        BillingController.getInstance().addResultListener(n15Var.c, new yj(callback2, (byte) 20));
        BillingController.getInstance().setOnCanceled(new b70(callback2, (byte) 15));
        FileLog.d("StarsController.buy launchBillingFlow");
        BillingController billingController = BillingController.getInstance();
        AccountInstance accountInstance = AccountInstance.getInstance(UserConfig.selectedAccount);
        ni3 ni3Var = new ni3((byte) 9, z);
        ni3Var.I((n15) list.get(0));
        hw hwVar = ni3Var.d();
        BillingFlowParams.ProductDetailsParams productDetailsParams = BillingFlowParams.ProductDetailsParams.newBuilder().setProductDetails(com.android.billingclient.api.OpexgramProductDetailsFactory.fromJsonUnchecked(hwVar.a.a)).setOfferToken(hwVar.b).build();
        billingController.launchBillingFlow(activity, accountInstance, tL_inputStorePaymentStarsTopup, Collections.singletonList(productDetailsParams));
    }


public static void X(org.telegram.ui.Stars.StarsController p0, boolean p1, int p2) {
        p0.dispatchBeforeSendingMessageX(p1, p2);
    }


    public static void I0(MessagesStorage storage, ArrayList<TL_stars.StarGift> result, ArrayList<TLGen_Chat> chats, ArrayList<TLGen_User> users, Utilities.Callback5<ArrayList<TL_stars.StarGift>, Integer, Long, ArrayList<TLGen_User>, ArrayList<TLGen_Chat>> whenDone) {
        final SQLiteDatabase db = storage.getDatabase();
        int hash = 0;
        long time = 0;
        SQLiteCursor cursor = null;
        try {
            cursor = db.queryFinalized("SELECT data, hash, time FROM star_gifts2 ORDER BY pos ASC");
            while (cursor.next()) {
                final NativeByteBuffer data = cursor.byteBufferValue(0);
                if (data != null) {
                    TL_stars.StarGift gift = TL_stars.StarGift.TLdeserialize(data, data.readInt32(false), false);
                    if (gift != null) {
                        result.add(gift);
                    }
                    data.reuse();
                    hash = (int) cursor.longValue(1);
                    time = cursor.longValue(2);
                }
            }

            final ArrayList<Long> usersToLoad = new ArrayList<>();
            final ArrayList<Long> chatsToLoad = new ArrayList<>();
            for (int i = 0, size = result.size(); i < size; i++) {
                TL_stars.StarGift starGift = result.get(i);
                if (starGift.released_by != null) {
                    final long dialogId = DialogObject.getPeerDialogId(starGift.released_by);
                    if (dialogId > 0) {
                        usersToLoad.add(dialogId);
                    } else if (dialogId < 0) {
                        chatsToLoad.add(-dialogId);
                    }
                }
            }

            if (!chatsToLoad.isEmpty()) {
                storage.getChatsInternal(TextUtils.join(",", chatsToLoad), chats);
            }
            if (!usersToLoad.isEmpty()) {
                storage.getUsersInternal(usersToLoad, users);
            }
        } catch (Exception e) {
            FileLog.e(e);
        } finally {
            if (cursor != null) {
                cursor.dispose();
            }
        }
        final int finalHash = hash;
        final long finalTime = time;
        AndroidUtilities.runOnUIThread(() -> {
            whenDone.run(result, finalHash, finalTime, users, chats);
        });
    }


    public static void P0(StarsController owner, boolean[] zArr, String str, TLGen_ChatInvite chatInvite, Utilities.Callback2 callback2) {
        owner.dispatchPayAfterConfirmedP0(zArr, str, chatInvite, callback2);
    }

    private void dispatchPayAfterConfirmedP0(boolean[] zArr, String str, TLGen_ChatInvite chatInvite, Utilities.Callback2 callback2) {
        zArr[0] = true;
        payAfterConfirmed(str, chatInvite, new n7(callback2, (byte) 5));
    }


    public static void w(StarsController owner, AlertDialog alertDialog, TLObject tLObject, TLGen_InputSavedStarGift inputSavedStarGift, Utilities.Callback callback) {
        owner.dispatchGetUserStarGiftw(alertDialog, tLObject, inputSavedStarGift, callback);
    }

    private void dispatchGetUserStarGiftw(AlertDialog alertDialog, TLObject tLObject, TLGen_InputSavedStarGift inputSavedStarGift, Utilities.Callback callback) {
        TLGen_SavedStarGift savedStarGift;
        alertDialog.dismiss();
        if (tLObject instanceof TLGen_payments_SavedStarGifts) {
            TLGen_payments_SavedStarGifts tL_payments_savedStarGifts = (TLGen_payments_SavedStarGifts) tLObject;
            MessagesController.getInstance(this.currentAccount).putUsers(tL_payments_savedStarGifts.users, false);
            MessagesController.getInstance(this.currentAccount).putChats(tL_payments_savedStarGifts.chats, false);
            for (int i = 0; i < tL_payments_savedStarGifts.gifts.size(); i++) {
                savedStarGift = tL_payments_savedStarGifts.gifts.get(i);
                if (((inputSavedStarGift instanceof TLGen_InputSavedStarGift_inputSavedStarGiftUser) && ((TLGen_InputSavedStarGift_inputSavedStarGiftUser) inputSavedStarGift).msg_id == savedStarGift.msg_id) || ((inputSavedStarGift instanceof TLGen_InputSavedStarGift_inputSavedStarGiftChat) && ((TLGen_InputSavedStarGift_inputSavedStarGiftChat) inputSavedStarGift).saved_id == savedStarGift.saved_id)) {
                    break;
                }
            }
        }
        savedStarGift = null;
        callback.run(savedStarGift);
    }


    public static /* synthetic */ void opex_lambda$buyGift$47(n15 n15Var, kw kwVar, Utilities.Callback2 callback2, Activity activity, TLGen_InputStorePaymentPurpose_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift, List list, TLObject tLObject, TLRPC.TL_error tL_error) {
        AndroidUtilities.runOnUIThread(new tz(tLObject, n15Var, kwVar, callback2, activity, (TLGen_InputStorePaymentPurpose) tL_inputStorePaymentStarsGift, list, tL_error, (byte) 8));
    }


    public static /* synthetic */ void opex_lambda$buyGiveaway$60(n15 n15Var, kw kwVar, Utilities.Callback2 callback2, Activity activity, TLGen_InputStorePaymentPurpose_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway, List list, TLObject tLObject, TLRPC.TL_error tL_error) {
        AndroidUtilities.runOnUIThread(new tz(tLObject, n15Var, kwVar, callback2, activity, (TLGen_InputStorePaymentPurpose) tL_inputStorePaymentStarsGiveaway, list, tL_error, (byte) 9));
    }


    private void dispatchBeforeSendingMessageX(boolean z, int i) {
        if (z) {
            this.sendingPaidMessagesIds.remove(Integer.valueOf(i));
            Runnable remove = this.postponedPaidMessages.remove(Integer.valueOf(i));
            if (remove != null) {
                remove.run();
            }
        }
    }


    public static void y1(StarsController owner, AlertDialog alertDialog, TLGen_InputSavedStarGift inputSavedStarGift, Utilities.Callback callback, TLObject tLObject, TLRPC.TL_error tL_error) {
        owner.dispatchGetUserStarGifty1(alertDialog, inputSavedStarGift, callback, tLObject, tL_error);
    }

    private void dispatchGetUserStarGifty1(AlertDialog alertDialog, TLGen_InputSavedStarGift inputSavedStarGift, Utilities.Callback callback, TLObject tLObject, TLRPC.TL_error tL_error) {
        AndroidUtilities.runOnUIThread(new v65(this, alertDialog, tLObject, inputSavedStarGift, callback, (byte) 12));
    }


    public static void W(StarsController owner, MessageObject messageObject, TLGen_InputInvoice_inputInvoiceMessage tL_inputInvoiceMessage, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        owner.dispatchPayW(messageObject, tL_inputInvoiceMessage, runnable, tLObject, tL_error);
    }

    private void dispatchPayW(MessageObject messageObject, TLGen_InputInvoice_inputInvoiceMessage tL_inputInvoiceMessage, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        AndroidUtilities.runOnUIThread(new s16((Object) this, (Object) tLObject, (Object) messageObject, (Object) tL_inputInvoiceMessage, (Object) runnable, (Object) tL_error, (byte) 3));
    }


public static void D(org.telegram.ui.Stars.StarsController p0, org.telegram.tgnet.TLObject p1, org.telegram.messenger.MessageObject p2, long p3, java.lang.Runnable p4) {
        p0.dispatchUpdateMediaPriceD(p1, p2, p3, p4);
    }


public static void h(org.telegram.ui.Stars.StarsController p0, org.telegram.messenger.Utilities.Callback2 p1, long p2, java.lang.Object p3, org.telegram.tgnet.TLRPC.TL_textWithEntities p4) {
        p0.dispatchBuyPremiumGifth(p1, p2, p3, p4);
    }


public static void e1(org.telegram.ui.ProfileActivity p0, org.telegram.tgnet.tl.TL_stars.StarGift p1, android.text.SpannableStringBuilder p2, long p3, java.lang.String p4) {
        org.telegram.ui.Stars.StarsController.dispatchBuyStarGifte1(p0, p1, p2, p3, p4);
    }


    private void dispatchUpdateMediaPriceD(TLObject tLObject, MessageObject messageObject, long j, Runnable runnable) {
        if (!(tLObject instanceof TLGen_messages_Messages_messages)) {
            runnable.run();
            return;
        }
        TLGen_messages_Messages_messages tL_messages_messages = (TLGen_messages_Messages_messages) tLObject;
        MessagesController.getInstance(this.currentAccount).putUsers(tL_messages_messages.users, false);
        MessagesController.getInstance(this.currentAccount).putChats(tL_messages_messages.chats, false);
        if (tL_messages_messages.messages.size() != 1 || !(tL_messages_messages.messages.get(0) instanceof TLRPC.TL_message) || !(tL_messages_messages.messages.get(0).media instanceof TLRPC.TL_messageMediaPaidMedia)) {
            runnable.run();
        } else {
            messageObject.messageOwner = tL_messages_messages.messages.get(0);
            updateMediaPrice(messageObject, j, runnable, true);
        }
    }


    private void dispatchBuyPremiumGifth(Utilities.Callback2 callback2, long j, Object obj, TLRPC.TL_textWithEntities tL_textWithEntities) {
        if (balanceAvailable()) {
            buyPremiumGift(j, obj, tL_textWithEntities, callback2);
            return;
        }
        bulletinError("NO_BALANCE");
        if (callback2 != null) {
            callback2.run(Boolean.FALSE, null);
        }
    }


    private static void dispatchBuyStarGifte1(ProfileActivity profileActivity, TL_stars.StarGift starGift, CharSequence charSequence, long j, String str) {
        AndroidUtilities.runOnUIThread(new l26(profileActivity, (byte) 0), 200L);
        BulletinFactory of = BulletinFactory.of(profileActivity);
        TLRPC.Document document = starGift.sticker;
        String string = LocaleController.getString(R.string.StarsGiftCompleted);
        if (charSequence == null) {
            charSequence = AndroidUtilities.replaceTags(LocaleController.formatPluralString("StarsGiftCompletedChannelText", (int) j, str));
        }
        of.createEmojiBulletin(document, string, charSequence).show(false);
    }


    public static void B0(StarsController owner, MessageObject messageObject, long j, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        owner.dispatchUpdateMediaPriceB0(messageObject, j, runnable, tLObject, tL_error);
    }

    private void dispatchUpdateMediaPriceB0(MessageObject messageObject, long j, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        AndroidUtilities.runOnUIThread(new z10(this, tLObject, messageObject, j, runnable));
    }


    public static void S1(Utilities.Callback callback, boolean[] zArr, Utilities.Callback2 callback2, Long l, Boolean bool) {
        if (callback != null) {
            callback.run(Boolean.TRUE);
        }
        zArr[0] = true;
        if (callback2 != null) {
            callback2.run(bool.booleanValue() ? "paid" : "failed", l);
        }
    }


    public static void X1(Utilities.Callback callback, boolean[] zArr, Utilities.Callback2 callback2, Long l, Boolean bool) {
        dispatchSubscribeToX1(zArr, callback2, callback, l, bool);
    }

    private static void dispatchSubscribeToX1(boolean[] zArr, Utilities.Callback2 callback2, Utilities.Callback callback, Long l, Boolean bool) {
        zArr[0] = true;
        if (callback2 != null) {
            callback2.run(bool.booleanValue() ? "paid" : "failed", l);
        }
        if (callback != null) {
            callback.run(Boolean.TRUE);
        }
    }


    public static void a1(StarsController owner, MessageObject messageObject, TLGen_InputInvoice inputInvoice, Utilities.Callback callback, BulletinFactory bulletinFactory, TLObject tLObject, TLRPC.TL_error tL_error) {
        owner.dispatchPayAfterConfirmeda1(messageObject, inputInvoice, callback, bulletinFactory, tLObject, tL_error);
    }

    private void dispatchPayAfterConfirmeda1(MessageObject messageObject, TLGen_InputInvoice inputInvoice, Utilities.Callback callback, BulletinFactory bulletinFactory, TLObject tLObject, TLRPC.TL_error tL_error) {
        AndroidUtilities.runOnUIThread(new p20((Object) this, (Object) tLObject, (Object) messageObject, (Object) inputInvoice, (Object) callback, (Object) bulletinFactory, (Object) tL_error, (byte) 13));
    }


    public static void opex_lambda$buyGiveaway$59(TLObject tLObject, n15 n15Var, kw kwVar, Utilities.Callback2 callback2, Activity activity, TLGen_InputStorePaymentPurpose_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway, List list, TLRPC.TL_error tL_error) {
        if (TLGen_Bool.boolTrue.is(tLObject)) {
            BillingController.getInstance().addResultListener(n15Var.c, new y16(kwVar, callback2, (byte) 1));
            BillingController.getInstance().setOnCanceled(new b70(callback2, (byte) 4));
            BillingController billingController = BillingController.getInstance();
            AccountInstance accountInstance = AccountInstance.getInstance(UserConfig.selectedAccount);
            ni3 ni3Var = new ni3((byte) 9, false);
            ni3Var.I((n15) list.get(0));
            billingController.launchBillingFlow(activity, accountInstance, tL_inputStorePaymentStarsGiveaway, Collections.singletonList(com.android.billingclient.api.BillingFlowParams.ProductDetailsParams.newBuilder().setProductDetails(com.android.billingclient.api.OpexgramProductDetailsFactory.fromJsonUnchecked(ni3Var.d().a.a)).setOfferToken(ni3Var.d().b).build()));
            return;
        }
        if (TLGen_Bool.boolFalse.is(tLObject)) {
            if (callback2 != null) {
                callback2.run(Boolean.FALSE, "PURCHASE_FORBIDDEN");
            }
        } else if (callback2 != null) {
            callback2.run(Boolean.FALSE, tL_error != null ? tL_error.text : "SERVER_ERROR");
        }
    }


    public static void T1(ProfileActivity profileActivity) {
        SharedMediaLayout sharedMediaLayout = profileActivity.sharedMediaLayout;
        if (sharedMediaLayout != null) {
            sharedMediaLayout.scrollToPage(14);
            profileActivity.scrollToSharedMedia();
        }
    }


    public static void opex_lambda$buyGift$46(TLObject tLObject, n15 n15Var, kw kwVar, Utilities.Callback2 callback2, Activity activity, TLGen_InputStorePaymentPurpose_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift, List list, TLRPC.TL_error tL_error) {
        if (TLGen_Bool.boolTrue.is(tLObject)) {
            BillingController.getInstance().addResultListener(n15Var.c, new y16(kwVar, callback2, (byte) 0));
            BillingController.getInstance().setOnCanceled(new b70(callback2, (byte) 10));
            BillingController billingController = BillingController.getInstance();
            AccountInstance accountInstance = AccountInstance.getInstance(UserConfig.selectedAccount);
            ni3 ni3Var = new ni3((byte) 9, false);
            ni3Var.I((n15) list.get(0));
            billingController.launchBillingFlow(activity, accountInstance, tL_inputStorePaymentStarsGift, Collections.singletonList(com.android.billingclient.api.BillingFlowParams.ProductDetailsParams.newBuilder().setProductDetails(com.android.billingclient.api.OpexgramProductDetailsFactory.fromJsonUnchecked(ni3Var.d().a.a)).setOfferToken(ni3Var.d().b).build()));
            return;
        }
        if (TLGen_Bool.boolFalse.is(tLObject)) {
            if (callback2 != null) {
                callback2.run(Boolean.FALSE, "PURCHASE_FORBIDDEN");
            }
        } else if (callback2 != null) {
            callback2.run(Boolean.FALSE, tL_error != null ? tL_error.text : "SERVER_ERROR");
        }
    }


    public static void w1(StarsController owner, TLObject tLObject, long j, long j2, boolean z) {
        owner.dispatchStopPaidMessagesw1(tLObject, j, j2, z);
    }

    private void dispatchStopPaidMessagesw1(TLObject tLObject, long j, long j2, boolean z) {
        TLGen_PeerSettings peerSettings;
        if (TLGen_Bool.boolTrue.is(tLObject)) {
            if (j != 0) {
                processUpdateMonoForumNoPaidException(-j, j2, z);
                return;
            }
            TLGen_UserFull userFull = MessagesController.getInstance(this.currentAccount).getUserFull(j2);
            if (userFull != null && (peerSettings = userFull.settings) != null) {
                peerSettings.flags &= -16385;
                peerSettings.charge_paid_message_stars = 0L;
            }
            MessagesController.getNotificationsSettings(this.currentAccount).edit().putLong(x93.h(j2, "dialog_bar_paying_"), 0L).apply();
            MessagesController.getInstance(this.currentAccount).loadPeerSettings(MessagesController.getInstance(this.currentAccount).getUser(Long.valueOf(j2)), MessagesController.getInstance(this.currentAccount).getChat(Long.valueOf(-j2)), true);
            ContactsController.getInstance(this.currentAccount).loadPrivacySettings(true);
            NotificationCenter.getInstance(this.currentAccount).opex_lambda$postNotificationNameOnUIThread$1(NotificationCenter.messagesFeeUpdated, Long.valueOf(j2));
        }
    }

    public static void z1(org.telegram.ui.Stars.StarsController owner, android.app.Activity activity, long amount, java.lang.String purpose) {
        owner.showStarsTopupInternal(activity, amount, purpose);
    }

    public static void M1(org.telegram.messenger.Utilities.Callback2 done, java.lang.Long amount, java.lang.Boolean status) {
        if (done != null) {
            done.run(amount, status);
        }
    }


public static void E1(org.telegram.messenger.Utilities.Callback2 p0, TLGen_InputStorePaymentPurpose_inputStorePaymentStarsTopup p1, TLGen_StarsTopupOption p2, android.app.Activity p3, org.telegram.ui.Opexgram.kw p4, java.util.List p5) {
        org.telegram.ui.Stars.StarsController.opex_lambda$buy$36(p0, p1, p2, p3, p4, p5);
    }


public static void d(org.telegram.ui.Stars.StarsController p0, boolean p1, java.util.HashSet p2) {
        p0.opex_lambda$beforeSendingMessage$151(p1, p2);
    }




    /* JADX INFO: Access modifiers changed from: private */
    public static void opex_lambda$buyGiveaway$56(kw kwVar, Utilities.Callback2 callback2, kw kwVar2) {
        int i = kwVar.a;
        boolean z = i == 0;
        AndroidUtilities.runOnUIThread(new o16(callback2, z, z ? null : BillingController.getResponseCodeString(i), (byte) 2));
    }




    /* JADX INFO: Access modifiers changed from: private */
    public static void opex_lambda$buyGift$43(kw kwVar, Utilities.Callback2 callback2, kw kwVar2) {
        int i = kwVar.a;
        boolean z = i == 0;
        AndroidUtilities.runOnUIThread(new o16(callback2, z, z ? null : BillingController.getResponseCodeString(i), (byte) 1));
    }




    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void opex_lambda$buyPremiumGift$116(boolean[] zArr, long j, Object obj, TLRPC.TL_textWithEntities tL_textWithEntities, Utilities.Callback2 callback2) {
        zArr[0] = true;
        buyPremiumGift(j, obj, tL_textWithEntities, callback2);
    }




    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void opex_lambda$beforeSendingMessage$151(boolean z, HashSet hashSet) {
        if (z) {
            SendMessagesHelper.getInstance(this.currentAccount).cancelSendingMessage(new ArrayList(hashSet));
        }
    }




    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void opex_lambda$buy$36(Utilities.Callback2 callback2, TLGen_InputStorePaymentPurpose_inputStorePaymentStarsTopup tLRPC$TL_inputStorePaymentStarsTopup, TLGen_StarsTopupOption tL_stars$TL_starsTopupOption, Activity activity, kw kwVar, List list) {
        AndroidUtilities.runOnUIThread(new v65(list, callback2, tLRPC$TL_inputStorePaymentStarsTopup, tL_stars$TL_starsTopupOption, activity, (byte) 11));
    }






    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void opex_lambda$buyGiveaway$55(Utilities.Callback2 callback2, boolean z, String str) {
        callback2.run(Boolean.valueOf(z), str);
    }




    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void opex_lambda$buyGift$42(Utilities.Callback2 callback2, boolean z, String str) {
        callback2.run(Boolean.valueOf(z), str);
    }




    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void opex_lambda$buy$31(Utilities.Callback2 callback2, boolean z, String str) {
        callback2.run(Boolean.valueOf(z), str);
    }
}
