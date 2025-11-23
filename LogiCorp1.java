package com.codegnan.oopexamples;

import java.util.Scanner;
import java.util.*;

public class LogiCorp1 {
    private int shipmentID;
    private int[] weights;

    // Getter for shipment ID
    public int getShipmentID() {
        return shipmentID;
    }

    // Getter for total of setter array (MUST be capped at 5000)
    public int getTotalWeights() {
        int sum = 0;
        for (int x : weights)
            sum += x;
        return Math.min(sum, 5000);
    }

    // Setters
    public void setShipmentID(int shipmentID) {
        this.shipmentID = shipmentID;
    }

    public void setWeights(int[] weights) {
        this.weights = weights;
    }

    // Method 1 → total of array (NOT capped unless exceeds 5000)
    public int computeTotal(int[] arr) {
        int sum = 0;
        for (int x : arr)
            sum += x;
        return sum > 5000 ? 5000 : sum;
    }

    // Method 2 → weight × 1.05 (rounded down)
    public int computeAdjustedWeight(int weight) {
        return (int) (weight * 1.05);
    }

    // Method 3 → (array sum + 50) then cap at 5000
    public int computeTotalPlusFixed(int[] arr) {
        int sum = 0;
        for (int x : arr)
            sum += x;
        sum += 50;
        return sum > 5000 ? 5000 : sum;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        LogiCorp1 lc = new LogiCorp1();

        int id = sc.nextInt();
        lc.setShipmentID(id);

        int n = sc.nextInt();
        int[] mainArr = new int[n];
        for (int i = 0; i < n; i++)
            mainArr[i] = sc.nextInt();
        lc.setWeights(mainArr);

        int n2 = sc.nextInt();
        int[] arr2 = new int[n2];
        for (int i = 0; i < n2; i++)
            arr2[i] = sc.nextInt();

        int weightForMethod2 = sc.nextInt();

        int n3 = sc.nextInt();
        int[] arr3 = new int[n3];
        for (int i = 0; i < n3; i++)
            arr3[i] = sc.nextInt();

        System.out.println(lc.computeTotal(arr2));
        System.out.println(lc.computeAdjustedWeight(weightForMethod2));
        System.out.println(lc.computeTotalPlusFixed(arr3));
        System.out.println(lc.getShipmentID());
        System.out.println(lc.getTotalWeights());
        sc.close();
    }
}

