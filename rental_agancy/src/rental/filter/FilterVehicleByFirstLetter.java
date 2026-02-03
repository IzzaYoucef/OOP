package rental.filter;


import rental.Vehicle;

public class FilterVehicleByFirstLetter implements VehicleFilter {
    
    char letter ; 

    public FilterVehicleByFirstLetter(char letter) {
           this.letter = letter ;
    } 

    public boolean accept(Vehicle v )  {
         return this.letter == v.getBrand().charAt(0) ? true : false ; 
    }
}
