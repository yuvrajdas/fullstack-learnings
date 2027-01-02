package thread_eg.syncronization_eg;

class BookThreaterSeats_{
    static int totalSeats = 20;

    static synchronized public void bookSeat(int seats){
        if(totalSeats>=seats){
            System.out.println(seats+" Seats booked successfully");
            totalSeats-=seats;
            System.out.println(totalSeats+" Seats left");
        }else{
            System.out.println("seats cannot be booked");
            System.out.println("Available seats "+ totalSeats);
        }
    }
}

class MyThread1 extends Thread{

    BookThreaterSeats_ bts;
    int seats;

    MyThread1(BookThreaterSeats_ bts, int seats){
        this.bts = bts;
        this.seats = seats;
    }

    public void run() {
        bts.bookSeat(seats);    
    }
}

class MyThread2 extends Thread{

    BookThreaterSeats_ bts;
    int seats;

    MyThread2(BookThreaterSeats_ bts, int seats){
        this.bts = bts;
        this.seats = seats;
    }

    public void run() {
        bts.bookSeat(seats);    
    }
}

public class __4StaticSyncronization {
    
  public static void main(String[] args) {
    BookThreaterSeats_ bts1 = new BookThreaterSeats_();
    MyThread1 mt1 = new MyThread1(bts1, 18);
    mt1.start();

    MyThread1 mt2 = new MyThread1(bts1, 9);
    mt2.start();


    BookThreaterSeats_ bts2 = new BookThreaterSeats_();
    MyThread2 mt3 = new MyThread2(bts2, 13);
    mt3.start();

    MyThread2 mt4 = new MyThread2(bts2, 8);
    mt4.start();
  }
}
