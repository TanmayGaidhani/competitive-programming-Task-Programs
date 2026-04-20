// 10235 SimplyEmirp

import java.util.Scanner;
public class SimplyEmirp {
    public static int reverse(int num){
        int rev = 0;
        while(num != 0){
            int digit = num % 10;
            rev = rev *10 + digit;
            num /= 10;
        }
        return rev;
    }
    public static boolean isPrime(int num) {
        if (num <= 1) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                return false;
            }
        }

        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        if(!isPrime(num)){
            System.out.println(num+" is not prime.");
        }

        int rev = reverse(num);

        // if(isPrime(num) && isPrime(rev)){
        //     System.out.println(num +" is emirp.");
        // }
        // else if(isPrime(num) && ! !isPrime(rev)){
        //     System.out.println(num +" is prime.");
        // }

        if(isPrime(num)){
            if(isPrime(rev)){
                System.out.println(num +" is emirp.");
            }
            else if(!isPrime(rev)){
                System.out.println(num +" is prime.");
            }
        }
    }
}