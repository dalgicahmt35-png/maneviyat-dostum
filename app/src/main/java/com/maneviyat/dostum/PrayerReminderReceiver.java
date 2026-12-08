package com.maneviyat.dostum;
import android.app.*;import android.content.*;import android.content.pm.PackageManager;import android.os.Build;
public class PrayerReminderReceiver extends BroadcastReceiver{
 @Override public void onReceive(Context c,Intent i){
  String day=i.getStringExtra("day");int index=i.getIntExtra("index",-1);String name=i.getStringExtra("name");String time=i.getStringExtra("time");
  if(day==null||index<0||name==null)return;
  boolean opened=c.getSharedPreferences("MainActivity",Context.MODE_PRIVATE).getBoolean("opened_"+day+"_"+index,false);
  if(opened)return;
  if(Build.VERSION.SDK_INT>=33&&c.checkSelfPermission("android.permission.POST_NOTIFICATIONS")!=PackageManager.PERMISSION_GRANTED)return;
  NotificationManager nm=(NotificationManager)c.getSystemService(Context.NOTIFICATION_SERVICE);
  if(Build.VERSION.SDK_INT>=26)nm.createNotificationChannel(new NotificationChannel("prayer_reminders","Namaz vakti hatırlatmaları",NotificationManager.IMPORTANCE_DEFAULT));
  Notification n=new Notification.Builder(c,"prayer_reminders").setSmallIcon(android.R.drawable.ic_dialog_info).setContentTitle("Maneviyat Dostum").setContentText("Ahmet, namazını kılmadıysan şu an "+name+" vaktinin çıkmasına 30 dakika kaldı.").setStyle(new Notification.BigTextStyle().bigText("Ahmet, namazını kılmadıysan şu an "+name+" vaktinin çıkmasına 30 dakika kaldı. Vakit: "+time)).setAutoCancel(true).build();
  nm.notify(2000+index,n);
 }
}