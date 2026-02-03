public class LightMain {
    public static void main(String[] args) {
         
          LightBulb light = new LightBulb(4,1200, null) ; 
          LightSwitch lightSwitch = new LightSwitch(light) ;
          lightSwitch.push(); 
          lightSwitch.push();
    
}
}
