package com.kanishk.waterwidget;

import android.appwidget.AppWidgetManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;

public class SystemReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context c, Intent i) {
        if (AppWidgetManager.getInstance(c).getAppWidgetIds(new ComponentName(c, WaterWidget.class)).length > 0) {
            WaterWidget.refresh(c);
            Reminder.schedule(c);
        }
    }
}
