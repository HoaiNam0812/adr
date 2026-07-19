package com.example.b4;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.b4.adapter.SinhVienAdapter;
import com.example.b4.model.SinhVien;

import java.util.ArrayList;

public class Home extends AppCompatActivity {
    ListView lst;
    private ArrayList<SinhVien> list = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);


        lst=findViewById(R.id.lv1);
        Button btnadd = findViewById(R.id.btnAdd);
        list.add(new SinhVien("Hà Nội","Khuất Anh Chiến","Thạch Thất"));
        list.add(new SinhVien("Nam Định","Trần Hoài Nam","Giao Thuỷ"));

        list.add(new SinhVien("Sơn La","Trần Phương Thảo","Thành phố Sơn La"));

        list.add(new SinhVien("Hải Phòng","Đào Duy Khánh","Nhị Chiểu"));

        SinhVienAdapter adapter = new SinhVienAdapter(this,list);
        lst.setAdapter(adapter);
        btnadd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                list.add( new SinhVien());
                adapter.notifyDataSetChanged();
            }
        });

    }
}