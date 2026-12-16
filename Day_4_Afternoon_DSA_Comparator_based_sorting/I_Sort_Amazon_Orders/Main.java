package I_Sort_Amazon_Orders;
import java.util.*;

public class Main {
    static class Order {
        int orderId;
        int timestamp;
        int priority;

        Order(int orderId, int timestamp, int priority) {
            this.orderId = orderId;
            this.timestamp = timestamp;
            this.priority = priority;
        }
      }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        List<Order> orders = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int orderId = sc.nextInt();
            int timestamp = sc.nextInt();
            int priority = sc.nextInt();
            orders.add(new Order(orderId, timestamp, priority));
        }

        Collections.sort(orders,new Comparator<Order>() {
            @Override
            public int compare(Order a, Order b) {
                if (a.priority != b.priority) {
                    return b.priority - a.priority; 
                } else if(a.timestamp != b.timestamp) {
                    return a.timestamp - b.timestamp; 
                } else {
                    return a.orderId - b.orderId;
                }
            }
        });

        for (Order order : orders) {
            System.out.println(order.orderId + " " + order.timestamp + " " + order.priority);
        }

        sc.close();
    }
}