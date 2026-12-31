package thread_eg.thread_methods;

public class __1ThreadMethods extends Thread {
    
    public void run(){
        System.out.println(Thread.currentThread().isAlive()+" Hello");

    }

    public static void main(String[] args) {

        __1ThreadMethods th = new __1ThreadMethods();
        th.start();
        


        Thread t = new Thread();
        t.setName("Yuvraj");
        t.start();
        // System.out.println(t.currentThread());
        // System.out.println(t.getName());
    }
}
