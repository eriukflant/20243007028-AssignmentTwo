package com.example.assignmenttwo;

import android.app.Activity;
import android.graphics.Insets;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.widget.LinearLayout;

public abstract class MoleActivity extends Activity {
    protected void setScreen(int layout) {
        if (Build.VERSION.SDK_INT < 35) {
            setContentView(layout);
            return;
        }

        // Android 15 and later draw the system bars over the app.
        LinearLayout frame = new LinearLayout(this);
        frame.setOrientation(LinearLayout.VERTICAL);
        frame.setBackgroundColor(getColor(android.R.color.black));
        View statusBar = new View(this);
        statusBar.setBackgroundColor(getColor(R.color.purple));
        frame.addView(statusBar, new LinearLayout.LayoutParams(-1, 0));
        View screen = getLayoutInflater().inflate(layout, frame, false);
        frame.addView(screen, new LinearLayout.LayoutParams(-1, 0, 1));
        frame.setOnApplyWindowInsetsListener((view, insets) -> {
            Insets bars = insets.getInsets(WindowInsets.Type.systemBars()
                    | WindowInsets.Type.displayCutout());
            Insets keyboard = insets.getInsets(WindowInsets.Type.ime());
            LinearLayout.LayoutParams band = (LinearLayout.LayoutParams) statusBar.getLayoutParams();
            if (band.height != bars.top) {
                band.height = bars.top;
                statusBar.setLayoutParams(band);
            }
            frame.setPadding(bars.left, 0, bars.right, Math.max(bars.bottom, keyboard.bottom));
            return WindowInsets.CONSUMED;
        });
        setContentView(frame);
    }
}
