
import java.util.Scanner;

public class Voting {
    public static void main(String[] args) {
        String str1 = "John Doe";          
        String str2 = "Jane Smith";
        String str3 = "Sirhan Sirhan";

        int johnfirst = 0, jeanfirst = 0, sirhanfirst = 0;
        int johnsec = 0, jeansec = 0, sirhansec = 0;

        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < 5; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();

            // First preference count
            if (a == 1) {
                johnfirst++;
            } else if (b == 1) {
                jeanfirst++;
            } else {
                sirhanfirst++;
            }

            // Second preference count
            if (a == 2) {
                johnsec++;
            } else if (b == 2) {
                jeansec++;
            } else {
                sirhansec++;
            }
        }

        // Decision logic
        if (johnfirst >= jeanfirst && johnfirst >= sirhanfirst &&
            johnsec >= jeansec && johnsec >= sirhansec) {
            System.out.println(str1);

        } else if (jeanfirst > sirhanfirst &&
                   jeansec > sirhansec) {
            System.out.println(str2);

        } else {
            System.out.println(str3);
        }
    }
}