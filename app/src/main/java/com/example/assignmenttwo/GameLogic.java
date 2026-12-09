package com.example.assignmenttwo;

import android.content.Context;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;
import java.util.function.IntConsumer;

public final class GameLogic {
    private static final long MOLE_DISPLAY_TIME = 1_000L;
    private static final long GAME_DURATION = 30_000L;
    private static final int NO_MOLE = -1;
    private static final String SCORE = "score";
    private static final String DEADLINE = "deadline";
    private static final String NEXT_MOLE = "nextMole";

    private final Handler moleHandler = new Handler(Looper.getMainLooper());
    private final Runnable moleRunnable = this::moveMole;
    private final Random random = new Random();
    private final ArrayList<Mole> moles = new ArrayList<>();
    private final TextView scoreTextView;
    private final TextView timerTextView;
    private final Context context;

    private CountDownTimer gameTimer;
    private IntConsumer onGameFinished;
    private int currentScore;
    private int timeRemaining;
    private int currentMoleIndex = NO_MOLE;
    private long roundEndsAt;
    private long nextMoleAt;
    private boolean isGameRunning;

    public GameLogic(Context context, ArrayList<ImageView> moleViews,
                     TextView scoreText, TextView timerText) {
        this.context = context;
        scoreTextView = scoreText;
        timerTextView = timerText;
        for (int i = 0; i < moleViews.size(); i++) {
            Mole mole = new Mole(i, moleViews.get(i));
            mole.getImageView().setOnClickListener(view -> tapMole(mole));
            moles.add(mole);
        }
    }

    public void setOnGameFinished(IntConsumer listener) {
        onGameFinished = listener;
    }

    public void startGame() {
        currentScore = 0;
        nextMoleAt = SystemClock.elapsedRealtime();
        roundEndsAt = nextMoleAt + GAME_DURATION;
        resumeGame();
    }

    void resumeGame() {
        isGameRunning = true;
        updateScoreText();
        startTimer();
        if (isGameRunning) {
            startMoleLoop();
        }
    }

    public void startTimer() {
        long remaining = roundEndsAt - SystemClock.elapsedRealtime();
        if (remaining <= 0) {
            finishRound();
            return;
        }
        gameTimer = new CountDownTimer(remaining, 1_000L) {
            @Override
            public void onTick(long millisUntilFinished) {
                updateTimeText(millisUntilFinished);
            }

            @Override
            public void onFinish() {
                finishRound();
            }
        }.start();
    }

    void pauseGame() {
        isGameRunning = false;
        stopMoleLoop();
        if (gameTimer != null) {
            gameTimer.cancel();
            gameTimer = null;
        }
    }

    private void finishRound() {
        if (!isGameRunning) {
            return;
        }
        pauseGame();
        updateTimeText(0);
        onGameFinished.accept(currentScore);
    }

    private void startMoleLoop() {
        moleHandler.postDelayed(moleRunnable,
                Math.max(0L, nextMoleAt - SystemClock.elapsedRealtime()));
    }

    private void stopMoleLoop() {
        moleHandler.removeCallbacks(moleRunnable);
        hideMole();
    }

    private void moveMole() {
        long now = SystemClock.elapsedRealtime();
        if (!isGameRunning) {
            return;
        }
        if (now >= roundEndsAt) {
            finishRound();
            return;
        }
        int previousMole = currentMoleIndex;
        hideMole();
        int next = random.nextInt(moles.size());
        if (next == previousMole) {
            next = (next + 1 + random.nextInt(moles.size() - 1)) % moles.size();
        }
        showMole(next);
        nextMoleAt = now + MOLE_DISPLAY_TIME;
        startMoleLoop();
    }

    private void tapMole(Mole mole) {
        long now = SystemClock.elapsedRealtime();
        if (!isGameRunning || now >= roundEndsAt || now >= nextMoleAt
                || !mole.isVisible() || mole.getIndex() != currentMoleIndex) {
            return;
        }
        currentScore++;
        hideMole();
        updateScoreText();
    }

    private void showMole(int index) {
        currentMoleIndex = index;
        moles.get(index).setVisible(true);
    }

    private void hideMole() {
        if (currentMoleIndex != NO_MOLE) {
            moles.get(currentMoleIndex).setVisible(false);
            currentMoleIndex = NO_MOLE;
        }
    }

    private void updateScoreText() {
        scoreTextView.setText(context.getString(R.string.score_format, currentScore));
    }

    private void updateTimeText(long millisUntilFinished) {
        timeRemaining = (int) ((millisUntilFinished + 999L) / 1_000L);
        timerTextView.setText(context.getString(R.string.time_format, timeRemaining));
    }

    void saveState(Bundle state) {
        state.putInt(SCORE, currentScore);
        state.putLong(DEADLINE, roundEndsAt);
        state.putLong(NEXT_MOLE, nextMoleAt);
    }

    void restoreState(Bundle state) {
        currentScore = state.getInt(SCORE);
        roundEndsAt = state.getLong(DEADLINE);
        nextMoleAt = state.getLong(NEXT_MOLE);
    }
}
