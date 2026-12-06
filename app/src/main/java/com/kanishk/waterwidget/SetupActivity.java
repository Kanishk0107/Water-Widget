package com.kanishk.waterwidget;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.appwidget.AppWidgetManager;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import org.json.JSONObject;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class SetupActivity extends Activity {
 private int id; private SharedPreferences pref; private EditText name,emoji,goal,size,start,end,interval,custom;
 private Spinner theme,font; private SeekBar opacity; private Switch reminders; private boolean picked=false;
 private int dp(int n){return (int)(n*getResources().getDisplayMetrics().density+0.5f);}
 @Override public void onCreate(Bundle b){
  super.onCreate(b);setResult(RESULT_CANCELED);
  id=getIntent().getIntExtra(AppWidgetManager.EXTRA_APPWIDGET_ID,AppWidgetManager.INVALID_APPWIDGET_ID);
  if(id==AppWidgetManager.INVALID_APPWIDGET_ID||!WaterWidget.exists(this,id)){finish();return;}
  pref=State.prefs(this,id); State.count(this,id);
  ScrollView scroll=new ScrollView(this);scroll.setFillViewport(true);scroll.setBackgroundColor(0xff0e0e10);
  LinearLayout root=new LinearLayout(this);root.setOrientation(LinearLayout.VERTICAL);root.setPadding(dp(22),dp(28),dp(22),dp(32));scroll.addView(root);setContentView(scroll);
  TextView title=label("Make it yours",30,true);root.addView(title);
  TextView subtitle=label("A little reminder, your way.",14,false);subtitle.setTextColor(0xffa9a9ad);root.addView(subtitle);
  section(root,"YOUR DRINK");
  name=field(root,"Name",pref.getString("name","Water"),false);emoji=field(root,"Emoji",pref.getString("emoji","💧"),false);
  goal=field(root,"Daily goal",String.valueOf(pref.getInt("goal",10)),true);size=field(root,"Cup size · ml",String.valueOf(pref.getInt("size",250)),true);
  section(root,"APPEARANCE");
  theme=spinner(root,"Theme",new String[]{"Dark","Light","Blue","Wallpaper","Photo","Custom"},pref.getString("theme","Dark"));
  custom=field(root,"Custom color · #RRGGBB",pref.getString("custom","#19364A"),false);
  font=spinner(root,"Text size",new String[]{"Small","Medium","Large"},pref.getString("font","Medium"));
  root.addView(label("Background opacity",15,false));opacity=new SeekBar(this);opacity.setMax(100);opacity.setProgress(pref.getInt("opacity",95));root.addView(opacity);
  Button photo=button("Choose background image");root.addView(photo);photo.setOnClickListener(v->{Intent i=new Intent(Intent.ACTION_GET_CONTENT);i.setType("image/*");try{startActivityForResult(Intent.createChooser(i,"Choose a background"),10);}catch(Exception e){Toast.makeText(this,"No image picker available",Toast.LENGTH_LONG).show();}});
  section(root,"REMINDERS");
  reminders=new Switch(this);reminders.setText("Reminders");reminders.setTextColor(Color.WHITE);reminders.setTextSize(16);reminders.setChecked(pref.getBoolean("reminders",true));root.addView(reminders);
  start=field(root,"Start hour · 0–23",String.valueOf(pref.getInt("start",9)),true);end=field(root,"End hour · 1–24",String.valueOf(pref.getInt("end",21)),true);interval=field(root,"Every · hours",String.valueOf(pref.getInt("interval",2)),true);
  TextView info=label("Reminders are approximate and can be delayed by Android.",12,false);info.setTextColor(0xffa9a9ad);root.addView(info);
  section(root,"YOUR PROGRESS");
  Button history=button("View history");root.addView(history);history.setOnClickListener(v->showHistory());
  Button save=button("Save widget");save.setTextColor(Color.BLACK);save.setBackground(shape(0xfff5f5f5));LinearLayout.LayoutParams sp=new LinearLayout.LayoutParams(-1,dp(52));sp.topMargin=dp(22);root.addView(save,sp);save.setOnClickListener(v->save());
 }
 private GradientDrawable shape(int color){GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(dp(16));return d;}
 private TextView label(String text,int size,boolean bold){TextView t=new TextView(this);t.setText(text);t.setTextColor(Color.WHITE);t.setTextSize(size);if(bold)t.setTypeface(Typeface.DEFAULT,Typeface.BOLD);return t;}
 private void section(LinearLayout root,String text){TextView t=label(text,12,true);t.setTextColor(0xffa9a9ad);LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.topMargin=dp(25);p.bottomMargin=dp(9);root.addView(t,p);}
 private EditText field(LinearLayout root,String caption,String value,boolean number){TextView l=label(caption,14,false);LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.topMargin=dp(12);root.addView(l,lp);EditText e=new EditText(this);e.setSingleLine(true);e.setTextColor(Color.WHITE);e.setHintTextColor(0xff777777);e.setTextSize(16);e.setPadding(dp(14),0,dp(14),0);e.setBackground(shape(0xff232326));if(number)e.setInputType(InputType.TYPE_CLASS_NUMBER);e.setText(value);LinearLayout.LayoutParams ep=new LinearLayout.LayoutParams(-1,dp(50));ep.topMargin=dp(5);root.addView(e,ep);return e;}
 private Spinner spinner(LinearLayout root,String caption,String[] values,String selected){TextView l=label(caption,14,false);LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.topMargin=dp(12);root.addView(l,lp);Spinner s=new Spinner(this);ArrayAdapter<String> a=new ArrayAdapter<>(this,android.R.layout.simple_spinner_item,values);a.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);s.setAdapter(a);for(int i=0;i<values.length;i++)if(values[i].equals(selected))s.setSelection(i);s.setBackground(shape(0xffeeeeee));root.addView(s,new LinearLayout.LayoutParams(-1,dp(48)));return s;}
 private Button button(String text){Button b=new Button(this);b.setText(text);b.setAllCaps(false);b.setTextSize(15);b.setTextColor(Color.WHITE);b.setBackground(shape(0xff303034));return b;}
 private int read(EditText e,int low,int high){int v=Integer.parseInt(e.getText().toString().trim());if(v<low||v>high)throw new IllegalArgumentException();return v;}
 private void save(){
  try{
   String n=name.getText().toString().trim(),em=emoji.getText().toString().trim(),color=custom.getText().toString().trim();
   if(n.isEmpty()||n.length()>25||em.isEmpty()||em.length()>16)throw new IllegalArgumentException();
   int g=read(goal,1,99),s=read(size,1,5000),a=read(start,0,23),z=read(end,1,24),f=read(interval,1,12);if(a>=z)throw new IllegalArgumentException();
   if(!color.matches("#[0-9a-fA-F]{6}"))throw new IllegalArgumentException();
   String selected=theme.getSelectedItem().toString();
   File draft=new File(getFilesDir(),"draft_"+id+".jpg"),target=new File(getFilesDir(),"widget_"+id+".jpg");
   if("Photo".equals(selected)&&!picked&&!target.exists()){Toast.makeText(this,"Choose an image first",Toast.LENGTH_LONG).show();return;}
   if(picked){if(!draft.renameTo(target)){Toast.makeText(this,"Could not save image",Toast.LENGTH_LONG).show();return;}}
   pref.edit().putString("name",n).putString("emoji",em).putInt("goal",g).putInt("size",s).putString("theme",selected).putString("custom",color).putString("font",font.getSelectedItem().toString()).putInt("opacity",opacity.getProgress()).putBoolean("reminders",reminders.isChecked()).putInt("start",a).putInt("end",z).putInt("interval",f).putInt("count",Math.min(g,State.count(this,id))).apply();
   WaterWidget.update(this,id);Reminder.schedule(this);
   if(reminders.isChecked()&&Build.VERSION.SDK_INT>=33&&checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)!=PackageManager.PERMISSION_GRANTED)requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS},1);else finishSaved();
  }catch(Exception e){Toast.makeText(this,"Check name, color, goal, size and reminder hours.",Toast.LENGTH_LONG).show();}
 }
 @Override public void onRequestPermissionsResult(int code,String[] p,int[] r){super.onRequestPermissionsResult(code,p,r);if(code==1)finishSaved();}
 private void finishSaved(){setResult(RESULT_OK,new Intent().putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID,id));finish();}
 @Override protected void onActivityResult(int req,int result,Intent data){super.onActivityResult(req,result,data);if(req!=10||result!=RESULT_OK||data==null||data.getData()==null)return;
  Uri uri=data.getData();try{
   BitmapFactory.Options bounds=new BitmapFactory.Options();bounds.inJustDecodeBounds=true;try(InputStream in=getContentResolver().openInputStream(uri)){BitmapFactory.decodeStream(in,null,bounds);}
   if(bounds.outWidth<=0||bounds.outHeight<=0)throw new IllegalArgumentException();int sample=1;while(bounds.outWidth/sample>1200||bounds.outHeight/sample>1200)sample*=2;
   BitmapFactory.Options opts=new BitmapFactory.Options();opts.inSampleSize=sample;Bitmap bitmap;try(InputStream in=getContentResolver().openInputStream(uri)){bitmap=BitmapFactory.decodeStream(in,null,opts);}if(bitmap==null)throw new IllegalArgumentException();
   try(FileOutputStream out=new FileOutputStream(new File(getFilesDir(),"draft_"+id+".jpg"))){if(!bitmap.compress(Bitmap.CompressFormat.JPEG,85,out))throw new IllegalStateException();}finally{bitmap.recycle();}
   picked=true;theme.setSelection(4);Toast.makeText(this,"Image ready",Toast.LENGTH_SHORT).show();
  }catch(Exception e){Toast.makeText(this,"Could not open image",Toast.LENGTH_LONG).show();}
 }
 private void showHistory(){
  try{JSONObject h=new JSONObject(pref.getString("history","{}"));ArrayList<String> dates=new ArrayList<>();Iterator<String> it=h.keys();while(it.hasNext())dates.add(it.next());Collections.sort(dates,Collections.reverseOrder());StringBuilder text=new StringBuilder("Today   "+State.count(this,id)+" / "+State.goal(this,id));for(int i=0;i<Math.min(dates.size(),30);i++){String d=dates.get(i);text.append("\n").append(d).append("   ").append(h.optInt(d));}new AlertDialog.Builder(this).setTitle("Recent progress").setMessage(text.toString()).setPositiveButton("Done",null).show();}
  catch(Exception e){Toast.makeText(this,"History unavailable",Toast.LENGTH_SHORT).show();}
 }
}
