package com.zj.example.kotlin.shengshiyuan.helloworld.generics.java.test7;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by zhengjiong
 * date: 2018/2/25 17:38
 */
public class Test1 {

    /**
     * PECS: Producer(生产者:返回结果) Extends,  Consumer(消费者:写入值) Super
     */
    public static void main(String[] args) {
        List<Cat> list1 = new ArrayList<>();
        /**
         * 协变的意思就是把一个类型赋值给它的父类型, 逆变刚好相反
         * ? extends Animal就是Cat的父类型
         */
        List<? extends Animal> list2 = list1;
        //协变只能读取, 不能写入, 也就是只能作为方法返回参数, 不能作为方法使用参数
        //list2.add(new Cat())  //error


        List<? super Animal> list3 = new ArrayList<Animal>();
        List<? super Animal> list4 = new ArrayList<Object>();


        list3.add(new Cat());       //success

        /**
         * 这里有一个隐式转换, 相当于是list3.add((Animal) new Cat())
         */
        list3.add(new Animal());    //success
        list3.add((Animal) new Cat());  //success

        /**
         * 重要:
         * 因为list3真正的类型是Animal类型的, 所以只能添加Animal类型的变量
         */
        //list3.add(new Object());    //error
        list4.add(new Cat());
        list4.add(new Animal());
        //重要: 和list3一样, list4也是Animal类型的, 只能添加Animal类型的变量
        //list4.add(new Object());    //error
    }
}

class Animal {

}

class Cat extends Animal {

}

class Dog extends Animal {

}