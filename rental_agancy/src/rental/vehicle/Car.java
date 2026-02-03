package rental.vehicle;

import rental.Vehicle;

public class Car extends Vehicle{ 

      private int passengers ; 

      public Car(String brand , String model , int productionYear , int dailyRentalPrice , int passengers) {
           super(brand, model, productionYear, dailyRentalPrice) ; 
           this.passengers = passengers  ; 
      } 


      public int getPassengers() {
          return this.passengers ; 
      }

      public void setPassengers(int p) {
          this.passengers = p ; 
      }

      public String toString() {
         return super.toString() + " , Passengers : " + this.passengers ; 
      }
    
}
