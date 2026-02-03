public class LightStringMain {

    public static void main(String[] args) {

      LightString lightString = new LightString(10) ; 
      lightString.turOn(); 

      // Display the energy consumed by the lightSwitch 

      System.out.println("Light Power consumed by the light : " + lightString.getConsumedPower() + "WATT");

      // Replace the lightbulb at the position 4 

      lightString.changeLightbulb(4 , new LightBulb(2 , 120, "Blanche"));

      // The puissance consumed by the lightString after changing the 4-th light

      System.out.println("Light Power Consumed by the light After Changing one Light : " + lightString.getConsumedPower() + "WATT");
      

    }
    
}
