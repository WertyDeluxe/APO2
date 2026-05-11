package org.felipe.pruebaoregon.model;

public abstract class Weapon {

    protected String name;
    protected int damagePerShot;
    protected double fireRate; // disparos por segundo
    protected int magazineSize;
    protected int currentAmmoInMagazine;

    public Weapon(String name, int damagePerShot, double fireRate, int magazineSize) {
        this.name = name;
        this.damagePerShot = damagePerShot;
        this.fireRate = fireRate;
        this.magazineSize = magazineSize;
        this.currentAmmoInMagazine = magazineSize;
    }

    public String getName() { return name; }

    public int getDamagePerShot() { return damagePerShot; }

    public double getFireRate() { return fireRate; }

    public int getMagazineSize() { return magazineSize; }

    public int getCurrentAmmoInMagazine() { return currentAmmoInMagazine; }

    public boolean canShoot() {
        return currentAmmoInMagazine > 0;
    }

    public void shoot() {
        if (!canShoot()) {
            throw new IllegalStateException("No hay balas en el cargador");
        }
        currentAmmoInMagazine--;
    }

    public void reload(Player owner) {
        int missing = magazineSize - currentAmmoInMagazine;
        if (missing <= 0) return;

        int available = owner.getTotalAmmo();
        int toLoad = Math.min(missing, available);

        currentAmmoInMagazine += toLoad;
        owner.setTotalAmmo(available - toLoad);
    }
}
