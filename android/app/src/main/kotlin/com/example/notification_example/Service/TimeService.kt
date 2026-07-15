package com.example.notification_example.Service

import android.app.Service
import android.content.Intent
import android.os.IBinder
import com.example.notification_example.helper.NotificationHelper
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class TimeService: Service() {

    private val notificationHelper by lazy {
        NotificationHelper(this)
    }
    companion object {
        var gauge: Int = 0
            private set
    }

    override fun onBind(p0: Intent?): IBinder? {
        return null
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {

        val scope = CoroutineScope(Dispatchers.Default).launch {
            gauge = 0
            for (i in 1..10) {
                delay(1000)
                gauge++
//                notificationHelper.showProgressNotification()
                if (i == 10) {
                    delay(1000)
//                    notificationHelper.showCompleteNotification()
                }
            }
        }

        return START_STICKY
    }
}