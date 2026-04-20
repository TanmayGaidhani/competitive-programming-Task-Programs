import java.util.Scanner;
public class CharacterRecognition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while(t-- >0){
            String str = sc.next();

            if (str.equals("1") || str.equals("4") || str.equals("78")) {
                System.out.println("+");
            }
            else if(str.endsWith("35")){
                System.out.println("-");
            }else if(str.startsWith("9") || str.endsWith("4")){
                System.out.println("*");
            }else if(str.startsWith("190")){
                System.out.println("?");
            }
        }
    }
}