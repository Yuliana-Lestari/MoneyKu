package com.yuliana.moneyku;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    Button btnRegister;
    TextView tvLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        btnRegister = findViewById(R.id.btnRegister);
        tvLogin = findViewById(R.id.tvLogin);

        // Tombol Register tidak melakukan aksi
        btnRegister.setOnClickListener(v -> {
            // Tidak ada aksi sesuai instruksi tugas
        });

        // Kembali ke halaman Login
        tvLogin.setOnClickListener(v -> finish());
    }
}
