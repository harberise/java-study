package com.harbersie.test;

public class Lesson5Class {

    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "小明";
        s1.score = 85;

        Student s2 = new Student();
        s2.name = "小美";
        s2.score = 50;

        s1.introduce();
        s2.introduce();

        System.out.println(s1.name + " 及格嗎？" + s1.isPass());
        System.out.println(s2.name + " 及格嗎？" + s2.isPass());
    }
}