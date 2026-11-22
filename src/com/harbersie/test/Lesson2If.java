package com.harbersie.test;

public class Lesson2If {
    public static void main(String[] args) {
        // 這裡是你給的功課，我先把5個值加進去
        int score = 55;
        int firstYear = 1900;
        int secondYear = 2000;
        int answer = 42;
        int guess = 30;

        // 這裡是根據分數去println不同的等級
        if (score >= 90) {
            System.out.println("A");
        } else if (score >= 80) {
            System.out.println("B");
        } else if (score >= 70) {
            System.out.println("C");
        } else if (score >= 60) {
            System.out.println("D");
        } else {
            System.out.println("F");
        }

        // 這裡是測試是不是閏年
        if ((firstYear % 4 == 0 && firstYear % 100 != 0) || (firstYear % 400 == 0)) {
            System.out.println("這是閏年");
        } else {
            System.out.println("這不是閏年");
        }

        if ((secondYear % 4 == 0 && secondYear % 100 != 0) || (secondYear % 400 == 0)) {
            System.out.println("這是閏年");
        } else {
            System.out.println("這不是閏年");
        }

        // 這裡是猜數字
        if (guess == answer) {
            System.out.println("你猜對了");
        } else if (guess > answer) {
            System.out.println("太大了");
        } else {
            System.out.println("太小了");
        }

        // 第二課驗收結果
        boolean homeworkAllCorrect = true;

        if (homeworkAllCorrect) {
            System.out.println("我去休息");
        } else {
            System.out.println("我繼續改");
        }
    }
}
