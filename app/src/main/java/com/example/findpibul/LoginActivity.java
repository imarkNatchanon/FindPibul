package com.example.findpibul;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        Button btnGuest = findViewById(R.id.btn_guest_login);

        // กรณี: เข้าชม (ไม่ต้องใส่รหัส) -> ไป MainActivity และปิด LoginActivity
        btnGuest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                // ปิด LoginActivity เพื่อไม่ให้กลับมาด้วยปุ่ม Back
                startActivity(intent);
                finish();
            }
        });
    }
}
