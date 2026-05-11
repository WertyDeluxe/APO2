package org.felipe.pruebaoregon.controller;

import org.felipe.pruebaoregon.model.*;

import java.util.ArrayList;
import java.util.List;

public class GameLogic {

    private final GameState state;

    public GameLogic(GameState state) {
        this.state = state;
    }

    // =================== UPDATE GENERAL ===================

    public void update(double deltaSeconds) {
        if (state.isGameOver() || state.isGameCompleted()) return;

        updateBullets(deltaSeconds);
        updateEnemies(deltaSeconds);
        checkBulletEnemyCollisions();
        checkPlayerEnemyCollisions();
        checkScenarioCleared();
    }

    // =================== BALAS ===================

    private void updateBullets(double deltaSeconds) {
        List<Bullet> toRemove = new ArrayList<>();

        for (Bullet b : state.getBullets()) {
            b.update(deltaSeconds);
            int x = b.getPosition().getX();
            int y = b.getPosition().getY();

            if (x < 0 || x > GameState.WORLD_WIDTH ||
                    y < 0 || y > GameState.WORLD_HEIGHT) {
                toRemove.add(b);
            }
        }

        for (Bullet b : toRemove) {
            state.getBullets().removeFirstOccurrence(b);
        }
    }

    // =================== ENEMIGOS ===================

    private void updateEnemies(double deltaSeconds) {
        for (Enemy e : state.getCurrentScenario().getEnemies()) {
            if (!e.isDead()) {
                e.moveTowards(state.getPlayer());
            }
        }
    }

    // =================== COLISIONES ===================

    private boolean intersects(Entity a, Entity b) {
        int ax1 = a.getPosition().getX();
        int ay1 = a.getPosition().getY();
        int ax2 = ax1 + a.getWidth();
        int ay2 = ay1 + a.getHeight();

        int bx1 = b.getPosition().getX();
        int by1 = b.getPosition().getY();
        int bx2 = bx1 + b.getWidth();
        int by2 = by1 + b.getHeight();

        return ax1 < bx2 && ax2 > bx1 && ay1 < by2 && ay2 > by1;
    }

    private void checkBulletEnemyCollisions() {
        List<Bullet> bulletsToRemove = new ArrayList<>();
        List<Enemy> enemiesToRemove = new ArrayList<>();

        for (Bullet b : state.getBullets()) {
            for (Enemy e : state.getCurrentScenario().getEnemies()) {
                if (!e.isDead() && intersects(b, e)) {
                    e.takeDamage(b.getDamage());
                    bulletsToRemove.add(b);

                    if (e.isDead()) {
                        enemiesToRemove.add(e);
                        state.addScore(10);
                        dropLoot(e);
                    }
                }
            }
        }

        for (Bullet b : bulletsToRemove) {
            state.getBullets().removeFirstOccurrence(b);
        }
        for (Enemy e : enemiesToRemove) {
            state.getCurrentScenario().getEnemies().removeFirstOccurrence(e);
        }
    }

    private void checkPlayerEnemyCollisions() {
        for (Enemy e : state.getCurrentScenario().getEnemies()) {
            if (!e.isDead() && intersects(state.getPlayer(), e)) {
                state.getPlayer().takeDamage(e.getDamageOnHit());
            }
        }
    }

    // =================== ESCENARIOS & LOGROS ===================

    private void checkScenarioCleared() {
        Scenario current = state.getCurrentScenario();
        if (current.getEnemies().isEmpty()) {
            unlockScenarioAchievement(current.getType());

            if (current.getNextScenario() != null) {
                state.setCurrentScenario(current.getNextScenario());
                state.spawnWave(state.getCurrentScenario());
            } else {
                unlockFinalAchievement();
            }
        }
    }

    private void unlockScenarioAchievement(ScenarioType type) {
        AchievementTree tree = state.getAchievementTree();
        switch (type) {
            case PLAINS:
                tree.add(new Achievement("S1", "Llanuras a salvo",
                        "Limpiaste las praderas de enemigos", 10));
                break;
            case ROCKY_MOUNTAINS:
                tree.add(new Achievement("S2", "Señor de las Montañas",
                        "Sobreviviste a las Montañas Rocosas", 20));
                break;
            case COLUMBIA_RIVER:
                tree.add(new Achievement("S3", "Dueño del Río",
                        "Dominaste el Río Columbia", 30));
                break;
        }
    }

    private void unlockFinalAchievement() {
        state.getAchievementTree().add(
                new Achievement("F1", "Oregon Trail Survival",
                        "Completaste toda la travesía", 100));
    }

    // =================== DROPS ===================

    private void dropLoot(Enemy enemy) {
        Scenario scenario = state.getCurrentScenario();

        double r = Math.random();
        Item loot;

        if (r < 0.4) {
            loot = new Item("AMMO" + System.nanoTime(), "Balas",
                    ItemType.AMMO, 0.1, 5);
        } else if (r < 0.7) {
            loot = new Item("FOOD" + System.nanoTime(), "Ración de comida",
                    ItemType.FOOD, 0.5, 1);
        } else {
            loot = new Item("MED" + System.nanoTime(), "Botiquín",
                    ItemType.MEDICINE, 0.3, 1);
        }

        scenario.getLoot().addLast(loot);
        // Más adelante se puede dibujar y recoger en el mapa
    }

    // =================== ACCIONES DEL JUGADOR ===================

    public void movePlayer(double dx, double dy) {
        Player p = state.getPlayer();
        p.moveBy((int) dx, (int) dy);
    }

    public void playerShootTowards(double targetX, double targetY) {
        Player p = state.getPlayer();
        if (p.getEquippedWeapon() == null) return;

        // recarga automática si el cargador está vacío
        if (!p.getEquippedWeapon().canShoot()) {
            if (p.getTotalAmmo() > 0) {
                p.getEquippedWeapon().reload(p);
            } else {
                return;
            }
        }
        if (!p.getEquippedWeapon().canShoot()) return;

        p.getEquippedWeapon().shoot();

        // posición inicial de la bala
        Position pos = p.getPosition();
        double startX = pos.getX() + p.getWidth() / 2.0;
        double startY = pos.getY() + p.getHeight() / 2.0;

        double dx = targetX - startX;
        double dy = targetY - startY;
        double len = Math.sqrt(dx * dx + dy * dy);
        if (len == 0) return;

        double speed = 400.0;
        double vx = speed * dx / len;
        double vy = speed * dy / len;

        Bullet bullet = new Bullet(
                new Position((int) startX, (int) startY),
                8, 4,
                vx, vy,
                p.getEquippedWeapon().getDamagePerShot()
        );
        state.getBullets().addLast(bullet);
    }
}
