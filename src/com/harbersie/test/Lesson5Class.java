package com.harbersie.test;

public class Lesson5Class {

    public static void main(String[] args) {
        Student firstStudent = new Student();
        System.out.println("還沒設名字時：" + firstStudent.name);
        firstStudent.name = "小明";
        firstStudent.score = 85;

        Student s2 = new Student();
        s2.name = "小美";
        s2.score = 60;

        Student s3 = new Student();
        System.out.println("新同學的名字：" + s3.name);
        System.out.println("新同學的分數：" + s3.score);

        firstStudent.introduce();
        s2.introduce();

        System.out.println(firstStudent.name + " 及格嗎？" + firstStudent.isPass());
        System.out.println(s2.name + " 及格嗎？" + s2.isPass());
        System.out.println("firstStudent.score = " + firstStudent.score);
        System.out.println("s2.score = " + s2.score);
        firstStudent.addBonus(10);
        firstStudent.introduce();
        firstStudent.rename("小強");
        firstStudent.resetScore();
        firstStudent.introduce();

        Student s5 = new Student();
        s5.score = 7;
        s5.debugScore(3);
    }
}