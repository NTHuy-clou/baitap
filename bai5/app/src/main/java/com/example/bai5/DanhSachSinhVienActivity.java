package com.example.bai5;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class DanhSachSinhVienActivity extends AppCompatActivity {

    Button btnThem;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_danh_sach_sinh_vien);

        btnThem = findViewById(R.id.btnThemSinhVien);

        btnThem.setOnClickListener(v ->
                startActivity(new Intent(this,
                        ThemSinhVienActivity.class)));
    }
}