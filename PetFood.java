package com.codegnan.oopexamples;

import java.util.Scanner;

public class PetFood {
	    private int petID;
	    private int quantity;

	    // Getters
	    public int getPetID() {
	        return petID;
	    }
	    public int getQuantity() {
	        return quantity;
	    }

	    // Setters
	    public void setPetID(int petID) {
	        this.petID = petID;
	    }
	    public void setQuantity(int quantity) {
	        this.quantity = quantity;
	    }

	    // Method 1 : q × 2  capped at 1000
	    public int computeCostByQuantity(int q) {
	        int cost = q * 2;
	        return Math.min(cost, 1000);
	    }

	    // Method 2 : Fixed cost 15  capped at 1000
	    public int computeFixedCost() {
	        return 15;  // already within 1000
	    }

	    // Method 3 : (q × 2) + 15 capped at 1000
	    public int computeQuantityPlusFixed(int q) {
	        int cost = (q * 2) + 15;
	        return Math.min(cost, 1000);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        PetFood pf = new PetFood();

	        int petID = sc.nextInt();
	        int quantity = sc.nextInt();
	        int quantity2 = sc.nextInt();   // dummy for method1
	        int dummy = sc.nextInt();       // dummy for method2
	        int quantity3 = sc.nextInt();   // for method3

	        pf.setPetID(petID);
	        pf.setQuantity(quantity);

	        int c1 = pf.computeCostByQuantity(quantity2);
	        int c2 = pf.computeFixedCost();
	        int c3 = pf.computeQuantityPlusFixed(quantity3);

	        System.out.println(c1);
	        System.out.println(c2);
	        System.out.println(c3);
	        System.out.println(pf.getPetID());
	        System.out.println(pf.getQuantity());
	        sc.close();
	    }
	}
