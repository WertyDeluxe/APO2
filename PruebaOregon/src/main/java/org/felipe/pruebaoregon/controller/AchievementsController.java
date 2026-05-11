package org.felipe.pruebaoregon.controller;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import org.felipe.pruebaoregon.model.Achievement;
import org.felipe.pruebaoregon.model.AchievementTree;

import java.util.List;

public class AchievementsController {

    @FXML
    private ListView<String> achievementsList;

    private AchievementTree tree;

    public void setAchievementTree(AchievementTree tree) {
        this.tree = tree;
        loadAchievements();
    }

    private void loadAchievements() {
        achievementsList.getItems().clear();
        if (tree == null || tree.isEmpty()) {
            achievementsList.getItems().add("No hay logros desbloqueados todavía.");
            return;
        }

        List<Achievement> ordered = tree.inOrder();
        for (Achievement a : ordered) {
            achievementsList.getItems().add(a.toString());
        }
    }
}
