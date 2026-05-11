package org.felipe.pruebaoregon.controller;

import javafx.animation.AnimationTimer;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;
import org.felipe.pruebaoregon.HelloApplication;

public class HelloController {

    @FXML
    private Canvas gameCanvas;

    @FXML
    private Label lifeLabel;

    @FXML
    private Label scoreLabel;

    @FXML
    private Label scenarioLabel;

    @FXML
    private Button achievementsButton; // si no lo usas directo, igual puede estar

    private GameLoop gameLoop;
    private AnimationTimer hudTimer;

    @FXML
    public void initialize() {
        // El GameLoop maneja lógica y render del juego
        gameLoop = new GameLoop(gameCanvas);
        gameLoop.start();

        // Timer ligero solo para refrescar el HUD
        hudTimer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                updateHud();
            }
        };
        hudTimer.start();
    }

    /**
     * Llamado desde HelloApplication después de cargar el FXML.
     */
    public void initScene(Scene scene) {
        scene.setOnKeyPressed(e -> {
            KeyCode code = e.getCode();
            if (code == KeyCode.W || code == KeyCode.UP) gameLoop.setUp(true);
            if (code == KeyCode.S || code == KeyCode.DOWN) gameLoop.setDown(true);
            if (code == KeyCode.A || code == KeyCode.LEFT) gameLoop.setLeft(true);
            if (code == KeyCode.D || code == KeyCode.RIGHT) gameLoop.setRight(true);
            if (code == KeyCode.SPACE) gameLoop.setShooting(true);
        });

        scene.setOnKeyReleased(e -> {
            KeyCode code = e.getCode();
            if (code == KeyCode.W || code == KeyCode.UP) gameLoop.setUp(false);
            if (code == KeyCode.S || code == KeyCode.DOWN) gameLoop.setDown(false);
            if (code == KeyCode.A || code == KeyCode.LEFT) gameLoop.setLeft(false);
            if (code == KeyCode.D || code == KeyCode.RIGHT) gameLoop.setRight(false);
            if (code == KeyCode.SPACE) gameLoop.setShooting(false);
        });

        scene.setOnMouseMoved(e -> {
            gameLoop.setMousePosition(e.getX(), e.getY());
        });
    }

    private void updateHud() {
        if (gameLoop == null) return;

        GameState st = gameLoop.getState();
        lifeLabel.setText("Vida: " + st.getPlayer().getHealth());
        scoreLabel.setText("Puntaje: " + st.getScore());
        scenarioLabel.setText("Escenario: " + st.getCurrentScenario().getType());
    }

    @FXML
    private void onShowAchievements() {
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("achievements-view.fxml"));
            Parent root = loader.load();

            AchievementsController controller = loader.getController();
            controller.setAchievementTree(gameLoop.getState().getAchievementTree());

            Stage stage = new Stage();
            stage.setTitle("Árbol de logros");
            stage.setScene(new Scene(root, 400, 300));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
