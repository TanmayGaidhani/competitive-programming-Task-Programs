import java.util.Scanner;
public class WERTYU {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String keyBoard = "`1234567890-=QWERTYUIOP[]\\ASDFGHJKL;'ZXCVBNM,./";

        String result="";
        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            if(ch==' '){
                result+=" ";
            }
            else {
                int index = keyBoard.indexOf(ch);
                if(index != -1 && index > 0){
                    result += keyBoard.charAt(index - 1);
                }
            }
        }
        System.out.println(result);
    }
}