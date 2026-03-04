//labeled loop da lista
public class Main {
    public static void main(String[] args) {
        labeledLoop: for (int j = 0; j < 5; j++) {
            for (int i = 2; i < 5; i++) {
                if ( i % 2 == 0 ) {
                    System.out.println("é par");
                    break labeledLoop;
                }
            }
        }
    }
}
