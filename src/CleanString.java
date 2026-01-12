import java.util.Scanner;

public class CleanString {
    public static String removeSpecialAndNextChar(String s) {
        StringBuilder result = new StringBuilder();
        int n = s.length();
        int skip = 0;  // number of non-specials to skip
        boolean inSpecialChain = false; // are we in a chain?

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            if (!Character.isLetterOrDigit(ch) && ch != ' ') {
                // It's a special character
                if (inSpecialChain) {
                    skip = 2;
                } else {
                    skip = 1;
                    inSpecialChain = true;
                }
                continue; // skip this special character
            }

            if (skip > 0) {
                if (ch == ' ') {
                    result.append(ch); // preserve space
                } else {
                    skip--;
                }
            } else {
                result.append(ch);
                inSpecialChain = false; // exited special chain
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        String output = removeSpecialAndNextChar(input);
        System.out.println(output);
    }
}
