package icesi.pacman.model;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyEvent;

import java.util.ArrayList;

public class PacMan extends Thread{
    private Canvas canvas;
    private GraphicsContext gc;

    private int frame;
    // 0 = idle | 1 = run
    private int state;

    private ArrayList<Image> idles;
    private ArrayList<Image> run;

    private double x;
    private double y;
    private double w;
    private double h;

    private boolean up;
    private boolean down;
    private boolean left;
    private boolean right;

    private Direction direction = Direction.RIGHT; // Dirección inicial

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    public PacMan(Canvas canvas, double x, double y, double w, double h) {
        this.canvas = canvas;
        this.gc = canvas.getGraphicsContext2D();
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;

        idles = new ArrayList<>();
        run = new ArrayList<>();

        Image image = new  Image(getClass().getResourceAsStream("/images/pac-man-Animation/pac-man-start.png"));
        idles.add(image);

        for (int i = 0; i < 4; i++) {
            image = new  Image(getClass().getResourceAsStream("/images/pac-man-Animation/pac-man-run0"+i+".png"));
            run.add(image);
        }
    }

    public void paint() {
        onMove();

        Image currentFrame;

        if (state == 0) {
            currentFrame = idles.get(0);
        } else {
            frame = frame % run.size();
            currentFrame = run.get(frame);
            frame++;
        }

        // ------- ROTACIÓN --------
        gc.save();

        // Mover origen al centro del sprite
        gc.translate(x + w / 2, y + h / 2);

        // Rotar según dirección
        switch (direction) {
            case UP:
                gc.rotate(-90);
                break;
            case DOWN:
                gc.rotate(90);
                break;
            case LEFT:
                gc.rotate(180);
                break;
            case RIGHT:
                gc.rotate(0);
                break;
        }

        // Dibujar sprite desde el centro
        gc.drawImage(currentFrame, -w / 2, -h / 2, w, h);

        gc.restore();
        // --------------------------
    }

    @Override
    public void run(){
        while (true){
            try {

                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void onMove(){
        if(up){
            y -= 10;
        }
        if (down){
            y += 10;
        }
        if (left){
            x -= 10;
        }
        if (right){
            x += 10;
        }

    }

    public void setOnKeyPressed(KeyEvent e){
        System.out.println(e.getCode());

        switch (e.getCode()) {
            case UP -> {
                direction = Direction.UP;
                up = true;
                state = 1;
            }
            case DOWN -> {
                direction = Direction.DOWN;
                down = true;
                state = 1;
            }
            case LEFT -> {
                direction = Direction.LEFT;
                left = true;
                state = 1;
            }
            case RIGHT -> {
                direction = Direction.RIGHT;
                right = true;
                state = 1;
            }

        }
    }

    public void setOnKeyReleased(KeyEvent e){
        switch (e.getCode()) {
            case UP -> {
                up = false;
                state = 0;
            }
            case DOWN -> {
                down = false;
                state = 0;
            }
            case LEFT -> {
                left = false;
                state = 0;
            }
            case RIGHT -> {
                right = false;
                state = 0;
            }
        }
    }
}
