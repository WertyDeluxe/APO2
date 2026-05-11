package org.felipe.pruebaoregon.model;

import org.felipe.pruebaoregon.model.AchievementTree;
import org.felipe.pruebaoregon.model.Achievement;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class AchievementTreeTest {

    @Test
    public void testAddAndFindAchievement() {
        AchievementTree tree = new AchievementTree();

        Achievement a1 = new Achievement("A1", "Primer combate", "Gana tu primera pelea", 10);
        Achievement a2 = new Achievement("A2", "Sobreviviente", "Completa el viaje", 100);
        Achievement a3 = new Achievement("A3", "Explorador", "Visita todos los escenarios", 50);

        tree.add(a1);
        tree.add(a2);
        tree.add(a3);

        Achievement found = tree.findByScore(50);
        assertNotNull(found);
        assertEquals("Explorador", found.getName());
    }

    @Test
    public void testInOrderTraversal() {
        AchievementTree tree = new AchievementTree();

        tree.add(new Achievement("A1", "Primer combate", "Gana tu primera pelea", 10));
        tree.add(new Achievement("A2", "Sobreviviente", "Completa el viaje", 100));
        tree.add(new Achievement("A3", "Explorador", "Visita todos los escenarios", 50));

        List<Achievement> achievements = tree.inOrder();

        assertEquals(3, achievements.size());
        assertEquals(10, achievements.get(0).getScore());
        assertEquals(50, achievements.get(1).getScore());
        assertEquals(100, achievements.get(2).getScore());
    }
}
