package com.example.bai5;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnSinhVien;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnSinhVien = findViewById(R.id.btnSinhVien);

        btnSinhVien.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this,
                        DanhSachSinhVienActivity.class)));
    }
}