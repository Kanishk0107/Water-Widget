package com.kanishk.waterwidget;
import android.appwidget.AppWidgetManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class Actions extends BroadcastReceiver {
 @Override public void onReceive(Context c,Intent i){String a=i.getAction();if("reminder".equals(a)){Reminder.tick(c);WaterWidget.refresh(c);Reminder.schedule(c);return;}
 int id=i.getIntExtra(AppWidgetManager.EXTRA_APPWIDGET_ID,AppWidgetManager.INVALID_APPWIDGET_ID);if(!WaterWidget.exists(c,id))return;
 if("plus".equals(a))State.change(c,id,1);else if("minus".equals(a))State.change(c,id,-1);else return;WaterWidget.update(c,id);}
}
