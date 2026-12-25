package com.aboyemen.plus;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class CallActivity extends AppCompatActivity {
    private WebRtcCallManager callManager;
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        boolean video = getIntent().getBooleanExtra("video", false);
        callManager = new WebRtcCallManager();
        callManager.start(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL); root.setGravity(Gravity.CENTER); root.setBackgroundColor(Color.rgb(11,80,75)); root.setPadding(30,30,30,30);
        TextView title = new TextView(this); title.setText(video ? "مكالمة فيديو" : "مكالمة صوتية"); title.setTextColor(Color.WHITE); title.setTextSize(26); title.setGravity(Gravity.CENTER); root.addView(title);
        TextView status = new TextView(this); status.setText("جاري الاتصال بمحمد الحطامي…\nيتم تبادل الإشارة عبر Supabase Realtime"); status.setTextColor(Color.WHITE); status.setTextSize(14); status.setGravity(Gravity.CENTER); root.addView(status);
        Button end = new Button(this); end.setText("إنهاء المكالمة"); end.setTextColor(Color.WHITE); end.setBackgroundColor(Color.rgb(210,70,70)); end.setOnClickListener(v -> finish()); root.addView(end, new LinearLayout.LayoutParams(-1, 56));
        setContentView(root);
    }
    @Override protected void onDestroy() { if (callManager != null) callManager.close(); super.onDestroy(); }
}
