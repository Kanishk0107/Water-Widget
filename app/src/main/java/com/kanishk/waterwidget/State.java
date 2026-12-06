package com.kanishk.waterwidget;

import android.content.Context;
import android.content.SharedPreferences;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

final class State {
    static final int GOAL = 10;
    private static SharedPreferences prefs(Context c) { return c.getSharedPreferences("water", Context.MODE_PRIVATE); }
    static String today() { return new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date()); }
    static int count(Context c) {
        SharedPreferences p = prefs(c);
        if (!today().equals(p.getString("day", ""))) {
            p.edit().putString("day", today()).putInt("count", 0).apply();
            return 0;
        }
        return p.getInt("count", 0);
    }
    static void change(Context c, int delta) {
        int next = Math.max(0, Math.min(GOAL, count(c) + delta));
        prefs(c).edit().putInt("count", next).apply();
    }
}
