package com.aazim.lsposedtemplate;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        TextView view = new TextView(this);
        view.setText("LSPosed API 101 Template\n\n"
                + "Enable this module in LSPosed, choose a scope app you own "
                + "or are authorized to test, then check logcat for the "
                + "LSPosedTemplate tag.");
        view.setTextSize(18);
        int pad = (int) (24 * getResources().getDisplayMetrics().density);
        view.setPadding(pad, pad, pad, pad);
        setContentView(view);
    }
}
