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
        /**
         * java不能根据asList传入的参数智能推断出泛型的类型, 需要手动指定变量的泛型类型:List<String>,
         * 或者在调用方法的时候指定泛型类型Arrays.<String>asList("1", "2")
         */
        List<String> list1 = Arrays.asList("1", "2");
        List<Object> list2 = Arrays.asList("1", "2");

        //test2(list1);   //error
        test2(list2);   //success
        test3(Arrays.<String>asList("1", "2")); //success
        test3(Arrays.asList("1", "2")); //success
        test2(Arrays.asList("1", "2")); //success


        List<Object> list3 = Arrays.asList("1", "2");
        //List<Object> list4 = list1;//error
        List<Object> list5 = Arrays.asList("1", "2");
        List<Object> list6 = Arrays.asList(1, 2);
        List<Integer> list7 = Arrays.<Integer>asList(1, 2);

        List<?> list8 = Arrays.asList("1", "2");

        test2(Arrays.asList("1", "2"));
        test2(Arrays.<Object>asList("1", "2"));
        //test2(Arrays.<String>asList("1", "2"));     //error
        test(list1);


    }

    public static void test(List<? extends Object> list){

    }

    public static void test2(List<Object> list){

    }

    public static void test3(List<String> list){

    }
}
