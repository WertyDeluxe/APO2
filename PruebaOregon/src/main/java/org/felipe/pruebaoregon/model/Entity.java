package org.felipe.pruebaoregon.model;

public abstract class Entity {

    protected Position position;
    protected int width;
    protected int height;

    public Entity(Position position, int width, int height) {
        this.position = position;
        this.width = width;
        this.height = height;
    }

    public Position getPosition() { return position; }

    public void setPosition(Position position) { this.position = position; }

    public int getWidth() { return width; }

    public int getHeight() { return height; }
}
