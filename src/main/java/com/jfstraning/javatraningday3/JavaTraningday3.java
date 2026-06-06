/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.jfstraning.javatraningday3;

/**
 *
 * @author prathibhaRaju
 */
public class JavaTraningday3 {

    public static void main(String[] args) {

// In main:
int[] scores = {72, 85, 91, 60, 78, 95, 55};
analyseArray(scores);

 }
    public static void analyseArray(int[] arr) {
    int sum = 0, max = arr[0], min = arr[0];

    for (int val : arr) {
        sum += val;
        if (val > max) max = val;
        if (val < min) min = val;
    }

    double avg = (double) sum / arr.length;
    System.out.println("Sum     : " + sum);
    System.out.printf ("Average : %.2f%n", avg);
    System.out.println("Maximum : " + max);
    System.out.println("Minimum : " + min);
}
}
