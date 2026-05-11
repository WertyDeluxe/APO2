package model;

public class TrafficLightTask implements Runnable {

    private TrafficLightColor current = TrafficLightColor.RED;

    @Override
    public void run() {
        try {
            while (true) {
                switch (current) {
                    case RED:
                        System.out.println("🔴 ROJO - detener");
                        Thread.sleep(2000); // 2 segundos
                        current = TrafficLightColor.GREEN;
                        break;
                    case GREEN:
                        System.out.println("🟢 VERDE - avanzar");
                        Thread.sleep(2000);
                        current = TrafficLightColor.YELLOW;
                        break;
                    case YELLOW:
                        System.out.println("🟡 AMARILLO - precaución");
                        Thread.sleep(2000);
                        current = TrafficLightColor.RED;
                        break;
                }
            }
        } catch (InterruptedException e) {
            System.out.println("Semáforo detenido.");
            Thread.currentThread().interrupt();
        }
    }
}
