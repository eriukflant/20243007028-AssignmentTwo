package com.example.assignmenttwo;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Comparator;

public final class Leaderboard {
    private static final Leaderboard leaderboardInstance = new Leaderboard();
    private static final int MAX_LEADERBOARD_SIZE = 5;
    private static final String SCORES = "scores";
    private final ArrayList<Player> leaderboard = new ArrayList<>();
    private SharedPreferences preferences;

    private Leaderboard() {
    }

    public static Leaderboard getInstance() {
        return leaderboardInstance;
    }

    void load(Context context) {
        if (preferences != null) {
            return;
        }
        preferences = context.getApplicationContext().getSharedPreferences(
                "leaderboard", Context.MODE_PRIVATE);
        try {
            JSONArray scores = new JSONArray(preferences.getString(SCORES, "[]"));
            for (int i = 0; i < scores.length() && i < MAX_LEADERBOARD_SIZE; i++) {
                JSONObject entry = scores.getJSONObject(i);
                Avatar avatar = Avatar.valueOf(entry.getString("avatar"));
                leaderboard.add(new Player(entry.getString("name"), avatar,
                        entry.getInt("score"), context));
            }
        } catch (JSONException | IllegalArgumentException error) {
            Log.w("Leaderboard", "Could not read a saved score", error);
        }
    }

    public void updateLeaderboard(Player newPlayer) {
        leaderboard.add(newPlayer);
        // The stable sort keeps earlier players first when scores tie.
        leaderboard.sort(Comparator.comparingInt(Player::getPlayerScore).reversed());
        if (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
            leaderboard.remove(MAX_LEADERBOARD_SIZE);
        }
        save();
    }

    public ArrayList<Player> getLeaderboard() {
        return new ArrayList<>(leaderboard);
    }

    private void save() {
        JSONArray scores = new JSONArray();
        try {
            for (Player player : leaderboard) {
                JSONObject entry = new JSONObject();
                entry.put("name", player.getPlayerName());
                entry.put("avatar", player.getAvatar().name());
                entry.put("score", player.getPlayerScore());
                scores.put(entry);
            }
            preferences.edit().putString(SCORES, scores.toString()).apply();
        } catch (JSONException error) {
            Log.w("Leaderboard", "Could not write scores", error);
        }
    }
}
