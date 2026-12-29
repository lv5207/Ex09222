package com.example.ex09222;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
TextView tvType, tvEquipment;
Button btnType, btnEquipment, btnPersonalMsg, btnReset;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvType = findViewById(R.id.tvType);
        tvEquipment = findViewById(R.id.tvEquipment);
        btnType = findViewById(R.id.btnType);
        btnEquipment = findViewById(R.id.btnEquipment);
        btnPersonalMsg = findViewById(R.id.btnPersonalMsg);
        btnReset = findViewById(R.id.btnReset);
    }
}