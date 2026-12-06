package com.kanishk.waterwidget;
import android.Manifest;
import android.app.*;
import android.content.*;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.Calendar;
final class Reminder {
 private static PendingIntent pending(Context c){return PendingIntent.getBroadcast(c,0,new Intent(c,Actions.class).setAction("reminder"),PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);}
 static void schedule(Context c){if(WaterWidget.ids(c).length==0)return;Calendar n=Calendar.getInstance();n.add(Calendar.HOUR_OF_DAY,1);n.set(Calendar.MINUTE,0);n.set(Calendar.SECOND,0);n.set(Calendar.MILLISECOND,0);((AlarmManager)c.getSystemService(Context.ALARM_SERVICE)).set(AlarmManager.RTC_WAKEUP,n.getTimeInMillis(),pending(c));}
 static void cancel(Context c){((AlarmManager)c.getSystemService(Context.ALARM_SERVICE)).cancel(pending(c));}
 static void tick(Context c){
  int hour=Calendar.getInstance().get(Calendar.HOUR_OF_DAY);NotificationManager nm=(NotificationManager)c.getSystemService(Context.NOTIFICATION_SERVICE);nm.createNotificationChannel(new NotificationChannel("water_reminders","Drink reminders",NotificationManager.IMPORTANCE_DEFAULT));
  for(int id:WaterWidget.ids(c)){SharedPreferences p=State.prefs(c,id);int count=State.count(c,id);
   if(!p.getBoolean("reminders",true)||hour<p.getInt("start",9)||hour>=p.getInt("end",21)||count>=State.goal(c,id))continue;
   long now=System.currentTimeMillis(),last=p.getLong("lastReminder",0);if(now-last<p.getInt("interval",2)*3600000L)continue;
   if(Build.VERSION.SDK_INT>=33&&c.checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)!=PackageManager.PERMISSION_GRANTED)continue;
   Notification n=new Notification.Builder(c,"water_reminders").setSmallIcon(R.drawable.drop).setContentTitle("Time for "+p.getString("name","Water")).setContentText(count+" / "+State.goal(c,id)+" today").setAutoCancel(true).build();nm.notify(id,n);p.edit().putLong("lastReminder",now).apply();
  }
 }
}
