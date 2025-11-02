package com.education.ztu;

import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введіть перше додатнє число: ");
        int a = sc.nextInt();

        System.out.print("Введіть друге додатнє число: ");
        int b = sc.nextInt();

        a = Math.abs(a);
        b = Math.abs(b);


        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }

        System.out.println("Найбільший спільний дільник: " + a);
    }
}
