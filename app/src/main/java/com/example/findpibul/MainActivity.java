package com.example.findpibul;

import android.os.Bundle;
import android.widget.SearchView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private AgencyAdapter adapter;
    private List<Agency> allAgencyList; // List ข้อมูลหน่วยงานทั้งหมด

    // 📌 ลิงก์ Google Maps ที่คุณต้องการสำหรับอาคาร 9
    private static final String MAPS_BUILDING_9 = "https://maps.app.goo.gl/bEhyzqHjvNKSdTfTA";
    // ลิงก์สำหรับสถานที่อื่นๆ
    private static final String MAPS_OTHER = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. เตรียมข้อมูลหน่วยงาน (Hardcoded Data)
        allAgencyList = generateAgencyData();

        // 2. ตั้งค่า RecyclerView
        recyclerView = findViewById(R.id.recycler_view_agencies);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // 3. ผูก Adapter
        adapter = new AgencyAdapter(this, allAgencyList);
        recyclerView.setAdapter(adapter);

        // 4. ตั้งค่า Search View
        SearchView searchView = findViewById(R.id.search_view);
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false; // ไม่ต้องทำอะไรเมื่อกด Submit
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filterList(newText); // เมื่อข้อความเปลี่ยน ให้ทำการกรอง
                return true;
            }
        });
    }

    // เมธอดสำหรับสร้างข้อมูลหน่วยงาน (ใช้ข้อมูลจริงจาก มรภ.พิบูลสงคราม)
    private List<Agency> generateAgencyData() {
        List<Agency> agencies = new ArrayList<>();

        // *** การกำหนดพารามิเตอร์ (7 ตัว):
        // new Agency(Name, Category, Tel, Email, Location, MapsLink, ImageResource)

        // ------------------------------------
        // สำนักงานและกองต่างๆ (อาคาร 9: ใช้ลิงก์ Maps Building 9 และรูป R.drawable.te1)
        // ------------------------------------
        agencies.add(new Agency("สำนักงานอธิการบดี", "สำนักงานบริหาร", "0-5526-7000", "president@psru.ac.th", "อาคาร 9", MAPS_BUILDING_9, R.drawable.te1));
        agencies.add(new Agency("กองบริการการศึกษา", "สำนักงานบริหาร", "0-5526-7098", "reg@psru.ac.th", "อาคาร 9", MAPS_BUILDING_9, R.drawable.te1));
        agencies.add(new Agency("กองบริหารงานบุคคล", "สำนักงานบริหาร", "0-5526-7093", "hr@psru.ac.th", "อาคาร 9", MAPS_BUILDING_9, R.drawable.te1));
        agencies.add(new Agency("กองพัฒนานักศึกษา", "สำนักงานบริหาร", "0-5526-7056", "std@psru.ac.th", "อาคาร 9", MAPS_BUILDING_9, R.drawable.te1));

        // สถาบันวิจัยและพัฒนา (อาคาร 7: ใช้ลิงก์ MAPS_OTHER และรูป 0)
        agencies.add(new Agency("สถาบันวิจัยและพัฒนา", "สถาบัน", "0-5526-7038", "rdi@psru.ac.th", "อาคาร 7", MAPS_OTHER, 0));

        // ------------------------------------
        // ข้อมูลคณะวิชา (ใช้ลิงก์ MAPS_OTHER และรูป 0)
        // ------------------------------------

        // คณะที่ข้อมูลชัดเจน
        agencies.add(new Agency("คณะครุศาสตร์", "คณะวิชา", "0-5523-0597", "edu@psru.ac.th", "อาคาร 1 / ส่วนวังจันทน์", MAPS_OTHER, 0));
        agencies.add(new Agency("คณะวิทยาศาสตร์และเทคโนโลยี", "คณะวิชา", "0-5526-7054", "scitech@psru.ac.th", "อาคาร 4 / ส่วนทะเลแก้ว", MAPS_OTHER, 0));
        agencies.add(new Agency("คณะมนุษยศาสตร์และสังคมศาสตร์", "คณะวิชา", "0-5526-7003", "huso@psru.ac.th", "อาคาร 5 / ส่วนทะเลแก้ว", MAPS_OTHER, 0));
        agencies.add(new Agency("คณะวิทยาการจัดการ", "คณะวิชา", "0-5526-7103", "ms@psru.ac.th", "อาคารคณะ / ส่วนทะเลแก้ว", MAPS_OTHER, 0));
        agencies.add(new Agency("คณะเทคโนโลยีการเกษตรและอาหาร", "คณะวิชา", "0-5526-7080", "kaset@psru.ac.th", "อาคารคณะ / ส่วนทะเลแก้ว", MAPS_OTHER, 0));
        agencies.add(new Agency("คณะเทคโนโลยีอุตสาหกรรม", "คณะวิชา", "0-5526-7004", "industrial.technology@psru.ac.th", "อาคารคณะ / ส่วนทะเลแก้ว", MAPS_OTHER, 0));
        agencies.add(new Agency("คณะสังคมศาสตร์และการพัฒนาท้องถิ่น", "คณะวิชา", "0-5526-7000 ต่อ 2210", "clmd@psru.ac.th", "อาคารคณะ / ส่วนทะเลแก้ว", MAPS_OTHER, 0));
        agencies.add(new Agency("คณะพยาบาลศาสตร์", "คณะวิชา", "0-5526-7057", "nurse@psru.ac.th", "อาคารคณะ / ส่วนทะเลแก้ว", MAPS_OTHER, 0));

        return agencies;
    }

    // เมธอดสำหรับกรองรายการ (Search Logic)
    private void filterList(String text) {
        List<Agency> filteredList = new ArrayList<>();
        String lowerCaseText = text.toLowerCase();

        for (Agency agency : allAgencyList) {
            // ตรวจสอบว่าชื่อหน่วยงาน, ประเภท, หรือที่ตั้ง มีคำที่ค้นหาอยู่หรือไม่
            if (agency.getName().toLowerCase().contains(lowerCaseText) ||
                    agency.getCategory().toLowerCase().contains(lowerCaseText) ||
                    agency.getLocation().toLowerCase().contains(lowerCaseText)) {
                filteredList.add(agency);
            }
        }

        // อัปเดตรายการใน Adapter ด้วย List ที่ถูกกรอง
        adapter.updateList(filteredList);
    }
}