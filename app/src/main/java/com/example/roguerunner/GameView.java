package com.example.roguerunner;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;

public class GameView extends SurfaceView implements Runnable {

    private Thread gameThread;
    private SurfaceHolder surfaceHolder;
    private volatile boolean isPlaying;

    private Paint paint;
    private Player player;
    private Obstacle obstacle;
    private Background background;
    private int screenX, screenY;
    private int score = 0;

    public GameView(Context context, int screenX, int screenY) {
        super(context);
        this.screenX = screenX;
        this.screenY = screenY;
        surfaceHolder = getHolder();
        paint = new Paint();
        background = new Background(screenX, screenY);
        player = new Player(screenX, screenY);
        obstacle = new Obstacle(screenX, screenY);
    }

    @Override
    public void run() {
        while (isPlaying) {
            update();
            draw();
            control();
        }
    }

    private void update() {
        background.update();
        player.update();
        obstacle.update();

        if (Rect.intersects(player.getRect(), obstacle.getTopRect()) || Rect.intersects(player.getRect(), obstacle.getBottomRect())) {
            isPlaying = false;
        }

        if (!obstacle.isPassed() && obstacle.getTopRect().right < player.getRect().left) {
            score++;
            obstacle.setPassed(true);
        }
    }

    private void draw() {
        if (surfaceHolder.getSurface().isValid()) {
            Canvas canvas = surfaceHolder.lockCanvas();
            background.draw(canvas, paint);

            player.draw(canvas, paint);
            obstacle.draw(canvas, paint);

            paint.setColor(Color.WHITE);
            paint.setTextSize(50);
            canvas.drawText("Score: " + score, 50, 100, paint);

            if (!isPlaying) {
                paint.setTextSize(100);
                paint.setTextAlign(Paint.Align.CENTER);
                int xPos = (canvas.getWidth() / 2);
                int yPos = (int) ((canvas.getHeight() / 2) - ((paint.descent() + paint.ascent()) / 2));
                canvas.drawText("Game Over", xPos, yPos, paint);
            }

            surfaceHolder.unlockCanvasAndPost(canvas);
        }
    }

    private void control() {
        try {
            Thread.sleep(17);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void resume() {
        isPlaying = true;
        gameThread = new Thread(this);
        gameThread.start();
    }

    public void pause() {
        try {
            isPlaying = false;
            gameThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (event.getAction() == MotionEvent.ACTION_DOWN) {
            if (isPlaying) {
                player.jump();
            } else {
                player = new Player(screenX, screenY);
                obstacle = new Obstacle(screenX, screenY);
                score = 0;
                resume();
            }
        }
        return true;
    }
}
