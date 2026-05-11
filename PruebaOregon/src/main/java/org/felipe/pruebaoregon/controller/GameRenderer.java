package org.felipe.pruebaoregon.controller;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import org.felipe.pruebaoregon.model.*;

public class GameRenderer {

    private final GameState state;

    public GameRenderer(GameState state) {
        this.state = state;
    }

    public void render(GraphicsContext gc) {
        double w = GameState.WORLD_WIDTH;
        double h = GameState.WORLD_HEIGHT;

        // Fondo según escenario
        ScenarioType type = state.getCurrentScenario().getType();
        Color bg;
        switch (type) {
            case PLAINS: bg = Color.DARKGREEN; break;
            case ROCKY_MOUNTAINS: bg = Color.DARKSLATEGRAY; break;
            case COLUMBIA_RIVER: bg = Color.DARKBLUE; break;
            default: bg = Color.BLACK;
        }
        gc.setFill(bg);
        gc.fillRect(0, 0, w, h);

        // Jugador
        Player p = state.getPlayer();
        gc.setFill(Color.YELLOW);
        gc.fillRect(p.getPosition().getX(), p.getPosition().getY(),
                p.getWidth(), p.getHeight());

        // Enemigos
        gc.setFill(Color.RED);
        for (Enemy e : state.getCurrentScenario().getEnemies()) {
            gc.fillRect(e.getPosition().getX(), e.getPosition().getY(),
                    e.getWidth(), e.getHeight());
        }

        // Balas
        gc.setFill(Color.WHITE);
        for (Bullet b : state.getBullets()) {
            gc.fillRect(b.getPosition().getX(), b.getPosition().getY(),
                    b.getWidth(), b.getHeight());
        }
    }
}
