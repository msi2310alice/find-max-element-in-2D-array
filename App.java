import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap so hang: ");
        int row = scanner.nextInt();
        System.out.print("Nhap so cot: ");
        int col = scanner.nextInt();

        double[][] array = new double[row][col];

        System.out.println("Nhap gia tri tung phan tu: ");
        for (int i = 0; i < array.length; i++){
            for (int j = 0; j < array[i].length; j++){
                System.out.print("Nhap phan tu hang " +(i+1) + " cot" + (j+1)+": ");
                array[i][j] = scanner.nextDouble();
            }
        }
        for (int i = 0; i < array.length; i++){
            System.out.printf("%n");
            for (int j = 0; j < array[i].length; j++){
                System.out.printf("%-6.2f",array[i][j]);
            }
        }
        double max = array[0][0];
        int rowIndex = 0;
        int colIndex = 0 ;
        for (int i = 0; i < array.length; i++){
            for (int j = 0; j < array[i].length; j++){
                if (array[i][j] > max){
                    max = array[i][j];
                    rowIndex = i +1 ;
                    colIndex = j +1 ;
                }
            }
        }
        System.out.printf("%n Gia tri lon nhat: %-8.2f o vi tri hang %-8d cot %-8d ", max, rowIndex, colIndex);
        scanner.close();
    }
}
