
import java.util.Scanner;

public class Main4 {
    public static void main(String[] args) {
        int [] [] seats = new int [5] [6];
        Scanner scanner = new Scanner(System.in);

        System.out.print("予約したい座席の行番号 (1-5):");
        int row = scanner.nextInt();

        System.out.print("予約したい座席の列番号 (1-6):");
        int col =scanner.nextInt();
        
        if(row <1 || row > 5 || col <1 || col>5){
            System.out.println("無効な座席番号です。");
        } else {
            int rowIndex = row-1;
            int colIndex = col-1;

        if (seats[rowIndex][colIndex]==1){
            System.out.println("指定された座席はすでに予約済みです。");
        } else {
            seats[rowIndex][colIndex]=1;
                System.out.println(row + "行" + col + "列の座席を予約しました");
            }
        }
        
    }
}
