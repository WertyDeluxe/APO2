package org.felipe.pruebaoregon.controller;

import java.util.Random;
import org.felipe.pruebaoregon.model.*;

public class GameState {

    public static final double WORLD_WIDTH = 800;
    public static final double WORLD_HEIGHT = 600;

    private Player player;
    private Scenario firstScenario;
    private Scenario currentScenario;
    private LinkedList<Bullet> bullets;
    private AchievementTree achievementTree;
    private int score;

    private Random random = new Random();

    public GameState() {
        initWorld();
    }

    private void initWorld() {
        // Jugador: 3 vidas, inventario de 50kg
        player = new Player(new Position(400, 300), 30, 30,
                3, 50.0);

        // Equipar revólver
        player.equipWeapon(new Revolver());

        // Items iniciales
        Item ammoPack = new Item("AMMO01", "Caja de balas",
                ItemType.AMMO, 0.1, 30);
        Item food = new Item("FOOD01", "Carne seca",
                ItemType.FOOD, 0.5, 5);
        Item med = new Item("MED01", "Vendajes",
                ItemType.MEDICINE, 0.3, 3);

        player.getInventory().addItem(ammoPack);
        player.getInventory().addItem(food);
        player.getInventory().addItem(med);
        player.setTotalAmmo(30);

        // Escenarios
        Scenario plains = new Scenario(ScenarioType.PLAINS);
        Scenario mountains = new Scenario(ScenarioType.ROCKY_MOUNTAINS);
        Scenario river = new Scenario(ScenarioType.COLUMBIA_RIVER);

        plains.setNextScenario(mountains);
        mountains.setNextScenario(river);

        firstScenario = plains;
        currentScenario = plains;

        bullets = new LinkedList<>();
        achievementTree = new AchievementTree();
        score = 0;

        spawnWave(currentScenario);
    }

    // ============ helpers usados por la lógica ============

    public void spawnWave(Scenario scenario) {
        int count;
        switch (scenario.getType()) {
            case PLAINS: count = 5; break;
            case ROCKY_MOUNTAINS: count = 8; break;
            case COLUMBIA_RIVER: count = 10; break;
            default: count = 5;
        }

        for (int i = 0; i < count; i++) {
            int x = random.nextInt((int) WORLD_WIDTH);
            int y = random.nextInt((int) WORLD_HEIGHT);

            Enemy enemy = new Enemy(
                    new Position(x, y),
                    25, 25,
                    50,      // vida
                    1,       // daño por golpe (resta 1 vida)
                    1.0
            );
            scenario.getEnemies().addLast(enemy);
        }
    }

    // ============ getters/setters ============

    public Player getPlayer() { return player; }

    public Scenario getFirstScenario() { return firstScenario; }

    public Scenario getCurrentScenario() { return currentScenario; }

    public void setCurrentScenario(Scenario currentScenario) { this.currentScenario = currentScenario; }

    public LinkedList<Bullet> getBullets() { return bullets; }

    public AchievementTree getAchievementTree() { return achievementTree; }

    public int getScore() { return score; }

    public void addScore(int points) { this.score += points; }

    public boolean isGameOver() { return player.isDead(); }

    public boolean isGameCompleted() {
        return currentScenario.getNextScenario() == null
                && currentScenario.getEnemies().isEmpty();
    }
}
