package com.example.a20243006961_assignment2;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class LeaderboardActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);
        ArrayList<Player> list = Leaderboard.getInstance().getLeaderboard();

        int[] avIds = {R.id.av1, R.id.av2, R.id.av3, R.id.av4, R.id.av5};
        int[] nameIds = {R.id.name1, R.id.name2, R.id.name3, R.id.name4, R.id.name5};
        int[] scoreIds = {R.id.score1, R.id.score2, R.id.score3, R.id.score4, R.id.score5};

        for (int i = 0; i < 5; i++) {
            ImageView av = findViewById(avIds[i]);
            TextView nameTv = findViewById(nameIds[i]);
            TextView scoreTv = findViewById(scoreIds[i]);
            if (i < list.size()) {
                Player p = list.get(i);
                av.setImageResource(p.getPlayerAvatar());
                nameTv.setText(p.getPlayerName());
                scoreTv.setText(String.valueOf(p.getPlayerScore()));
            } else {
                nameTv.setText("");
                scoreTv.setText("");
                av.setImageResource(0);
            }
        }
    }
}