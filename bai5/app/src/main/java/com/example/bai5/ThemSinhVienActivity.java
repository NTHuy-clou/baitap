package com.example.bai5;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class ThemSinhVienActivity extends AppCompatActivity {

    Button btnHuy;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_them_sinh_vien);

        btnHuy = findViewById(R.id.btnHuy);

        btnHuy.setOnClickListener(v -> finish());
    }
}