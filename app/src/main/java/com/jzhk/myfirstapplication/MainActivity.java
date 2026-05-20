package com.jzhk.myfirstapplication;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity {

    private static final String  TAG = "MyFirstApp";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.d(TAG, "onCreate: 界面创建成功，进入主界面");
        Button btn = findViewById(R.id.btn_click);
        btn.setOnClickListener(v -> {
            Toast.makeText(MainActivity.this, "后台在打印日志", Toast.LENGTH_SHORT).show();
            Log.i(TAG, "按钮被点击了，Toast已显示");
        });
        Button btn2 = findViewById(R.id.btn_redirct);
        if (btn2 != null) {
            btn2.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, MainActivity2.class)));
        }
    }
}