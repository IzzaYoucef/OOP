package vlille;

import vlille.Bike;

public class BikeStation {

   private Bike[] bikes;
   private String name;
    /**
     * 
     * @param name the name of the Station 
     * @param capacity the maximum capacity of the station 
     */
   public BikeStation(String name, int capacity) {
      this.name = name;
      this.bikes = new Bike[capacity];
   }
    /**
     * 
     * @return the name of the station
     */
   public String getName() {
      return this.name;
   }
   /**
    * 
    * @return return the length of the station (How many bikes that they can)
   */
   public int getCapacity() {
      return this.bikes.length;
   }

   /**
    * returns smallest index in bikes which is null, -1 if none
    * 
    * @return smallest index in bikes which is null, -1 if none
    */
   public int firstFreeSlot() {
      int freeSlot = 0;
      while (freeSlot < this.bikes.length && this.bikes[freeSlot] != null) {
         freeSlot = freeSlot + 1;
      }
      if (freeSlot == this.bikes.length) {
         return -1;
      } else {
         return freeSlot;
      }
   }

   /**
    * take the bike number i from this station
    * 
    * @param i the number of the taken bike
    * @return the taken bike
    * @throws BikeNotAvailableException if there is no available bike for number i
    */
   public Bike takeBike(int i) throws BikeNotAvailableException {
      if (i < 0 || i >= this.bikes.length || this.bikes[i] == null) {
         throw new BikeNotAvailableException("bike not available");
      } else {
         Bike bike = this.bikes[i];
         this.bikes[i] = null;
         return bike;
      }
   }

   /**
    * a bike is returned to this station and added at the first free slot, if there
    * is no free slot, false is returned
    * 
    * @param bike the returned bike
    * @return true if the bike can be returned else return false if the station is
    *         full
    */
   public boolean dropBike(Bike bike) {
      int index = this.firstFreeSlot();
      if (index != -1) {
         this.bikes[index] = bike;
         return true;
      } else {
         return false;
      }
   }

   /**
    * return the number of bikes in this station
    * 
    * @return the number of bikes in this station
    */
   public int getNumberOfBikes() {

      int count = 0;
      for (int i = 0; i < this.bikes.length; i++) {
         if (this.bikes[i] != null) {
            count = count + 1;
         }
      }
      return count;
   }

}
