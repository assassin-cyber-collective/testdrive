package com.vxnqr.promax

import android.content.Context
import android.os.Build
import android.os.BatteryManager
import android.os.StatFs
import android.os.Environment

 data class DeviceSnapshot(val manufacturer:String,val model:String,val androidRelease:String,val api:Int,val batteryPercent:Int,val charging:Boolean,val storageTotal:Long,val storageAvailable:Long)
object DeviceInfo {
 fun read(context:Context):DeviceSnapshot {
  val bm=context.getSystemService(Context.BATTERY_SERVICE) as BatteryManager
  val pct=bm.getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY).coerceIn(0,100)
  val status=context.registerReceiver(null,android.content.IntentFilter(android.content.Intent.ACTION_BATTERY_CHANGED))?.getIntExtra("status",-1) ?: -1
  val stat=StatFs(Environment.getDataDirectory().absolutePath)
  return DeviceSnapshot(Build.MANUFACTURER,Build.MODEL,Build.VERSION.RELEASE,Build.VERSION.SDK_INT,pct,status==2||status==5,stat.totalBytes,stat.availableBytes)
 }
}
