package com.example.roguerunner;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;

public class Player {

    private Rect rect;
    private int y;
    private int x;
    private int width;
    private int height;

    private int yVelocity = 0;
    private int gravity = 2;
    private boolean isJumping = false;
    private int groundY;

    public Player(int screenX, int screenY) {
        width = 100;
        height = 100;
        x = 50;
        groundY = screenY - height;
        y = groundY;

        rect = new Rect(x, y, x + width, y + height);
    }

    public void update() {
        if (isJumping) {
            yVelocity += gravity;
            y += yVelocity;

            if (y > groundY) {
                y = groundY;
                yVelocity = 0;
                isJumping = false;
            }
        }

        // Update the rect
        rect.left = x;
        rect.top = y;
        rect.right = x + width;
        rect.bottom = y + height;
    }

    public void jump() {
        if (!isJumping) {
            yVelocity = -30; // Jump up
            isJumping = true;
        }
    }

    public Rect getRect() {
        return rect;
    }

    public void draw(Canvas canvas, Paint paint) {
        // Save the original color and style
        int originalColor = paint.getColor();
        Paint.Style originalStyle = paint.getStyle();

        // Draw body
        paint.setColor(Color.BLUE);
        paint.setStyle(Paint.Style.FILL);
        canvas.drawRect(rect, paint);

        // Draw a simple "eye"
        paint.setColor(Color.WHITE);
        canvas.drawCircle(rect.right - 20, rect.top + 30, 10, paint);

        // Restore the original color and style
        paint.setColor(originalColor);
        paint.setStyle(originalStyle);
    }
}
