package com.inhatc.android_finalproject;

import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

public class HomeFragment extends Fragment implements View.OnClickListener {

    Button btnCall, btnMessage, btnGuardian, btnSiren;

    MediaPlayer mediaPlayer;

    public HomeFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_home, container, false);

        btnCall = view.findViewById(R.id.btnCall);
        btnMessage = view.findViewById(R.id.btnMessage);
        btnGuardian = view.findViewById(R.id.btnGuardian);
        btnSiren = view.findViewById(R.id.btnSiren);

        btnCall.setOnClickListener(this);
        btnMessage.setOnClickListener(this);
        btnGuardian.setOnClickListener(this);
        btnSiren.setOnClickListener(this);

        return view;
    }

    @Override
    public void onClick(View v) {

        // 긴급전화
        if(v.getId() == R.id.btnCall){

            Intent intent = new Intent(Intent.ACTION_CALL);
            intent.setData(Uri.parse("tel:112"));
            startActivity(intent);
        }

        // 현재 위치 문자 전송
        else if(v.getId() == R.id.btnMessage){

            Toast.makeText(getContext(),
                    "현재 위치 문자를 전송했습니다.",
                    Toast.LENGTH_SHORT).show();

            // 실제 문자 전송은 나중에 추가
        }

        // 보호자 연락
        else if(v.getId() == R.id.btnGuardian){

            Intent intent = new Intent(Intent.ACTION_CALL);
            intent.setData(Uri.parse("tel:01012345678"));
            startActivity(intent);
        }

        // 사이렌
        else if(v.getId() == R.id.btnSiren){

        }
    }
}