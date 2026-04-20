import java.util.Scanner;
public class Soundex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        String res ="";
        char prevcode = '0';
        // for(char c : str.toCharArray()){
        for(int i=0;i<str.length();i++){

            char code = '0';
            char c = str.charAt(i);
            if(c == 'B'|| c=='F'||c=='P'||c=='V'){
                code='1';
            }else if(c == 'C'|| c=='G'||c=='J'||c=='K'||c == 'Q'|| c=='S'||c=='X'||c=='Z'){
                code='2';
            }else if(c == 'D' || c=='T'){
                code='3';
            }else if(c=='M'||c=='N'){
                code='5';
            }else if(c=='R'){
                code= '6';
            }

            if(code == '0'){
                prevcode='0';
                continue;
            }

            if(code != prevcode){
                res+=code;
            }
            prevcode = code;
        }
        System.out.print(res);
    }
}