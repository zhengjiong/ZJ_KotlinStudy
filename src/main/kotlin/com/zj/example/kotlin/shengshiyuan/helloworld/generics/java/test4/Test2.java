package com.zj.example.kotlin.shengshiyuan.helloworld.generics.java.test4;

/**
 * Created by zhengjiong
 * date: 2018/1/22 22:26
 */
public class Test2 {
    interface Collection<E> {
        //java8可以在接口里面定义具体的方法实现,需要加default关键字
        default void addAll(Collection<? extends E> items){
            E e = items.get();    //success
            //items.set(e);           //error
        }

        void addAll2(Collection<? super E> items);

        E get();

        void set(E e);
    }

    void copyAll(Collection<Object> to, Collection<String> from) {
        /**
         * 方法addAll的参数是Collection<? extends E>, to的E是Object类型的,也就是Collection<? extends Object>,
         * 然后Collection<String>是Collection<? extends Object>的子类, 所以可以添加进去
         */
        to.addAll(from);    //success
        //from.addAll(to);    //error


        //to.addAll2(from);   //error
        from.addAll2(to);   //success,因为Collection<Object>是Collection<String>的父类
    }
}
