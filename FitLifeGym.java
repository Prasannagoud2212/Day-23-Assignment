package com.codegnan.oopexamples;

import java.util.Scanner;
 public class FitLifeGym{
	    private int memberID;
	    private int steps;

	    // Getter and Setter for memberID
	    public void setMemberID(int memberID) {
	        this.memberID = memberID;
	    }

	    public int getMemberID() {
	        return memberID;
	    }

	    // Getter and Setter for steps
	    public void setSteps(int steps) {
	        this.steps = steps;
	    }

	    public int getSteps() {
	        return steps;
	    }

	    // Method 1: steps × 0.05 (floor) with cap 1000
	    public int calcFromSteps(int steps) {
	        int cal = (int)(steps * 0.05);
	        return Math.min(cal, 1000);
	    }

	    // Method 2: always 10 calories
	    public int calcFixed() {
	        return 10;
	    }

	    // Method 3: steps × 0.05 + 10 (floor) with cap 1000
	    public int calcStepsPlusFixed(int steps) {
	        int cal = (int)(steps * 0.05) + 10;
	        return Math.min(cal, 1000);
	    }

	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        FitLifeGym f = new FitLifeGym();

	        int memberID = sc.nextInt();
	        int steps = sc.nextInt();
	        int steps2 = sc.nextInt();
	        sc.nextInt();  // dummy input
	        int steps3 = sc.nextInt();

	        f.setMemberID(memberID);
	        f.setSteps(steps);

	        System.out.println(f.calcFromSteps(steps2));
	        System.out.println(f.calcFixed());
	        System.out.println(f.calcStepsPlusFixed(steps3));
	        System.out.println(f.getMemberID());
	        System.out.println(f.getSteps());
	        sc.close();
	    }
	}
