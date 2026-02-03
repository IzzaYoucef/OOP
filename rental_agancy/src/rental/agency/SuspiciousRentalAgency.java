package rental.agency;

import rental.Client;
import rental.RentalAgency;
import rental.UnknownVehicleException;
import rental.Vehicle;

public class SuspiciousRentalAgency extends RentalAgency{  

      public SuspiciousRentalAgency() {
              super() ; 
      }
    
     public double rentVehicle(Client c , Vehicle v) throws IllegalStateException , UnknownVehicleException{ 

          double price  = super.rentVehicle(c, v) ; 
           return  c.getAge() < 25 ? (price + 0.1 * price) : price ; 
     }
     
}
