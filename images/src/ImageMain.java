import image.Image;
import image.color.GrayColor;
import image.util.ImageDisplayer;

public class ImageMain {
     public static void main(String[] args) {
        Image image = new Image(200, 150) ;  
        image.fillRectangle(30, 50, 20, 30, GrayColor.WHITE); 
        image.fillRectangle(40, 40, 50, 100, new GrayColor(128));  
        image.fillRectangle(70, 50, 90, 20, new GrayColor(200));
        ImageDisplayer imageDisplayer = new ImageDisplayer()  ; 
        imageDisplayer.display(image, null);


       Image i = new Image(100, 100) ; 
       i.negative(); 
       imageDisplayer.display(i, args[0]); 



       imageDisplayer.display(image, null);

     Image img = new Image(100, 100);
     img.negative();
     imageDisplayer.display(img, args[0]);

   

     int threshold = 20;
     if (args.length > 0) {
     threshold = Integer.parseInt(args[0]);
     }

     Image edgeImage = image.edgeExtraction(threshold);
     imageDisplayer.display(edgeImage, "Contours", 250, 0);

     

         
          }
}