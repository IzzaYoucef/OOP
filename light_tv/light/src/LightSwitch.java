public class LightSwitch {
       private LightBulb light ; 
       /** 
        *@param light a parameter assiciated to the constructor to initialise our light 
        */
        public LightSwitch(LightBulb light) {
              this.light = light ; 
        }
        
        /**
         * 
         * @return We've the qcces to our light 
         */
        public LightBulb geLightBulb() {
               return light ; 
        } 

        /** 
         * The push methode allow us to controle our light , as will as we can turn it one or turn it of
        */
        public void push() {
            if (this.light.isOn()) {
                 this.light.turnOf(); 
                 System.out.println("The Light Is OFF");
            }else {
                 this.light.turnOn();
                 System.out.println("The Light Is ON");
            }
        } 


}