package com.example.assignmenttwo;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class LeaderboardActivity extends MoleActivity {
    private final int[][] rowIds = {
            {R.id.leaderboard_row1, R.id.iv_leaderboard_avatar1, R.id.tv_leaderboard_name1, R.id.tv_leaderboard_score1},
            {R.id.leaderboard_row2, R.id.iv_leaderboard_avatar2, R.id.tv_leaderboard_name2, R.id.tv_leaderboard_score2},
            {R.id.leaderboard_row3, R.id.iv_leaderboard_avatar3, R.id.tv_leaderboard_name3, R.id.tv_leaderboard_score3},
            {R.id.leaderboard_row4, R.id.iv_leaderboard_avatar4, R.id.tv_leaderboard_name4, R.id.tv_leaderboard_score4},
            {R.id.leaderboard_row5, R.id.iv_leaderboard_avatar5, R.id.tv_leaderboard_name5, R.id.tv_leaderboard_score5}
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setScreen(R.layout.activity_leaderboard);
        Leaderboard leaderboard = Leaderboard.getInstance();
        leaderboard.load(this);
        ArrayList<Player> players = leaderboard.getLeaderboard();
        findViewById(R.id.tv_no_scores).setVisibility(players.isEmpty() ? View.VISIBLE : View.GONE);
        for (int i = 0; i < players.size(); i++) {
            showRow(rowIds[i], players.get(i));
        }
    }

    private void showRow(int[] ids, Player player) {
        ImageView avatar = findViewById(ids[1]);
        TextView name = findViewById(ids[2]);
        TextView score = findViewById(ids[3]);
        avatar.setImageDrawable(player.getPlayerAvatar());
        name.setText(getString(R.string.leaderboard_name, player.getPlayerName()));
        score.setText(getString(R.string.number_format, player.getPlayerScore()));
        findViewById(ids[0]).setVisibility(View.VISIBLE);
    }
}
