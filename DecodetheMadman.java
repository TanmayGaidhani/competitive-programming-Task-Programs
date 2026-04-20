import java.util.Scanner;

public class DecodetheMadman {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        String keyboard = "`1234567890-=QWERTYUIOP[]\\ASDFGHJKL;'ZXCVBNM,./";

        String result = "";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch == ' ') {
                result += " ";
            } else {
                int index = keyboard.indexOf(ch);
                result += keyboard.charAt(index - 2);
            }
        }

        System.out.println(result);
    }
}