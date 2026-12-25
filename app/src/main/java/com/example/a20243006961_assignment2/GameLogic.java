package com.example.a20243006961_assignment2;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.CountDownTimer;
import android.widget.TextView;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Random;

public class GameLogic {
    public static final long MOLE_DISPLAY_TIME = 1000;
    public static final long GAME_DURATION = 30000;

    private int score;
    private TextView scoreText;
    private TextView timerText;
    private ArrayList<Mole> moleList;
    private Context context;
    private Handler moleHandler;
    private Runnable moleRunnable;
    private CountDownTimer countDownTimer;
    private Random random;
    private GameActivity gameActivity;

    public GameLogic(Context ctx, ArrayList<Mole> moles, TextView tvScore, TextView tvTimer, GameActivity activity) {
        context = ctx;
        moleList = moles;
        scoreText = tvScore;
        timerText = tvTimer;
        gameActivity = activity;
        score = 0;
        random = new Random();
        // 强制绑定主线程Looper，避免线程错误崩溃！关键修复！
        moleHandler = new Handler(Looper.getMainLooper());
    }

    public void startGame() {
        score = 0;
        updateScoreText();
        startTimer();
        startMoleLoop();
    }

    public void startTimer() {
        countDownTimer = new CountDownTimer(GAME_DURATION, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                long remain = millisUntilFinished / 1000;
                timerText.setText("Timer: " + remain);
            }

            @Override
            public void onFinish() {
                stopMoleLoop();
                gameActivity.onGameEnd(score);
            }
        };
        countDownTimer.start();
    }

    public void startMoleLoop() {
        moleRunnable = new Runnable() {
            @Override
            public void run() {
                int randomIndex = random.nextInt(9);
                showMole(randomIndex);

                // 指定时间之后隐藏地鼠
                moleHandler.postDelayed(() -> hideMole(randomIndex), MOLE_DISPLAY_TIME);

                // 安排下一轮地鼠出现
                moleHandler.postDelayed(this, MOLE_DISPLAY_TIME + 300);
            }
        };
        moleHandler.post(moleRunnable);
    }

    public void stopMoleLoop() {
        // 清除全部回调，防止页面销毁后继续执行
        moleHandler.removeCallbacks(moleRunnable);
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    public void showMole(int index) {
        Mole m = moleList.get(index);
        m.setVisible(true);
        m.getImageView().setImageResource(R.drawable.img_with_mole);
    }

    public void hideMole(int index) {
        Mole m = moleList.get(index);
        m.setVisible(false);
        m.getImageView().setImageResource(R.drawable.img_without_mole);
    }

    public void addScore() {
        score++;
        updateScoreText();
    }

    public void updateScoreText() {
        scoreText.setText("Score: " + score);
    }
}

