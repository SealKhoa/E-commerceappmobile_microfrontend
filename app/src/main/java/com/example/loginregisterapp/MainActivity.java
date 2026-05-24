package com.example.loginregisterapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText edtEmail, edtPassword;
    Button btnLogin;
    TextView txtRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtEmail = findViewById(R.id.edtEmail);
        edtPassword = findViewById(R.id.edtPassword);
        btnLogin = findViewById(R.id.btnLogin);
        txtRegister = findViewById(R.id.txtRegister);

        // Nhận dữ liệu từ RegisterActivity gửi qua
        Intent intentFromRegister = getIntent();
        if (intentFromRegister != null) {
            String name = intentFromRegister.getStringExtra("user_name");
            String email = intentFromRegister.getStringExtra("user_email");
            
            if (email != null) {
                edtEmail.setText(email);
                Toast.makeText(this, "Welcome " + name, Toast.LENGTH_SHORT).show();
            }
        }

        txtRegister.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, RegisterActivity.class);
            startActivity(intent);
        });

        btnLogin.setOnClickListener(view -> {
            String email = edtEmail.getText().toString();
            String pass = edtPassword.getText().toString();

            SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
            String savedEmail = sharedPreferences.getString("email", "");
            String savedPass = sharedPreferences.getString("password", "");

            if (email.equals(savedEmail) && pass.equals(savedPass) && !email.isEmpty()) {
                Toast.makeText(this, "Login Success", Toast.LENGTH_SHORT).show();
                
                // Chuyển hướng tới HomeListView
                Intent intent = new Intent(MainActivity.this, HomeListView.class);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(this, "Login Failed", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
