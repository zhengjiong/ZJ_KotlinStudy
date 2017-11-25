package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 * Created by zhengjiong
 * date: 2017/11/12 20:04
 */

//在kotlin中,所有内在默认情况下都是无法被继承的,
//话句话说,在kotlin中所有类默认情况下都是final的

class HelloKotlin_Extend {
    open class Person1(username: String, age: Int)

    class Child1(name: String, age: Int) : Person1(name, age)

    open class Person2(name: String, age: Int) {
        constructor(name: String) : this(name, 0)
    }

    /**
     * 注意:
     * 在kotlin中如果一个类没有primary(主)构造方法, 那他的所有secondary(次)构
     * 造方法都必须直接或者间接的调用父类的主构造或者次构造方法!
     */
    class Child2 : Person2 {
        constructor(name: String, age: Int) : super(name, age)
        constructor(name: String) : this(name, 0)
        constructor() : this("", 0)
    }
}

