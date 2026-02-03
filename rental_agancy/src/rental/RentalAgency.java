package rental ;  
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

import java.util.Map;
import java.util.Set;

import rental.filter.*  ; 

public class RentalAgency {

     private List<Vehicle> allVehicles   ;   
     private Map<Client , Vehicle> rentals ;  

     public RentalAgency() {
        
        this.allVehicles = new ArrayList<>()   ; 
        this.rentals = new HashMap<>() ; 

     }



     public List<Vehicle> getAllVehicles() {
         return this.allVehicles  ; 
     }



     public void addVehicle(Vehicle v) {
          this.allVehicles.add(v) ; 
     }



     public void removeVehicle(Vehicle v) throws UnknownVehicleException {
           if (!this.allVehicles.contains(v)) {
              throw new UnknownVehicleException() ; 
           }
           this.allVehicles.remove(v) ; 
     }

     

     public List<Vehicle> select(VehicleFilter f ) {
         List<Vehicle> selectedVehicles = new ArrayList<>()  ; 

         for (Vehicle vehicle : this.allVehicles ){
            if(f.accept(vehicle)) {
                selectedVehicles.add(vehicle) ; 
            }
         }

         return selectedVehicles ; 
     }  



     public void displaySelection(VehicleFilter f) {

        List<Vehicle> selectedVehicles = select(f) ;        
        
        for(Vehicle vehicle : selectedVehicles ) {
              System.out.println(vehicle.toString());
        }
     } 


    
     public boolean hasRentedAVehicle(Client c ) { 
         
         if (!this.rentals.containsKey(c)) {
              return false; 
         }
         return true; 
     } 

     public boolean isRented(Vehicle v)  {
         if (!this.rentals.values().contains(v)) {
               return false ; 
         }
         return true ; 
     } 

     public double rentVehicle(Client c , Vehicle v) throws UnknownVehicleException , IllegalStateException{
           if (!this.allVehicles.contains(v)) {
                throw new  UnknownVehicleException() ; 
           } else if(this.rentals.values().contains(v) || this.rentals.containsKey(c)) {
               throw new IllegalStateException(); 
           }

         rentals.put(c, v) ;  
         return v.getDailyPrice() ; 
     }
     
     public void returnVehicle(Client c) {
          Vehicle v  = rentals.get(c) ; 
          this.rentals.remove(c, v) ; 
     } 

    
     public Collection<Vehicle> allRentedVehicles() {
         return this.rentals.values() ; 
     } 







}