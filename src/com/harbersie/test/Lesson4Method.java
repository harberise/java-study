package com.harbersie.test;

public class Lesson4Method {

    // 1. 判斷閏年：傳入年份，回傳是否為閏年
    public static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    // 2. 計算 1 到 n 的總和：回傳總和
    public static int sumTo(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum = sum + i;
        }
        return sum;
    }

    // 3. 計算陣列平均值：回傳平均值
    public static double average(int[] numbers) {
        // 先求總和，再除以陣列長度；注意 int / int 的陷阱
        int total = 0;
        for (int i = 0; i < numbers.length; i++) {
            total = total + numbers[i];
        }
        return (double) total / numbers.length;
    }

    // 4. 找出陣列最大值：回傳最大值
    public static int maxScore(int[] scores) {
        // 先假設第一個元素是最大值，再從第二個開始逐一比較
        int max = scores[0];
        for (int i = 1; i < scores.length; i++) {
            if (scores[i] > max) {
                max = scores[i];
            }
        }
        return max;
    }

    // 5. 印出 n 個星星：只印東西，不回傳
    public static void printStars(int n) {
        // 用 print 連續印出 n 個 *，結束後統一換行
        for (int i = 0; i < n; i++) {
            System.out.print("*");
        }
        System.out.println();
    }

    // 6. 判斷質數：回傳是否為質數
    public static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        // 練習5 的迴圈留在這裡，判斷交給 isLeapYear
        int[] years = {1900, 2000, 2024, 2100};
        for (int i = 0; i < years.length; i++) {
            if (isLeapYear(years[i])) {
                System.out.println(years[i] + "：是閏年");
            } else {
                System.out.println(years[i] + "：不是閏年");
            }
        }

        System.out.println(sumTo(100));

        int[] scores = {85, 92, 78, 60, 95};
        System.out.printf("平均分：%.2f%n", average(scores));
        System.out.println("最高分：" + maxScore(scores));

        printStars(5);

        // isPrime 一次判斷一個數字，所以傳單一整數
        System.out.println("2 是質數嗎？" + isPrime(2));    // true
        System.out.println("9 是質數嗎？" + isPrime(9));    // false
        System.out.println("17 是質數嗎？" + isPrime(17));  // true
        System.out.println("21 是質數嗎？" + isPrime(21));  // false
    }
}