package org.felipe.pruebaoregon.model;

public class Achievement implements Comparable<Achievement> {

    private String id;
    private String name;
    private String description;
    private int score;

    public Achievement(String id, String name, String description, int score) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.score = score;
    }

    public String getId() { return id; }

    public String getName() { return name; }

    public String getDescription() { return description; }

    public int getScore() { return score; }

    @Override
    public int compareTo(Achievement other) {
        return Integer.compare(this.score, other.score);
    }

    @Override
    public String toString() {
        return name + " (" + score + " pts)";
    }
}
