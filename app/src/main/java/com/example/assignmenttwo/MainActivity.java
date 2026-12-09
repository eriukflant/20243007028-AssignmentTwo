package com.example.assignmenttwo;

import android.content.Intent;
import android.os.Bundle;

public class MainActivity extends MoleActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setScreen(R.layout.activity_main);
        findViewById(R.id.btn_play).setOnClickListener(view -> onClickPlay());
        findViewById(R.id.btn_leaderboard).setOnClickListener(view -> onClickLeaderboard());
    }

    public void onClickPlay() {
        startActivity(new Intent(this, GameActivity.class));
    }

    public void onClickLeaderboard() {
        startActivity(new Intent(this, LeaderboardActivity.class));
    }
}
