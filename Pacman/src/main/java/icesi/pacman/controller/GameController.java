package icesi.pacman.controller;

import icesi.pacman.model.PacMan;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;

public class GameController {
    @FXML
    private AnchorPane rootPane;
    @FXML
    private Canvas canvas;
    private GraphicsContext gc;
    private PacMan pacman;

    @FXML
    public void initialize() {
        canvas.widthProperty().bind(rootPane.widthProperty());
        canvas.heightProperty().bind(rootPane.heightProperty());
        canvas.widthProperty().addListener((obs, oldVal, newVal) -> paintBackground());
        canvas.heightProperty().addListener((obs, oldVal, newVal) -> paintBackground());
        paintBackground();

        gc = canvas.getGraphicsContext2D();
        pacman = new PacMan(canvas, 0, 0, 26, 26);
        pacman.start();

        initEvents();
        // Hilo grafico de JavaFX
        Platform.runLater(() -> {
            canvas.requestFocus();

            new Thread(() -> {
                while (true) {
                    try {

                        // si el canvas mide 0 NO pintes nada todavía
                        if (canvas.getWidth() > 0 && canvas.getHeight() > 0) {
                            Platform.runLater(() -> {
                                gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
                                paintBackground();
                                pacman.paint();
                            });
                        }

                        Thread.sleep(50);

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }).start();

        });
    }

    public void initEvents(){
        canvas.setOnKeyPressed(event -> {
            pacman.setOnKeyPressed(event);
        });

        canvas.setOnKeyReleased(event -> {
            pacman.setOnKeyReleased(event);
        });
    }

    private void paintBackground() {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
    }

}
