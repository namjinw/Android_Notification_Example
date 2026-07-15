package com.example.notification_example.receiver

import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import androidx.core.app.Person
import androidx.core.app.RemoteInput
import com.example.notification_example.helper.NotificationHelper

class MyReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context?, intent: Intent?) {
        if (context == null || intent == null) return // 만약 null이면 종료

        val notificationHelper = NotificationHelper(context)


        val remoteInput = RemoteInput.getResultsFromIntent(intent)
        // Intent를 통해 답장 메시지를 담은 객체
        // 이때 key가 갇아야 함

        if (remoteInput != null) {
            val input = remoteInput.getCharSequence(intent.getStringExtra("key")).toString() // 메시지의 글 가져오기
            //                       └────────────────┬────────────────┘
            //                                   ① key를 구함
            //           └───────────────┬──────────────────────────┘
            //                    ② 그 key로 실제 텍스트를 꺼냄
            //  └──────────────────────────┬───────────────────────────────┘
            //                       ③ String으로 변환

            val person = Person.Builder().setName("Me").build() // 발신자 객체
            // 메시지 스타일
            val message = NotificationCompat.MessagingStyle.Message(
                input, System.currentTimeMillis(), person
            )

            val manager =
                context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            // 메세지 스타일 및 보낼 메시지
            val notificationStyle = NotificationCompat.MessagingStyle(person).addMessage(message)

            // 여기서 답장
            manager.notify(
                1, notificationHelper.createMessageNotification()
                    .setStyle(notificationStyle)
                    .setContentTitle("Sent!")
                    .setStyle(null)
                    .build()
            )


        }
    }
}