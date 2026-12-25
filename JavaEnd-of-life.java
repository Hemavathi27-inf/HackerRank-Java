import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i = 1;

        while (sc.hasNextLine()) {
            String s = sc.nextLine();
            System.out.println(i + " " + s);
            i++;
        }
    }
}
