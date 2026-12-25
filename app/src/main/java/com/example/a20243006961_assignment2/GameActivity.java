package com.example.a20243006961_assignment2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class GameActivity extends AppCompatActivity {
    private GameLogic gameLogic;
    private ArrayList<Mole> moleList;
    private TextView tvScore, tvTimer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        tvScore = findViewById(R.id.tv_score_text);
        tvTimer = findViewById(R.id.tv_timer_text);
        moleList = new ArrayList<>();

        // 9 holes
        int[] holeIds = {R.id.hole0, R.id.hole1, R.id.hole2,
                R.id.hole3, R.id.hole4, R.id.hole5,
                R.id.hole6, R.id.hole7, R.id.hole8};
        for (int i = 0; i < 9; i++) {
            ImageView iv = findViewById(holeIds[i]);
            Mole m = new Mole(i, iv);
            moleList.add(m);
            int finalI = i;
            iv.setOnClickListener(v -> {
                Mole touched = moleList.get(finalI);
                if (touched.isVisible()) {
                    gameLogic.addScore();
                    gameLogic.hideMole(finalI);
                }
            });
        }

        gameLogic = new GameLogic(this, moleList, tvScore, tvTimer, this);
        gameLogic.startGame();
    }

    public void onGameEnd(int finalScore) {
        Intent intent = new Intent(this, PlayerActivity.class);
        intent.putExtra("FINAL_SCORE", finalScore);
        startActivity(intent);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (gameLogic != null) gameLogic.stopMoleLoop();
    }
}


