package com.example.assignmenttwo;

import android.content.Context;
import android.graphics.drawable.Drawable;

public final class Player {
    private final String playerName;
    private final Drawable playerAvatar;
    private final int playerScore;
    private final Avatar avatar;

    Player(String name, Avatar avatar, int score, Context context) {
        playerName = name;
        playerAvatar = context.getDrawable(avatar.drawableId);
        playerScore = score;
        this.avatar = avatar;
    }

    public String getPlayerName() {
        return playerName;
    }

    public Drawable getPlayerAvatar() {
        return playerAvatar;
    }

    public int getPlayerScore() {
        return playerScore;
    }

    Avatar getAvatar() {
        return avatar;
    }
}
