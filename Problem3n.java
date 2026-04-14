// The 3n+1 problem

import java.util.Scanner;
public class Problem3n{
    public static int count3n(int num){
        int count = 1;
        // System.out.print(num+" ");
        while(num != 1){
            if(num%2!=0){
                num = (3*num)+1;
                // System.out.print(num+" ");
            }else{
                num = num/2;
                // System.out.print(num+" ");
            }
            count++;
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int first = sc.nextInt();
        int last = sc.nextInt();
        
        int start = Math.min(first, last);
        int lastra = Math.max(first, last);
        int max = 0;

        for(int i= start;i<=lastra;i++){
            int n = count3n(i);
            max = Math.max(max, n);
        }
        System.out.println();
        
        System.out.println(start+" "+lastra+" "+max);
    }
}