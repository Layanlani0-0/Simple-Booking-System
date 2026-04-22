

package bookingsystem;


public class Ticket {
   Flight flight;
   Passenger passenger;
   int seatRow;
   String seatNumber;
   String classType;
   int reservationConfirmationNumber =100;
   static int reservationNumber;
   
   public Ticket (Flight flight,Passenger passenger,String seatNumber,int row,String classType){
       this.flight = flight;
       this.passenger = passenger;
       this.seatNumber = seatNumber;
       seatRow = row;
       this.classType = classType;
       reservationNumber++;
   }

   
   public Flight getFlight(){
       return flight;
   }
   public Passenger getPassenger(){
       return passenger;
   }
   public String getSeatNumber(){
       return seatNumber;
   }
   public int getSeatRow(){
       return seatRow;
   }
   public String getClassType(){
       return classType;
   }
   public int getReservationConfirmationNumber(){
       return reservationNumber+reservationConfirmationNumber;
   }
   public void setFlight(Flight flight){
       this.flight = flight;
   }
   public void setPassenger(Passenger passenger){
       this.passenger = passenger;
   }
   public void setSeatNumber(String seatNumber){
       this.seatNumber = seatNumber;
   }
   public void setSeatRow(int row){
       seatRow = row;
   }
   public void setClassType(String classType){
       this.classType = classType;
   }
   public double ticketPrice(){
       double price = 2000; //ticket price
       if ("JED".equals(flight.getArrivalCity())){ //apply hajj discount
           price = 2000 - (2000*0.20);
       }
       if ("Economy".equals(classType)){
           price = price; 
       }
       if ("Business".equals(classType)){
           price = price+(price*2); //200% add to the price if buisness
       }
       if ("First".equals(classType)){
           price = price+(price*4); //400% add to the price if first class
       }
       price += price*0.15; // for all, add 15%  vat
       return price;
       
   }
    
    public String toString() {
        return "Reservation Confirmation Number= "+reservationConfirmationNumber+", Flight Number="+flight+", Passenger Name= "
                +passenger+", Seat Number= "+seatNumber+" , classType= "+classType;
    }
   
   
}
