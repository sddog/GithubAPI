package com.example.roguerunner;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import java.util.Random;

public class Background {

    private int screenX, screenY;
    private int starCount = 100;
    private float[] starX = new float[starCount];
    private float[] starY = new float[starCount];
    private float[] starSpeed = new float[starCount];
    private Random random;

    public Background(int screenX, int screenY) {
        this.screenX = screenX;
        this.screenY = screenY;
        random = new Random();

        for (int i = 0; i < starCount; i++) {
            starX[i] = random.nextFloat() * screenX;
            starY[i] = random.nextFloat() * screenY;
            starSpeed[i] = 1 + random.nextFloat() * 3; // Speed between 1 and 4
        }
    }

    public void update() {
        for (int i = 0; i < starCount; i++) {
            starX[i] -= starSpeed[i];

            if (starX[i] < 0) {
                starX[i] = screenX;
                starY[i] = random.nextFloat() * screenY;
                starSpeed[i] = 1 + random.nextFloat() * 3;
            }
        }
    }

    public void draw(Canvas canvas, Paint paint) {
        // Save original color
        int originalColor = paint.getColor();
        paint.setColor(Color.BLACK);
        // Draw background color
        canvas.drawRect(0, 0, screenX, screenY, paint);

        // Draw stars
        paint.setColor(Color.WHITE);
        for (int i = 0; i < starCount; i++) {
            canvas.drawPoint(starX[i], starY[i], paint);
        }

        // Restore original color
        paint.setColor(originalColor);
    }
}
