package thread_eg;

public class __3ThreadLifeCycle extends Thread {

    public __3ThreadLifeCycle(String tname){
        super(tname);
    }

    static synchronized void sharedTaks(){
         try{
            Thread.sleep(9000);
            System.out.println("further task");
        }catch(InterruptedException e){
            e.printStackTrace();
        }
    }

    public void run(){
       sharedTaks();
    }

    public static void main(String[] args) {
        __3ThreadLifeCycle t1 = new __3ThreadLifeCycle("t1-Thread");
        __3ThreadLifeCycle t2 = new __3ThreadLifeCycle("t2-Thread");
       
        t1.start();
        System.out.println(t1.getState() +" "+t1.getName()+" ---");

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(t1.getState() +" "+t1.getName());



        t2.start();
        System.out.println(t2.getState() +" "+t2.getName()+" ---");

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(t2.getState() +" "+t2.getName());

    }

}
