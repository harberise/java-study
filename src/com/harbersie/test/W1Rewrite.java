package com.harbersie.test;

public class W1Rewrite {

    // 回傳 x 的平方
    public static int square(int x) {
        return x * x;
    }

    // 判斷 n 是否為偶數
    public static boolean isEven(int n) {
        return n % 2 == 0;
    }

    // 回傳 a、b 中較大的一個
    public static int bigger(int a, int b) {
        if (a > b) {
            return a;
        }
        return b;
    }

    public static void main(String[] args) {
        System.out.println("square(7)  = " + square(7));
        System.out.println("isEven(10) = " + isEven(10));
        System.out.println("isEven(7)  = " + isEven(7));
        System.out.println("bigger(3, 9) = " + bigger(3, 9));
    }
}