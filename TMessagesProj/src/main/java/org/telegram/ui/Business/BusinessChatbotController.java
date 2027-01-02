package org.telegram.ui.Business;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.*;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

public class BusinessChatbotController {
    public static void a(BusinessChatbotController owner, TLObject response, org.telegram.tgnet.TLRPC.TL_error error) {
        org.telegram.messenger.AndroidUtilities.runOnUIThread(new org.telegram.ui.Opexgram.v20(owner, response, (byte) 9));
    }

    private static volatile BusinessChatbotController[] Instance = new BusinessChatbotController[UserConfig.MAX_ACCOUNT_COUNT];
    private static final Object[] lockObjects = new Object[UserConfig.MAX_ACCOUNT_COUNT];
    static {
        for (int i = 0; i < UserConfig.MAX_ACCOUNT_COUNT; i++) {
            lockObjects[i] = new Object();
        }
    }
    public static BusinessChatbotController getInstance(int num) {
        BusinessChatbotController localInstance = Instance[num];
        if (localInstance == null) {
            synchronized (lockObjects[num]) {
                localInstance = Instance[num];
                if (localInstance == null) {
                    Instance[num] = localInstance = new BusinessChatbotController(num);
                }
            }
        }
        return localInstance;
    }

    private final int currentAccount;
    private BusinessChatbotController(int account) {
        this.currentAccount = account;
    }

    private long lastTime;
    private TLGen_account_ConnectedBots value;
    private ArrayList<Utilities.Callback<TLGen_account_ConnectedBots>> callbacks = new ArrayList<>();
    private boolean loading, loaded;

    public TLGen_account_ConnectedBots getValue() {
        return value;
    }

    public void load(Utilities.Callback<TLGen_account_ConnectedBots> callback) {
        if (callback != null) callbacks.add(callback);
        if (loading) return;
        if (System.currentTimeMillis() - lastTime > 1000 * 60 || !loaded) {
            loading = true;
            ConnectionsManager.getInstance(currentAccount).sendRequest(new TLMethod_account_getConnectedBots(), (res, err) -> AndroidUtilities.runOnUIThread(() -> {
                loading = false;
                value = res instanceof TLGen_account_ConnectedBots ? (TLGen_account_ConnectedBots) res : null;
                if (value != null) {
                    MessagesController.getInstance(currentAccount).putUsers(value.users, false);
                }
                lastTime = System.currentTimeMillis();
                loaded = true;

                notifyUpdate();
            }));
        } else if (loaded) {
            notifyUpdate();
        }
    }

    public void notifyUpdate() {
        for (int i = 0; i < callbacks.size(); ++i) {
            if (callbacks.get(i) != null) {
                callbacks.get(i).run(value);
            }
        }
        callbacks.clear();

        NotificationCenter.getInstance(currentAccount).postNotificationName(NotificationCenter.updatedChatbot);
    }

    public void invalidate(boolean reload) {
        loaded = false;
        if (reload) {
            load(null);
        }
    }


        public /* synthetic */ void opex_lambda$load$0(TLObject tLObject) {
        this.loading = false;
        TLGen_account_ConnectedBots connectedbots = tLObject instanceof TLGen_account_ConnectedBots ? (TLGen_account_ConnectedBots) tLObject : null;
        this.value = connectedbots;
        if (connectedbots != null) {
            MessagesController.getInstance(this.currentAccount).putUsers(this.value.users, false);
        }
        this.lastTime = System.currentTimeMillis();
        this.loaded = true;
        notifyUpdate();
    }
}
