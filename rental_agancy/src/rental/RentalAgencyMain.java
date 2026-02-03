package rental;

import rental.agency.FriendlyAgency;
import rental.agency.SuspiciousRentalAgency;
import rental.filter.BrandFilter;
import rental.filter.FilterVehicleByFirstLetter;
import rental.filter.MaxPriceFilter;
import rental.filter.VehicleFilter;
import rental.vehicle.Car;
import rental.vehicle.Motorbike;

import java.util.*;

public class RentalAgencyMain {

	public static void main(String[] args) throws Exception {
		Vehicle v1 = new Vehicle("brand1", "model1", 2019, 80.0f);
		Vehicle v2 = new Vehicle("brand2", "model2", 2024, 200.0f);
		Vehicle v3 = new Vehicle("brand1", "model3", 2021, 130.0f);
		Vehicle v4 = new Vehicle("brand2", "model4", 2024, 90.0f);
		Client c1 = new Client("Tim Oleon", 40);
		Client c2 = new Client("Timo Leon", 21);

		// écrivez ici du code qui utilise les différentes méhtodes écrites
		/*
		RentalAgency agency = new RentalAgency();
		agency.addVehicle(v1);
		agency.addVehicle(v2);
		agency.addVehicle(v3);
		agency.addVehicle(v4);
		// etc.
		*/ 
        
		RentalAgency agency = new RentalAgency() ; 

		System.out.println("####################################################################S");

		agency.addVehicle(v1);
		System.out.println("The Number Of Cars After Adding the car :" + v1.toString() + " is  :" +  agency.getAllVehicles().size());
		agency.addVehicle(v2);
		System.out.println("The Number Of Cars After Adding the car :" + v2.toString() + " is : " +  agency.getAllVehicles().size());

		agency.addVehicle(v3);
		System.out.println("The Number Of Cars After Adding the car :" + v3.toString() + " is : " +  agency.getAllVehicles().size());
		agency.addVehicle(v4);
			System.out.println("The Number Of Cars After Adding the car :" + v4.toString() + " is : " +  agency.getAllVehicles().size());



			System.out.println("####################################################################S");


		try{
           agency.removeVehicle(v4); 
		   System.out.println("The Car "+ v4.toString() + "Has Been Deleted !");  
		   System.out.println("The Number Of Cars In The Agency Now Is :"+ agency.getAllVehicles().size()); 
		   for(Vehicle v : agency.getAllVehicles()) {
			  System.out.println(v.toString());
		   }
		}catch (UnknownVehicleException e) {
           System.out.println("The Car Does Not Existe.");
		}
        
		System.out.println("####################################################################S");

          
        

	   try {
		   	double price1 = agency.rentVehicle(c1, v1) ; 
	    	 double price2 = agency.rentVehicle(c2, v2);  
	   }catch(IllegalStateException | UnknownVehicleException e) {
		   System.out.println(e.getMessage());
	   }

	    if(agency.hasRentedAVehicle(c1) && agency.hasRentedAVehicle(c2)) {
			  System.out.println("The vehicles :"); 
			  System.out.println(v1.toString() + "Has been Rented to the client : " +
			    c1.getName() + "," +
				c1.getAge() + "Years Old" + 
			 
			   "With the price of : " + v1.getDailyPrice() + "$");

			  System.out.println(v1.toString() + "Has been Rented to the client : " +
			    c2.getName() + "," +
				c2.getAge() + "Years Old" + 
			 
			   "With the price of : " + v2.getDailyPrice() + "$");

		}  

        try {
			agency.removeVehicle(v4);
		}catch(UnknownVehicleException e) {
			 System.out.println("The Vehicle :" +v4.toString() + "Did Not Existe in The Agency");
		}




		System.out.println("####################################################################S");
        
		VehicleFilter vehicleFilter = new BrandFilter("brand1") ;  
		List<Vehicle> filteredVehicles = agency.select(vehicleFilter) ;  


		System.out.println("Filter The Vehicles By The BAND brand1 : ");

		for(Vehicle v : filteredVehicles ) {
			  System.out.println(v.toString());
		} 


		System.out.println("####################################################################S");

		VehicleFilter firstLetterFilter = new FilterVehicleByFirstLetter('b') ; 

		List<Vehicle> secondList = agency.select(firstLetterFilter) ;  
		System.out.println("Filter Vehicles By The Letter 'b' ");
		
		for(Vehicle v : secondList) {
		
			 System.out.println(v.toString()); 
		} 



		System.out.println("####################################################################S");  


		Collection<Vehicle> allRentedVehicles = agency.allRentedVehicles() ;  


		System.out.println("THE RENTED VEHICLES :");
        
		System.out.println(); 

		System.out.println("$$$$$$$$$$$$$$$$$$$$$$$");
		for(Vehicle rentedVehicle : allRentedVehicles ) {
			 System.out.println(rentedVehicle.toString()); 

		}

		System.out.println("$$$$$$$$$$$$$$$$$$$$$$$$$");
		System.out.println(); 
       


		System.out.println("----------------------------------------------------------------------------------"); 

		Vehicle car = new Car("IZZA", "YOUCEF", 2025, 2000 , 5) ;  
		Vehicle motoVehicle = new Motorbike("BISSOU", "TIMOLEON", 2021, 1900, 2) ; 

		VehicleFilter maxPriceFilter = new  MaxPriceFilter(5000) ;  
        
		agency.addVehicle(car); 
		agency.addVehicle(motoVehicle); 


		 List<Vehicle> selectedVehiclesByMaxPrice = agency.select(maxPriceFilter) ;  

		 for(Vehicle v : selectedVehiclesByMaxPrice) {
			  System.out.println(v.toString());
		 }
	
  

		 // SpeciousAgancy ; 
        System.out.println();
		System.out.println("###########################################"); 

		Vehicle vTest = new Vehicle("TOYOTA", "HILIX", 2024, 5000); 
		Vehicle vTest2 = new Vehicle("CLIO", "4", 2023, 1000) ;
		

		Client clientTest = new Client("Timeoleon", 30) ; 
		Client clientTest2 = new Client("MMA", 24) ; 
		 SuspiciousRentalAgency suspicAgancy = new SuspiciousRentalAgency() ;    

		 suspicAgancy.addVehicle(vTest);
		 suspicAgancy.addVehicle(vTest2); 


	try {
				System.out.println(
					"The Vehicle: " + vTest.toString() +
					" is rented to the client: " + clientTest.getName() +
					" with the price of: " + suspicAgancy.rentVehicle(clientTest, vTest)
				);

				System.out.println(
					"The Vehicle: " + vTest2.toString() +
					" is rented to the client: " + clientTest2.getName() +
					" with the price of: " + suspicAgancy.rentVehicle(clientTest2, vTest2)
				);

		} catch (IllegalStateException | UnknownVehicleException e) {
			// System.out.println("EXCEPTION HAS BEEN THROWN: " + e.getMessage()); 

			if (suspicAgancy.isRented(vTest2)) {
				System.out.println("The Vehicle Is Rented");
			}else {
				System.out.println("The Vehicle Does Not Existe !");
			}
		} 



		      System.out.println();
		      System.out.println("###########################################");  



			  FriendlyAgency freindlyAgancy = new FriendlyAgency(2, 10)  ; 
			  
			  
			  Client freindlyClient = new Client("MOHAMED NAZIM" , 85) ;  
			  Vehicle vehicle = new Vehicle("BMW", "M3", 2024, 7000)  ; 



			  freindlyAgancy.addVehicle(vehicle); 
			  freindlyAgancy.addVehicle(v1);
			  freindlyAgancy.addVehicle(v3);
              

			  try {
				     
				  double p1 = freindlyAgancy.rentVehicle(freindlyClient, vehicle) ;  
				  freindlyAgancy.returnVehicle(freindlyClient); 
			      double p2 = freindlyAgancy.rentVehicle(freindlyClient, v1) ; 
				
			  } catch (IllegalStateException | UnknownVehicleException e ) {
			          System.out.println("EXCEPTION THROWED ");
			  }


			  System.out.println("The Client Mr : " + freindlyClient.getName() + "Has Rented " + freindlyAgancy.getLoyalityPointThreshoold() + " He Gain A reduction Of : " + freindlyAgancy.getPointofClient(freindlyClient) + " The Final Price Of The Last Vehicle Rented Is : " + freindlyAgancy.rentVehicle(freindlyClient, vehicle));
		}   






	
}
