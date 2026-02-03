import java.util.Random;

public class RectangleMain {

    public static void main(String[] args) {

        Rectangle rectangle   ; 
        Random random = new Random() ; 
        Rectangle rectangle2  = new Rectangle(random.nextInt(100) , random.nextInt(100)) ;


        if (args.length < 1) {

             System.out.println("You Must Enter at Least one value as argument ");
             return ; 

        } else {
             
            if (args.length == 1) {
                   
                rectangle = new Rectangle(Integer.parseInt(args[0])) ; 

            }else {
                
                rectangle = new Rectangle(Integer.parseInt(args[0]) , Integer.parseInt(args[1])) ; 

            }

        }

        
       System.out.println(rectangle.toString());
       System.out.println(rectangle2.toString()) ; 
       
       System.out.println("Rectangle rectangle Area : " + rectangle.calculateArea() );

       System.out.println("Rectangle rectangle2 Area : " + rectangle2.calculateArea());

       if (rectangle.isSquare()) {

           System.out.println("The rectangle is sqare");
           rectangle.toString() ; 

       } else {

        System.out.println("The Rectangle is Not square ");

       }

        if (rectangle2.isSquare()) {

           System.out.println("The rectangle is sqare");
           rectangle2.toString() ; 

       } else { 

        System.out.println("The Rectangle is Not square ");

       }


       if (rectangle.equals(rectangle2)) {

           System.out.println("The two Rectangles are equals");

       } else {
         
          System.out.println("The two Rectangles are not equals");
         
       }
         
    }


}