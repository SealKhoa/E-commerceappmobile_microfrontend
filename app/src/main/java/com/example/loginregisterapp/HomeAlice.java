package com.example.loginregisterapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;

public class HomeAlice extends AppCompatActivity {

    private EditText edtURL, edtHomeName, edtHomeEmail, edtHomeAddress;
    private TextView txtWelcomeName;
    private Button btnLoad, btnSaveAvatar;
    private ImageView imageView;
    private String currentAvatarUrl;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home_alice);
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Ánh xạ
        txtWelcomeName = findViewById(R.id.txtWelcomeName);
        edtHomeName = findViewById(R.id.edtHomeName);
        edtHomeEmail = findViewById(R.id.edtHomeEmail);
        edtHomeAddress = findViewById(R.id.edtHomeAddress);
        edtURL = findViewById(R.id.edtURL);
        btnLoad = findViewById(R.id.btnLoadImage);
        imageView = findViewById(R.id.imageView);
        
        // Đổi tên nút Logout hoặc thêm nút mới để lưu Avatar
        Button btnLogout = findViewById(R.id.btnLogout);
        btnLogout.setText("Back to Feed");
        btnLogout.setOnClickListener(v -> finish());

        // Load dữ liệu cũ
        SharedPreferences prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        edtHomeName.setText(prefs.getString("name", ""));
        edtHomeEmail.setText(prefs.getString("email", ""));
        edtHomeAddress.setText(prefs.getString("address", ""));
        txtWelcomeName.setText("Welcome " + prefs.getString("name", "User"));
        currentAvatarUrl = prefs.getString("avatar_url", "");

        if (!currentAvatarUrl.isEmpty()) {
            Glide.with(this).load(currentAvatarUrl).circleCrop().into(imageView);
            edtURL.setText(currentAvatarUrl);
        }

        btnLoad.setOnClickListener(v -> {
            String url = edtURL.getText().toString().trim();
            if (!url.isEmpty()) {
                Glide.with(this)
                        .load(url)
                        .placeholder(android.R.drawable.progress_horizontal)
                        .error(android.R.drawable.stat_notify_error)
                        .circleCrop()
                        .into(imageView);
                
                // Lưu URL avatar mới vào SharedPreferences
                SharedPreferences.Editor editor = prefs.edit();
                editor.putString("avatar_url", url);
                editor.apply();
                Toast.makeText(this, "Avatar updated!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Please enter image URL", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
