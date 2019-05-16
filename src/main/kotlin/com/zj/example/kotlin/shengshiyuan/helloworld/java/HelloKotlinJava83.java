package com.zj.example.kotlin.shengshiyuan.helloworld.java;

import com.zj.example.kotlin.shengshiyuan.helloworld.HelloKotlin83;

import java.io.FileNotFoundException;

/**
 * CreateTime: 2019/5/16  16:54
 *
 * @author 郑炯
 */
public class HelloKotlinJava83 {
    public static void main(String[] args) {
        HelloKotlin83 demo83 = new HelloKotlin83();


        /**
         * 因为kotlin不存在check exception,所以这里不需要try-catch,
         * 如果强制加了try 并且catch使用FileNotFoundException, 就会报错
         *
         */

        //打开注释可以看到报错信息
        /*
        try {
            demo83.test1();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        */

        /**
         * test2方法加了注解@Throws后, java才可以顺利try-catch
         */
        try {
            demo83.test2();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}
