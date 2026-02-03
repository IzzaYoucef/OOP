public class LightBulb {
     /** Deffinition des attribut de la classe  */
    
    private int electPuiss ; 
    private int lightPuiss ; 
    private String color  ; 
    private boolean on ; 
    

     /**  Definir le constructeur de la classe en mettant l'ampoule eteine par defaut 
      * @param electPuiss le paramètre electPuiss mettre en valeur la puissance elctrique
      * @param lightPuiss le paramètre lightPuiss mettre en valeur la puissance Lumineuse 
      * @param color le paramètre color mettre en valeur la couleure de l'ampoule 

       */


    public LightBulb(int electPuiss , int lightPuiss , String color) {
           this.electPuiss = electPuiss  ; 
           this.lightPuiss = lightPuiss ; 
           this.color = color ; 
           this.on = true ; 
    }
   
      /**  Deffinire la methode getWat() qui ne routourne la puissance electriaue en watt   
       * @return En va rècupèrè la valeure de la puissance electrique 
       */


    public int getWatt() {
         return this.electPuiss ; 
    }

    
    /** Deffinire la methode getLumen() qui va nous retourne la puissance electrique 
     * @return En va rècupèrè la valeure de la puissance lumineuse */ 

    public int getLumen() {
           return this.lightPuiss  ; 
    }

     /**  Deffinire la methide getColor() qui va retourne la couleure d'èclèrage 
        * @return En va rècupèrè la couleur de la lumière  
     */


    public String getColor() {
           return this.color ; 
    }

     /**  Deffinire la methode turnOn() qui va allumer la lumiere*/

    
    public void turnOn() {
         this.on = true ; 
    }

    /** Deffinire la methode turnOf() qui va eteindre l'ampoule */

    public void turnOf(){
        this.on = false  ; 
    } 
     /**
      * On veut savoire si l'ampoule est allumer ou non 
      * @return le return type est un boolean ; si la valeure de retoure est vrai alor l'ampoule est allumer sinon elle est eteine
      */
    public boolean isOn() {
          return this.on == true ? true : false ; 
    }

    /**  description sous forme d’une chaîne de caractères d’une ampoule. Le statut allumée ou éteint de l’ampoule est mentionnée par cette description 
    * @return En va rècupèrè les cordonnèes de l'ampoule
    */

    public String toString() {
        return "les caractèristique de l'ampoule : electrical puissance = " + this.electPuiss +
                 " WATT.Ligth puissance :" + this.lightPuiss 
                 + "LUMENS . Light color  = " + this.color + ". The light is : " + (this.on ? "On" : "off");  
    }
}
