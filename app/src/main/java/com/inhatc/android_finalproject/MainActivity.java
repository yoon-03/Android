package com.inhatc.android_finalproject;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    Button btnMainSignup, btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
//        boolean isLogin = getSharedPreferences("login", MODE_PRIVATE)
//                .getBoolean("isLogin", false);
//
//        if (isLogin) {
//            Intent intent = new Intent(MainActivity.this, HomeActivity.class);
//            startActivity(intent);
//            finish();
//            return;
//        } 자동로그인 추후 로그아웃기능 넣으면 주석해제


        btnMainSignup = findViewById(R.id.btnMainSignup);
        btnLogin = findViewById(R.id.btnLogin);

        // 이벤트 연결
        btnMainSignup.setOnClickListener(this);
        btnLogin.setOnClickListener(this);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    public void onClick(View v) {

        // 회원가입 버튼일경우 회원가입 activity로 이동
        if(v.getId() == R.id.btnMainSignup){

            Intent intent = new Intent(MainActivity.this, SignupActivity.class);
            startActivity(intent);

        }
        // 로그인 버튼일경우 로그인 activity로 이동
        else if(v.getId() == R.id.btnLogin){

            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            startActivity(intent);

        }
    }
}