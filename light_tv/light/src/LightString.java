public class LightString {


    private int numberOfLights  ; 
    private LightBulb[] lights ; 
    private boolean isOn ; 

     /** 
      * Our constructor will Inilize each light in our table of lights to  1 electPuiss , 100 for lightPuiss , Blache for color 
      *@param numberOfLights We will pass it as a parameter to initilize our number of lights  
     */
    public LightString(int numberOfLights) {

          this.numberOfLights = numberOfLights ; 
          lights = new LightBulb[numberOfLights] ; 


          for(int i = 0 ; i < lights.length ; i++) {

            lights[i] = new LightBulb(1, 100, "Blanche") ; 

          }
          isOn = false ; 

    }
      
    /**
     * get the i-th light
     * @param i The i is a parameter represent the index of the light that we want to get , (the first hqs number 1) 
     * @return the return type is a LightBulb type ,
     *  if the index does not exist on the tqble we will return null , elese we will return the light who is on the index i
     * 
     */
    public LightBulb getLightBulb(int i) {

          if (i <= 0 || i > this.numberOfLights) {

                return null ;

          }else {
           
            return this.lights[i-1] ; 
           
          }
    }


      /** replace the n-th lightbulb of the light string by the given lightbulb.
      * Nothing happens if i is not a valid index.
      * @param i the number of the lightbulb to be changed (first has number 1)
      * @param theBulb the new lightbulb
      */


      public void changeLightbulb(int i, LightBulb theBulb) {

           if (!(i <= 0 || i > this.numberOfLights)) {
                 this.lights[i-1] = theBulb ;         
           }

           if (this.isOn) {

               theBulb.turnOn();

           }else {

               theBulb.turnOf(); 

           }
           
      }
       
      /**
       * Get the power consumed by the LightString
       * @return  the total consumed power
       */

      public int getConsumedPower() {
               
            int consumedPower  = 0 ; 

            for (int i = 0 ; i < this.lights.length ; i++){
                    
                    if (this.lights[i].isOn()) {
                       
                        consumedPower += this.lights[i].getWatt() ; 
                       
                    }
            }

            return consumedPower ; 
      
      }

      /**
       * Turn on the LightString by turning on qll the lights that he contain
       */

      public void turOn() {
            
            for (int i = 0 ; i < numberOfLights  ; i++) {
                      
                  this.lights[i].turnOn() ; 
                  isOn = true ; 

            } 
      }
     
        /**
       * Turn on the LightString by turning off all the lights that he contain
       */


      public void turnOff() {
               
            for(int i = 0 ; i < numberOfLights ; i++ ) {
                   
                  this.lights[i].turnOf();
                  isOn = false ; 

            }
      }


}
