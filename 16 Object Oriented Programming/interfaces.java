// public class interfaces {
//    public static void main(String[] args){
//        Queen q = new Queen();
//        q.move();
//        Rook r = new Rook();
//        r.move();
//        King k = new King();
//        k.move();
//    }
// }
// interface chessPlayer{
//    void move();
// }
// class Queen implements chessPlayer{
//    public void move(){
//        System.out.println("up , down , left, right, diagonal (in all 4 diraction)");
//    }
// }
// class Rook implements chessPlayer{
//    public void move(){
//        System.out.println("up, down, left, write");
//    }
// }
// class King implements chessPlayer{
//    public void move(){
//        System.out.println("up, down, left, right, diagonal (by 1 step)");
//    }
// }

// ex of multiple inheritance.
public class interfaces{
   public static void main(String[] args){
       bear b = new bear();
       b.eatsVeg();
       bear be = new bear();
       be.eatsNonveg();
   }
}

interface herbivore{
   void eatsVeg();
}
interface carnivore{
   void eatsNonveg();
}
class bear implements herbivore, carnivore{
   public void eatsVeg(){
       System.out.println("bear eat veg.");
   }
   public void eatsNonveg(){
       System.out.println("bear eat not-veg.");
   }
}