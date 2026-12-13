package B_Sort_by_length;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<String> arr = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            arr.add(sc.next());
        }
        Collections.sort(arr, new Comparator<String>() {
            @Override
            public int compare(String a, String b) {
                if(a.length() != b.length()) {
                    return a.length() - b.length();
                } else {
                    return a.compareTo(b);
                }
            }
        });
        for (String str : arr) {
            System.out.print(str + " ");
        }
    }
}
