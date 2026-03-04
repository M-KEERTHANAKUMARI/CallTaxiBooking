package com.kce.bean;

public class Booking {
	 static int idCounter = 1;

	    int bookingId;
	    int customerId;
	    char pickup;
	    char drop;
	    int pickupTime;
	    int dropTime;
	    int amount;
	    int taxiId;

	    public Booking(int customerId, char pickup, char drop,
	                   int pickupTime, int dropTime,
	                   int amount, int taxiId) {

	        this.bookingId = idCounter++;
	        this.customerId = customerId;
	        this.pickup = pickup;
	        this.drop = drop;
	        this.pickupTime = pickupTime;
	        this.dropTime = dropTime;
	        this.amount = amount;
	        this.taxiId = taxiId;
	    }
}
