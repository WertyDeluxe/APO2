package org.felipe.pruebaoregon.model;

public class Item {

    private String id;
    private String name;
    private ItemType type;
    private double weight;
    private int quantity;

    public Item(String id, String name, ItemType type, double weight, int quantity) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.weight = weight;
        this.quantity = quantity;
    }

    public String getId() { return id; }

    public String getName() { return name; }

    public ItemType getType() { return type; }

    public double getWeight() { return weight; }

    public int getQuantity() { return quantity; }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getTotalWeight() {
        return weight * quantity;
    }
}
