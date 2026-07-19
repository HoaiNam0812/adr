package com.example.b4;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.b4.adapter.SchoolAdapter;
import com.example.b4.model.School;

import java.util.ArrayList;

public class Spinner1 extends AppCompatActivity {
    private ArrayList<School> list =  new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_spinner1);

        Spinner spd1 = findViewById(R.id.spncoanh);
        String[] coso = {"","","",""};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,R.)
    }
}
