package com.kanishk.waterwidget;
import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONObject;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

final class State {
 static SharedPreferences prefs(Context c,int id){return c.getSharedPreferences("widget_"+id,Context.MODE_PRIVATE);}
 static String today(){return new SimpleDateFormat("yyyy-MM-dd",Locale.US).format(new Date());}
 static int goal(Context c,int id){return prefs(c,id).getInt("goal",10);}
 static int count(Context c,int id){
  SharedPreferences p=prefs(c,id); String day=p.getString("day","");
  if(!today().equals(day)){
   JSONObject h; try{h=new JSONObject(p.getString("history","{}"));}catch(Exception e){h=new JSONObject();}
   try{if(!day.isEmpty())h.put(day,p.getInt("count",0));}catch(Exception ignored){}
   p.edit().putString("history",h.toString()).putString("day",today()).putInt("count",0).apply();return 0;
  }
  return p.getInt("count",0);
 }
 static void change(Context c,int id,int d){prefs(c,id).edit().putInt("count",Counter.adjust(count(c,id),d,goal(c,id))).apply();}
}
