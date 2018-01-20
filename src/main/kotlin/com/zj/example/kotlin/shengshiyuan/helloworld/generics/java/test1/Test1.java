package com.zj.example.kotlin.shengshiyuan.helloworld.generics.java.test1;

/**
 * CreateTime: 18/1/20  15:44
 *
 * @author 郑炯
 */
public class Test1 {
    public static void main(String[] args) {
        /**
         * 现在我定义一个“水果盘子”，逻辑上水果盘子当然可以装苹果。
         * 但实际上Java编译器不允许这个操作。会报错，“装苹果的盘子”无法转换成“装水果的盘子”。
         * Plate<Apple> cannot be converted to Plate<Fruit>
         *
         * 编译器认为的逻辑是这样的:
         * 苹果 IS-A水果
         * 装苹果的盘子NOT-IS-A装水果的盘子
         * 所以,就算容器里装的东西之间有继承关系, 但容器之间是没有继承关系的。所以我们不可以把Plate<Apple>的引用传递给Plate<Fruit>。
         *
         */
        //打开下面注释就可以看到报错
        //Plate<Fruit> p = new Plate<Apple>(new Apple());
    }
}
