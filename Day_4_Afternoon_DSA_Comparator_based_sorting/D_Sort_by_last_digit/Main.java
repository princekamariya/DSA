package D_Sort_by_last_digit;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Integer> arr = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            arr.add(sc.nextInt());
        }
        Collections.sort(arr, new Comparator<Integer>() {
            @Override
            public int compare(Integer a, Integer b) {
                int lastDigitA = Math.abs(a) % 10;
                int lastDigitB = Math.abs(b) % 10;
                if (lastDigitA != lastDigitB) {
                    return lastDigitA - lastDigitB;
                } else {
                    return a - b;
                }
            }
        });
        for (int num : arr) {
            System.out.print(num + " ");
        }

        sc.close();
    }
}
