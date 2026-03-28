package com.example.tugas1pemrogramanmobile;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnHello = findViewById(R.id.btnHello);

        btnHello.setOnClickListener(v -> {
            Toast.makeText(this, "Hello World", Toast.LENGTH_SHORT).show();
        });
    }
}