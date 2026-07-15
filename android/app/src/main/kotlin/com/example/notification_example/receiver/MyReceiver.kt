package com.example.notification_example.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.widget.Toast

class MyReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context?, intent: Intent?) {
        // intent에서 받음 String 데이터 꺼내오가
        val message = intent?.getStringExtra("MESSAGE") // 키
        // 만약 비어있지 않다면 실행
        if (message != null) {
            // 토스트 띄우기
            Toast.makeText(
                context,
                message,
                Toast.LENGTH_LONG
            ).show()
        }
    }
}