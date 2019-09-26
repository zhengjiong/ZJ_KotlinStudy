package com.zj.example.kotlin.shengshiyuan.helloworld.java.array;

import java.util.ArrayList;

/**
 * Created by zhengjiong
 * date: 2018/10/6 11:10
 */
public class HelloKotlin70_Array {

    public static void main(String[] args) {
        //java数组是支持协变的, 所以可以这样赋值
        Object[] objs = new String[2];
        objs[0] = "a";

        /**
         * 这里会抛出异常:
         * java.lang.ArrayStoreException: java.lang.Integer
         */
        objs[1] = 1;

        //协变:
        ArrayList<? extends Object> list1 = new ArrayList<Integer>();
        //逆变:
        ArrayList<? super Integer> list2 = new ArrayList<Number>();
    }
}
