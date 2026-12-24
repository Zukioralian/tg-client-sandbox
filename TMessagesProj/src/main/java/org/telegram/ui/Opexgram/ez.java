package org.telegram.ui.Opexgram;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.EditTextBoldCursor;

public final /* synthetic */ class ez implements AlertDialog.OnButtonClickListener, m01 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ez(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ ez(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    @Override
    public final void accept(Object obj) {
        gg ggVar = (gg) this.c;
        ((zk3) obj).F(ggVar.b, (uk3) ggVar.c, (my2) this.d, (de3) this.e, this.b);
    }

    @Override
    public final void onClick(AlertDialog alertDialog, int i) {
        if (this.a == 5) {
            hc4 hc4Var = (hc4) this.c;
            String command = ((EditTextBoldCursor) this.d).getText().toString();
            String desc = ((EditTextBoldCursor) this.e).getText().toString();
            ArrayList arrayList = hc4Var.a;
            if (hc4Var.e) {
                String lowerCase;
                if (command == null) {
                    lowerCase = "";
                } else {
                    lowerCase = command.trim().toLowerCase(Locale.ROOT);
                    while (lowerCase.startsWith("/")) {
                        lowerCase = lowerCase.substring(1);
                    }
                }
                String description = desc == null ? "" : desc.trim();
                if (!TextUtils.isEmpty(lowerCase) && lowerCase.length() <= 32) {
                    int i3 = 0;
                    boolean valid = true;
                    while (i3 < lowerCase.length()) {
                        char ch = lowerCase.charAt(i3);
                        if (!((ch >= 'a' && ch <= 'z') || (ch >= '0' && ch <= '9') || ch == '_')) {
                            valid = false;
                            break;
                        }
                        i3++;
                    }
                    if (valid) {
                        if (description.length() > 256) {
                            BulletinFactory.of(hc4Var).createErrorBulletin(
                                    LocaleController.formatString(R.string.OpexgramBotDescriptionTooLong, 256)).show();
                            return;
                        }
                        int i5 = this.b;
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            if (i4 != i5 && lowerCase.equals(((TLRPC.BotCommand) arrayList.get(i4)).command)) {
                                w80.w(BulletinFactory.of(hc4Var), R.string.OpexgramBotCommandExists);
                                return;
                            }
                        }
                        TLRPC.TL_botCommand botCommand;
                        if (i5 < 0 || i5 >= arrayList.size()) {
                            botCommand = new TLRPC.TL_botCommand();
                            arrayList.add(botCommand);
                        } else {
                            botCommand = (TLRPC.TL_botCommand) arrayList.get(i5);
                        }
                        botCommand.command = lowerCase;
                        botCommand.description = description;
                        hc4Var.i();
                        return;
                    }
                }
                w80.w(BulletinFactory.of(hc4Var), R.string.OpexgramBotCommandInvalid);
            }
        }
    }
}
