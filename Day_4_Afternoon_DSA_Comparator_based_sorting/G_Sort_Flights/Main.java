package G_Sort_Flights;

import java.util.*;

public class Main {
    static class Flight {
        int flightNumber;
        int departureTime;
        String destination;

        Flight(int flightNumber, int departureTime, String destination) {
            this.flightNumber = flightNumber;
            this.departureTime = departureTime;
            this.destination = destination;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Flight> flights = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int flightNumber = sc.nextInt();
            int departureTime = sc.nextInt();
            String destination = sc.next();
            flights.add(new Flight(flightNumber, departureTime, destination));
        }

        Collections.sort(flights, new Comparator<Flight>() {
            @Override
            public int compare(Flight a, Flight b) {
                if(a.departureTime != b.departureTime) {
                    return a.departureTime - b.departureTime;
                } else {
                    return a.flightNumber - b.flightNumber;
                }   
            }
        });
        for(Flight flight : flights) {
            System.out.println(flight.flightNumber + " " + flight.departureTime + " " + flight.destination);
        }
        sc.close();
    }
}
