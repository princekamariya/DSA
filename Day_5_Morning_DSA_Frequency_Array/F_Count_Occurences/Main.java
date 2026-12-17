package Day_5_Morning_DSA_Frequency_Array.F_Count_Occurences;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];
        int max = 0;

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            max = Math.max(max, arr[i]);
        }

        int[] freq = new int[max + 1];

        for (int num : arr) {
            freq[num]++;
        }

        for (int i = 0; i <= max; i++) {
            if (freq[i] > 0) {
                System.out.println(i + " " + freq[i]);
            }
        }
        sc.close();
    }
}