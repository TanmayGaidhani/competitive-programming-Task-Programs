import java.util.Scanner;

public class Minesweeper {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int row = sc.nextInt();
        int col = sc.nextInt();

        char arr[][] = new char[row][col];

        for(int i = 0; i < row; i++) {
            for(int j = 0; j < col; j++) {
                arr[i][j] = sc.next().charAt(0);
            }
        }

        // for(int i = 0; i < row; i++) {
        //     for(int j = 0; j < col; j++) {
        //         System.out.print(arr[i][j] + " ");
        //     }
        //     System.out.println();
        // }
        char result[][]= new char[row][col];
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                int count = 0;
                if(arr[i][j] =='*'){
                    result[i][j]=arr[i][j];
                    continue;
                }
                if(j-1 >= 0 && arr[i][j-1] =='*'){
                    count++;
                }
                if(j+1 < col && arr[i][j+1]=='*'){
                    count++;
                }
                if(i-1 >= 0 && arr[i-1][j]=='*'){
                    count++;
                }
                if(i+1 < row && arr[i+1][j]=='*'){
                    count++;
                }
                if(i-1 >= 0 && j-1 >= 0 && arr[i-1][j-1]=='*'){
                    count++;
                }
                if(i+1 < row && j-1 >= 0 && arr[i+1][j-1]=='*'){
                    count++;
                }
                if(i+1 < row && j+1 < col && arr[i+1][j+1]=='*'){
                    count++;
                }
                if(i-1 >= 0 && j+1 < col && arr[i-1][j+1]=='*'){
                    count++;
                }
                result[i][j]=(char)(count + '0');
            }
        }

        for(int i = 0; i < row; i++) {
            for(int j = 0; j < col; j++) {
                System.out.print(result[i][j] + " ");
            }
            System.out.println();
        }
    }
}