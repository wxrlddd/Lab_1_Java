package com.education.ztu;

import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введіть ціле додатнє число: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Введіть додатнє число!");
            return;
        }

        int sum = 0;
        int temp = n;

        while (temp > 0) {
            sum += temp % 10;
            temp /= 10;
        }

        System.out.println("Сума цифр числа " + n + " = " + sum);
    }
}
