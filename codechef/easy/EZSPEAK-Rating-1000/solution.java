
import java.util.*;
import java.io.*;

class Codechef {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            String s = sc.next();

            int count = 0;
            boolean possible = true;

            for (int i = 0; i < s.length(); i++) {

                char ch = s.charAt(i);

                if (isVowel(ch)) {
                    count = 0;
                } else {
                    count++;
                }

                if (count >= 4) {
                    possible = false;
                    break;
                }
            }

            System.out.println(possible ? "YES" : "NO");
        }
    }

    public static boolean isVowel(char ch) {
        String s = "aeiou";
        return s.indexOf(ch) != -1;
    }
}
