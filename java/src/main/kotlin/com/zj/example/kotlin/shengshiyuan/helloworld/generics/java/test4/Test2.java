package com.zj.example.kotlin.shengshiyuan.helloworld.generics.java.test4;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by zhengjiong
 * date: 2018/1/22 22:26
 */
public class Test2 {
    interface Collection<E> {
        //java8可以在接口里面定义具体的方法实现,需要加default关键字
        default void addAll(Collection<? extends E> items) {
            E e = items.get();    //success
            //items.set(e);           //error
        }

        void addAll2(Collection<? super E> items);

        E get();

        void set(E e);

        default void test1(Collection<Object> to, Collection<? extends Object> from) {
            //to = from;    //error
            from = to;      //success
        }

        default void test2(Collection<Integer> to, Collection<? super Integer> from) {
            //to = from;      //error
            from = to;      //success
        }
        default void test3(Collection<Object> to, Collection<? super Object> from) {
            to = from;      //success, 只有逆变可以这样写, 协变就会报错(见test1)
            from = to;      //success
        }
    }

    void copyAll(Collection<Object> to, Collection<String> from) {
        /**
         * 方法addAll的参数是Collection<? extends E>, to的E是Object类型的,addAll方法的参数也就是Collection<? extends Object>,
         * 然后Collection<String>是Collection<? extends Object>的子类, 所以可以匹配方法参数
         */
        to.addAll(from);    //success
        //from.addAll(to);    //error


        //to.addAll2(from);   //error
        from.addAll2(to);   //success,因为Collection<Object>是Collection<String>的父类
    }

    void copyAll2(Collection<Number> to, Collection<Integer> from) {
        /**
         * 方法addAll的参数是Collection<? extends E>, to的E是Object类型的,addAll方法的参数也就是Collection<? extends Number>,
         * 然后Collection<Integer>是Collection<? extends Number>的子类, 所以可以匹配方法参数
         */
        to.addAll(from);    //success
        //from.addAll(to);    //error


        //to.addAll2(from);   //error
        from.addAll2(to);   //success,因为Collection<Number>是Collection<Integer>的父类
    }


    Number copyAll3(List<? extends Number> to, List<? super Integer> from) {
        //to.add(1);//编译错误
        to.contains(1);

        //return to.get(0);//编译正确

        from.add(1);
        //return from.get(0);//编译错误


        return to.get(0);//编译正确
    }
}
