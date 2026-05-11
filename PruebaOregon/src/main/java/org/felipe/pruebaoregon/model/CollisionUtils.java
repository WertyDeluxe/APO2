package org.felipe.pruebaoregon.model;

public class CollisionUtils {

    public static boolean intersects(Entity a, Entity b) {
        int ax1 = a.getPosition().getX();
        int ay1 = a.getPosition().getY();
        int ax2 = ax1 + a.getWidth();
        int ay2 = ay1 + a.getHeight();

        int bx1 = b.getPosition().getX();
        int by1 = b.getPosition().getY();
        int bx2 = bx1 + b.getWidth();
        int by2 = by1 + b.getHeight();

        return ax1 < bx2 && ax2 > bx1 && ay1 < by2 && ay2 > by1;
    }
}
