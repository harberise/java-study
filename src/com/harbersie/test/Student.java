package com.harbersie.test;

public class Student {

    // 欄位 field：這個型別有哪些資料
    String name;
    int score;

    // 方法 method：直接用「自己的」欄位算，所以不加 static
    boolean isPass() {
        return score >= 60;
    }

    void introduce() {
        System.out.println("我是 " + name + "，分數 " + score);
    }
}