package org.telegram.ui.Opexgram;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.Premium.boosts.BoostRepository;
import org.telegram.ui.bots.BotBiometry;

/* loaded from: classes2.dex */
public final /* synthetic */ class pz implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Utilities.Callback b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ pz(ArrayList arrayList, HashMap hashMap, Utilities.Callback callback) {
        this.a = (byte) 2;
        this.d = arrayList;
        this.c = hashMap;
        this.b = callback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Utilities.Callback callback = this.b;
        HashMap hashMap = this.c;
        ArrayList arrayList = this.d;
        switch (b) {
            case 0:
                BoostRepository.opex_lambda$loadCountries$29(callback, hashMap, arrayList);
                break;
            case 1:
                BoostRepository.opex_lambda$loadCountriesForPolls$26(callback, hashMap, arrayList);
                break;
            default:
                BotBiometry.opex_lambda$getBots$3(arrayList, hashMap, callback);
                break;
        }
    }

    public /* synthetic */ pz(Utilities.Callback callback, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = callback;
        this.c = hashMap;
        this.d = arrayList;
    }
}
