package battleship ;
import javax.swing.plaf.basic.BasicBorders;

import battleship.util.Direction;
import io.Input; 

public class BattleShipMain {
        public static void main(String[] args) {
              
            Board board = new Board(8 , 12);
            Boat boat1 = new Boat(1, 1, 2, Direction.HORIZONTAL) ;
            Boat boat2 = new Boat(2, 2, 3, Direction.VERTICAL) ;
            try {
                    board.addBoat(boat1); 
                    board.addBoat(boat2);
            }catch(InvalidPositionException | ArrayIndexOutOfBoundsException e) {
                  System.out.println("Exception : You Boat Did Not Respect The Contraintes Of The Game ");
            }
            Game game = new Game(board) ; 
            game.play();
                   
          
            
        }  
   
}