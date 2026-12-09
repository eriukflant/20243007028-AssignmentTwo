package com.example.assignmenttwo;

import android.app.Activity;
import android.view.View;

public abstract class MoleActivity extends Activity {
    protected void setScreen(int layout) {
        setContentView(layout);
        View screen = findViewById(R.id.screen);
        screen.setFitsSystemWindows(true);
        screen.requestApplyInsets();
    }
}
