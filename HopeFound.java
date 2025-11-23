package com.codegnan.oopexamples;

import java.util.Scanner;

public class HopeFound {
	    private int donorID;
	    private int donationAmount;

	    // Getters
	    public int getDonorID() {
	        return donorID;
	    }
	    public int getDonationAmount() {
	        return donationAmount;
	    }

	    // Setters
	    public void setDonorID(int donorID) {
	        this.donorID = donorID;
	    }
	    public void setDonationAmount(int donationAmount) {
	        this.donationAmount = donationAmount;
	    }

	    // Method 1: amount × 2 (capped at 10000)
	    public int computeMatchByAmount(int amount) {
	        int match = amount * 2;
	        return Math.min(match, 10000);
	    }

	    // Method 2: fixed 50 match (already < 10000)
	    public int computeFixedMatch() {
	        return 50;
	    }

	    // Method 3: (amount × 2) + 50 (capped at 10000)
	    public int computeMatchByAmountPlusFixed(int amount) {
	        int match = (amount * 2) + 50;
	        return Math.min(match, 10000);
	    }
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        HopeFound hf = new HopeFound();
	        int donorID = sc.nextInt();
	        int donationAmount = sc.nextInt();
	        int amount2 = sc.nextInt();    // for method 1
	        int dummy = sc.nextInt();      // for method 2
	        int amount3 = sc.nextInt();    // for method 3

	        hf.setDonorID(donorID);
	        hf.setDonationAmount(donationAmount);

	        int m1 = hf.computeMatchByAmount(amount2);
	        int m2 = hf.computeFixedMatch();
	        int m3 = hf.computeMatchByAmountPlusFixed(amount3);

	        System.out.println(m1);
	        System.out.println(m2);
	        System.out.println(m3);
	        System.out.println(hf.getDonorID());
	        System.out.println(hf.getDonationAmount());
	        sc.close();
	    }
	}


