package com.glass.telegram;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView text = new TextView(this);
        text.setText("Telegram 液态玻璃模块已安装");
        text.setTextSize(18);
        text.setPadding(40, 60, 40, 40);

        setContentView(text);
    }
}