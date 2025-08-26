package com.example.roguerunner;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import java.util.Random;

public class Obstacle {

    private Rect topRect;
    private Rect bottomRect;
    private int x;
    private int speed = 10;
    private int screenX;
    private int screenY;
    private int gap;
    private Random random;
    private boolean isPassed = false;

    public Obstacle(int screenX, int screenY) {
        this.screenX = screenX;
        this.screenY = screenY;
        this.random = new Random();
        this.gap = 400; // The gap between the top and bottom obstacles
        reset();
    }

    public void update() {
        x -= speed;

        if (x + topRect.width() < 0) {
            reset();
        }

        topRect.left = x;
        topRect.right = x + 200; // width of 200
        bottomRect.left = x;
        bottomRect.right = x + 200;
    }

    private void reset() {
        x = screenX;
        int topRectHeight = random.nextInt(screenY - gap);
        topRect = new Rect(x, 0, x + 200, topRectHeight);
        bottomRect = new Rect(x, topRectHeight + gap, x + 200, screenY);
        isPassed = false;
    }

    public Rect getTopRect() {
        return topRect;
    }

    public Rect getBottomRect() {
        return bottomRect;
    }

    public boolean isPassed() {
        return isPassed;
    }

    public void setPassed(boolean passed) {
        isPassed = passed;
    }

    public void draw(Canvas canvas, Paint paint) {
        // Save original color and style
        int originalColor = paint.getColor();
        Paint.Style originalStyle = paint.getStyle();

        // Set pipe color
        paint.setColor(Color.rgb(0, 153, 0)); // A shade of green
        paint.setStyle(Paint.Style.FILL);

        // Draw the main part of the obstacle
        canvas.drawRect(getTopRect(), paint);
        canvas.drawRect(getBottomRect(), paint);

        // Draw a border to make it look like a pipe
        paint.setColor(Color.BLACK);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(5);
        canvas.drawRect(getTopRect(), paint);
        canvas.drawRect(getBottomRect(), paint);

        // Restore paint style and color
        paint.setStyle(originalStyle);
        paint.setColor(originalColor);
    }
}
