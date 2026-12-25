package com.example.a20243006961_assignment2;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 改用代码绑定，不再依赖 xml android:onClick
        findViewById(R.id.btn_play).setOnClickListener(v -> {
            Log.d("MYTEST", "✅ Play Game clicked, ready to start GameActivity");
            Intent intent = new Intent(this, GameActivity.class);
            startActivity(intent);
        });
        findViewById(R.id.btn_leaderboard).setOnClickListener(v -> {
            Log.d("MYTEST", "✅ Leaderboard clicked");
            Intent intent = new Intent(this, LeaderboardActivity.class);
            startActivity(intent);
        });
    }
}