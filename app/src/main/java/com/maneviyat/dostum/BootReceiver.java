package com.maneviyat.dostum;
import android.app.*;import android.content.*;import android.os.*;import java.text.*;import java.util.*;
public class BootReceiver extends BroadcastReceiver{
 @Override public void onReceive(Context c,Intent intent){
  try{
   SharedPreferences p=c.getSharedPreferences("MainActivity",Context.MODE_PRIVATE);
   String day=p.getString("cached_date","");String raw=p.getString("cached_times","");
   String today=new SimpleDateFormat("dd-MM-yyyy",Locale.US).format(new Date());
   if(!today.equals(day)||raw.isEmpty())return;
   String[] times=raw.split(",");if(times.length!=6)return;
   String key=new SimpleDateFormat("yyyyMMdd",Locale.US).format(new Date());
   AlarmManager am=(AlarmManager)c.getSystemService(Context.ALARM_SERVICE);if(am==null)return;
   int[] ids={0,2,3,4,5};int[] ends={1,3,4,5,0};String[] names={"İmsak","","Öğle","İkindi","Akşam","Yatsı"};
   Calendar now=Calendar.getInstance();
   for(int k=0;k<ids.length;k++){
    int id=ids[k],end=ends[k];String[] hm=times[end].split(":");Calendar at=(Calendar)now.clone();
    at.set(Calendar.HOUR_OF_DAY,Integer.parseInt(hm[0]));at.set(Calendar.MINUTE,Integer.parseInt(hm[1]));at.set(Calendar.SECOND,0);at.set(Calendar.MILLISECOND,0);
    if(id==5)at.add(Calendar.DAY_OF_YEAR,1);at.add(Calendar.MINUTE,-30);
    if(at.getTimeInMillis()<=now.getTimeInMillis())continue;
    Intent alarm=new Intent(c,PrayerReminderReceiver.class);alarm.putExtra("day",key);alarm.putExtra("index",id);alarm.putExtra("name",names[id]);alarm.putExtra("time",times[end]);
    int request=Integer.parseInt(key.substring(2)+id);
    PendingIntent pi=PendingIntent.getBroadcast(c,request,alarm,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);
    am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,at.getTimeInMillis(),pi);
   }
   String[] fajr=times[0].split(":");Calendar fajrAt=(Calendar)now.clone();
   fajrAt.set(Calendar.HOUR_OF_DAY,Integer.parseInt(fajr[0]));fajrAt.set(Calendar.MINUTE,Integer.parseInt(fajr[1]));fajrAt.set(Calendar.SECOND,0);fajrAt.set(Calendar.MILLISECOND,0);fajrAt.add(Calendar.MINUTE,30);
   if(fajrAt.getTimeInMillis()>now.getTimeInMillis()){
    Intent fi=new Intent(c,FajrAdhanReceiver.class);
    PendingIntent fpi=PendingIntent.getBroadcast(c,81001,fi,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);
    am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,fajrAt.getTimeInMillis(),fpi);
   }
  }catch(Exception ignored){}
 }
}