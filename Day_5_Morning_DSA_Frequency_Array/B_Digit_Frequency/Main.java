package Day_5_Morning_DSA_Frequency_Array.B_Digit_Frequency;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String n = sc.nextLine();
        int[] freq = new int[10];
        while (n.length() > 0) {
            int digit = n.charAt(n.length() - 1) - '0';
            freq[digit]++;
            n = n.substring(0, n.length() - 1);
        }
        for (int i = 0; i < 10; i++) {
             System.out.print(freq[i]+" ");
        }
        sc.close();
    }
}
