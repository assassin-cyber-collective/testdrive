package com.vxnqr.promax

import android.app.*
import android.content.Intent
import android.os.IBinder
import androidx.core.app.NotificationCompat

class SupportService : Service() {
    companion object { @Volatile var running=false; private const val CHANNEL="vxnqr_support" }
    override fun onCreate(){super.onCreate(); val nm=getSystemService(NotificationManager::class.java); nm.createNotificationChannel(NotificationChannel(CHANNEL,"Visible support session",NotificationManager.IMPORTANCE_LOW).apply{description="Shows when owner-enabled support is active"}) }
    override fun onStartCommand(intent:Intent?,flags:Int,startId:Int):Int {
        val stop=Intent(this,MainActivity::class.java)
        val pending=PendingIntent.getActivity(this,0,stop,PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
        val notification=NotificationCompat.Builder(this,CHANNEL).setSmallIcon(android.R.drawable.stat_sys_upload).setContentTitle("VXNQR support is active").setContentText("Owner-controlled session · tap to open app and stop").setOngoing(true).setContentIntent(pending).build()
        startForeground(3001,notification);running=true;return START_NOT_STICKY
    }
    override fun onDestroy(){running=false;super.onDestroy()}
    override fun onBind(intent:Intent?):IBinder?=null
}
