package com.zj.example.kotlin.shengshiyuan.helloworld.java.string;

/**
 * CreateTime: 2019/1/21  09:45
 *
 * @author 郑炯
 */
public class String101Demo {

    public static void main(String[] args) {
        String str1 = "z";
        String str2 = "j";
        String str3 = str1 + str2;
        String str4 = "z" + "j";

        System.out.println(str3 == "zj");
        System.out.println(str3 == str1 + "j");
        System.out.println(str3 == "z" + "j");
        System.out.println(str4 == "zj");
        System.out.println(str4 == str1 + "j");

        Integer.valueOf(50);

    }
}
