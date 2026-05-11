package org.felipe.pruebaoregon.model;

public class Bullet extends Entity {

    private double vx;
    private double vy;
    private int damage;

    public Bullet(Position position, int width, int height,
                  double vx, double vy, int damage) {
        super(position, width, height);
        this.vx = vx;
        this.vy = vy;
        this.damage = damage;
    }

    public int getDamage() {
        return damage;
    }

    public void update(double deltaSeconds) {
        int newX = (int) (position.getX() + vx * deltaSeconds);
        int newY = (int) (position.getY() + vy * deltaSeconds);
        position.setX(newX);
        position.setY(newY);
    }
}
