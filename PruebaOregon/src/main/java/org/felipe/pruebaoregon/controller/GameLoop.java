package org.felipe.pruebaoregon.controller;

import javafx.animation.AnimationTimer;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;

public class GameLoop {

    private final GameState state;
    private final GameLogic logic;
    private final GameRenderer renderer;

    private final Canvas canvas;
    private final GraphicsContext gc;

    private boolean up, down, left, right, shooting;
    private double mouseX, mouseY;

    private long lastNanoTime;
    private AnimationTimer timer;

    public GameLoop(Canvas canvas) {
        this.canvas = canvas;
        this.gc = canvas.getGraphicsContext2D();

        this.state = new GameState();
        this.logic = new GameLogic(state);
        this.renderer = new GameRenderer(state);
    }

    public void start() {
        lastNanoTime = System.nanoTime();

        timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                double delta = (now - lastNanoTime) / 1_000_000_000.0;
                lastNanoTime = now;

                update(delta);
                renderer.render(gc);
            }
        };
        timer.start();
    }

    private void update(double delta) {
        if (state.isGameOver() || state.isGameCompleted()) {
            return;
        }

        double speed = 200.0;
        double dx = 0;
        double dy = 0;

        if (up) dy -= speed * delta;
        if (down) dy += speed * delta;
        if (left) dx -= speed * delta;
        if (right) dx += speed * delta;

        if (dx != 0 || dy != 0) {
            logic.movePlayer(dx, dy);
        }

        if (shooting) {
            logic.playerShootTowards(mouseX, mouseY);
        }

        logic.update(delta);
    }

    // setters para flags desde el controller FXML
    public void setUp(boolean up) { this.up = up; }
    public void setDown(boolean down) { this.down = down; }
    public void setLeft(boolean left) { this.left = left; }
    public void setRight(boolean right) { this.right = right; }
    public void setShooting(boolean shooting) { this.shooting = shooting; }

    public void setMousePosition(double x, double y) {
        this.mouseX = x;
        this.mouseY = y;
    }

    public GameState getState() { return state; }
}
