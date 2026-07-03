public class Main3 {
    public static void main(String[] args) {
        for (int height = 1; height<=5; height++){
            //print space from left 
            for ( int space = 1; space <=5 - height ; space++){
                System.out.print(" ");
            }
            for ( int star = 1; star<= height *2 -1; star++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
