package com.inhatc.android_finalproject;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import android.text.InputFilter;
import java.util.Random;
import android.content.Intent;

public class LoginActivity extends AppCompatActivity {

    EditText edtId, edtPw, edtCaptcha;
    TextView txtCaptcha;
    Button btnLogin, btnRefreshCaptcha;

    DatabaseReference database;

    String captchaText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        edtId = findViewById(R.id.edtId);
        edtPw = findViewById(R.id.edtPw);
        edtCaptcha = findViewById(R.id.edtCaptcha);
        txtCaptcha = findViewById(R.id.txtCaptcha);
        btnLogin = findViewById(R.id.btnLogin);
        btnRefreshCaptcha = findViewById(R.id.btnRefreshCaptcha);

        database = FirebaseDatabase.getInstance().getReference("users");

        // 캡차 생성
        createCaptcha();
        btnRefreshCaptcha.setOnClickListener(v -> {
            createCaptcha();
            edtCaptcha.setText("");
        });
        edtCaptcha = findViewById(R.id.edtCaptcha);

        edtCaptcha.setFilters(new InputFilter[] {
                new InputFilter.AllCaps()
        });

        btnLogin.setOnClickListener(v -> {

            String id = edtId.getText().toString().trim();
            String pw = edtPw.getText().toString().trim();
            String inputCaptcha = edtCaptcha.getText().toString().trim().toUpperCase();

            if (id.isEmpty() || pw.isEmpty() || inputCaptcha.isEmpty()) {
                Toast.makeText(this, "모든 항목을 입력해주세요.", Toast.LENGTH_SHORT).show();
                return;
            }

            // 캡차 검사
            if (!inputCaptcha.equals(captchaText)) {
                Toast.makeText(this, "캡차가 일치하지 않습니다.", Toast.LENGTH_SHORT).show();

                // 새 캡차 생성
                createCaptcha();

                edtCaptcha.setText("");

                return;
            }

            // Firebase 로그인 검사
            database.child(id).get().addOnSuccessListener(snapshot -> {

                if (!snapshot.exists()) {
                    Toast.makeText(this, "존재하지 않는 아이디입니다.", Toast.LENGTH_SHORT).show();
                    return;
                }

                User user = snapshot.getValue(User.class);

                String hashedPw = PasswordUtil.hashPassword(pw);

                if (user != null && user.password.equals(hashedPw)) {

                    getSharedPreferences("login", MODE_PRIVATE)
                            .edit()
                            .putBoolean("isLogin", true)
                            .putString("userId", id)
                            .apply();

                    Toast.makeText(this, "로그인 성공", Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
                    startActivity(intent);
                    finish();
                    //로그인 상태 유지

                    // TODO: 다음 화면 이동
                    // Intent intent = new Intent(LoginActivity.this, MapActivity.class);
                    // startActivity(intent);
                    // finish();

                } else {
                    Toast.makeText(this, "비밀번호가 틀렸습니다.", Toast.LENGTH_SHORT).show();
                }

            }).addOnFailureListener(e -> {
                Toast.makeText(this, "로그인 실패", Toast.LENGTH_SHORT).show();
            });
        });
    }

    // 랜덤 캡차 생성 함수
    private void createCaptcha() {

        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

        StringBuilder sb = new StringBuilder();

        Random random = new Random();

        for (int i = 0; i < 5; i++) {
            int index = random.nextInt(chars.length());
            sb.append(chars.charAt(index));
        }

        captchaText = sb.toString();

        txtCaptcha.setText(captchaText);
    }
}