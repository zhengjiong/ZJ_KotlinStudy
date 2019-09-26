package com.zj.example.kotlin.shengshiyuan.helloworld.generics.java.test4;

/**
 * Created by zhengjiong
 * date: 2018/1/22 22:23
 */
public class Test1 {
    interface Collection<E> {
        void addAll(Collection<E> items);
    }

    void copyAll(Collection<Object> to, Collection<String> from) {
        /**
         * Collection<String>并不是Collection<Object>的子类, 所有不能添加进去
         */
        //to.addAll(from);//error
    }

}
