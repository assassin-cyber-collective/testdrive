package com.vxnqr.promax

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class BootReceiver: BroadcastReceiver(){ override fun onReceive(context:Context,intent:Intent){ /* Deliberately does not auto-start remote access after reboot. Owner must start a session visibly. */ } }
