package com.education.ztu;

public class Task7 {
    public static void main(String[] args) {
        System.out.println("Латинський алфавіт і його числові коди:\n");

        for (char c = 'A'; c <= 'Z'; c++) {
            System.out.println(c + " === " + (int) c);
        }
    }
}
