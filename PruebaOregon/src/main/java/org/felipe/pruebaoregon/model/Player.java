package org.felipe.pruebaoregon.model;

public class Player extends Entity {

    private int maxHealth;
    private int health;
    private Inventory inventory;
    private Weapon equippedWeapon;
    private int totalAmmo;

    public Player(Position position, int width, int height,
                  int maxHealth, double inventoryMaxWeight) {
        super(position, width, height);
        this.maxHealth = maxHealth;
        this.health = maxHealth;
        this.inventory = new Inventory(inventoryMaxWeight);
        this.totalAmmo = 0;
    }

    public int getHealth() { return health; }

    public int getMaxHealth() { return maxHealth; }

    public Inventory getInventory() { return inventory; }

    public Weapon getEquippedWeapon() { return equippedWeapon; }

    public void equipWeapon(Weapon weapon) { this.equippedWeapon = weapon; }

    public void takeDamage(int amount) {
        health -= amount;
        if (health < 0) health = 0;
    }

    public boolean isDead() {
        return health <= 0;
    }

    public void moveBy(int dx, int dy) {
        position.setX(position.getX() + dx);
        position.setY(position.getY() + dy);
    }

    public int getTotalAmmo() { return totalAmmo; }

    public void setTotalAmmo(int totalAmmo) { this.totalAmmo = totalAmmo; }

    public void addAmmo(int amount) {
        this.totalAmmo += amount;
    }
}
