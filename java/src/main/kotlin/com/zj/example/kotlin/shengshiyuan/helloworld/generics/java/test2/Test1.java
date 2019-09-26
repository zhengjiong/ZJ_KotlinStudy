package com.zj.example.kotlin.shengshiyuan.helloworld.generics.java.test2;

import java.math.BigInteger;
import java.util.ArrayList;

/**
 * 上界<? extends T>不能往里存，只能往外取
 *
 * 最后看一下什么是PECS（Producer Extends Consumer Super）原则，已经很好理解了：
 * 1.频繁往外读取内容的，适合用上界Extends。
 * 2.经常往里插入的，适合用下界Super。
 *
 * Created by zhengjiong
 * date: 2018/1/21 22:21
 */
public class Test1 {
    public static void main(String[] args) {
        test1();
        test2();
        test3();
        test4();
        test5();
    }


    public static void test1(){
        //一个能放水果以及一切是水果子类的盘子。再直白点就是：啥水果都能放的盘子。
        //上界通配符, 可以装所有水果的盘子
        Plate<? extends Fruit> fruitPlate1 = new Plate<Apple>(new Apple());
        Plate<? extends Fruit> fruitPlate2 = new Plate<Banana>(new Banana());
        //报错,不能放Fruit的父类, 只能放Fruit的子类
        //Plate<? extends Fruit> fruitPlate3 = new Plate<Food>(new Food());
    }

    public static void test2(){

        //上界<? extends T>不能往里存，只能往外取
        Plate<? extends Fruit> plate1 = new Plate<Apple>(new Apple());
        //读取出来的东西只能存放在Fruit或它的父类里。
        Fruit fruit = plate1.get();
        Object object = plate1.get();
        //Apple apple = plate1.get(); //compile error
        Apple apple = (Apple) plate1.get();//需要强制转换

        //下面代码报错, 不能存入该值
        /**
         * 原因是编译器只知道容器内是Fruit或者它的派生类，但具体是什么类型不知道。
         * 可能是Fruit？可能是Apple?也可能是Banana，RedApple,
         * 编译器在看到后面用Plate<Apple>赋值以后,盘子里没有被标上有“苹果”。而是标上一个占位符：CAP#1,
         * 来表示捕获一个Fruit或Fruit的子类，具体是什么类不知道,代号CAP#1。
         * 然后无论是想往里插入Apple或者Meat或者Fruit编译器都不知道能不能和这个CAP#1匹配，所以就都不允许。
         *
         * 所以通配符<?>和类型参数<T>的区别就在于，对编译器来说所有的T都代表同一种类型。比如
         * 下面这个泛型方法里，三个T 都指代同一个类型，要么都是String，要么都是Integer。
         *  public <T> List<T> fill(T... t)
         *  但通配符<?>没有这种约束，Plate<?>单纯的就表示：盘子里放了一个东西，是什么我不知道。
         */

        /**
         * <? extends Fruit>会使往盘子里放东西的set( )方法失效。但取东西get( )方法还有效。
         * 比如下面例子里两个set()方法，插入Apple和Fruit都报错。
         */
        //不能存入任何元素
        //plate1.set(new Apple());
        //plate1.set(new Fruit());


    }

    public static void test3(){
        Plate<?> plate1 = new Plate<>(new Apple());
        plate1.get();
        //下方报错
        //plate1.set(new Apple());
    }

    public static void test4(){
        ArrayList<Number> list = new ArrayList<>();
        list.add(new Integer(1));
        list.add(new BigInteger("1"));

        ArrayList<? extends Number> list2 = new ArrayList<>();
        //报错, 协变不允许set操作, 只允许get操作
        //list2.add(new Integer(1));
        //list2.add(new BigInteger("1"));
        Number number = list2.get(0);
    }

    public static void test5(){
        //一个能放水果以及一切是水果父类的盘子
        //下界通配符
        Plate<? super Fruit> fruitPlate4 = new Plate<>(new Food());
        Plate<? super Fruit> fruitPlate5 = new Plate<>(new Fruit());
        //报错,不能放Fruit的子类,  只能放Fruit的父类
        //Plate<? super Fruit> fruitPlate6 = new Plate<Apple>(new Apple());//compile error
    }
}
