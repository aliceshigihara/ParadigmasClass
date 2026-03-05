//labeled loop da lista
public class Main {
   public static void main(String[] args) {
       labeledLoop: for (int j = 6; j > 0; j--) {
           for (int i = 0; i < 5; i++) {
               if ( j == 2 && i == 4) {
                   System.out.println("Achamos i = 4 e j = 2");
                   break labeledLoop;
               } 
           } 
        }
    }
}