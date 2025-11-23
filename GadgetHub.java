package com.codegnan.oopexamples;

import java.util.Scanner;

public class GadgetHub {
	    private int inventoryID;
	    private int[] prices;

	    // Getter for ID
	    public int getInventoryID() {
	        return inventoryID;
	    }

	    // Getter for prices sum (with capping rule)
	    public int getPricesSum() {
	        int sum = 0;
	        for (int x : prices) {
	            sum += x;
	        }
	        return Math.min(sum, 10000);
	    }

	    // Setters
	    public void setInventoryID(int inventoryID) {
	        this.inventoryID = inventoryID;
	    }

	    public void setPrices(int[] prices) {
	        this.prices = prices;
	    }

	    // Method 1: sum of array (capped at 10000)
	    public int computeArraySum(int[] arr) {
	        int sum = 0;
	        for (int x : arr) sum += x;
	        return Math.min(sum, 10000);
	    }

	    // Method 2: price × 1.1 (rounded down) capped at 10000
	    public int computeSingleAdjusted(int price) {
	        double value = price * 1.1;
	        int adjusted = (int) value; // rounded down automatically
	        return Math.min(adjusted, 10000);
	    }

	    // Method 3: array sum + 100 (capped at 10000)
	    public int computeArraySumPlusFixed(int[] arr) {
	        int sum = 0;
	        for (int x : arr) sum += x;
	        sum += 100;
	        return Math.min(sum, 10000);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        GadgetHub gh = new GadgetHub();

	        int id = sc.nextInt();
	        gh.setInventoryID(id);

	        int n = sc.nextInt();
	        int[] mainPrices = new int[n];
	        for (int i = 0; i < n; i++)
	            mainPrices[i] = sc.nextInt();
	        gh.setPrices(mainPrices);

	        int n2 = sc.nextInt();
	        int[] arr2 = new int[n2];
	        for (int i = 0; i < n2; i++)
	            arr2[i] = sc.nextInt();

	        int priceForMethod2 = sc.nextInt();

	        int n3 = sc.nextInt();
	        int[] arr3 = new int[n3];
	        for (int i = 0; i < n3; i++)
	            arr3[i] = sc.nextInt();

	        int m1 = gh.computeArraySum(arr2);
	        int m2 = gh.computeSingleAdjusted(priceForMethod2);
	        int m3 = gh.computeArraySumPlusFixed(arr3);

	        System.out.println(m1);
	        System.out.println(m2);
	        System.out.println(m3);
	        System.out.println(gh.getInventoryID());
	        System.out.println(gh.getPricesSum());
	        sc.close();
	    }
	}
