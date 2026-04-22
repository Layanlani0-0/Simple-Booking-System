

package bookingsystem;

public class Flight {
   String flightNumber;
   String departureCity;
   String arrivalCity;
   int gateNumber;
   String[][] seatMap;
   int row;
   int column;
   
   Flight (String flightNumber,String departureCity,String arrivalCity,int gateNumber,int r, int c) {
      this.flightNumber = flightNumber;
      this.departureCity = departureCity;
      this.arrivalCity = arrivalCity;
      this.gateNumber = gateNumber;
      row =r;
      column = c;
      seatMap = new String[r][c];
   }
   public String getFlightNumber(){
     return flightNumber;  
   }
   public String getDepartureCity(){
       return departureCity;
   }
   public String getArrivalCity(){
       return arrivalCity;
   }
   public int getGateNumber(){
       return gateNumber;
   }
   public String[][] getSeatMap(){
       return seatMap;
   }
   public void setFlightNumber(String flightNumber){
      this.flightNumber = flightNumber; 
   }
   public void setDepartureCity(String departureCity){
       this.departureCity = departureCity;
   }
   public void setArrivalCity(String arrivalCity){
     this.arrivalCity = arrivalCity;  
   }
   public void setGateNumber(int gateNumber){
       this.gateNumber = gateNumber;
   }
   public boolean bookSeat(int row, char column, String passengerID){
       int col = column -'A';
       boolean what = false;
       if (seatMap[row][col] == null){
           seatMap[row][col] = passengerID;
           what = true;
       }
       else{
          what = false; 
       }
     return what;      
   }
   public boolean isSeatAvailable(int row, int column){
       boolean what = false;
       if (row<=seatMap.length && column <= seatMap[0].length){
          if (seatMap[row][column] == null) {
              what =true;
          }
          else
              what=false;
       }
       return what;
   }
    @Override
    public String toString() {
        return "Flight{" + "flightNumber=" + flightNumber + ", departureCity=" + departureCity + ", arrivalCity=" + arrivalCity + ", gateNumber=" + gateNumber + ", seatMap=" + seatMap + ", row=" + row + ", column=" + column + '}';
    }
    
    
    
   public String printSeatPlan(){
      return seatMap[row][column];
   }
   
   
}
