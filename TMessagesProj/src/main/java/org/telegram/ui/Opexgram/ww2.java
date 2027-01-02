package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;
import android.database.Cursor;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import androidx.appcompat.widget.SearchView;
import androidx.cursoradapter.widget.CursorAdapter;

public final class ww2 implements AdapterView.OnItemSelectedListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ww2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        pl1 pl1Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i != -1 && (pl1Var = ((cx2) obj).c) != null) {
                    pl1Var.setListSelectionHidden(false);
                    break;
                }
                break;
            default:
                SearchView searchView = (SearchView) obj;
                EditText input = searchView.findViewById(androidx.appcompat.R.id.search_src_text);
                CharSequence query = input.getText();
                CursorAdapter suggestions = searchView.getSuggestionsAdapter();
                Cursor cursor = suggestions.getCursor();
                if (cursor != null) {
                    if (cursor.moveToPosition(i)) {
                        CharSequence suggestion = suggestions.convertToString(cursor);
                        if (suggestion != null) {
                            query = suggestion;
                        }
                    }
                    input.setText(query);
                    input.setSelection(query.length());
                }
                break;
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
        byte b = this.a;
    }

    private final void a(AdapterView adapterView) {
    }

    private final void b(AdapterView adapterView) {
    }
}
