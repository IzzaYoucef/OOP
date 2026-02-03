package rental.vehicle;

import rental.Vehicle;

public class Motorbike extends Vehicle{
     
    private float cylinder ;  

    public Motorbike(String brand , String model , int productionYear , int dailyRentalPrice , float cylinder) {
          super(brand, model, productionYear, dailyRentalPrice) ;  
          this.cylinder = cylinder  ; 
    }

    public float getCylender() {
         return this.cylinder ; 
    }

    public void setCylender(float c) {
          this.cylinder = c  ; 
    } 

    public String toString() {
         return super.toString() + " , Cylender : " + this.cylinder + "  cm2" ; 
    }
}
