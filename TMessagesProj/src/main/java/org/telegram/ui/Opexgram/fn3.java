package org.telegram.ui.Opexgram;

import android.content.Context;
import android.view.View;

import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.UsersSelectActivity;

public final class fn3 extends UsersSelectActivity {
    public fn3(boolean include, java.util.ArrayList<Long> dialogs, int flags) {
        super(include, dialogs, flags);
    }

    @Override
    public final View createView(Context context) {
        View view = super.createView(context);
        this.getActionBar().setTitle(LocaleController.getString(R.string.SelectChats));
        return view;
    }
}
