package com.example.b4.model;

public class School {
    private  int hinh;
    private  String ten;

    public School(int hinh, String ten) {
        this.hinh = hinh;
        this.ten = ten;
    }

    public School() {
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public int getHinh() {
        return hinh;
    }

    public void setHinh(int hinh) {
        this.hinh = hinh;
    }
}
