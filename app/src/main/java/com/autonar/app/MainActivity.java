
package com.autonar.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    private TextView status;
    private Button startButton;
    private Button stopButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(30, 30, 30, 30);
        layout.setBackgroundColor(Color.rgb(20, 20, 30));

        TextView title = new TextView(this);
        title.setText("AUTO NAR");
        title.setTextSize(32);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);

        status = new TextView(this);
        status.setText("Hazırdır");
        status.setTextSize(20);
        status.setTextColor(Color.GREEN);
        status.setGravity(Gravity.CENTER);

        startButton = new Button(this);
        startButton.setText("START");

        stopButton = new Button(this);
        stopButton.setText("STOP");
        stopButton.setEnabled(false);

        startButton.setOnClickListener(v -> {
            status.setText("İcazə və oyun görüntüsü gözlənilir");
            startButton.setEnabled(false);
            stopButton.setEnabled(true);
        });

        stopButton.setOnClickListener(v -> {
            status.setText("Dayandırıldı");
            startButton.setEnabled(true);
            stopButton.setEnabled(false);
        });

        layout.addView(title);
        layout.addView(status);
        layout.addView(startButton);
        layout.addView(stopButton);

        setContentView(layout);
    }
}
