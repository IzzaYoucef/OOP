package hotel;

import vlille.Bike;
import vlille.BikeStation;
import vlille.BikeNotAvailableException;
import vlille.util.BikeModel;

public class BikeMain {

    public static void main(String[] args) throws BikeNotAvailableException {
        BikeStation bikeStation = new BikeStation("Timoleon", 10);
        Bike bikeOne = new Bike("b001", BikeModel.CLASSIC);
        Bike bikeTwo = new Bike("b002", BikeModel.ELECTRIC);

        bikeStation.dropBike(bikeOne);
        bikeStation.dropBike(bikeTwo);
        System.out.println(bikeOne.getId());

      try {
            Bike someBike = bikeStation.takeBike(Integer.parseInt(args[0]));
            System.out.println(" You took a bike successfully! , BikeId :" + someBike.getId());
            
            } catch (BikeNotAvailableException b) {
               System.out.println("Error: " + b.getMessage());
            }


        System.out.println("The number of bikes available in the station: " + bikeStation.getNumberOfBikes());
    }
}
