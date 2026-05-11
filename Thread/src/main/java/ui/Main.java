package ui;
import model.*;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        /**
        MyThread thr1 = new MyThread("PARAMETER 1");
        thr1.start();
        MyThread thr2 = new MyThread("PARAMETER 2");
        thr2.start();
        pause(1000);
        thr1.setParameter("exit");
        pause(1000);
        System.out.println("Main thread exists");
        thr2.setParameter("exit");
        **/

        //RUNNABLE

        /**
        MyRunnable myRunnable1 = new MyRunnable("One");
        MyRunnable myRunnable2 = new MyRunnable("Two");
        Thread thr3 = new Thread(myRunnable1);
        thr3.start();
        Thread thr4 = new Thread(myRunnable2);
        thr4.start();
        pause(1000);
        myRunnable1.setParameter("exit");
        pause(1000);
        myRunnable2.setParameter("exit");
        System.out.println("Main thread exists");
         **/

        //REESCRIBIR HILO

        /**
        new Thread( () -> {
            for (int i = 0; i <= 10; i++) {
                System.out.println(i);
                pause(1000);
            }
        }).start();
        new Thread( () -> {
            for (int i = 0; i <= 10; i++) {
                System.out.println(i);
                pause(1000);
            }
        }).start();
        System.out.println("Main thread exists");
         **/

        Counter counter = new Counter();

        // creamos 3 hilos que comparten el MISMO counter
        Thread t1 = new Thread(new Worker(counter), "Hilo-1");
        Thread t2 = new Thread(new Worker(counter), "Hilo-2");
        Thread t3 = new Thread(new Worker(counter), "Hilo-3");

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println("Valor final del contador: " + counter.getValue());

        Thread semaforo = new Thread(new TrafficLightTask(), "Semaforo");
        semaforo.start();

    }
    public static void pause(int milliseconds){
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}