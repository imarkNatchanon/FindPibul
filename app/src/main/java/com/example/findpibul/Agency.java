package com.example.findpibul;

public class Agency {
    private String name;
    private String category;
    private String tel;
    private String email;
    private String location;
    private String mapsLink;      // 📌 ฟิลด์ใหม่สำหรับ Google Maps Link
    private int imageResource;    // 📌 ฟิลด์ใหม่สำหรับ Image Resource ID

    // Constructor ต้องรับ 7 พารามิเตอร์
    public Agency(String name, String category, String tel, String email, String location, String mapsLink, int imageResource) {
        this.name = name;
        this.category = category;
        this.tel = tel;
        this.email = email;
        this.location = location;
        this.mapsLink = mapsLink;
        this.imageResource = imageResource;
    }

    // Getter Methods ที่มีอยู่เดิม
    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getTel() {
        return tel;
    }

    public String getEmail() {
        return email;
    }

    public String getLocation() {
        return location;
    }

    // 📌 Getter สำคัญสำหรับ Maps Link
    public String getMapsLink() {
        return mapsLink;
    }

    // 📌 Getter สำคัญสำหรับ Image Resource
    public int getImageResource() {
        return imageResource;
    }
}