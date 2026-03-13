package org.example.Foundational_DSA;

import java.util.Arrays;

public class Level3 {

    static void reverse(int[] arr) {
        rev(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void rev(int[] arr) {
        int i = 0, j = arr.length - 1;

        while (i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }

    public static void main(String[] args) {

        // Swap without temp
        int a = 10;
        int b = 101;

        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println(a + " " + b);

        // Reverse array
        int arr[] = {1, 12, 13};
        reverse(arr);
    }
}
