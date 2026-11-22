package com.harbersie.test;

public class Lesson3For {
    public static void main(String[] args) {
        // 這是練習1
        for (int i = 1; i <= 10; i++) {
            System.out.println("第 " + i + " 個");
        }

        // 這是練習2
        int sum = 0;
        for (int i = 1; i <= 100; i++) {
            sum = sum + i;
        }
        System.out.println("1到100的和是：" + sum);

        // 這是練習3
        int evenSum = 0;
        for (int i = 2; i <= 100; i += 2) {
            evenSum = evenSum + i;
            System.out.println("偶數是：" + i);
        }
        System.out.println("偶數相加是：" + evenSum);

        // 這是練習4
        int total = 0;
        int[] numbers = {85, 92, 78, 60, 95};
        for (int i = 0; i < numbers.length; i++) {
            total = total + numbers[i];
        }
        System.out.println("總分是：" + total);

        double average = (double) total / numbers.length;
        System.out.printf("平均分是：%.2f%n", average);

        // 這是練習5
        int[] years = {1900, 2000, 2024, 2100};
        for (int i = 0; i < years.length; i++) {
            if ((years[i] % 4 == 0 && years[i] % 100 != 0) || (years[i] % 400 == 0)) {
                System.out.println(years[i] + "：是閏年");
            } else {
                System.out.println(years[i] + "：不是閏年");
            }
        }

        // 這是練習6
        for (int i = 1; i <= 100; i++) {
            if (i % 7 == 0) {
                System.out.println("第一個能被7整除的數是：" + i);
                break;
            }
        }
    }
}
