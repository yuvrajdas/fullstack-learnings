package thread_eg.syncronization_eg;

class BookThreaterSeatss{
    int totalSeats = 10;

    public void  bookSeats(int seats){

        System.out.println(Thread.currentThread().getName());
        System.out.println(Thread.currentThread().getName());
        System.out.println(Thread.currentThread().getName());
        System.out.println(Thread.currentThread().getName());
        System.out.println(Thread.currentThread().getName());
        System.out.println(Thread.currentThread().getName());
        System.out.println(Thread.currentThread().getName());
        System.out.println(Thread.currentThread().getName());
        System.out.println(Thread.currentThread().getName());
        System.out.println(Thread.currentThread().getName());
        synchronized(this){
            if(totalSeats>=seats){
                System.out.println("ticket booked successfully...");
                totalSeats-=seats;
                System.out.println("seats left : "+totalSeats);
            }else{
                System.out.println("Seats cannot be booked");
                System.out.println("Available seats : "+totalSeats);
            }
        }

        System.out.println(Thread.currentThread().getName());
        System.out.println(Thread.currentThread().getName());
        System.out.println(Thread.currentThread().getName());
        System.out.println(Thread.currentThread().getName());
        System.out.println(Thread.currentThread().getName());
        System.out.println(Thread.currentThread().getName());
        System.out.println(Thread.currentThread().getName());
        System.out.println(Thread.currentThread().getName());
        System.out.println(Thread.currentThread().getName());
        System.out.println(Thread.currentThread().getName());
    }
}


public class __3SyncronizedBlock extends Thread{
    
    public static BookThreaterSeatss b;
    int seats;

    public void run(){
        b.bookSeats(seats);
    }

    public static void main(String[] args) {
        b = new BookThreaterSeatss();

        __3SyncronizedBlock p1 = new __3SyncronizedBlock();
        p1.seats = 7;
        p1.start();


        __3SyncronizedBlock p2 = new __3SyncronizedBlock();
        p2.seats = 7;
        p2.start();
    }
}
