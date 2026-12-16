package Day_5_Morning_DSA_Frequency_Array.E_Array_Duplicates;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int[] freq = new int[100001];
        for (int i = 0; i < n; i++) {
            freq[arr[i]]++;
        }
        boolean hasDuplicates = false;
        for (int i = 0; i < 100001; i++) {
            if (freq[i] > 1) {
                hasDuplicates = true;
                System.out.print(i + " ");
            }
        }
        if(!hasDuplicates) {
            System.out.println(-1);
        }
        sc.close();
    }
}
