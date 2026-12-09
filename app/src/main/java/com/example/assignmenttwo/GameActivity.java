package com.example.assignmenttwo;

import android.os.Bundle;

public class GameActivity extends MoleActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setScreen(R.layout.activity_game);
    }
}
