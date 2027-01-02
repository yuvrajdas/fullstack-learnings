package thread_eg;
class Counter{
    static int count = 0;
  
    public static synchronized void increment(){
        count++;
    }
}
public class __6Syncronization {

    public static void main(String[] args) throws InterruptedException {
        Counter c = new Counter();

        Thread t1 = new Thread(()->{
            for(int i=1; i<=1000; i++){
                c.increment();
            }
        });

          Thread t2 = new Thread(()->{
            for(int i=1; i<=1000; i++){
                c.increment();;
            }
        });

        t1.start();
        t2.start();
        

        System.out.println(c.count);
    }
}
