package H_Sort_Stocks;

import java.util.*;

public class Main {
    static class Stock {
        String name;
        int price;
        int cap;

        Stock(String name, int price, int cap) {
            this.name = name;
            this.price = price;
            this.cap = cap;
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Stock> stocks = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String name = sc.next();
            int price = sc.nextInt();
            int cap = sc.nextInt();
            stocks.add(new Stock(name, price, cap));
        }

        Collections.sort(stocks, new Comparator<Stock>() {
            @Override
            public int compare(Stock a, Stock b) {
                if(a.price != b.price) {
                    return a.price - b.price;
                } else if(a.cap != b.cap) {
                    return b.cap - a.cap;
                } else {
                    return a.name.compareTo(b.name);
                }
            }
        });

        for (Stock stock : stocks) {
            System.out.println(stock.name + " " + stock.price + " " + stock.cap);
        }

        sc.close();
    }
}
