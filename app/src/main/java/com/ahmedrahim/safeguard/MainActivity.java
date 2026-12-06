package com.ahmedrahim.safeguard;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.provider.Settings;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(35, 50, 35, 35);
        layout.setGravity(Gravity.CENTER);

        TextView title = new TextView(this);
        title.setText("SafeGuard");
        title.setTextSize(30);
        title.setGravity(Gravity.CENTER);

        TextView description = new TextView(this);
        description.setText(
            "আপনার নিরাপদ ইন্টারনেট অভিজ্ঞতার জন্য।\n\n" +
            "For a safer internet experience.\n\n" +
            "Safe Search এবং Restricted Mode চালু রাখুন।"
        );
        description.setTextSize(17);
        description.setGravity(Gravity.CENTER);
        description.setPadding(0, 30, 0, 30);

        Button settingsButton = new Button(this);
        settingsButton.setText("Open Internet Settings");

        settingsButton.setOnClickListener(v -> {
            Intent intent = new Intent(Settings.ACTION_WIRELESS_SETTINGS);
            startActivity(intent);
        });

        layout.addView(title);
        layout.addView(description);
        layout.addView(settingsButton);

        setContentView(layout);
    }
}
