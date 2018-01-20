package com.zj.example.kotlin.shengshiyuan.helloworld.generics.java.test2;

/**
 * CreateTime: 18/1/20  15:53
 *
 * @author 郑炯
 */

//Lev 1
class Food {
}


//Lev 2
class Fruit extends Food {
}

class Meat extends Food {
}


//Lev 3
class Apple extends Fruit {
}

class Banana extends Fruit {
}

class Pork extends Fruit {
}

class Beef extends Fruit {
}


//Lev 4
class RedApple extends Apple {
}

class GreenApple extends Apple {
}

public class Test2 {

    public static void main(String[] args) {
        test1();
    }


    public static void test1(){
        //一个能放水果以及一切是水果子类的盘子。再直白点就是：啥水果都能放的盘子。
        //上界通配符, 可以装所有水果的盘子
        Plate<? extends Fruit> fruitPlate1 = new Plate<Apple>(new Apple());
        Plate<? extends Fruit> fruitPlate2 = new Plate<Banana>(new Banana());
        //报错,不能放Fruit的基类
        //Plate<? extends Fruit> fruitPlate3 = new Plate<Food>(new Food());
    }


    public static void test2(){
        //一个能放水果以及一切是水果父类的盘子
        //下界通配符
        Plate<? super Fruit> fruitPlate4 = new Plate<Food>(new Food());
        Plate<? super Fruit> fruitPlate5 = new Plate<Fruit>(new Fruit());
        //报错,不能放Fruit的子类
        //Plate<? super Fruit> fruitPlate6 = new Plate<Apple>(new Apple());
    }


}
