/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package p0001;

import java.util.*;

/**
 *
 * @author Admin
 */
public class P0001 {

    /**
     * @param args the command line arguments
     */
   static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        bubblesort(input());

    }

    public static int input() {
        int n;
        while (69 < 70) {
            try {
                System.out.println("Enter number of array: ");
                n = Integer.parseInt(sc.nextLine());
                if (n <= 0) {
                    throw new NumberFormatException();
                } else {
                    break;
                }
            } catch (Exception e) {
                System.out.println("nhap lai");
            }
        }
        return n;
    }

    public static void bubblesort(int n) {
        int[] arr = new int[n];
        Random rd = new Random();

        System.out.print("Unsorted array: [");
        for (int i = 0; i < n; i++) {
            arr[i] = rd.nextInt(n);
        }
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + "");
            if (i < n - 1) {
                System.out.print(", ");
            }

        }
        System.out.println("]");

        for (int i = 0; i < n ; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int t = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = t;
                }
            }
        }

        System.out.print("Sorted array: [");

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + "");
            if (i < n - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");

    }

}
