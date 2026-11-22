package com.harbersie.test;

public class Homework1 {
    public static void main(String[] args) {
        String name = "小明";
        int age = 18;
        double height = 172.5;
        double weight = 65.5;
        boolean isStudent = true;
        char blood = 'O';
        int math = 85;
        int english = 92;

        System.out.println("姓名：" + name);
        System.out.println("年齡：" + age);
        System.out.println("身高：" + height);
        System.out.println("體重：" + weight);
        System.out.println("是學生嗎：" + isStudent);
        System.out.println("血型：" + blood);

        age = 19;
        System.out.println("明年年齡：" + age);

        int nextYear = age + 1;
        System.out.println("後年年齡：" + nextYear);

        double average = (math + english) / 2.0;
        System.out.println("平均分：" + average);

        double heightInMeters = height / 100.0;

        double bmi = weight / (heightInMeters * heightInMeters);
        System.out.printf("BMI指數：%.2f%n", bmi);

        System.out.printf("%-6s%5d%n", "數學", math);
        System.out.printf("%-6s%5d%n", "英文", english);

        System.out.printf("%.2f%n", average);
    }
}
