package com.kanishk.waterwidget;

import android.Manifest;
import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.Calendar;

final class Reminder {
    private static PendingIntent pending(Context c) {
        return PendingIntent.getBroadcast(c, 3, new Intent(c, Actions.class).setAction("reminder"), PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
    }
    static void schedule(Context c) {
        Calendar next = Calendar.getInstance();
        next.add(Calendar.HOUR_OF_DAY, 1);
        next.set(Calendar.MINUTE, 0); next.set(Calendar.SECOND, 0); next.set(Calendar.MILLISECOND, 0);
        ((AlarmManager)c.getSystemService(Context.ALARM_SERVICE)).set(AlarmManager.RTC_WAKEUP, next.getTimeInMillis(), pending(c));
    }
    static void cancel(Context c) { ((AlarmManager)c.getSystemService(Context.ALARM_SERVICE)).cancel(pending(c)); }
    static void notifyIfNeeded(Context c) {
        int hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY);
        int count = State.count(c);
        if (hour < 9 || hour >= 21 || count >= State.GOAL) return;
        if (Build.VERSION.SDK_INT >= 33 && c.checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) return;
        NotificationManager nm = (NotificationManager)c.getSystemService(Context.NOTIFICATION_SERVICE);
        nm.createNotificationChannel(new NotificationChannel("water_reminders", "Water reminders", NotificationManager.IMPORTANCE_DEFAULT));
        Notification n = new Notification.Builder(c, "water_reminders").setSmallIcon(R.drawable.drop)
            .setContentTitle("Time for some water 💧").setContentText(count + " of 10 glasses so far today.")
            .setAutoCancel(true).build();
        nm.notify(1, n);
    }
}
