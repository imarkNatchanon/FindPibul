package com.example.findpibul;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.MenuItem; // [1] ต้อง import เพื่อใช้งานปุ่มย้อนกลับใน Action Bar
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // A. รับข้อมูลที่ส่งมาจาก MainActivity ผ่าน Intent
        Intent intent = getIntent();
        final String name = intent.getStringExtra("NAME");
        String category = intent.getStringExtra("CATEGORY");
        final String phone = intent.getStringExtra("PHONE");
        final String email = intent.getStringExtra("EMAIL");
        String location = intent.getStringExtra("LOCATION");

        // B. ตั้งค่า Title Bar และเปิดใช้งานปุ่มย้อนกลับ (←)
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(name);
            getSupportActionBar().setDisplayHomeAsUpEnabled(true); // [2] เปิดใช้งานลูกศรย้อนกลับ (←)
        }

        // C. เชื่อมต่อ View กับ ID ใน Layout
        TextView tvName = findViewById(R.id.detail_name);
        TextView tvCategory = findViewById(R.id.detail_category);
        Button btnCall = findViewById(R.id.btn_call);
        Button btnEmail = findViewById(R.id.btn_email);
        TextView tvLocation = findViewById(R.id.detail_location);

        // <-- ปุ่มใหม่: กลับไปหน้า Main -->
        Button btnBackToMain = findViewById(R.id.btn_back_to_main);

        // D. แสดงข้อมูลใน TextViews และ Buttons
        tvName.setText(name != null ? name : "");
        tvCategory.setText("ประเภท: " + (category != null ? category : "-"));
        btnCall.setText("โทรศัพท์: " + (phone != null ? phone : "-"));
        btnEmail.setText("อีเมล: " + (email != null ? email : "-"));
        tvLocation.setText("ที่ตั้ง: " + (location != null ? location : "-"));

        // E. ตั้งค่าฟังก์ชันปุ่ม: โทรออก
        btnCall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (phone != null && !phone.trim().isEmpty()) {
                    Intent dialIntent = new Intent(Intent.ACTION_DIAL);
                    // ลบอักขระที่ไม่ใช่ตัวเลขทั้งหมดออกก่อนโทรออก
                    String cleanPhone = phone.replaceAll("[^0-9]", "");
                    dialIntent.setData(Uri.parse("tel:" + cleanPhone));
                    startActivity(dialIntent);
                } else {
                    // กรณีไม่มีเบอร์ — คุณอาจจะแสดง Toast หรือ Snackbar ได้
                }
            }
        });

        // F. ตั้งค่าฟังก์ชันปุ่ม: ส่งอีเมล
        btnEmail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (email != null && !email.trim().isEmpty()) {
                    Intent emailIntent = new Intent(Intent.ACTION_SENDTO);
                    emailIntent.setData(Uri.parse("mailto:"));
                    emailIntent.putExtra(Intent.EXTRA_EMAIL, new String[]{email});
                    emailIntent.putExtra(Intent.EXTRA_SUBJECT, "ติดต่อเรื่อง: " + (name != null ? name : ""));
                    startActivity(Intent.createChooser(emailIntent, "เลือกแอปสำหรับส่งอีเมล..."));
                } else {
                    // กรณีไม่มีอีเมล — คุณอาจจะแสดง Toast หรือ Snackbar ได้
                }
            }
        });

        // G. ตั้งค่าฟังก์ชันปุ่ม: กลับไปหน้า MainActivity
        btnBackToMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // FLAG_ACTIVITY_CLEAR_TOP + FLAG_ACTIVITY_SINGLE_TOP:
                // จะนำ MainActivity ที่อยู่ใน stack ขึ้นมา (ถ้ามี) และเรียก onNewIntent()
                // ถ้าไม่มี จะสร้าง instance ใหม่ตามปกติ
                Intent backIntent = new Intent(DetailActivity.this, MainActivity.class);
                backIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(backIntent);
                // ปิด DetailActivity เพื่อไม่ให้กลับมาด้วยปุ่ม Back อีกครั้ง
                finish();
            }
        });
    }

    // **H. เมธอดสำหรับจัดการการคลิกที่ปุ่ม Action Bar (รวมถึงปุ่มย้อนกลับ)**

    @Override
    public boolean onOptionsItemSelected(MenuItem item) { // [3] เมธอดจัดการการคลิกปุ่มย้อนกลับ
        // ตรวจสอบว่าผู้ใช้คลิกที่ปุ่ม Home/Up (ซึ่งมี ID เป็น android.R.id.home)
        if (item.getItemId() == android.R.id.home) {
            finish(); // ปิด Activity นี้เพื่อกลับไปยัง Activity ก่อนหน้า (MainActivity)
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
