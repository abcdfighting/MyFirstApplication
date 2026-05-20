package com.jzhk.myfirstapplication;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Login2Activity extends AppCompatActivity implements View.OnClickListener, View.OnFocusChangeListener {

    private Button btnLogin, btnCode;
    private EditText etPhone, etCode;
    private int countdown = 60;
    private Handler handler = new Handler();
    private static final String TAG = "LifeCycle";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login2);
        Log.d(TAG, "创建活动，页面布局加载进内存了");
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        btnLogin = findViewById(R.id.btn_login);
        btnCode = findViewById(R.id.btn_code);
        etPhone = findViewById(R.id.et_phone);
        etCode = findViewById(R.id.et_code);
        btnLogin.setOnClickListener(this);
        btnCode.setOnClickListener(this);
        etPhone.setOnFocusChangeListener(this);
        etCode.setOnFocusChangeListener(this);

        int normalColor = 0xff68B0F8;
        int grayColor = Color.GRAY;
        ColorStateList colorStateList = new ColorStateList(
                new int[][]{
                        new int[]{-android.R.attr.state_enabled},  // 禁用
                        new int[]{}                                 // 正常
                },
                new int[]{
                        grayColor,
                        normalColor
                }
        );
        btnCode.setBackgroundTintList(colorStateList);
        btnLogin.setBackgroundTintList(colorStateList);
    }

    @Override
    public void onFocusChange(View v, boolean hasFocus) {
        int id = v.getId();
        String phonePattern = "^1[3-9]\\d{9}$";
        String phone = etPhone.getText().toString().trim();
        String code = etCode.getText().toString().trim();
        if (id == R.id.et_phone && !hasFocus) {
            if (phone.isEmpty() || phone.length() != 11 || !phone.matches(phonePattern)) {
                Toast.makeText(this, "请输入正确手机号", Toast.LENGTH_SHORT).show();
                return;
            }
        } else if (id == R.id.et_code && !hasFocus) {
            //校验验证码
        }
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        String phonePattern = "^1[3-9]\\d{9}$";
        String phone = etPhone.getText().toString().trim();
        String code = etCode.getText().toString().trim();
        if (id == R.id.btn_code) {
            if (phone.isEmpty() || phone.length() != 11 || !phone.matches(phonePattern)) {
                Toast.makeText(this, "请输入正确手机号", Toast.LENGTH_SHORT).show();
                return;
            }
            btnCode.setEnabled(false);
            countdown = 60;
            updateCountdown();
        } else if (id == R.id.btn_login) {
            if (phone.isEmpty() || code.isEmpty()) {
                Toast.makeText(this, "请填写完整信息", Toast.LENGTH_SHORT).show();
                return;
            }
            if (phone.length() != 11 || !phone.matches(phonePattern)) {
                Toast.makeText(this, "请输入正确手机号", Toast.LENGTH_SHORT).show();
                return;
            }
            Toast.makeText(Login2Activity.this, "正在登录中...", Toast.LENGTH_SHORT).show();
            handler.postDelayed(() -> {
                Toast.makeText(this, "登录成功", Toast.LENGTH_SHORT).show();
                btnLogin.setEnabled(false);
                btnCode.setEnabled(false);
                etPhone.setEnabled(false);
                etCode.setEnabled(false);
            }, 500);
            handler.postDelayed(() -> {
                Intent intent = new Intent(Login2Activity.this, HomeActivity.class);
                //intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
                Bundle bundle = new Bundle();
                bundle.putString("phone", phone);
                intent.putExtras(bundle);
                startActivity(intent);
                finish();
            }, 1500);
        }
    }

    private void updateCountdown() {
        if (countdown > 0) {
            btnCode.setText(countdown + "秒后重新获取");
            countdown--;
            handler.postDelayed(() -> updateCountdown(), 1000);
        } else {
            btnCode.setEnabled(true);
            btnCode.setText("获取验证码");
        }
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "开启活动，活动页面显示在屏幕上");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "恢复活动，能够与用户交互");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "暂停活动，无法与用户交互");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "停止活动，活动页面不在屏幕上显示");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacksAndMessages(null);
        Log.d(TAG, "销毁活动，页面从内存中清除");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(TAG, "重启活动，无需重复创建");
    }


}