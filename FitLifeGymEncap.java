package com.codegnan.oopexamples;

import java.util.Scanner;

public class FitLifeGymEncap {
	    private int memberID;
	    private int steps;

	    // Setter for memberID
	    public void setMemberID(int memberID) {
	        this.memberID = memberID;
	    }

	    // Getter for memberID
	    public int getMemberID() {
	        return this.memberID;
	    }

	    // Setter for steps
	    public void setSteps(int steps) {
	        this.steps = steps;
	    }

	    // Getter for steps
	    public int getSteps() {
	        return this.steps;
	    }

	    // Method 1: steps × 0.05 (rounded down), capped at 1000
	    public int calcFromSteps(int steps) {
	        int cal = (int)(steps * 0.05);
	        return Math.min(cal, 1000);
	    }

	    // Method 2: always returns 10
	    public int calcFixed() {
	        return 10;
	    }

	    // Method 3: steps × 0.05 + 10 (rounded down), capped at 1000
	    public int calcStepsPlusFixed(int steps) {
	        int cal = (int)(steps * 0.05 + 10);
	        return Math.min(cal, 1000);
	    }
	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        FitLifeGymEncap f = new FitLifeGymEncap();

	        int memberID = sc.nextInt();
	        int steps = sc.nextInt();
	        int steps2 = sc.nextInt();
	        sc.nextInt(); // dummy input for method 2
	        int steps3 = sc.nextInt();

	        f.setMemberID(memberID);
	        f.setSteps(steps);

	        // Outputs
	        System.out.println(f.calcFromSteps(steps2));
	        System.out.println(f.calcFixed());
	        System.out.println(f.calcStepsPlusFixed(steps3));
	        System.out.println(f.getMemberID());
	        System.out.println(f.getSteps());
	        sc.close();	    }
	}