package com.kanishk.waterwidget;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.*;
import android.net.Uri;
import android.os.Build;
import android.widget.RemoteViews;
import java.io.File;

public class WaterWidget extends AppWidgetProvider {
 static int[] ids(Context c){return AppWidgetManager.getInstance(c).getAppWidgetIds(new ComponentName(c,WaterWidget.class));}
 static boolean exists(Context c,int id){for(int n:ids(c))if(n==id)return true;return false;}
 static void refresh(Context c){for(int id:ids(c))update(c,id);}
 static void update(Context c,int id){
  SharedPreferences p=State.prefs(c,id);String theme=p.getString("theme","Dark");boolean light="Light".equals(theme);
  if("Custom".equals(theme)){try{int color=Color.parseColor(p.getString("custom","#19364A"));light=(Color.red(color)*299+Color.green(color)*587+Color.blue(color)*114)/1000>155;}catch(Exception ignored){}}
  int ink=light?Color.rgb(24,24,24):Color.WHITE;
  RemoteViews v=new RemoteViews(c.getPackageName(),R.layout.widget);
  v.setImageViewBitmap(R.id.background,background(c,id,theme,p.getInt("opacity",95)));
  v.setTextViewText(R.id.symbol,p.getString("emoji","💧"));
  v.setTextViewText(R.id.count,State.count(c,id)+" / "+State.goal(c,id));
  v.setTextViewText(R.id.drink,p.getString("name","Water"));
  v.setTextViewText(R.id.amount,p.getInt("size",250)+" ml each");
  String font=p.getString("font","Medium");v.setTextViewTextSize(R.id.count,android.util.TypedValue.COMPLEX_UNIT_SP,"Small".equals(font)?20:"Large".equals(font)?28:24);
  for(int view:new int[]{R.id.symbol,R.id.count,R.id.drink,R.id.amount,R.id.minus,R.id.plus,R.id.settings})v.setTextColor(view,ink);
  v.setOnClickPendingIntent(R.id.plus,action(c,id,"plus"));v.setOnClickPendingIntent(R.id.minus,action(c,id,"minus"));
  Intent setup=new Intent(c,SetupActivity.class).setData(Uri.parse("waterwidget://settings/"+id)).putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID,id);
  v.setOnClickPendingIntent(R.id.settings,PendingIntent.getActivity(c,id,setup,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE));
  AppWidgetManager.getInstance(c).updateAppWidget(id,v);
 }
 private static PendingIntent action(Context c,int id,String action){Intent i=new Intent(c,Actions.class).setAction(action).setData(Uri.parse("waterwidget://"+action+"/"+id)).putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID,id);return PendingIntent.getBroadcast(c,id,i,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);}
 private static Bitmap background(Context c,int id,String theme,int opacity){
  int size=360,color=Color.rgb(25,25,25);
  if("Light".equals(theme))color=Color.rgb(245,245,245);else if("Blue".equals(theme))color=Color.rgb(13,42,66);else if("Wallpaper".equals(theme)&&Build.VERSION.SDK_INT>=31)color=c.getColor(android.R.color.system_neutral1_900);else if("Custom".equals(theme)){try{color=Color.parseColor(State.prefs(c,id).getString("custom","#19364A"));}catch(Exception ignored){}}
  Bitmap out=Bitmap.createBitmap(size,size,Bitmap.Config.ARGB_8888);Canvas cv=new Canvas(out);Paint p=new Paint(Paint.ANTI_ALIAS_FLAG);RectF box=new RectF(0,0,size,size);Path clip=new Path();clip.addRoundRect(box,48,48,Path.Direction.CW);cv.clipPath(clip);
  p.setColor(color);p.setAlpha(Math.max(0,Math.min(100,opacity))*255/100);cv.drawRect(box,p);
  if("Photo".equals(theme)){BitmapFactory.Options opts=new BitmapFactory.Options();opts.inSampleSize=4;Bitmap image=BitmapFactory.decodeFile(new File(c.getFilesDir(),"widget_"+id+".jpg").getAbsolutePath(),opts);
   if(image!=null){float s=Math.max((float)size/image.getWidth(),(float)size/image.getHeight()),w=image.getWidth()*s,h=image.getHeight()*s;p.setColor(Color.WHITE);p.setAlpha(255);cv.drawBitmap(image,null,new RectF((size-w)/2,(size-h)/2,(size+w)/2,(size+h)/2),p);p.setColor(Color.BLACK);p.setAlpha(145);cv.drawRect(box,p);image.recycle();}}
  return out;
 }
 @Override public void onUpdate(Context c,AppWidgetManager m,int[] ids){refresh(c);Reminder.schedule(c);}
 @Override public void onDeleted(Context c,int[] ids){for(int id:ids){State.prefs(c,id).edit().clear().apply();new File(c.getFilesDir(),"widget_"+id+".jpg").delete();}}
 @Override public void onDisabled(Context c){Reminder.cancel(c);}
}
