import java.util.Scanner;
public class JollyJumper {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();

        int arr[]= new int[size];

        int sum = 0;
        for(int i =0;i<size;i++){
            arr[i]=sc.nextInt();
        }

        for(int i=1;i<size;i++){
            sum = Math.abs(arr[i-1]-arr[i]);
        }

        if(size == 1){
            System.out.println("jolly");
        }
        else if(sum <= size){
            System.out.println("jolly");
        }else{
            System.out.println("not jolly");
        }
    }
}