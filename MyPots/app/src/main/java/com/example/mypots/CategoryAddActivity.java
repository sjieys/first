package com.example.mypots.ui;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mypots.databinding.CategoryAddPanelBinding;

// 이 액티비티는 스타일을 변경해서 대화상자처럼 보이게 할 예정입니다.
public class CategoryAddActivity extends AppCompatActivity {
    private CategoryAddPanelBinding panelBinding;

    public static final String EXTRA_CATEGORY_NAME = "com.example.mypots.CATEGORY_NAME";
    public static final String EXTRA_DISTANCE = "com.example.mypots.DISTANCE";
    public static final String EXTRA_TIME = "com.example.mypots.TIME";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        panelBinding = CategoryAddPanelBinding.inflate(getLayoutInflater());
        setContentView(panelBinding.getRoot());

        // 1. 외부 클릭 영역 (반투명 배경) 클릭 시 닫기
        // category_layout_panel (가장 바깥쪽 ConstraintLayout/LinearLayout)
        panelBinding.categoryLayoutPanel.setOnClickListener(v -> finish());

        // 2. 패널 내용 영역 클릭 시 닫히지 않도록
        panelBinding.categoryPanel.setOnClickListener(v -> {});

        // 3. 완료 버튼 클릭 시 결과 반환
        panelBinding.confirmButton.setOnClickListener(v -> {
            try {
                // 데이터 읽기
                String name = panelBinding.searchInput.getText().toString().trim();
                String distanceStr = panelBinding.distacneInput.getText().toString().trim();
                int distance = Integer.parseInt(distanceStr);
                int hour = panelBinding.timeInput.getHour();
                int minute = panelBinding.timeInput.getMinute();
                String time = String.format("%02d:%02d", hour, minute);

                // 결과 Intent에 담아 반환
                Intent resultIntent = new Intent();
                resultIntent.putExtra(EXTRA_CATEGORY_NAME, name);
                resultIntent.putExtra(EXTRA_DISTANCE, distance);
                resultIntent.putExtra(EXTRA_TIME, time);

                // 결과 설정 및 액티비티 종료 (이전 액티비티로 돌아감)
                setResult(RESULT_OK, resultIntent);
                finish();

            } catch (NumberFormatException e) {
                Toast.makeText(this, "거리를 숫자로 입력해주세요.", Toast.LENGTH_SHORT).show();
            }
        });

        // **새로운 액티비티로 전환했으므로, showPanel/hidePanel 애니메이션은 필요하지 않습니다.**
    }
}