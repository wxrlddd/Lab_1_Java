package com.education.ztu;

import java.util.Arrays;
import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введіть кількість елементів n: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("n має бути більше 0");
            return;
        }

        long[] fib = new long[n];

        for (int i = 0; i < n; i++) {
            if (i == 0 || i == 1)
                fib[i] = 1;
            else
                fib[i] = fib[i - 1] + fib[i - 2];
        }

        long[] reversed = new long[n];
        for (int i = 0; i < n; i++) {
            reversed[i] = fib[n - 1 - i];
        }

        System.out.println("Послідовність Фібоначчі: " + Arrays.toString(fib));
        System.out.println("Зворотна послідовність:  " + Arrays.toString(reversed));
    }
}
