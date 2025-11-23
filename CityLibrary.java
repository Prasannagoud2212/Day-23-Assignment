package com.codegnan.oopexamples;

import java.util.Scanner;

public class CityLibrary {
	    private int memberId;
	    private int[] loanDays;

	    public void setMemberId(int memberId) {
	        this.memberId = memberId;
	    }

	    public int getMemberId() {
	        return memberId;
	    }

	    public void setLoanDays(int[] loanDays) {
	        this.loanDays = loanDays;
	    }

	    public int getTotalSetterDays() {
	        int sum = 0;
	        for (int d : loanDays) {
	            sum += d;
	        }
	        if (sum > 365) sum = 365; // cap at 365
	        return sum;
	    }

	    // Method 1: total loan days from input array
	    public int totalDays(int[] arr) {
	        int sum = 0;
	        for (int d : arr) {
	            sum += d;
	        }
	        return sum;
	    }

	    // Method 2: single day (+2 extension)
	    public int extendOne(int day) {
	        return day + 2; // NO capping here
	    }

	    // Method 3: total + 5 overhead
	    public int totalPlusFive(int[] arr) {
	        int sum = 0;
	        for (int d : arr) {
	            sum += d;
	        }
	        return sum + 5;
	    }
	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        CityLibrary cl = new CityLibrary();

	        int id = sc.nextInt();
	        cl.setMemberId(id);

	        int n = sc.nextInt();
	        int[] setterArr = new int[n];
	        for (int i = 0; i < n; i++) setterArr[i] = sc.nextInt();
	        cl.setLoanDays(setterArr);

	        int n2 = sc.nextInt();
	        int[] arr1 = new int[n2];
	        for (int i = 0; i < n2; i++) arr1[i] = sc.nextInt();
	        System.out.println(cl.totalDays(arr1));

	        int single = sc.nextInt();
	        System.out.println(cl.extendOne(single));

	        int n3 = sc.nextInt();
	        int[] arr3 = new int[n3];
	        for (int i = 0; i < n3; i++) arr3[i] = sc.nextInt();
	        System.out.println(cl.totalPlusFive(arr3));

	        System.out.println(cl.getMemberId());
	        System.out.println(cl.getTotalSetterDays());
	        sc.close();
	    }
	}



