package com.codegnan.oopexamples;

import java.util.Scanner;

public class CarMain {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        Car car = new Car();

	        // Taking input
	        String model = sc.nextLine();
	        int year = sc.nextInt();

	        // Setting values
	        car.setModel(model);
	        car.setYear(year);

	        // Printing output
	        System.out.println("Model: " + car.getModel());
	        System.out.println("Year: " + car.getYear());
	        sc.close();
	    }
	}


