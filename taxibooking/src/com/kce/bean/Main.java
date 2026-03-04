package com.kce.bean;
import java.util.Scanner;


public class Main {
	 public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);
	        TaxiService service = new TaxiService();

	        while (true) {

	            System.out.println("\n===== Call Taxi Booking System =====");
	            System.out.println("1. Book Taxi");
	            System.out.println("2. Display Taxi Details");
	            System.out.println("3. Exit");
	            System.out.print("Enter choice: ");

	            int choice = sc.nextInt();

	            switch (choice) {

	                case 1:
	                    System.out.print("Enter Customer ID: ");
	                    int customerId = sc.nextInt();

	                    System.out.print("Enter Pickup Point (A-F): ");
	                    char pickup = sc.next().toUpperCase().charAt(0);

	                    System.out.print("Enter Drop Point (A-F): ");
	                    char drop = sc.next().toUpperCase().charAt(0);

	                    System.out.print("Enter Pickup Time (Hour): ");
	                    int pickupTime = sc.nextInt();

	                    service.bookTaxi(customerId, pickup, drop, pickupTime);
	                    break;

	                case 2:
	                    service.displayTaxiDetails();
	                    break;

	                case 3:
	                    System.out.println("Exiting...");
	                    return;

	                default:
	                    System.out.println("Invalid Choice!");
	            }
	        }
}
}
