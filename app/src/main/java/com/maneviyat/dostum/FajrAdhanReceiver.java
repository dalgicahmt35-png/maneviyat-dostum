package com.maneviyat.dostum;
import android.content.*;import android.app.*;import android.os.Build;
public class FajrAdhanReceiver extends BroadcastReceiver{
 @Override public void onReceive(Context c,Intent i){
  Intent s=new Intent(c,FajrAdhanService.class);
  if(Build.VERSION.SDK_INT>=26)c.startForegroundService(s);else c.startService(s);
 }
}