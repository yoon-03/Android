package com.inhatc.android_finalproject;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import androidx.fragment.app.Fragment;

public class MypageFragment extends Fragment implements View.OnClickListener {

    private LinearLayout btnManageGuardian;
    private LinearLayout btnManageDangerZones;
    private LinearLayout btnDangerGuide;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_mypage, container, false);

        btnManageGuardian = view.findViewById(R.id.btnManageGuardian);
        btnManageDangerZones = view.findViewById(R.id.btnManageDangerZones);
        btnDangerGuide = view.findViewById(R.id.btnDangerGuide);

        btnManageGuardian.setOnClickListener(this);
        btnManageDangerZones.setOnClickListener(this);
        btnDangerGuide.setOnClickListener(this);

        return view;
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btnManageGuardian) {
            // 보호자 연락처 관리 화면으로 이동
            Intent intent = new Intent(getActivity(), GuardianManageActivity.class);
            startActivity(intent);
        }
        else if (v.getId() == R.id.btnManageDangerZones) {
            // 위험지역 목록 편집 화면으로 이동
            Intent intent = new Intent(getActivity(), DangerListActivity.class);
            startActivity(intent);
        }
        else if (v.getId() == R.id.btnDangerGuide) {
            // 긴급상황 가이드 화면으로 이동
            Intent intent = new Intent(getActivity(), EmergencyGuide.class);
            startActivity(intent);
        }
    }
}