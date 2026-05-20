package com.jzhk.myfirstapplication;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.jzhk.myfirstapplication.Utils.SPUtils;

import java.util.Calendar;

public class InformationActivity extends AppCompatActivity implements View.OnClickListener {

    private int year, month, day;
    TextView tvBirthday;
    EditText etName;
    RadioGroup rgGender;
    CheckBox cbSwim, cbDraw, cbSing, cbDance, cbGame;
    Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_information);

        etName = findViewById(R.id.et_name);
        rgGender = findViewById(R.id.rg_gender);
        tvBirthday = findViewById(R.id.tv_birthday);
        cbGame = findViewById(R.id.cb_game);
        cbDance = findViewById(R.id.cb_dance);
        cbDraw = findViewById(R.id.cb_draw);
        cbSing = findViewById(R.id.cb_sing);
        cbSwim = findViewById(R.id.cb_swim);
        btnSave = findViewById(R.id.btn_save);

        tvBirthday.setOnClickListener(this);
        btnSave.setOnClickListener(this);

        fillSaveData();
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.tv_birthday) {
            Calendar calendar = Calendar.getInstance();
            year = calendar.get(Calendar.YEAR);
            month = calendar.get(Calendar.MONTH);
            day = calendar.get(Calendar.DAY_OF_MONTH);
            DatePickerDialog dialog = new DatePickerDialog(
                    this,
                    (view, selectedYear, selectedMonth, selectedDay) -> {
                        year = selectedYear;
                        month = selectedMonth;
                        day = selectedDay;
                        String date = year + "-" + (month + 1) + "-" + day;  // month是0-11，要+1
                        tvBirthday.setText(date);
                    },
                    year,
                    month,
                    day
            );
            dialog.getDatePicker().setMaxDate(System.currentTimeMillis());
            dialog.show();
        } else if (id == R.id.btn_save) {
            String name = etName.getText().toString();
            RadioButton rb = findViewById(rgGender.getCheckedRadioButtonId());
            String gender = rb.getText().toString();
            String birthday = year+"-"+(month+1)+"-"+day;
            SharedPreferences sp = getSharedPreferences("user_information",MODE_PRIVATE);
            sp.edit().putString("name",name)
                    .putString("gender",gender)
                    .putString("birthday",birthday)
                    .putBoolean("swim",cbSwim.isChecked())
                    .putBoolean("sing",cbSing.isChecked())
                    .putBoolean("draw",cbDraw.isChecked())
                    .putBoolean("dance",cbDance.isChecked())
                    .putBoolean("game",cbGame.isChecked())
                    .apply();
            Intent intent = new Intent(this,HomeActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
        }
    }

    private void fillSaveData(){
        SharedPreferences sp = getSharedPreferences("user_information",MODE_PRIVATE);
        String name = sp.getString("name","");
        if(!name.isEmpty()) etName.setText(name);

        String gender = sp.getString("gender","");
        if(gender.equals("男")) {
            rgGender.check(R.id.rb_male);
        } else if (gender.equals("女")) {
            rgGender.check(R.id.rb_female);
        }

        String birthday = sp.getString("birthday","");
        if(!birthday .isEmpty()) tvBirthday.setText(birthday);

        cbSwim.setChecked(sp.getBoolean("swim",false));
        cbSing.setChecked(sp.getBoolean("sing",false));
        cbDraw.setChecked(sp.getBoolean("draw",false));
        cbDance.setChecked(sp.getBoolean("dance",false));
        cbGame.setChecked(sp.getBoolean("game",false));
    }
}