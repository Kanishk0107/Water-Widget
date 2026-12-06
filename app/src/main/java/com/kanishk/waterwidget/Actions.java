package com.kanishk.waterwidget;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class Actions extends BroadcastReceiver {
    @Override public void onReceive(Context c, Intent i) {
        String a = i.getAction();
        if ("plus".equals(a)) State.change(c, 1);
        else if ("minus".equals(a)) State.change(c, -1);
        else if ("reminder".equals(a)) Reminder.notifyIfNeeded(c);
        else return;
        WaterWidget.refresh(c);
        if ("reminder".equals(a)) Reminder.schedule(c);
    }
}
