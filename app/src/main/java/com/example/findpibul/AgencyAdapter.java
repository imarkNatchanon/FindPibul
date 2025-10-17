package com.example.findpibul;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar; // ต้อง Import สำหรับการจัดการเวลา
import java.util.List;

public class AgencyAdapter extends RecyclerView.Adapter<AgencyAdapter.AgencyViewHolder> {

    private List<Agency> agencyList;
    private Context context;

    // 1. Constructor
    public AgencyAdapter(Context context, List<Agency> agencyList) {
        this.context = context;
        this.agencyList = agencyList;
    }

    // 2. ViewHolder: สำหรับจัดการ View ของแต่ละแถว
    public static class AgencyViewHolder extends RecyclerView.ViewHolder {
        public TextView nameTextView;
        public TextView categoryTextView;
        public TextView phoneTextView;
        // 💡 เพิ่ม TextView สำหรับแสดงสถานะเวลา
        public TextView statusTextView;

        public AgencyViewHolder(View itemView) {
            super(itemView);
            nameTextView = itemView.findViewById(R.id.tv_agency_name);
            categoryTextView = itemView.findViewById(R.id.tv_agency_category);
            phoneTextView = itemView.findViewById(R.id.tv_agency_phone);
            // 💡 ค้นหา View สำหรับสถานะเวลา
            statusTextView = itemView.findViewById(R.id.agency_status_text);
        }
    }

    // 3. onCreateViewHolder: สร้าง View สำหรับแต่ละแถว
    @NonNull
    @Override
    public AgencyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.list_item_agency, parent, false);
        return new AgencyViewHolder(view);
    }

    // 4. onBindViewHolder: นำข้อมูลจาก Agency Object มาแสดงผลใน View
    @Override
    public void onBindViewHolder(@NonNull AgencyViewHolder holder, int position) {
        final Agency currentAgency = agencyList.get(position);

        holder.nameTextView.setText(currentAgency.getName());
        holder.categoryTextView.setText(currentAgency.getCategory());
        holder.phoneTextView.setText("โทร: " + currentAgency.getTel());

        // ----------------------------------------------------
        // 💡 โค้ดสำหรับตรวจสอบสถานะเวลาเปิด/ปิด
        // ----------------------------------------------------
        checkAndSetAgencyStatus(holder.statusTextView);

        // **เพิ่มฟังก์ชันเมื่อคลิกที่รายการ** (ไปยังหน้ารายละเอียด)
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // ส่งข้อมูลทั้งหมดไปยัง DetailActivity
                Intent intent = new Intent(context, DetailActivity.class);
                intent.putExtra("NAME", currentAgency.getName());
                intent.putExtra("CATEGORY", currentAgency.getCategory());
                intent.putExtra("PHONE", currentAgency.getTel());
                intent.putExtra("EMAIL", currentAgency.getEmail());
                intent.putExtra("LOCATION", currentAgency.getLocation());
                context.startActivity(intent);
            }
        });
    }

    // 5. getItemCount: จำนวนรายการทั้งหมดใน List
    @Override
    public int getItemCount() {
        return agencyList.size();
    }

    // 6. เมธอดสำหรับอัปเดตข้อมูล (สำคัญสำหรับฟังก์ชันค้นหา)
    public void updateList(List<Agency> newList) {
        agencyList = newList;
        notifyDataSetChanged(); // บอกให้ Adapter วาดรายการใหม่
    }

    // 💡 เมธอดใหม่: สำหรับตรวจสอบเวลาและกำหนดสถานะ
    private void checkAndSetAgencyStatus(TextView statusTextView) {
        // สร้าง Calendar Object เพื่อดึงเวลาปัจจุบัน
        Calendar calendar = Calendar.getInstance();
        int currentHour = calendar.get(Calendar.HOUR_OF_DAY); // ชั่วโมง 0-23

        // กำหนดเวลาเปิด/ปิด (8.00 น. - 17.00 น.)
        final int OPEN_HOUR = 8;  // 8:00 น.
        final int CLOSE_HOUR = 17; // 17:00 น. (ปิดตั้งแต่ 17:00:00 เป็นต้นไป)

        String statusText;
        int statusColor;

        // ตรวจสอบว่าเวลาปัจจุบันอยู่ในช่วง 8:00 ถึง 16:59 หรือไม่
        if (currentHour >= OPEN_HOUR && currentHour < CLOSE_HOUR) {
            // เปิดทำการ
            statusText = "เปิดทำการ (8:00-17:00 น.)";
            // ใช้สีเขียวเข้ม (Dark Green, Android Color Resource)
            statusColor = context.getResources().getColor(android.R.color.holo_green_dark);
        } else {
            // ปิดทำการ
            statusText = "ปิดทำการ";
            // ใช้สีแดง (Red, Android Color Resource)
            statusColor = context.getResources().getColor(android.R.color.holo_red_dark);
        }

        // กำหนดค่าและสีให้กับ TextView
        statusTextView.setText(statusText);
        statusTextView.setTextColor(statusColor);
    }
}