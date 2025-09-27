/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.varsity;

/**
 *
 * @author lab_services_student
 */
public class HomeMakeoverReport {

    public static void main(String[] args) {
         // Single array for months
        String[] months = {"JAN", "FEB", "MAR", "APR", "MAY", "JUN"};
        
        // Single array for makeover types
        String[] types = {"Bathrooms", "Kitchens", "Garden"};

        // 2D array for jobs performed: rows=months, columns=types
        int[][] jobs = {
            {8, 2, 5},  // JANUARY
            {7, 4, 5},  // FEBRUARY
            {5, 5, 2},  // MARCH
            {2, 2, 3},  // APRIL
            {7, 7, 9},  // MAY
            {7, 8, 5}   // JUNE
        };

        System.out.println("-----------------------------------------------");
        System.out.println("HOME MAKEOVER REPORT");
        System.out.println("-----------------------------------------------");
        System.out.printf("%-7s%-12s%-11s%-8s%n", "", types[0], types[1], types[2]);

        // Print jobs per month
        for (int i = 0; i < months.length; i++) {
            System.out.printf("%-7s", months[i]);
            for (int j = 0; j < types.length; j++) {
                System.out.printf("%-12d", jobs[i][j]);
            }
            System.out.println();
        }

        System.out.println("-----------------------------------------------");
        System.out.println("MONTHLY TOTALS");
        System.out.println("-----------------------------------------------");

        // Print monthly totals and stars if >= 15
        for (int i = 0; i < months.length; i++) {
            int total = 0;
            for (int j = 0; j < types.length; j++) {
                total += jobs[i][j];
            }
            System.out.printf("%-7s%-5d", months[i], total);
            if (total >= 15) {
                System.out.print("   ***");
            }
            System.out.println();
        }

        System.out.println("-----------------------------------------------");
    }
}
