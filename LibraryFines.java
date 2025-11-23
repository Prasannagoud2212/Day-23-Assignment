package com.codegnan.oopexamples;

import java.util.Scanner;

public class LibraryFines {
	    private static int totalFines = 0;   // shared total fine across all patrons
	    private int[] fines;                 // array of fines per patron

	    // Constructor to initialize fines array and compute total
	    public LibraryFines(int[] fines) {
	        this.fines = fines;
	        for (int f : fines) {
	            totalFines += f;
	        }
	    }

	    // Static method to update total fines across all patrons
	    public static void updateTotalFines(int amount) {
	        if (amount >= 0 && totalFines + amount <= 100) {
	            totalFines += amount;
	        }
	    }

	    // Non-static method to update fine for a specific patron
	    public void updatePatronFine(int index, int amount) {
	        if (index >= 0 && index < fines.length && amount >= 0) {
	            if (fines[index] + amount <= 100) {
	                fines[index] += amount;
	                totalFines += amount;
	            }
	        }
	    }

	    // Display updated array
	    public void displayFines() {
	        for (int i = 0; i < fines.length; i++) {
	            System.out.print(fines[i]);
	            if (i < fines.length - 1) System.out.print(" ");
	        }
	        System.out.println();
	    }

	    public static int getTotalFines() {
	        return totalFines;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int n = sc.nextInt();

	        int[] finesArray = new int[n];
	        for (int i = 0; i < n; i++) {
	            finesArray[i] = sc.nextInt();
	        }

	        int index = sc.nextInt();
	        int staticFines = sc.nextInt();
	        int instanceFines = sc.nextInt();

	        LibraryFines lib = new LibraryFines(finesArray);

	        // Update total (static)
	        LibraryFines.updateTotalFines(staticFines);

	        // Update specific patron fine (non-static)
	        lib.updatePatronFine(index, instanceFines);

	        // Output
	        System.out.println(LibraryFines.getTotalFines());
	        lib.displayFines();

	        sc.close();
	    }
	}
	

