package tv ; 

import java.io.IOException;
import java.util.Scanner;

public class TvMain4 {

     public static void main(String[] args ) {

        Scanner scanner = new Scanner(System.in) ;
        String tvName ;
        System.out.println("Enter The Brand of The Tv : " ); 
        tvName  = scanner.next()  ; 
        System.out.println();
        
            

        Tv tv = new Tv(tvName)  ;   
        tv.on();  
        System.out.println(tv.toString());

        int chanelNumber  ; 
        boolean ok = false  ; 
              while (!ok) {
                try {
                        System.out.println("Enter The chanal's Number :") ;
                        chanelNumber =  scanner.nextInt()  ; 
                        tv.changeChannel(chanelNumber) ;
                        ok = true  ; 
                }catch (Exception e) {
                       System.out.println("Invalid Input ,please Insert an Int");
                       scanner.nextLine()  ;
                }
                    
              }
              
              System.out.println(tv.toString());
     }
}