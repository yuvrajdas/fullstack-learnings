package thread_eg.thread_methods;

public class __4JointMethod extends Thread{
    
    public void run(){
        try {
            Thread.sleep(5000);
            System.out.println("user thread.");

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) throws InterruptedException {
         /**
          * Join: makes the current thread (main) wait until the specified thread completes its execution.
          * 
          * 1. join is non-static method of Thread class.
          * 2. in join class we can also pass time to wait for a maximum time. 
          * 3. Join can throw InterruptedException
          * 
          * */ 

        __4JointMethod jm = new __4JointMethod();
        jm.start();
        jm.join(2000); // main thread wait maximum specified time i.e. 2 sec
        System.out.println("main thread");
    }
}
