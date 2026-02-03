public class Rectangle {
     
    private double length ; 
    private double width ; 

    /**
     * 
     * @param length initilalize the length and of the Rectangle 
     * @param width   initilalize the width  of the Rectangle 
     */
    
    public Rectangle(double length , double width) {
           
        this.length = length ; 
        this.width = width ;

    }

    /**
     * 
     * @param square if the length and the width are equals we pass juste one parameter
     */
    

    public Rectangle(double square) {

        this.length = square ; 
        this.width  = width ;  


    }

     /**
      * 
      * @return get length
      */

    public double getLength() {

        return this.length  ;

    }

    /**
     * 
     * @return get Width
     */

    public double getWidth() {
           
        return this.width ; 

    }

    /**
     * 
     * @return get the ara of the Rectangle
     */

    public double calculateArea() {

         return this.length * this.width  ;

    }

    /**
     * 
     * @return get the perimeter of the Rectangle
     */

    public double calculatePerimeter() {

         return (this.length + this.width) * 2 ; 

    }

    /**
     * 
     * @return get the lenth of the Rectangle's Diagonal
     */

    public double diagonaleLength() {

        return Math.sqrt(

            Math.pow(this.length, 2) 
          + Math.pow(this.width, 2)
           )      ;

    }

    /**
     * 
     * @return Check weather the rectangle is square or not
     */

    public boolean isSquare() {

        return this.length == this.width ; 

    }

    /**
     * 
     * @param r a Rectangle that we would to compare with
     * @return the return value true if this rectangl's area is grater than the r's area
     */

    public boolean compareSqureAreas(Rectangle r) {

           return this.calculateArea() > r.calculateArea() ; 

    }

    /**
     * @param o a parameter of type Object
     * @return true if the two Rectangles are equals else false
     */

    public boolean equals(Object o) {
          
        if (!(o instanceof Rectangle)) {
            return false ; 
        }


        Rectangle rect = (Rectangle) o ;  
        
        return this.length == rect.length && this.width == rect.width ; 
        
    }

    /**
     * @return the Rectangle's informations
     */


    public String toString() {
          
        return "Rectangle Informations : lenght = " + this.length +
         "Width :" + this.width  + 
         "Area : " + this.calculateArea() + 
         "Perimeter" + this.calculatePerimeter()  ;
    }





}