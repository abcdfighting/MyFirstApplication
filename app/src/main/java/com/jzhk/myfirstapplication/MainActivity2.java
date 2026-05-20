package com.jzhk.myfirstapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        TextView tv2 = findViewById(R.id.tv2);
        tv2.setText("这是页面2");
        Button btn = findViewById(R.id.btn_return);
        btn.setText("返回主界面");
        if (btn != null) {
            btn.setOnClickListener(v -> startActivity(new Intent(MainActivity2.this, MainActivity.class)));
        }
    }
}