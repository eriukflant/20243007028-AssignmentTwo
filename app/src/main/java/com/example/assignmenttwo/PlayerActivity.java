package com.example.assignmenttwo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;

public class PlayerActivity extends MoleActivity {
    private EditText playerName;
    private RadioGroup avatarChoices;
    private int finalScore;
    private Leaderboard leaderboardInstance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setScreen(R.layout.activity_player);
        finalScore = getIntent().getIntExtra(GameActivity.EXTRA_SCORE, 0);
        TextView score = findViewById(R.id.tv_playerscore);
        score.setText(getString(R.string.score_format, finalScore));
        playerName = findViewById(R.id.et_playername);
        avatarChoices = findViewById(R.id.rg_avatar);
        leaderboardInstance = Leaderboard.getInstance();
        leaderboardInstance.load(this);
        findViewById(R.id.btn_submit).setOnClickListener(this::onclickSubmit);
    }

    public void onclickSubmit(View view) {
        String name = playerName.getText().toString().trim();
        if (name.isEmpty()) {
            playerName.setError(getString(R.string.name_required));
            playerName.requestFocus();
            return;
        }
        view.setEnabled(false);
        Avatar avatar = Avatar.fromButton(avatarChoices.getCheckedRadioButtonId());
        leaderboardInstance.updateLeaderboard(new Player(name, avatar, finalScore, this));
        startActivity(new Intent(this, LeaderboardActivity.class));
        finish();
    }
}
