package com.zj.example.kotlin.javamixture.list集合;

import java.util.List;

/**
 * Created by zhengjiong
 * date: 2017/10/3 12:23
 */
public class CollectionJavaTest {

    public static void main(String... args) {
        test1();
    }

    static void test1(){
        List<Integer> list = CollectionObject.INSTANCE.getList();
        /**
         * 这里虽然可以调用add方法但是会报错:java.lang.UnsupportedOperationException,
         * 因为kotlin那边定义的list是不可变的.
         */
        list.add(9);

    }
}
