package com.pocketgamepad;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.LinearLayout;
import android.view.Gravity;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(30, 30, 30, 30);

        TextView title = new TextView(this);
        title.setText("PocketGamepad");
        title.setTextSize(32);
        title.setGravity(Gravity.CENTER);

        TextView info = new TextView(this);
        info.setText("Bluetooth Game Controller\n\n"
                + "Your controller app is starting.\n"
                + "More controller features will be added.");
        info.setTextSize(18);
        info.setGravity(Gravity.CENTER);

        layout.addView(title);
        layout.addView(info);

        setContentView(layout);
    }
}
