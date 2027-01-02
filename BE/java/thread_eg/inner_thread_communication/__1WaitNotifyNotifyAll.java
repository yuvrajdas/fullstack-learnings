package thread_eg.inner_thread_communication;

class TotalEarnings extends Thread{

    int totalEarnings = 0;

    @Override
    public void run() {
        synchronized(this){
            for(int i=0; i<5; i++){
                totalEarnings+=10;
            }

            this.notify(); // notify waiting threads
        }
    }
}

public class __1WaitNotifyNotifyAll {
    
    public static void main(String[] args) throws InterruptedException {
        TotalEarnings te = new TotalEarnings();

        te.start();
        System.out.println(te.totalEarnings);

        synchronized(te){
            te.wait();
        }
    }
}
