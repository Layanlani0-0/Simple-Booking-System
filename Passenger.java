
package bookingsystem;

public class Passenger {
    
    String passportNumber;
    String name;
    
    public Passenger(String passportNumber, String name){
        this.passportNumber = passportNumber;
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public void setName (String name){
        this.name = name;
    }
    public String getPassportNumber(){
        return passportNumber;
    }
    public void setPassportNumber(String passportNumber){
        this.passportNumber = passportNumber;
    }
    public void updateDetails( String newName){
        name = newName;
    }
    public String toString(){
        return name+" "+passportNumber;
    }
    
}
