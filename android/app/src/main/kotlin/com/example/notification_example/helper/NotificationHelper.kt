package com.example.notification_example.helper

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import com.example.notification_example.MainActivity
import com.example.notification_example.R

// 알림 관련 객체
class NotificationHelper(private val context: Context) { // 생성자로 context를 받음
    // class 안에서만 사용하도록 manager 변수 선언
    private val manager =
        context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

    // 알림 보내는 함수
    fun showNotification() = manager.notify(1, createNotification().build())
    // 미리 생성한 걸 또 수정 가능하다
    fun updateNotification() = manager.notify(1, createNotification().setContentTitle("NEW TITLE").build())
    // cancel 함수로 알림 지우기도 가능
    fun cancelNotification() = manager.cancel(1)

    // 알림 채널 생성 함수
    fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                "Main Channel ID", // 채널 ID
                "Main Channel", // 채널 이름
                NotificationManager.IMPORTANCE_DEFAULT // 알림 채널 중요도
            )
            manager.createNotificationChannel(channel) // 채널 생성
        }
    }

    // 알림 생성 함수
    fun createNotification(): NotificationCompat.Builder =
        NotificationCompat.Builder(context, "Main Channel ID")
            .setContentTitle("Welcome") // 알림 제목
            .setContentText("Go to the 2026 National 1!") // 알림 본문
            .setSmallIcon(R.mipmap.ic_launcher) // 알림 아이콘
            .setPriority(NotificationCompat.PRIORITY_DEFAULT) // 알림 중요도
            .setVisibility(NotificationCompat.VISIBILITY_PRIVATE) // 잠근 화면 알림 표시 정도
            .setPublicVersion( // 잠근 화면에서 어떤 알림을 보여줄 건지
                NotificationCompat.Builder(context)
                    .setContentTitle("Hidden")
                    .setContentText("unlock to see the message")
                    .build()
            )

    fun checkPostNotification(activity: MainActivity) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ActivityCompat.checkSelfPermission(
                    context,
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                ActivityCompat.requestPermissions(
                    activity,
                    arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                    1001
                )
            }
        }
    }
}