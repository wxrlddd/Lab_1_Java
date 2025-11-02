package com.education.ztu;

import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введіть перше число: ");
        int a = sc.nextInt();

        System.out.print("Введіть друге число: ");
        int b = sc.nextInt();

        int sum = a + b;
        System.out.println("Сума: " + sum);
    }
}
