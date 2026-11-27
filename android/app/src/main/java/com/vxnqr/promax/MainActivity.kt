package com.vxnqr.promax

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.*
import androidx.core.content.ContextCompat

class MainActivity : Activity() {
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 36, 28, 24)
            setBackgroundColor(0xFF080D18.toInt())
        }
        fun label(value: String, size: Float = 16f) = TextView(this).apply {
            text = value
            textSize = size
            setTextColor(0xFFEAF1FF.toInt())
            setPadding(0, 12, 0, 12)
        }

        layout.addView(label("VXNQR PRO MAX · 3.0", 24f))
        layout.addView(label("Owner-controlled remote support"))
        layout.addView(label("বাংলা: এই অ্যাপ আপনার অনুমতি ছাড়া ক্যামেরা, মাইক্রোফোন বা স্ক্রিন চালু করে না। সাপোর্ট চালু থাকলে দৃশ্যমান নোটিফিকেশন থাকবে।"))
        status = label("")
        layout.addView(status)

        layout.addView(Button(this).apply {
            text = "Start visible support"
            setOnClickListener {
                if (android.os.Build.VERSION.SDK_INT >= 33 &&
                    ContextCompat.checkSelfPermission(this@MainActivity, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
                ) {
                    requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), 100)
                } else {
                    ContextCompat.startForegroundService(this@MainActivity, Intent(this@MainActivity, SupportService::class.java))
                    refresh()
                }
            }
        })

        layout.addView(Button(this).apply {
            text = "Stop support / Disconnect"
            setOnClickListener {
                stopService(Intent(this@MainActivity, SupportService::class.java))
                getSharedPreferences("vxnqr", 0).edit().putBoolean("stopped", true).apply()
                refresh()
            }
        })

        layout.addView(Button(this).apply {
            text = "Open app permission settings"
            setOnClickListener {
                startActivity(Intent(android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS, android.net.Uri.parse("package:$packageName")))
            }
        })

        layout.addView(Button(this).apply {
            text = "Privacy notice"
            setOnClickListener {
                android.app.AlertDialog.Builder(this@MainActivity)
                    .setTitle("Privacy / গোপনীয়তা")
                    .setMessage("""Only diagnostics and explicit support-session state are shared. Camera, microphone, screen capture, contacts, SMS and location are not remotely activated. Stop Support ends the foreground service.

শুধু প্রয়োজনীয় ডিভাইস তথ্য ও সাপোর্ট সেশন স্টেট শেয়ার হয়। সংবেদনশীল ফিচার আলাদা সম্মতি ছাড়া চালু হয় না.""")
                    .setPositiveButton("OK", null)
                    .show()
            }
        })

        setContentView(ScrollView(this).apply { addView(layout) })
        refresh()
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == 100 && grantResults.firstOrNull() == PackageManager.PERMISSION_GRANTED) {
            ContextCompat.startForegroundService(this, Intent(this, SupportService::class.java))
        }
        refresh()
    }

    private fun refresh() {
        val notificationState = if (
            android.os.Build.VERSION.SDK_INT < 33 ||
            ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED
        ) "GRANTED" else "NOT GRANTED"
        status.text = """Android ${android.os.Build.VERSION.RELEASE} · ${android.os.Build.MODEL}
Support service: ${if (SupportService.running) "RUNNING" else "STOPPED"}
Notification permission: $notificationState"""
    }
}
