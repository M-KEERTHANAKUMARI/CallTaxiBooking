package com.kce.bean;
import java.util.ArrayList;
import java.util.List;


public class Taxi {
	  int taxiId;
	    char currentLocation;
	    int freeTime;
	    int totalEarnings;
	    List<Booking> bookings;

	    public Taxi(int id) {
	        this.taxiId = id;
	        this.currentLocation = 'A'; // Initial position
	        this.freeTime = 0;
	        this.totalEarnings = 0;
	        this.bookings = new ArrayList<>();
	    }

	    public void addBooking(Booking booking) {
	        bookings.add(booking);
	        totalEarnings += booking.amount;
	        currentLocation = booking.drop;
	        freeTime = booking.dropTime;
	    }


}
