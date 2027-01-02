package thread_eg.syncronization_eg;

class BookSeats {
    
    int totalSeats = 10;

    public void bookMovieTicket(int noOfTicket){

        if(totalSeats>=noOfTicket){
            try{
                Thread.sleep(10);
            }catch(InterruptedException e){

            }

            totalSeats = totalSeats -noOfTicket;
            System.out.println(noOfTicket+" Booked successfully...!");
            System.out.println("available seats : "+totalSeats);
        }else{
            System.out.println("ticket not available");
            System.out.println("available seats : "+totalSeats);
        }
    }

}


public class __1SyncronizationProbStmt extends Thread {
    public static BookSeats bs;
    int seats;

    @Override
    public void run() {
       bs.bookMovieTicket(seats);
    }

    public static void main(String[] args) {
        bs = new BookSeats();
        
        __1SyncronizationProbStmt p1 = new __1SyncronizationProbStmt();
        p1.seats = 7;
        p1.start();

         __1SyncronizationProbStmt p2 = new __1SyncronizationProbStmt();
        p2.seats = 5;
        p2.start();

        
    }
}
