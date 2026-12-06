package com.kanishk.waterwidget;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;

public class WaterWidget extends AppWidgetProvider {
    static void refresh(Context c) {
        AppWidgetManager m = AppWidgetManager.getInstance(c);
        int[] ids = m.getAppWidgetIds(new ComponentName(c, WaterWidget.class));
        for (int id : ids) {
            RemoteViews v = new RemoteViews(c.getPackageName(), R.layout.widget);
            v.setTextViewText(R.id.count, State.count(c) + " / " + State.GOAL + " 🥛");
            v.setOnClickPendingIntent(R.id.plus, action(c, "plus", 1));
            v.setOnClickPendingIntent(R.id.minus, action(c, "minus", 2));
            m.updateAppWidget(id, v);
        }
    }
    private static PendingIntent action(Context c, String action, int request) {
        return PendingIntent.getBroadcast(c, request, new Intent(c, Actions.class).setAction(action), PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
    }
    @Override public void onUpdate(Context c, AppWidgetManager m, int[] ids) { refresh(c); Reminder.schedule(c); }
    @Override public void onDisabled(Context c) { Reminder.cancel(c); }
}
