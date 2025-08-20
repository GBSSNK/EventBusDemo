package com.example.eventbusdemo;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.Button;
import android.widget.TextView;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class MainActivity extends AppCompatActivity {
    TextView tvMessages;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        tvMessages = findViewById(R.id.tvMessages);
        Button btnStart = findViewById(R.id.btnStart);
        btnStart.setOnClickListener(v -> startService(new Intent(getBaseContext(), EventService.class)));
        Button btnStop = findViewById(R.id.btnStop);
        btnStop.setOnClickListener(v -> stopService(new Intent(getBaseContext(), EventService.class)));
    }
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(UpdateViewEvent event){
        tvMessages.setText(event.getText());
    }
    @Override
    protected void onStart() {
        super.onStart();
        EventBus.getDefault().register(this);
    }
    @Override
    protected void onStop() {
        super.onStop();
        EventBus.getDefault().unregister(this);
    }
}