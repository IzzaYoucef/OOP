package rental.filter;

import java.util.ArrayList;
import java.util.List;

import rental.Vehicle;

public class AndFilter { 

    private List<VehicleFilter>  theFilters  ;  

    public AndFilter() {
           theFilters = new ArrayList<>() ; 
    } 


   public void addFileter(VehicleFilter f){
         this.theFilters.add(f)  ; 
   } 


   public boolean accept(Vehicle v) {
       
     for(VehicleFilter filter : theFilters) {
          if (!filter.accept(v)) {
              return false  ; 
          }
     } 
      return true ;  

   }
    
}
