
// I did not manage to complete the program on time.

package bookingsystem;

import java.util.*;
import java.io.*;

public class BookingSystem {

    static final int MAX_TICKET =100;
    static PrintWriter pw; //to use in all methods
    
    public static void main(String[] args)throws FileNotFoundException {
      
        // creat and check if the files exists.
      File inputPF = new File("flight_passenger.txt");
      if (!inputPF.exists()){
             System.out.println("The file "+inputPF.getName()+" does not exists");
             System.exit(0);
         }
      File inputC = new File("inputCommands.txt");
      if (!inputC.exists()){
             System.out.println("The file "+inputC.getName()+" does not exists");
             System.exit(0);
         }
      Scanner inC = new Scanner(inputC);
      Scanner inPF = new Scanner(inputPF);
      //.............................................................
      File output = new File("output.txt");
      pw = new PrintWriter(output);
      int fCoun = inPF.nextInt();
      int pCoun = inPF.nextInt();
      Flight [] flights = new Flight[fCoun]; //reads 5
      Passenger [] passengers = new Passenger[pCoun]; //reads 10
      
      Ticket[] tickets = new Ticket[MAX_TICKET];
      
      while(inPF.hasNext()){ //read from file flight_passenger and print in output.
          String whatcom=inPF.next();
          if("AddFlight".equals(whatcom)){ //when this command is read
              for (int i =0; i<flights.length;i++){
              String AllLine = inPF.nextLine();
              String [] Split = AllLine.split(" ");
              String flightnum = Split[1];
              String departcity = Split[2];
              String arrivcity = Split[3];
              int gate = Integer.parseInt(Split[4]);
              int row = Integer.parseInt(Split[5]);
              int col = Integer.parseInt(Split[6]);
              flights[i] = new Flight(flightnum,departcity,arrivcity,gate,row,col);
               pw.println("Flight "+flightnum+" added successfully");}   
               }
          else if("AddPassenger".equals(whatcom)){ // when this command is read
             for(int i=0; i<passengers.length; i++) {
                 String allline = inPF.nextLine();
                 String[] Split2 = allline.split(" ");
                 String pass = Split2[1];
                 String name = Split2[2];
                 passengers[i] = new Passenger(pass,name); 
                 pw.println("Passenger "+name+" added successfully");
                 }
                }
          }
          //.............................................................
          int tindex=0;
          while (inC.hasNext()){ // read from inputCommands file 
             String command = inC.next();
             if ("BookTicket".equals(command)){ // if this command read, book a ticket
                 for (int i =0; i<tickets.length; i++){
                    String passPort = inC.next();
                    String flightnn = inC.next();
                    int seatrow = inC.nextInt();
                    String seatcol = inC.next();
                    String seatclass = inC.next();
                    
                    if (!bookTicket(tickets,tindex,passengers,passPort,flights,flightnn,seatrow,seatcol,seatclass)){
                        continue; // if a tickets is not valid, don't include it
                    }
                    tindex++;//increase ticket number if it is valid
                    }
                 }
             else if("GenerateInvoice".equals(command)){ 
                 int resres = inC.nextInt(); // read reservation number
                 GenerateInvoice(tickets,tindex,resres);
             }
             else if("GenerateIFlightnvoice".equals(command)){
                 String flightnnn = inC.next();
                 GenerateIFlightnvoice(tickets,tindex,flights,flightnnn);
             }
          }
      pw.flush();
      pw.close();  
 
    }

    //.............................................................
    public static boolean bookTicket(Ticket[] tickets,int tindex,Passenger []passenger,String passPort,
            Flight []flight,String flightNumber,int seatRow,String seatcol , String classType){
          boolean h = true;
          int col = Integer.parseInt(seatcol);
          char charcol =seatcol.charAt(0);
          int ffinx =SearchFlights(flight,flightNumber);
          int ppinx =SearchPassenger(passenger,passPort);
          int ttt = tindex-1;
          while (true){
              pw.println("*********************BookTicket************************** ");
              if (ppinx == -1){
                  pw.println("Passenger with Passport number "+passPort+" is not Registered");
                  h = false;
                  break;
              }
              if (ffinx == -1){
                  pw.println("Flight "+flightNumber+" Not Found");
                  h = false;
                  break;
              }
              if (!flight[ffinx].isSeatAvailable(seatRow, col)){
                 pw.println("Seat "+(seatRow+col)+" is already Reserved Or Not found");
                 h = false;
                 break;
              }
              while(h){
                  if(flight[ffinx].bookSeat(seatRow, charcol, passPort)){
                  tickets[ttt] =new Ticket(flight[ffinx],passenger[ppinx],seatcol,seatRow,classType);
                         pw.println("Seat booked successfully.");
                         pw.println("Ticket Information:");
                         pw.println(tickets[ttt].toString());
                         break;
                  }
              }
             break; 
          }
        return h;
    } 
    //.............................................................
    public static int SearchPassenger(Passenger []passenger, String passPort){
        int pindex = -1;
        for (int i=0; i<passenger.length; i++){
            if (passenger[i].passportNumber.equals(passPort));{
            pindex = i;
            break;
            } 
        }
         return pindex;           
    }
    //.............................................................
    public static int SearchFlights(Flight []flight,String flightNumber){
        int findex =-1;
        for (int i=0; i<flight.length; i++){
            if (flight[i].flightNumber.equals(flightNumber)){
                findex = i;
                break;
            }
        }
        return findex;
    }
    //.............................................................
    public static int SearchTicket(Ticket[] tickets,int tindex, int Res){
          int dd =-1;
        for (int i=0; i<tickets.length; i++){
               if (tickets[tindex].reservationConfirmationNumber== Res){
                   dd = tindex;
                   break;
               }
           }
        return dd;
    }
    //.............................................................
    public static void GenerateInvoice(Ticket[] tickets,int tindex, int Res){
        pw.println("*********************Generate Ticket Invoice**************************");
        int ttsearch =SearchTicket(tickets,tindex,Res);
        if (ttsearch != -1){
            pw.println("Ticket Information:");
            pw.println(tickets[ttsearch].toString());
            pw.printf("%.1f"+tickets[ttsearch].ticketPrice());
            pw.println(); 
        }
        else{
            pw.println("Reservation Number is not available");
        }  
    }
    //.............................................................
   public static void GenerateIFlightnvoice(Ticket[] tickets,int tindex,Flight[] flights, String flightnumber){
       pw.println("*********************Generate Flight Invoice************************** ");
       int find = SearchFlights(flights,flightnumber);
       if (find ==-1){
           pw.println("Flight Not Found or No Ticket booked for this flight");
       }
       else{
           pw.println("Seat Plane for flight "+flightnumber+" is:");
           pw.println("************************************");
           pw.println("Row           a            b            c            d            e            f");
           String sm = flights[find].printSeatPlan();
           
           
       }
       
   } 
}
