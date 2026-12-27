import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine().trim();

        if (s.isEmpty()) {
            System.out.println(0);
        } else {
            String[] words = s.split("[^A-Za-z]+");

            System.out.println(words.length);

            for (String word : words) {
                System.out.println(word);
            }
        }
    }
}
