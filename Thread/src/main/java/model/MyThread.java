package model;
import java.util.concurrent.TimeUnit;

public class MyThread extends Thread {
    private String parameter;

    public MyThread(String parameter) {
        this.parameter = parameter;
    }

    @Override
    public void run() {
        while (!"exit".equals(parameter)) {
            System.out.println(" thread " + this.getName() +
                    "(id=" + this.getId() + ") parameter: " +
                    parameter);
            pauseOneSecond();
        }
        System.out.println(" thread " + this.getName() +
                "(id=" + this.getId() + ") parameter: " +
                parameter);
    }
    private void pauseOneSecond() {
        try {
            TimeUnit.SECONDS.sleep(1);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    public void setParameter(String parameter) {
        this.parameter = parameter;
    }
}
