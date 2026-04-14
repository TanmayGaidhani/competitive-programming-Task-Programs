import java.util.*;
public class TheTrip {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        double arr[]=new double[size];

        for(int i=0;i<size;i++){
            arr[i]=sc.nextDouble();
        }

        double avg = 0;
        double sum = 0;
        for(double at: arr){
            sum+=at;
        }   
        avg = sum/size;
        double expen=0;
        for(double st : arr){
            if(st < avg){
                expen += avg-st;
            }
        }
        System.out.printf("$%.2f",(int)(expen*100)/100.0);
    }
}