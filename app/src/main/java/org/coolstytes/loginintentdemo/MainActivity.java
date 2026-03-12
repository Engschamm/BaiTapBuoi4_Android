package org.coolstytes.loginintentdemo;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent; // Thư viện để chuyển màn hình
import android.widget.Button; // Thư viện cho nút bấm
import android.widget.EditText; // Thư viện cho ô nhập liệu
import android.view.View; // Thư viện xử lý sự kiện

public class MainActivity extends AppCompatActivity {
    EditText edtUser;
    Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtUser = findViewById(R.id.edtUsername);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> {
            String user = edtUser.getText().toString();

            // Tạo Intent để chuyển từ MainActivity sang HomeActivity
            Intent intent = new Intent(MainActivity.this, HomeActivity.class);

            // Gửi kèm dữ liệu: putExtra(key, value)
            intent.putExtra("user_name", user);

            startActivity(intent);
        });
    }
}