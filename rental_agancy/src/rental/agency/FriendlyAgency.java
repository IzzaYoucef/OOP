package rental.agency  ;

import java.rmi.activation.UnknownGroupException;
import java.util.Hashtable;
import java.util.Map;

import rental.Client;
import rental.RentalAgency;
import rental.UnknownVehicleException;
import rental.Vehicle;

public class FriendlyAgency extends RentalAgency{
 
     private int loylityPointThreshoold  ;   
     private float rateOfReduction    ; 
     private Map<Client,Integer> pointsOfClients  ; 

     public FriendlyAgency(int loylityPointThreshoold , int rateOfReduction) {
            super() ;  
            this.loylityPointThreshoold = loylityPointThreshoold ;  
            this.rateOfReduction = rateOfReduction  ;  
            this.pointsOfClients = new Hashtable<>() ; 
     } 


     public int getLoyalityPointThreshoold() {
            return this.loylityPointThreshoold ; 
     } 

     public int getPointofClient(Client c) {
           return this.pointsOfClients.getOrDefault(c, 0) ; 
     }

     @Override
     public double rentVehicle(Client c , Vehicle v) throws UnknownVehicleException , IllegalStateException {
             
         
          double price  = super.rentVehicle(c, v) ;  


          int currentPoints = getPointofClient(c) ; 

          this.pointsOfClients.put(c, currentPoints + 1)  ; 


          if (currentPoints == this.loylityPointThreshoold) {
               price = price - this.rateOfReduction*price  ; 
          }


          return price ; 
     }


}