package org.telegram.ui.Wallet;

import org.telegram.tgnet.tl.TL_wallet;

/* loaded from: classes4.dex */
public final /* synthetic */ class h implements GramWalletStaking.Check, GramWalletStaking.ActionOf, GramWalletStaking.AmountOf {
    public final /* synthetic */ byte a;

    public /* synthetic */ h(byte b) {
        this.a = b;
    }

    @Override // org.telegram.ui.Wallet.GramWalletStaking.AmountOf
    public final long amount(TL_wallet.walletStakingPrepared walletstakingprepared) {
        long opex_lambda$unstake$6;
        long opex_lambda$stake$3;
        switch (this.a) {
            case 2:
                opex_lambda$unstake$6 = GramWalletStaking.opex_lambda$unstake$6(walletstakingprepared);
                return opex_lambda$unstake$6;
            default:
                opex_lambda$stake$3 = GramWalletStaking.opex_lambda$stake$3(walletstakingprepared);
                return opex_lambda$stake$3;
        }
    }

    @Override // org.telegram.ui.Wallet.GramWalletStaking.Check
    /* renamed from: run, reason: collision with other method in class */
    public final String check(TL_wallet.walletStakingPrepared walletstakingprepared) {
        String opex_lambda$unstake$4;
        opex_lambda$unstake$4 = GramWalletStaking.opex_lambda$unstake$4(walletstakingprepared);
        return opex_lambda$unstake$4;
    }

    @Override // org.telegram.ui.Wallet.GramWalletStaking.ActionOf
    /* renamed from: run, reason: collision with other method in class */
    public final TL_wallet.WalletStakingAction action(TL_wallet.walletStakingPrepared walletstakingprepared) {
        TL_wallet.WalletStakingAction opex_lambda$unstake$5;
        TL_wallet.WalletStakingAction opex_lambda$stake$2;
        switch (this.a) {
            case 1:
                opex_lambda$unstake$5 = GramWalletStaking.opex_lambda$unstake$5(walletstakingprepared);
                return opex_lambda$unstake$5;
            default:
                opex_lambda$stake$2 = GramWalletStaking.opex_lambda$stake$2(walletstakingprepared);
                return opex_lambda$stake$2;
        }
    }
}
