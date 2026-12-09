package com.example.assignmenttwo;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;

import java.util.ArrayList;

public class GameActivity extends MoleActivity {
    static final String EXTRA_SCORE = "com.example.assignmenttwo.SCORE";
    private GameLogic gameLogic;
    private boolean roundStarted;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setScreen(R.layout.activity_game);
        int[] holeIds = {
                R.id.iv_without_mole_01, R.id.iv_without_mole_02, R.id.iv_without_mole_03,
                R.id.iv_without_mole_04, R.id.iv_without_mole_05, R.id.iv_without_mole_06,
                R.id.iv_without_mole_07, R.id.iv_without_mole_08, R.id.iv_without_mole_09
        };
        ArrayList<ImageView> holes = new ArrayList<>();
        for (int id : holeIds) {
            holes.add(findViewById(id));
        }
        gameLogic = new GameLogic(this, holes,
                findViewById(R.id.tv_score_text), findViewById(R.id.tv_timer_text));
        gameLogic.setOnGameFinished(this::showPlayerScreen);
        if (savedInstanceState != null) {
            gameLogic.restoreState(savedInstanceState);
            roundStarted = true;
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (roundStarted) {
            gameLogic.resumeGame();
        } else {
            roundStarted = true;
            gameLogic.startGame();
        }
    }

    @Override
    protected void onPause() {
        gameLogic.pauseGame();
        super.onPause();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        gameLogic.saveState(outState);
        super.onSaveInstanceState(outState);
    }

    private void showPlayerScreen(int score) {
        Intent player = new Intent(this, PlayerActivity.class);
        player.putExtra(EXTRA_SCORE, score);
        startActivity(player);
        // Back from the score form returns to the menu.
        finish();
    }
}
