package Day_5_Morning_DSA_Frequency_Array.D_String_Duplicates;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        int[] freq = new int[26];
        for (int i = 0; i < str.length(); i++) {
            freq[str.charAt(i) - 'a']++;
        }
        boolean hasDuplicates = false;
        for (int i = 0; i < 26; i++) {
            if (freq[i] > 1) {
                hasDuplicates = true;
                System.out.print((char) (i + 'a'));
            }
        }
        if(!hasDuplicates) {
            System.out.println(-1);
        }
        sc.close();
    }
}
