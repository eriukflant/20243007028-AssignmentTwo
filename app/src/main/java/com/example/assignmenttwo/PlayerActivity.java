package com.example.assignmenttwo;

import android.os.Bundle;
import android.widget.TextView;

public class PlayerActivity extends MoleActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setScreen(R.layout.activity_player);
        int finalScore = getIntent().getIntExtra(GameActivity.EXTRA_SCORE, 0);
        TextView score = findViewById(R.id.tv_playerscore);
        score.setText(getString(R.string.score_format, finalScore));
    }
}
