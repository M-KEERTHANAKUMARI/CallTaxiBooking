package com.kce.bean;
import java.util.ArrayList;
import java.util.List;

public class TaxiService {
	List<Taxi> taxis = new ArrayList<>();

    public TaxiService() {
       
        for (int i = 1; i <= 4; i++) {
            taxis.add(new Taxi(i));
        }
    }
    public void bookTaxi(int customerId, char pickup, char drop, int pickupTime) {

        Taxi selectedTaxi = null;
        int minDistance = Integer.MAX_VALUE;

        for (Taxi taxi : taxis) {

            if (taxi.freeTime <= pickupTime) {

                int distance = Math.abs(taxi.currentLocation - pickup);

                if (distance < minDistance) {
                    selectedTaxi = taxi;
                    minDistance = distance;
                }
                else if (distance == minDistance &&
                        taxi.totalEarnings < selectedTaxi.totalEarnings) {
                    selectedTaxi = taxi;
                }
            }
        }

        if (selectedTaxi == null) {
            System.out.println("Taxi cannot be allotted.");
            return;
        }

        int travelDistance = Math.abs(pickup - drop) * 15;
        int amount = calculateFare(travelDistance);
        int dropTime = pickupTime + Math.abs(pickup - drop);

        Booking booking = new Booking(
                customerId, pickup, drop,
                pickupTime, dropTime,
                amount, selectedTaxi.taxiId
        );

        selectedTaxi.addBooking(booking);

        System.out.println("Taxi can be allotted. Taxi-" 
                + selectedTaxi.taxiId + " is allotted.");
    }

    private int calculateFare(int distance) {
        if (distance <= 5)
            return 100;
        return 100 + (distance - 5) * 10;
    }

    public void displayTaxiDetails() {

        for (Taxi taxi : taxis) {

            if (taxi.bookings.size() == 0)
                continue;

            System.out.println("\nTaxi-" + taxi.taxiId +
                    "    Total Earnings: Rs. " + taxi.totalEarnings);

            System.out.println("BookingID  CustomerID  From  To  PickupTime  DropTime  Amount");

            for (Booking b : taxi.bookings) {

                System.out.printf("%-10d %-11d %-5c %-4c %-11d %-9d %-6d\n",
                        b.bookingId,
                        b.customerId,
                        b.pickup,
                        b.drop,
                        b.pickupTime,
                        b.dropTime,
                        b.amount);
            }
        }
    }

}
