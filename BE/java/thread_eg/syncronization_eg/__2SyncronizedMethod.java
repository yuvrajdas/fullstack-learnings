package thread_eg.syncronization_eg;

class BookThreaterSeats{
    int totalSeats = 10;

    synchronized public void bookTickets(int seats){

        if(totalSeats>=seats){
            System.out.println("ticket booked successfuly..");
            totalSeats-=seats;
            System.out.println("Available seeats : "+totalSeats);
        }else{
            System.out.println("Cannot book ticket...");
            System.out.println("Avaliable seats are : "+totalSeats);
        }
    }
}


public class __2SyncronizedMethod extends Thread {
    public static BookThreaterSeats b;
    int seats;

    public void run(){
        b.bookTickets(seats);
    }

    public static void main(String[] args) {
        b = new BookThreaterSeats();
        
        __2SyncronizedMethod p1= new __2SyncronizedMethod();
        p1.seats = 7;
        p1.start();

        __2SyncronizedMethod p2= new __2SyncronizedMethod();
        p2.seats = 6;
        p2.start();
    }
}
