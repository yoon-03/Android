package com.inhatc.android_finalproject;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class SignupActivity extends AppCompatActivity {
    EditText edtId, edtPw, edtPwCheck, edtPhone, edtGuardian, edtName;

    Button btnCheckId, btnSignup;

    DatabaseReference database;

    boolean isIdChecked = false;
    String checkedId = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_signup);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        edtId = findViewById(R.id.edtId);
        edtPw = findViewById(R.id.edtPw);
        edtPhone = findViewById(R.id.edtPhone);
        edtGuardian = findViewById(R.id.edtGuardian);
        edtName = findViewById(R.id.edtName);
        edtPwCheck = findViewById(R.id.edtPwCheck);


        btnCheckId = findViewById(R.id.btnCheckId);
        btnSignup = findViewById(R.id.btnSignup);

        database = FirebaseDatabase.getInstance().getReference("users");

        edtId.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                isIdChecked = false;
                checkedId = "";
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        btnCheckId.setOnClickListener(v -> {
            String id = edtId.getText().toString().trim();

            if (id.isEmpty()) {
                Toast.makeText(this, "아이디를 입력해주세요.", Toast.LENGTH_SHORT).show();
                return;
            }

            database.child(id).get().addOnSuccessListener(snapshot -> {
                if (snapshot.exists()) {
                    Toast.makeText(this, "이미 사용 중인 아이디입니다.", Toast.LENGTH_SHORT).show();
                    isIdChecked = false;
                    checkedId = "";
                } else {
                    Toast.makeText(this, "사용 가능한 아이디입니다.", Toast.LENGTH_SHORT).show();
                    isIdChecked = true;
                    checkedId = id;
                }
            }).addOnFailureListener(e -> {
                Toast.makeText(this, "중복확인 실패", Toast.LENGTH_SHORT).show();
            });
        });

        btnSignup.setOnClickListener(v -> {
            String id = edtId.getText().toString().trim();
            String pw = edtPw.getText().toString().trim();
            String phoneRaw = edtPhone.getText().toString().trim();
            String guardianRaw = edtGuardian.getText().toString().trim();
            String name = edtName.getText().toString().trim();
            String pwCheck = edtPwCheck.getText().toString().trim();

            if (!isIdChecked || !id.equals(checkedId)) {
                Toast.makeText(this, "아이디 중복확인을 해주세요.", Toast.LENGTH_SHORT).show();
                return;
            }

            String phone = formatPhoneNumber(phoneRaw);
            String guardian = formatPhoneNumber(guardianRaw);

            if (!pw.equals(pwCheck)) {
                Toast.makeText(this, "비밀번호가 일치하지 않습니다.", Toast.LENGTH_SHORT).show();
                return;
            }

            if (phone == null) {
                Toast.makeText(this, "전화번호는 숫자 11자리로 입력해주세요.", Toast.LENGTH_SHORT).show();
                return;
            }

            if (guardian == null) {
                Toast.makeText(this, "보호자 번호는 숫자 11자리로 입력해주세요.", Toast.LENGTH_SHORT).show();
                return;
            }
            if (id.isEmpty() || pw.isEmpty() || pwCheck.isEmpty()
                    || phoneRaw.isEmpty() || guardianRaw.isEmpty() || name.isEmpty()) {
                Toast.makeText(this, "모든 항목을 입력해주세요.", Toast.LENGTH_SHORT).show();
                return;
            }

            String hashedPw = PasswordUtil.hashPassword(pw);

            if (hashedPw == null) {
                Toast.makeText(this, "비밀번호 암호화 실패", Toast.LENGTH_SHORT).show();
                return;
            }

            User user = new User(name, phone, guardian, id, hashedPw);

//            User user = new User(name, phone, guardian, id, pw);

            database.child(id).setValue(user)
                    .addOnSuccessListener(unused -> {
                        Toast.makeText(this, "회원가입 성공", Toast.LENGTH_SHORT).show();
                        finish();
                    })
                    .addOnFailureListener(e -> {
                        Toast.makeText(this, "회원가입 실패: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    });
        });
    }


    //전화번호 파싱
    private String formatPhoneNumber(String input) {
        String onlyNumber = input.replaceAll("[^0-9]", "");

        if (onlyNumber.length() != 11) {
            return null;
        }

        return onlyNumber.substring(0, 3) + "-"
                + onlyNumber.substring(3, 7) + "-"
                + onlyNumber.substring(7, 11);
    }
}