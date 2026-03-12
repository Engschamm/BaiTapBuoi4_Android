package org.coolstytes.loginintentdemo;

import android.content.Intent; // Cần thiết để nhận dữ liệu
import android.os.Bundle;
import android.widget.TextView; // Cần thiết để hiển thị text
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {
    TextView txtWelcome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Ánh xạ View từ file activity_home.xml
        txtWelcome = findViewById(R.id.txtWelcome);

        // 1. Nhận Intent được gửi tới từ MainActivity
        Intent intent = getIntent();

        // 2. Lấy chuỗi dữ liệu dựa trên KEY "user_name"
        String user = intent.getStringExtra("user_name");

        // 3. Kiểm tra nếu dữ liệu tồn tại và hiển thị lên màn hình
        if (user != null && !user.isEmpty()) {
            txtWelcome.setText("Xin chào, " + user + "!");
        } else {
            txtWelcome.setText("Xin chào người lạ!");
        }
    }
}