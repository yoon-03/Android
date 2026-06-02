package com.inhatc.android_finalproject;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

public class MapFragment extends Fragment implements View.OnClickListener {

    private Button btnSaveDanger;
    private Button btnLoadDanger;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_map, container, false);
        btnSaveDanger = view.findViewById(R.id.btnSaveDanger);
        btnLoadDanger = view.findViewById(R.id.btnLoadDanger);

        btnSaveDanger.setOnClickListener(this);
        btnLoadDanger.setOnClickListener(this);

        return view;
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();

        if (id == R.id.btnSaveDanger) {
            // 위험지역 저장 버튼을 눌렀을 때 커스텀 팝업창 띄우기
            showSaveDangerDialog();
        }
        else if (id == R.id.btnLoadDanger) {
            // 불러오기 기능 구현
            Toast.makeText(getActivity(), "위험지역 목록을 불러옵니다.", Toast.LENGTH_SHORT).show();
        }
    }

    private void showSaveDangerDialog() {
        if (getActivity() == null) return;

        // 다이얼로그 빌더 생성
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        LayoutInflater inflater = requireActivity().getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_save_danger, null);
        builder.setView(dialogView);

        // 팝업창 내부 컴포넌트 연결
        TextView txtDialogLocation = dialogView.findViewById(R.id.txtDialogLocation);
        EditText edtDangerMemo = dialogView.findViewById(R.id.edtDangerMemo);
        Button btnDialogCancel = dialogView.findViewById(R.id.btnDialogCancel);
        Button btnDialogConfirm = dialogView.findViewById(R.id.btnDialogConfirm);

        //  다이얼로그 객체 생성 및 뒷배경 투명 처리 (둥근 모서리 반영용)
        AlertDialog dialog = builder.create();

        // 취소 버튼 클릭 리스너
        btnDialogCancel.setOnClickListener(v -> dialog.dismiss());

        // 저장 버튼 클릭 리스너
        btnDialogConfirm.setOnClickListener(v -> {
            String memo = edtDangerMemo.getText().toString().trim();

            if (memo.isEmpty()) {
                Toast.makeText(getActivity(), "메모를 입력해 주세요.", Toast.LENGTH_SHORT).show();
                return;
            }

            // 데이터베이스 연동 지점
            // 여기에 현재 지도 좌표값과 입력받은 'memo' 변수를 로컬 DB(SQLite/Room 등)에 저장하는 코드를 넣으시면 됩니다.

            Toast.makeText(getActivity(), "위험지역이 성공적으로 등록되었습니다.", Toast.LENGTH_SHORT).show();
            dialog.dismiss(); // 저장 후 팝업 닫기
        });

        // 팝업창 화면에 표시
        dialog.show();

        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);

            // 기기 화면 크기에 맞춰 가로 90% 크기로 중앙 정렬 강제 고정
            if (dialog.getWindow() != null) {
                android.view.WindowManager.LayoutParams params = dialog.getWindow().getAttributes();
                params.width = (int) (getResources().getDisplayMetrics().widthPixels * 0.9);
                params.height = android.view.WindowManager.LayoutParams.WRAP_CONTENT;
                dialog.getWindow().setAttributes(params);
            }
        }
    }
}
