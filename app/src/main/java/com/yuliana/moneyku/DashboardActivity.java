package com.yuliana.moneyku;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

public class DashboardActivity extends AppCompatActivity {

    TextView tvWelcome, tvStatus;

    Button btnLogout;
    Button btnBeranda, btnTransaksi, btnProfil;

    String username, status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Menghubungkan komponen layout
        tvWelcome = findViewById(R.id.tvWelcome);
        tvStatus = findViewById(R.id.tvStatus);

        btnLogout = findViewById(R.id.btnLogout);
        btnBeranda = findViewById(R.id.btnBeranda);
        btnTransaksi = findViewById(R.id.btnTransaksi);
        btnProfil = findViewById(R.id.btnProfil);

        // Mengambil data dari LoginActivity
        username = getIntent().getStringExtra("USERNAME");
        status = getIntent().getStringExtra("STATUS");

        if (username == null) {
            username = "Pengguna";
        }

        if (status == null) {
            status = "User";
        }

        // Menampilkan nama dan status
        tvWelcome.setText("Selamat Datang, " + username + "!");
        tvStatus.setText("Status: " + status);

        // Mengatur menu berdasarkan status
        if ("Admin".equalsIgnoreCase(status)) {
            btnTransaksi.setText("Transaksi");
        } else {
            btnTransaksi.setText("Statistik");
        }

        // Menampilkan halaman Beranda pertama kali
        tampilkanFragment(new BerandaFragment());

        // Tombol Beranda
        btnBeranda.setOnClickListener(v -> {
            tampilkanFragment(new BerandaFragment());
        });

        // Tombol Transaksi / Statistik
        btnTransaksi.setOnClickListener(v -> {
            if ("Admin".equalsIgnoreCase(status)) {
                tampilkanFragment(new TransaksiFragment());
            } else {
                tampilkanFragment(new StatistikFragment());
            }
        });

        // Tombol Profil
        btnProfil.setOnClickListener(v -> {
            tampilkanFragment(new ProfilFragment());
        });

        // Tombol Logout
        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(
                    DashboardActivity.this,
                    LoginActivity.class
            );

            intent.setFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK |
                            Intent.FLAG_ACTIVITY_CLEAR_TASK
            );

            startActivity(intent);
            finish();
        });
    }

    // Fungsi untuk mengganti halaman Fragment
    private void tampilkanFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit();
    }
}
