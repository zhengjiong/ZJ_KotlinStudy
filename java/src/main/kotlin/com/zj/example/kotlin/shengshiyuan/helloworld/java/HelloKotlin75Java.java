package com.zj.example.kotlin.shengshiyuan.helloworld.java;

/**
 * Created by zhengjiong
 * date: 2018/10/7 21:10
 */
public class HelloKotlin75Java {

    public static void main(String[] args) {
        /**
         * 这样是会报错的,我们无法通过new关键字来创建Kotlin编辑器自动生成的以Kt结尾的类的实例,
         * 因为在生成的字节码中没有不带参数的构造函数
         */
        //HelloKotlin75Kt kt = new HelloKotlin75Kt();


        HelloKotlin75Kt.getStr1();
        HelloKotlin75Kt.test1();

        HelloKotlin75.getStr2();
        HelloKotlin75.test2();
    }
}
