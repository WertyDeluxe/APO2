package org.felipe.pruebaoregon.model;

import java.util.Comparator;

public class Inventory {

    private LinkedList<Item> items;
    private double maxWeight;

    public Inventory(double maxWeight) {
        this.maxWeight = maxWeight;
        this.items = new LinkedList<>();
    }

    public double getMaxWeight() { return maxWeight; }

    public void setMaxWeight(double maxWeight) { this.maxWeight = maxWeight; }

    public double getCurrentWeight() {
        double total = 0;
        for (Item item : items) {
            total += item.getTotalWeight();
        }
        return total;
    }

    public boolean canAdd(Item item) {
        return getCurrentWeight() + item.getTotalWeight() <= maxWeight;
    }

    public boolean addItem(Item item) {
        if (!canAdd(item)) {
            return false;
        }
        items.addLast(item);
        return true;
    }

    public boolean removeItemById(String id) {
        for (Item item : items) {
            if (item.getId().equals(id)) {
                return items.removeFirstOccurrence(item);
            }
        }
        return false;
    }

    public Item findById(String id) {
        for (Item item : items) {
            if (item.getId().equals(id)) {
                return item;
            }
        }
        return null;
    }

    public void sortByName() {
        items.sort(Comparator.comparing(Item::getName));
    }

    public void sortByTypeThenName() {
        items.sort((a, b) -> {
            int cmp = a.getType().compareTo(b.getType());
            if (cmp != 0) return cmp;
            return a.getName().compareTo(b.getName());
        });
    }

    public LinkedList<Item> getItems() {
        return items;
    }
}
