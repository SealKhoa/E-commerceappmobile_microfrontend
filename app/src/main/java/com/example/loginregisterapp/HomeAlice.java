package com.example.loginregisterapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;

public class HomeAlice extends AppCompatActivity {

    EditText edtURL;
    Button btnLoad;
    ImageView imageView;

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

        edtURL = findViewById(R.id.edtURL);
        btnLoad = findViewById(R.id.btnLoadImage);
        imageView = findViewById(R.id.imageView);

        btnLoad.setOnClickListener(v -> {
            String url = edtURL.getText().toString().trim();
            
            if (!url.isEmpty()) {
                Glide.with(this)
                        .load(url)
                        .placeholder(android.R.drawable.progress_horizontal)
                        .error(android.R.drawable.stat_notify_error)
                        .into(imageView);
            } else {
                Toast.makeText(this, "Vui lòng nhập URL hình ảnh", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
