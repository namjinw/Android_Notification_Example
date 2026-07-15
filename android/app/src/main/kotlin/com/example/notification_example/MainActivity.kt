package com.example.notification_example

import android.content.Intent
import android.os.Bundle
import com.example.notification_example.Service.TimeService
import com.example.notification_example.helper.NotificationHelper
import io.flutter.embedding.android.FlutterActivity
import io.flutter.embedding.engine.FlutterEngine
import io.flutter.plugin.common.MethodChannel

class MainActivity : FlutterActivity() {
    val notificationHelper: NotificationHelper by lazy {
        NotificationHelper(this)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        notificationHelper.createNotificationChannel()
//        notificationHelper.createSubNotificationChannel()
        notificationHelper.checkPostNotification(this)
    }

    override fun configureFlutterEngine(flutterEngine: FlutterEngine) {
        super.configureFlutterEngine(flutterEngine)

        MethodChannel(flutterEngine.dartExecutor.binaryMessenger, "kotlin").setMethodCallHandler { call, result ->
            if (call.method == "simple") {
//                notificationHelper.showNotification()
                notificationHelper.showMessageNotification()
                result.success(null)
            }
            if (call.method == "update") {
//                notificationHelper.updateNotification()
                result.success(null)
            }
            if (call.method == "cancel") {
//                notificationHelper.cancelNotification()
                result.success(null)
            }
            if (call.method == "progress") {
                val intent = Intent(this, TimeService::class.java)
                startService(intent)
                result.success(null)
            }

        }
    }

    override fun onDestroy() {
        val intent = Intent(this, TimeService::class.java)
        stopService(intent)
        super.onDestroy()
    }
}
