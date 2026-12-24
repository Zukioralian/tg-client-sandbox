package org.telegram.ui.Wallet;

import org.telegram.tgnet.tl.TL_wallet;

/* loaded from: classes4.dex */
public final /* synthetic */ class h implements GramWalletStaking.Check, GramWalletStaking.ActionOf, GramWalletStaking.AmountOf {
    public final /* synthetic */ byte a;

    public /* synthetic */ h(byte b) {
        this.a = b;
    }

    @Override // org.telegram.ui.Wallet.GramWalletStaking.AmountOf
    public final long run(TL_wallet.walletStakingPrepared walletstakingprepared) {
        long lambda$unstake$6;
        long lambda$stake$3;
        switch (this.a) {
            case 2:
                lambda$unstake$6 = GramWalletStaking.lambda$unstake$6(walletstakingprepared);
                return lambda$unstake$6;
            default:
                lambda$stake$3 = GramWalletStaking.lambda$stake$3(walletstakingprepared);
                return lambda$stake$3;
        }
    }

    @Override // org.telegram.ui.Wallet.GramWalletStaking.Check
    /* renamed from: run, reason: collision with other method in class */
    public final String mo27run(TL_wallet.walletStakingPrepared walletstakingprepared) {
        String lambda$unstake$4;
        lambda$unstake$4 = GramWalletStaking.lambda$unstake$4(walletstakingprepared);
        return lambda$unstake$4;
    }

    @Override // org.telegram.ui.Wallet.GramWalletStaking.ActionOf
    /* renamed from: run, reason: collision with other method in class */
    public final TL_wallet.WalletStakingAction mo28run(TL_wallet.walletStakingPrepared walletstakingprepared) {
        TL_wallet.WalletStakingAction lambda$unstake$5;
        TL_wallet.WalletStakingAction lambda$stake$2;
        switch (this.a) {
            case 1:
                lambda$unstake$5 = GramWalletStaking.lambda$unstake$5(walletstakingprepared);
                return lambda$unstake$5;
            default:
                lambda$stake$2 = GramWalletStaking.lambda$stake$2(walletstakingprepared);
                return lambda$stake$2;
        }
    }
}
