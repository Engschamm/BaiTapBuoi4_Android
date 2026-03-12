package org.coolstytes.loginintentdemo;

import android.app.AlertDialog;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

public class HomeActivity extends AppCompatActivity {
    TextView txtWelcome;
    Button btnLogout, btnNotify;
    String CHANNEL_ID = "kenh_thong_bao";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        txtWelcome = findViewById(R.id.txtWelcome);
        btnLogout = findViewById(R.id.btnLogout);
        btnNotify = findViewById(R.id.btnNotification);

        // 1. Nhận tên từ Intent bài trước
        String user = getIntent().getStringExtra("user_name");
        txtWelcome.setText("Xin chào, " + user + "!");

        // 2. Xử lý nút Đăng xuất (AlertDialog)
        btnLogout.setOnClickListener(v -> {
            showLogoutDialog();
        });

        // 3. Xử lý nút Thông báo (Notification)
        createNotificationChannel(); // Tạo kênh trước khi gửi
        btnNotify.setOnClickListener(v -> {
            sendNotification();
        });
    }

    // Hàm hiển thị hộp thoại xác nhận thoát
    private void showLogoutDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Xác nhận");
        builder.setMessage("Bạn có chắc muốn thoát?");

        builder.setPositiveButton("Có", (dialog, which) -> {
            Toast.makeText(this, "Đã đăng xuất", Toast.LENGTH_SHORT).show();
            finish(); // Đóng HomeActivity để quay về LoginActivity
        });

        builder.setNegativeButton("Không", (dialog, which) -> {
            dialog.dismiss(); // Đóng hộp thoại
        });

        builder.create().show();
    }

    // Hàm tạo Notification Channel (Cho Android 8.0+)
    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            CharSequence name = "Kênh thông báo Lab 5";
            int importance = NotificationManager.IMPORTANCE_DEFAULT;
            NotificationChannel channel = new NotificationChannel(CHANNEL_ID, name, importance);
            NotificationManager manager = getSystemService(NotificationManager.class);
            manager.createNotificationChannel(channel);
        }
    }

    // Hàm gửi thông báo lên thanh trạng thái
    private void sendNotification() {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle("Thông báo mới")
                .setContentText("Chúc mừng bạn đã hoàn thành bài 5!")
                .setPriority(NotificationCompat.PRIORITY_DEFAULT);

        NotificationManagerCompat notificationManager = NotificationManagerCompat.from(this);

        // Kiểm tra quyền (Cho Android 13+)
        if (ActivityCompat.checkSelfPermission(this, android.Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{android.Manifest.permission.POST_NOTIFICATIONS}, 101);
            return;
        }
        notificationManager.notify(1, builder.build());
    }
}