package com.jzhk.myfirstapplication;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.jzhk.myfirstapplication.Utils.SPUtils;

import java.util.Collections;
import java.util.Map;
import java.util.Set;

public class UserLoginActivity extends AppCompatActivity implements View.OnClickListener {

    private Button btnLogin, btnCode;
    private EditText etPhone, etCode;
    private CheckBox ckSystem;
    private int countdown = 60;
    private Handler handler = new Handler();
    private static final String TAG = "LifeCycle";

    // 颜色常量
    private static final int COLOR_ACTIVE = 0xff1976D2;   // 深蓝（可用、可点击）
    private static final int COLOR_WEAK = 0xff90CAF9;      // 浅蓝（弱化、提示不可用）
    private static final int COLOR_GRAY = Color.GRAY;      // 灰色（倒计时中）


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        SharedPreferences sp = getSharedPreferences("login_data",MODE_PRIVATE);
        boolean isLogin = sp.getBoolean("isLogin",false);
        Log.d("TAG", "isLogin = " + isLogin);
        if (isLogin) {
            Intent intent =new Intent(UserLoginActivity.this, HomeActivity.class);
            Bundle bundle = new Bundle();
            bundle.putString("phone",sp.getString("phone",""));
            intent.putExtras(bundle);
            startActivity(intent);
            finish();
            return;
        }

        setContentView(R.layout.activity_user_login);
        Log.d(TAG, "创建活动");

        btnLogin = findViewById(R.id.btn_login);
        btnCode = findViewById(R.id.btn_code);
        etPhone = findViewById(R.id.et_phone);
        etCode = findViewById(R.id.et_code);
        ckSystem = findViewById(R.id.ck_system);

        btnLogin.setOnClickListener(this);
        btnCode.setOnClickListener(this);

        // ========== 1. 初始状态：弱化但可点 ==========
        setButtonWeak(btnLogin);
        btnCode.setEnabled(false);  // 验证码按钮初始禁用（防止空号请求）

        // ========== 2. 监听输入，实时改变按钮外观 ==========
        etPhone.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }
            @Override
            public void afterTextChanged(Editable s) {
                updateButtonStates();
            }
        });

        etCode.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }
            @Override
            public void afterTextChanged(Editable s) {
                updateButtonStates();
            }
        });
    }

    // ========== 3. 实时更新按钮外观 ==========
    private void updateButtonStates() {
        String phone = etPhone.getText().toString().trim();
        String code = etCode.getText().toString().trim();
        boolean phoneValid = isValidPhone(phone);

        // --- 获取验证码按钮 ---
        // 只有"格式正确 + 不在倒计时"才亮
        if (phoneValid && btnCode.getText().toString().equals("获取验证码")) {
            setButtonActive(btnCode);
        } else if (!phoneValid) {
            btnCode.setEnabled(false);  // 格式不对，直接禁用
        }

        // --- 登录按钮 ---
        // 两个都填对了 → 高亮；否则弱化
        if (phoneValid && !code.isEmpty()) {
            setButtonActive(btnLogin);
        } else {
            setButtonWeak(btnLogin);
        }
    }

    // ========== 4. 按钮外观设置 ==========
    private void setButtonActive(Button btn) {
        btn.setEnabled(true);
        btn.setBackgroundTintList(ColorStateList.valueOf(COLOR_ACTIVE));
        btn.setTextColor(Color.WHITE);
    }

    private void setButtonWeak(Button btn) {
        btn.setEnabled(true);  // 可以点！只是不好看
        btn.setBackgroundTintList(ColorStateList.valueOf(COLOR_WEAK));
        btn.setTextColor(Color.WHITE);
    }

    // ========== 5. 校验方法 ==========
    private boolean isValidPhone(String phone) {
        return !phone.isEmpty() && phone.matches("^1[3-9]\\d{9}$") && phone.length() == 11;
    }

    // ========== 6. 点击事件 ==========
    @Override
    public void onClick(View v) {
        int id = v.getId();
        String phone = etPhone.getText().toString().trim();
        String code = etCode.getText().toString().trim();

        if (id == R.id.btn_code) {
            // 获取验证码（能点到这里说明格式已经对了）
            btnCode.setEnabled(false);
            btnCode.setBackgroundTintList(ColorStateList.valueOf(COLOR_GRAY));
            countdown = 60;
            updateCountdown();
            Toast.makeText(this, "验证码已发送", Toast.LENGTH_SHORT).show();

        } else if (id == R.id.btn_login) {
            // 逐项检查，缺什么提示什么
            if (phone.isEmpty()) {
                Toast.makeText(this, "请输入手机号", Toast.LENGTH_SHORT).show();
                etPhone.requestFocus();  // 光标定位到手机号
                return;
            }
            if (!isValidPhone(phone)) {
                Toast.makeText(this, "手机号格式不正确", Toast.LENGTH_SHORT).show();
                etPhone.requestFocus();
                return;
            }
            if (code.isEmpty()) {
                Toast.makeText(this, "请输入验证码", Toast.LENGTH_SHORT).show();
                etCode.requestFocus();
                return;
            }

            // 校验通过，执行登录
            Toast.makeText(this, "正在登录...", Toast.LENGTH_SHORT).show();
            btnLogin.setEnabled(false);
            btnCode.setEnabled(false);
            etPhone.setEnabled(false);
            etCode.setEnabled(false);

            handler.postDelayed(() -> {
                Toast.makeText(this, "登录成功", Toast.LENGTH_SHORT).show();
            }, 500);

            if(ckSystem.isChecked()){
                SPUtils.putString(this,"phone",phone);
                SPUtils.putBoolean(this,"isLogin",true);
            }

            handler.postDelayed(() -> {
                Intent intent = new Intent(UserLoginActivity.this, HomeActivity.class);
//                Bundle bundle = new Bundle();
//                bundle.putString("phone", phone);
//                intent.putExtras(bundle);
                startActivity(intent);
                finish();
            }, 1500);
        }
    }

    // ========== 7. 倒计时 ==========
    private void updateCountdown() {
        if (countdown > 0) {
            btnCode.setText(countdown + "秒后重新获取");
            countdown--;
            handler.postDelayed(() -> updateCountdown(), 1000);
        } else {
            btnCode.setText("获取验证码");
            // 倒计时结束，重新判断手机号格式
            String phone = etPhone.getText().toString().trim();
            if (isValidPhone(phone)) {
                setButtonActive(btnCode);
            }
        }
    }
}