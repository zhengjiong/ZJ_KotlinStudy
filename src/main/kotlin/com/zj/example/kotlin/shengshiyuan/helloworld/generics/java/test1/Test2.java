package com.zj.example.kotlin.shengshiyuan.helloworld.generics.java.test1;

import java.util.ArrayList;
import java.util.List;

/**
 * 1.有界通配符: <? extends T>, <? super T>
 * 2.无界通配符: <?>
 * 3.类型参数:   <T>
 *
 * CreateTime: 18/1/20  15:51
 * 上界通配符<? extends T>不能往里存，只能往外取
 *
 * 最后看一下什么是PECS（Producer Extends Consumer Super）原则，已经很好理解了：
 * 1.频繁往外读取内容的，适合用上界Extends。
 * 2.经常往里插入的，适合用下界Super。
 *
 * @author 郑炯
 */
public class Test2 {

    public static void main(String[] args) {
        test2();
        test3();
    }



    private static void test2() {
        //一个能放水果以及一切是水果子类的盘子。再直白点就是：啥水果都能放的盘子。
        Plate<? extends Fruit> plate1 = new Plate<Fruit>(new Fruit());
        Plate<? extends Fruit> plate2 = new Plate<Apple>(new Apple());

        //报错, 这里很重要要理解为什么报错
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
        //plate1.add(new Fruit());//compile error
    }

    private static void test3() {
        //一个能放水果以及一切是水果子类的盘子。再直白点就是：啥水果都能放的盘子。
        Plate<? extends Fruit> plate2 = new Plate<Apple>(new Apple());
        Fruit apple = plate2.get();

        //报错, 不能更改其中的值
        //plate2.add(new Fruit());


        //报错, 不能更改其中的值, 只有构造参数可以设置
        //plate2.set(new Apple());
    }
}
