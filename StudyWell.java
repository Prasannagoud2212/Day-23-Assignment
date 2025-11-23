package com.codegnan.oopexamples;

import java.util.Scanner;

public class StudyWell {
	    private int studentID;
	    private int[] grades;

	    // Getter for ID
	    public int getStudentID() {
	        return studentID;
	    }

	    // Getter for sum of grades
	    public int getGradesSum() {
	        int sum = 0;
	        for (int x : grades)
	            sum += x;
	        return sum;
	    }

	    // Setters
	    public void setStudentID(int studentID) {
	        this.studentID = studentID;
	    }

	    public void setGrades(int[] grades) {
	        this.grades = grades;
	    }

	    // Method 1: average of array (rounded down), capped at 100
	    public int computeAverage(int[] arr) {
	        int sum = 0;
	        for (int x : arr)
	            sum += x;
	        int avg = sum / arr.length;  // integer division means rounded down
	        return Math.min(avg, 100);
	    }

	    // Method 2: grade + 5 capped at 100
	    public int computeAdjustedGrade(int grade) {
	        int val = grade + 5;
	        return Math.min(val, 100);
	    }

	    // Method 3: average + 10 (rounded down), capped at 100
	    public int computeAveragePlusBonus(int[] arr) {
	        int sum = 0;
	        for (int x : arr)
	            sum += x;
	        int avg = sum / arr.length;
	        int result = avg + 10;
	        return Math.min(result, 100);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        StudyWell sw = new StudyWell();

	        int id = sc.nextInt();
	        sw.setStudentID(id);

	        int n = sc.nextInt();
	        int[] arrMain = new int[n];
	        for (int i = 0; i < n; i++)
	            arrMain[i] = sc.nextInt();
	        sw.setGrades(arrMain);

	        int n2 = sc.nextInt();
	        int[] arr2 = new int[n2];
	        for (int i = 0; i < n2; i++)
	            arr2[i] = sc.nextInt();

	        int gradeForMethod2 = sc.nextInt();

	        int n3 = sc.nextInt();
	        int[] arr3 = new int[n3];
	        for (int i = 0; i < n3; i++)
	            arr3[i] = sc.nextInt();

	        int m1 = sw.computeAverage(arr2);
	        int m2 = sw.computeAdjustedGrade(gradeForMethod2);
	        int m3 = sw.computeAveragePlusBonus(arr3);

	        System.out.println(m1);
	        System.out.println(m2);
	        System.out.println(m3);
	        System.out.println(sw.getStudentID());
	        System.out.println(sw.getGradesSum());
	        sc.close();
	    }
	}


