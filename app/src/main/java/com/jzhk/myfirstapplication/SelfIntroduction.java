package com.jzhk.myfirstapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SelfIntroduction extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_self_introduction);
        Button btn = findViewById(R.id.btn_selfintroduction);
        if (btn != null) {
            btn.setOnClickListener(v -> startActivity(new Intent(SelfIntroduction.this, SelfIntroduction2.class)));
        }
    }
}