package com.yuliana.moneyku;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText etUsername, etPassword;
    Spinner spStatus;
    Button btnLogin;
    TextView tvRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        spStatus = findViewById(R.id.spStatus);
        btnLogin = findViewById(R.id.btnLogin);
        tvRegister = findViewById(R.id.tvRegister);

        // Pilihan status
        String[] status = {"Admin", "User"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                status
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spStatus.setAdapter(adapter);

        // Tombol Login
        btnLogin.setOnClickListener(v -> {

            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            String statusLogin = spStatus.getSelectedItem().toString();

            if (username.equals("admin")
                    && password.equals("admin123")
                    && statusLogin.equals("Admin")) {

                masukDashboard(username, statusLogin);

            } else if (username.equals("user")
                    && password.equals("user123")
                    && statusLogin.equals("User")) {

                masukDashboard(username, statusLogin);

            } else {

                Toast.makeText(this,
                        "Username, password, atau status salah!",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // Menu Register
        tvRegister.setOnClickListener(v -> {
            Intent intent = new Intent(
                    LoginActivity.this,
                    RegisterActivity.class
            );
            startActivity(intent);
        });
    }

    private void masukDashboard(String username, String status) {

        Intent intent = new Intent(
                LoginActivity.this,
                DashboardActivity.class
        );

        intent.putExtra("USERNAME", username);
        intent.putExtra("STATUS", status);

        startActivity(intent);
    }
}
