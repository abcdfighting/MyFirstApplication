package com.jzhk.myfirstapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.jzhk.myfirstapplication.Utils.SPUtils;

public class HomeActivity extends AppCompatActivity implements View.OnClickListener{

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        TextView tvWelcom = findViewById(R.id.tv_welcome);
        ImageButton ibDial = findViewById(R.id.ib_dial);
        Button btnLogout = findViewById(R.id.btn_logout);
        LinearLayout cardInfo = findViewById(R.id.card_info);

        ibDial.setOnClickListener(this);
        btnLogout.setOnClickListener(this);
        cardInfo.setOnClickListener(this);

//        Bundle bundle;
//        bundle = getIntent().getExtras();
//        if (bundle != null) {
//            String phone;
//            phone = bundle.getString("phone");
//            if (phone != null) {
//                tvWelcom.setText("欢迎光临，用户" + phone);
//                tvWelcom.setTextSize(10);
//            }
//        }

        String phone = SPUtils.getString(this,"phone");
        tvWelcom.setText("欢迎光临，用户" + phone);
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        if(id == R.id.btn_logout){
            getSharedPreferences("login_data", MODE_PRIVATE).edit().clear().apply();
            Intent intent = new Intent(this, UserLoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        } else if (id == R.id.ib_dial) {
            Intent intent = new Intent();
            intent.setAction(Intent.ACTION_DIAL);
            startActivity(intent);
        } else if (id == R.id.card_info) {
            Intent intent = new Intent(this,InformationActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
        }
    }
}