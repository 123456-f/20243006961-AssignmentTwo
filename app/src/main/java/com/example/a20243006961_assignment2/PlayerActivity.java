package com.example.a20243006961_assignment2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class PlayerActivity extends AppCompatActivity {
    private int finalScore;
    private RadioGroup rgAvatar;
    private EditText etName;
    private int avatarRes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);
        finalScore = getIntent().getIntExtra("FINAL_SCORE", 0);
        TextView tvScore = findViewById(R.id.tv_final_score);
        tvScore.setText("Your Score: " + finalScore);
        etName = findViewById(R.id.et_playername);
        rgAvatar = findViewById(R.id.rg_avatar);
    }

    public void onClickSubmit(View view) {
        String name = etName.getText().toString().trim();
        if (name.isEmpty()) return;

        int checkedId = rgAvatar.getCheckedRadioButtonId();
        if (checkedId == R.id.rb_grey) avatarRes = R.drawable.img_grey_mole;
        else if (checkedId == R.id.rb_blue) avatarRes = R.drawable.img_blue_mole;
        else if (checkedId == R.id.rb_orange) avatarRes = R.drawable.img_orange_mole;
        else if (checkedId == R.id.rb_green) avatarRes = R.drawable.img_green_mole;
        else if (checkedId == R.id.rb_purple) avatarRes = R.drawable.img_purple_mole;
        else if (checkedId == R.id.rb_pink) avatarRes = R.drawable.img_pink_mole;
        else avatarRes = R.drawable.img_grey_mole;

        Player newPlayer = new Player(name, avatarRes, finalScore);
        Leaderboard.getInstance().updateLeaderboard(newPlayer);

        Intent intent = new Intent(this, LeaderboardActivity.class);
        startActivity(intent);
    }
}