package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

public class ProfileActivity extends AppCompatActivity {
    TextView txtProfileName, txtName, txtDob, txtAge, txtGender, txtEmail, txtPhone;
    ImageView btnSetting;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        txtProfileName = findViewById(R.id.txtProfileName);
        txtName = findViewById(R.id.txtName);
        txtDob = findViewById(R.id.txtDob);
        txtAge = findViewById(R.id.txtAge);
        txtGender = findViewById(R.id.txtGender);
        txtEmail = findViewById(R.id.txtEmail);
        txtPhone = findViewById(R.id.txtPhone);
        btnSetting = findViewById(R.id.btnSetting);

        // Nhận dữ liệu từ LoginActivity
        Intent intent = getIntent();
        String username = intent.getStringExtra("username");
        String email = intent.getStringExtra("email");
        String phone = intent.getStringExtra("phone");

        // Thông tin giả lập thêm
        String name = "Nguyen Van A";
        String dob = "01/01/2000";
        String age = "25";
        String gender = "Male";

        txtProfileName.setText(username);
        txtName.setText("Name: " + name);
        txtDob.setText("Date of Birth: " + dob);
        txtAge.setText("Age: " + age);
        txtGender.setText("Gender: " + gender);
        txtEmail.setText("Email: " + email);
        txtPhone.setText("Phone: " + phone);

        // Quay lại LoginActivity khi bấm setting
        btnSetting.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent backIntent = new Intent(ProfileActivity.this, LoginActivity.class);
                startActivity(backIntent);
                finish();
            }
        });
    }
}