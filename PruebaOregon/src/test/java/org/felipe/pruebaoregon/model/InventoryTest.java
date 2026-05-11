package org.felipe.pruebaoregon.model;

import org.felipe.pruebaoregon.model.Inventory;
import org.felipe.pruebaoregon.model.Item;
import org.felipe.pruebaoregon.model.ItemType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class InventoryTest {

    @Test
    public void testAddItemWithinMaxWeight() {
        Inventory inventory = new Inventory(10.0); // 10 kg
        Item food = new Item("F001", "Carne seca", ItemType.FOOD, 1.0, 3); // 3 kg

        boolean added = inventory.addItem(food);

        assertTrue(added);
        assertEquals(3.0, inventory.getCurrentWeight(), 0.0001);
    }

    @Test
    public void testAddItemExceedMaxWeight() {
        Inventory inventory = new Inventory(5.0);
        Item heavy = new Item("M001", "Caja pesada", ItemType.MEDICINE, 3.0, 2); // 6 kg

        boolean added = inventory.addItem(heavy);

        assertFalse(added);
        assertEquals(0.0, inventory.getCurrentWeight(), 0.0001);
    }

    @Test
    public void testFindAndRemoveItem() {
        Inventory inventory = new Inventory(10.0);
        Item ammo = new Item("A001", "Balas", ItemType.AMMO, 0.1, 20);

        inventory.addItem(ammo);

        assertNotNull(inventory.findById("A001"));
        boolean removed = inventory.removeItemById("A001");
        assertTrue(removed);
        assertNull(inventory.findById("A001"));
    }
}
