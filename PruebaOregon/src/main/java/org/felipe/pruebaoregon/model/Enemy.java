package org.felipe.pruebaoregon.model;

public class Enemy extends Entity {

    private int health;
    private int damageOnHit;
    private double speed;

    public Enemy(Position position, int width, int height,
                 int health, int damageOnHit, double speed) {
        super(position, width, height);
        this.health = health;
        this.damageOnHit = damageOnHit;
        this.speed = speed;
    }

    public int getHealth() { return health; }

    public void takeDamage(int amount) {
        health -= amount;
        if (health < 0) health = 0;
    }

    public boolean isDead() { return health <= 0; }

    public int getDamageOnHit() { return damageOnHit; }

    public double getSpeed() { return speed; }

    public void moveTowards(Player player) {
        int px = player.getPosition().getX();
        int py = player.getPosition().getY();
        int ex = this.position.getX();
        int ey = this.position.getY();

        if (px > ex) position.setX(ex + 1);
        else if (px < ex) position.setX(ex - 1);

        if (py > ey) position.setY(ey + 1);
        else if (py < ey) position.setY(ey - 1);
    }
}
