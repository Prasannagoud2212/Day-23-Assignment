package com.codegnan.oopexamples;

import java.util.Scanner;

public class ArtWorld {
	    private int museumId;
	    private int[] dailyVisitors;

	    public void setMuseumId(int museumId) {
	        this.museumId = museumId;
	    }

	    public int getMuseumId() {
	        return museumId;
	    }

	    public void setDailyVisitors(int[] visitors) {
	        this.dailyVisitors = visitors;
	    }

	    public int getTotalVisitors() {
	        int sum = 0;
	        for (int v : dailyVisitors) {
	            sum += v;
	        }
	        if (sum > 100000) sum = 100000; // cap total visitors
	        return sum;
	    }

	    // Method 1: sum of array provided
	    public int totalDays(int[] arr) {
	        int sum = 0;
	        for (int v : arr) {
	            sum += v;
	        }
	        return sum;
	    }

	    // Method 2: adjusted visitors (single +10%)
	    public int adjustedVisitors(int day) {
	        return (int)(day * 1.10);   // +10%
	    }

	    // Method 3: total from input + 500 event visitors
	    public int totalPlusEvent(int[] arr) {
	        int sum = 0;
	        for (int v : arr) {
	            sum += v;
	        }
	        return sum + 500;
	    }
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        ArtWorld aw = new ArtWorld();

	        int id = sc.nextInt();
	        aw.setMuseumId(id);

	        int n = sc.nextInt();
	        int[] setterArr = new int[n];
	        for (int i = 0; i < n; i++) setterArr[i] = sc.nextInt();
	        aw.setDailyVisitors(setterArr);

	        int n2 = sc.nextInt();
	        int[] arr1 = new int[n2];
	        for (int i = 0; i < n2; i++) arr1[i] = sc.nextInt();
	        System.out.println(aw.totalDays(arr1));

	        int single = sc.nextInt();
	        System.out.println(aw.adjustedVisitors(single));

	        int n3 = sc.nextInt();
	        int[] arr3 = new int[n3];
	        for (int i = 0; i < n3; i++) arr3[i] = sc.nextInt();
	        System.out.println(aw.totalPlusEvent(arr3));

	        System.out.println(aw.getMuseumId());
	        System.out.println(aw.getTotalVisitors());
	        sc.close();
	    }
	}



