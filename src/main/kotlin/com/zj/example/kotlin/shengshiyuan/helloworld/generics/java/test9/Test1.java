package com.zj.example.kotlin.shengshiyuan.helloworld.generics.java.test9;

import java.util.Arrays;
import java.util.List;

/**
 * CreateTime: 2018/8/1  15:38
 *
 * @author 郑炯
 */
public class Test1 {

    public static void main(String[] args) {
        List<String> list1 = Arrays.asList("1", "2");

        List<? extends Object> list2 = Arrays.asList("1", "2");
        List<Object> list3 = Arrays.asList("1", "2");
        List<Object> list4 = list1;
        List<Object> list5 = Arrays.asList("1", "2");
        List<Object> list5 = Arrays.asList(1, 2);

        test2(Arrays.asList("1", "2"));
        test2(Arrays.<String>asList("1", "2"));
        test2(Arrays.<Object>asList("1", "2"));
        test(list1);

        test2(list1);
        test2(list2);
    }

    public static void test(List<? extends Object> list){

    }

    public static void test2(List<Object> list){

    }
}
