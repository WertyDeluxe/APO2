package org.felipe.pruebaoregon.model;

public class Scenario {

    private ScenarioType type;
    private LinkedList<Enemy> enemies;
    private LinkedList<Item> loot;
    private Scenario nextScenario;
    private Scenario previousScenario;

    public Scenario(ScenarioType type) {
        this.type = type;
        this.enemies = new LinkedList<>();
        this.loot = new LinkedList<>();
    }

    public ScenarioType getType() { return type; }

    public LinkedList<Enemy> getEnemies() { return enemies; }

    public LinkedList<Item> getLoot() { return loot; }

    public Scenario getNextScenario() { return nextScenario; }

    public Scenario getPreviousScenario() { return previousScenario; }

    public void setNextScenario(Scenario nextScenario) {
        this.nextScenario = nextScenario;
        if (nextScenario != null && nextScenario.previousScenario != this) {
            nextScenario.previousScenario = this;
        }
    }
}
