package thread_eg;

public class __4DaemonThreadEg extends Thread {
    
    public void run(){
        while (true) {
            System.out.println("Auto saving...");
            try{
                Thread.sleep(2000);
            }catch(InterruptedException e){
                break;
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        __4DaemonThreadEg dt = new __4DaemonThreadEg();
        dt.setDaemon(true);
        dt.start();

        System.out.println(Thread.currentThread().getName()+" is running...");
        Thread.sleep(5000);
        System.out.println("Main thread finished!");
        // System.out.println("is main thread autoSave alive : "+ Thread.currentThread().isAlive());
       
        Thread monitor = new Thread(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("Daemon alive: " + dt.isAlive());
        });

        monitor.start();
    }
}
