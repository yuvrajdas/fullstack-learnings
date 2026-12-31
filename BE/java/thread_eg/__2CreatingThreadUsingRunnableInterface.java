package thread_eg;

public class __2CreatingThreadUsingRunnableInterface implements Runnable{
    

    public void run(){
        System.out.println(Thread.currentThread().getName() +" is executing its task");
    }

    public static void main(String[] args) {
        __2CreatingThreadUsingRunnableInterface turi = new __2CreatingThreadUsingRunnableInterface();
        
        Thread t = new Thread(turi, "MYThead"); // Runnable is an interface and that has only run method to start the trean need to pass the instance of the class which implements runnable interface.
        
        // t.setName("changed"); // change the thread name.

        t.start();
    }
}
