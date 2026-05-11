package org.felipe.pruebaoregon.model;

import java.util.ArrayList;
import java.util.List;

public class AchievementTree {

    private AchievementNode root;

    public void add(Achievement achievement) {
        root = addRecursive(root, achievement);
    }

    private AchievementNode addRecursive(AchievementNode current, Achievement achievement) {
        if (current == null) {
            return new AchievementNode(achievement);
        }

        int cmp = achievement.compareTo(current.data);
        if (cmp < 0) {
            current.left = addRecursive(current.left, achievement);
        } else if (cmp > 0) {
            current.right = addRecursive(current.right, achievement);
        } else {
            // Si se repite el score, podrías:
            // 1) ignorarlo, 2) meterlo a un lado fijo o 3) cambiar el criterio.
            // Por simplicidad lo ignoramos.
        }
        return current;
    }

    public Achievement findByScore(int score) {
        return findByScoreRecursive(root, score);
    }

    private Achievement findByScoreRecursive(AchievementNode current, int score) {
        if (current == null) return null;

        if (score == current.data.getScore()) return current.data;
        if (score < current.data.getScore()) return findByScoreRecursive(current.left, score);
        return findByScoreRecursive(current.right, score);
    }

    public List<Achievement> inOrder() {
        List<Achievement> list = new ArrayList<>();
        inOrderRecursive(root, list);
        return list;
    }

    private void inOrderRecursive(AchievementNode current, List<Achievement> list) {
        if (current == null) return;
        inOrderRecursive(current.left, list);
        list.add(current.data);
        inOrderRecursive(current.right, list);
    }

    public boolean isEmpty() {
        return root == null;
    }
}
