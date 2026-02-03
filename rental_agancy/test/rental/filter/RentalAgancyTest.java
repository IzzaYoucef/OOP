package rental.filter; 
import rental.Client;
import rental.RentalAgency;
import rental.UnknownVehicleException;
import rental.Vehicle;

import rental.filter.*;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import java.util.*;

import java.security.PrivateKey;
import java.sql.ClientInfoStatus;

import org.junit.Before;
import org.junit.Test;
import org.junit.jupiter.api.*; 
import org.junit.jupiter.api.Assertions.*;

public class RentalAgancyTest {   
    private Vehicle vehicle1 ; 
    private Vehicle vehicle2 ;  
    private Client c1 ; 
    private Client c2 ;  
    private RentalAgency agency ; 

    @BeforeEach
    public void befor() {
         this.vehicle1 = new Vehicle("BRAND1", "MODEL1", 2024, 2000) ; 
         this.vehicle2 = new Vehicle("BRAND2", "MODEL2", 2019, 1400) ;  

         // Clients  

         this.c1 = new Client("YOUCEF", 20) ; 
         this.c2 = new Client("BISSOU", 18) ;  
         this.agency = new RentalAgency(); ; 
    }

    @Test 
    public void testImageCreation() {
     
         
        assertEquals(agency.getAllVehicles().size(),0 ); 
        
    }

    @Test 
    public void testaddVehicleMethode() { 
 
           
           agency.addVehicle(vehicle1) ; 
           agency.addVehicle(vehicle2)   ;  

           assertEquals(agency.getAllVehicles().size(), 2) ;  

           
    } 

    @Test 
    public void testRemoveVehicleMethodeWork() {
       
     

        agency.addVehicle(vehicle1) ; 
        agency.addVehicle(vehicle2) ; 
        
          
        try {
             
            agency.removeVehicle(vehicle1); 

        }catch(UnknownVehicleException e ) {
               System.out.println("Exception has been throwd");
        }
        assertEquals(this.agency.getAllVehicles().size() , 1); 


    }

    @Test
    public void testRemoveVehcleThrowsUnknownVehicleException() {
          
          
         this.agency.addVehicle(vehicle1) ; 
  
        assertThrows(UnknownVehicleException.class, () -> {
                 this.agency.removeVehicle(vehicle2) ; 
        }) ; 

    } 

    @Test 
    public void testFilterVehicleReturnsTheRightVehicles() {
       
         
         this.agency.addVehicle(vehicle1); 
         this.agency.addVehicle(vehicle2); 

         BrandFilter filter = new BrandFilter("BRAND2") ;  

         List<Vehicle> selectedVehicles = this.agency.select(filter) ;  

         assertEquals(selectedVehicles.size(), 1) ; 
         
         
         MaxPriceFilter filter2 = new MaxPriceFilter(1500) ;  
         selectedVehicles = this.agency.select(filter2) ; 
         assertEquals(selectedVehicles.size(), 1); 


         FilterVehicleByFirstLetter filter3 = new FilterVehicleByFirstLetter('B') ; 
         
         selectedVehicles = this.agency.select(filter3) ; 
         assertEquals(selectedVehicles.size(), 2); // The two vehicles Brand starts with B ; 
    }

    @Test 
    public void  testRentalVehicleFunctionThrowsException() {
           
      

      this.agency.addVehicle(this.vehicle1); 
      this.agency.addVehicle(this.vehicle2); 

      Vehicle vehicle3 = new Vehicle("AUDI", "S3", 2024, 14000) ; 

      assertThrows(IllegalStateException.class, () -> {
            double price1 = this.agency.rentVehicle(this.c1, this.vehicle1) ;   
            double price2 = this.agency.rentVehicle(this.c1, this.vehicle2) ;  
      }) ; 

      assertThrows(UnknownVehicleException.class, () -> {
           double price = this.agency.rentVehicle(this.c1, vehicle3); // rThe vehicle has not been added to the list of Vehicles 
      }) ; 

    }
    
    @Test 
    public void testReturnAndRenteledVehicle() {
        
         this.agency.addVehicle(this.vehicle1);
         this.agency.addVehicle(this.vehicle2);  ; 


         try {
            double price1 = this.agency.rentVehicle(this.c1, this.vehicle1)  ; 
             assertTrue(this.agency.isRented(this.vehicle1));
             double price2 = this.agency.rentVehicle(this.c2, this.vehicle2) ; 
             assertTrue(agency.isRented(vehicle2));
         } catch(IllegalStateException | UnknownVehicleException e) {
             System.out.println("Exception has been throwed");
         }
         
         this.agency.returnVehicle(c1); 
         assertFalse(this.agency.isRented(this.vehicle1));

        
        
    } 
    @Test
    public void testReturnVehiclMethodeWorks() {
    

           this.agency.addVehicle(this.vehicle1); 
           this.agency.addVehicle(this.vehicle2); 
           

        


         try{
            double price1 =  this.agency.rentVehicle(this.c1, this.vehicle1) ; 
            double price2 =  this.agency.rentVehicle(this.c2, this.vehicle2) ; 

         }catch(IllegalStateException  e) {
             System.out.println("The Car Does Not Existe");
         }catch(UnknownVehicleException e) {
            System.out.println("The Car Was Already Rentled");
         }  
         
             assertEquals(this.agency.allRentedVehicles().size(), 2);
             this.agency.returnVehicle(this.c1); 
             assertEquals(this.agency.allRentedVehicles().size(), 1);
        
        } 
    
    public void testHasRentledVehicleFunctionsWorks() {
          Client client = new Client("YOUCEF IZZA", 20) ; 
          this.agency.addVehicle(vehicle1);   

          assertTrue(this.agency.hasRentedAVehicle(client));
          
    }
}
