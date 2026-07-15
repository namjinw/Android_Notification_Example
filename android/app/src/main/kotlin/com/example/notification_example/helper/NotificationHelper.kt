package com.example.notification_example.helper

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.TaskStackBuilder
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import com.example.notification_example.MainActivity
import com.example.notification_example.R
import com.example.notification_example.Service.TimeService
import com.example.notification_example.receiver.MyReceiver

// 알림 관련 객체
class NotificationHelper(private val context: Context) { // 생성자로 context를 받음
    // class 안에서만 사용하도록 manager 변수 선언
    private val manager =
        context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

    // 알림 보내는 함수
    fun showNotification() = manager.notify(1, createNotification().build())
    // progress 알림 함수
    fun showProgressNotification() = manager.notify(2, createSubNotification(TimeService.gauge).build())
    fun showCompleteNotification() = manager.notify(2, createCompleteNotification().build())

    fun createSubNotification(gauge: Int): NotificationCompat.Builder {

        return NotificationCompat.Builder(context, "Second Channel ID")
            .setSmallIcon(R.mipmap.ic_launcher)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .setOngoing(true)
            .setProgress(10, gauge, false)
            .setContentTitle("Download")
            .setContentText("${gauge}/10")
    }

    fun createCompleteNotification(): NotificationCompat.Builder {

        return NotificationCompat.Builder(context, "Second Channel ID")
            .setSmallIcon(R.mipmap.ic_launcher)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .setContentTitle("Complete")
    }

    // 미리 생성한 걸 또 수정 가능하다
    fun updateNotification() =
        manager.notify(1, createNotification().setContentTitle("NEW TITLE").build())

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

    // 서브 알림 채널 생성 함수
    fun createSubNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                "Second Channel ID", // 채널 ID
                "Second Channel", // 채널 이름
                NotificationManager.IMPORTANCE_LOW // 알림 채널 중요도
            )
            manager.createNotificationChannel(channel) // 채널 생성
        }
    }

    // 알림 생성 함수
    fun createNotification(): NotificationCompat.Builder {
        // 브로드캐스트 리시버 작업 예약
        val intent = Intent(context, MyReceiver::class.java).apply {
            putExtra("MESSAGE", "Clicked!") // key-value로 보내기
            // name = "MESSAGE" (데이터 키), value = "Clicked!" (데이터 값)
        }

        // 특정 시점에 작업 수행 작업 생성
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            0,// 구별 값
            intent, // 데이터를 담은 intent
            PendingIntent.FLAG_IMMUTABLE // 이 PendingIntent를 다른 곳(시스템, 다른 앱)에서 수정 가능하게 할지 여부
        )

        // Flutter Activity route 에 경로 데이터 갖기
        val clickIntent = Intent(context, MainActivity::class.java).apply {
            putExtra("sibal", "/sub")
        }
        // 열 화면 작업 생성
        // 참고로 페이지 스택은 그대로 보임
        val clickedPendingIntent = PendingIntent.getActivity(
            context, 0, clickIntent, PendingIntent.FLAG_IMMUTABLE
        )

        return NotificationCompat.Builder(context, "Main Channel ID")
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
            .addAction(0, "ACTION", pendingIntent) // 상호 작용 버튼 추가
            // icon = 0 : 아이콘 소스 코드 (0이면 없음), title = "ACTION" 버튼 텍스트, pendingIntent 상호작용 동작
            .setContentIntent(clickedPendingIntent) // 알림을 눌렀을 때 실행될 동작
    }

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