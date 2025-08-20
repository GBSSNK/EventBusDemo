package com.example.eventbusdemo;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.widget.Toast;

import org.greenrobot.eventbus.EventBus;

public class EventService extends Service {
    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        EventBus.getDefault().post(new UpdateViewEvent("Event service Started"));
        return START_STICKY;
    }

    @Override
    public void onDestroy() {
        EventBus.getDefault().post(new UpdateViewEvent("Event service Stopped"));
        super.onDestroy();
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}