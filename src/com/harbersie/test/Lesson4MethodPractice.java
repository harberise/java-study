package com.harbersie.test;

public class Lesson4MethodPractice {

    // A1 回傳 x 的平方
    public static int square(int x) {
        return (x * x);
    }

    // A2 判斷是否為偶數
    public static boolean isEven(int n) {
        if (n % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }

    // A3 回傳兩數中較大的那一個
    public static int bigger(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }

    // B1 回傳陣列所有元素的總和
    public static int sumArray(int[] numbers) {
        int sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            sum = sum + numbers[i];
        }
        return sum;
    }

    // B2 回傳分數中「大於等於 threshold」的個數
    public static int countPass(int[] scores, int threshold) {
        int count = 0;
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] >= threshold) {
                count++;
            }
        }
        return count;
    }

    // B3 陣列中是否包含 target
    public static boolean contains(int[] numbers, int target) {
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == target) {
                return true;
            }
        }
        return false;
    }

    // C1 印出 n 個 symbol，最後換行（不回傳）
    public static void printLine(int n, char symbol) {
        for (int i = 0; i < n; i++) {
            System.out.print(symbol);
        }
        System.out.println();
    }

    // D1 挑戰題：回傳「反轉後的新陣列」，不可以改到原陣列
    public static int[] reversed(int[] numbers) {
        int[] result = new int[numbers.length];              // 新陣列，預設全是 0
        for (int i = 0; i < numbers.length; i++) {
            result[numbers.length - 1 - i] = numbers[i];     // 前面的放到後面
        }
        return result;                                       // 交回整個陣列
    }
// ... existing code ...

    public static void main(String[] args) {
        // A 組：基本回傳
        System.out.println(square(7));            // 49
        System.out.println(isEven(10));           // true
        System.out.println(isEven(7));            // false
        System.out.println(bigger(3, 9));         // 9

        // B 組：陣列參數
        int[] data = {4, 8, 15, 16, 23, 42};
        System.out.println(sumArray(data));       // 108
        System.out.println(countPass(new int[]{55, 60, 72, 59, 90}, 60));   // 3
        System.out.println(contains(data, 15));   // true
        System.out.println(contains(data, 99));   // false

        // C 組：void
        printLine(10, '-');                       // ----------

        // D 組：挑戰題（回傳陣列）
        int[] rev = reversed(new int[]{1, 2, 3, 4});
        for (int i = 0; i < rev.length; i++) {
            System.out.print(rev[i] + " ");       // 4 3 2 1
        }
        System.out.println();
    }
}