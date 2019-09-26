package com.zj.example.kotlin.shengshiyuan.helloworld.generics.kotlin.test10星投影;

import java.util.ArrayList;
import java.util.List;

/**
 * CreateTime: 2019/9/20  17:46
 *
 * @author 郑炯
 */


public class Test1Java {

    /**
     * List<?> list3 等价于 List<? extends Object>
     */
    public static void main() {
        List<Object> list1 = new ArrayList<>();
        List<? extends Object> list2 = new ArrayList<>();
        List<?> list3 = new ArrayList<>();

        list1.set(1, "1");

        //list2.set(1, "1");//error

        //list3.set(1, "1");//error
    }
}
