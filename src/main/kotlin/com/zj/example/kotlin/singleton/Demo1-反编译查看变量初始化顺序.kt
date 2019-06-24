package com.zj.example.kotlin.singleton

/**
 *
 * CreateTime: 2019/6/24  14:36
 * @author 郑炯
 */


class Demo1 {
    /**
     * a1和a3, 在init的上面, 反编译成java是这样
     * private Demo1.A a1 = new Demo1.A();
     * private Demo1.A a3 = new Demo1.A();
     *
     * a2和a4, 在init的下面, 反编译成java后其实是在构造方法中初始化的
     */
    var a1 = A()
    var a3 = A()
    val list1 = mutableListOf<String>()
    var aStr1 = "aStr1"
    var int1 = 1

    init {
        println("init")
    }

    var a2 = A()
    var a4 = A()
    val list2 = mutableListOf<String>()
    var aStr2 = "aStr2"
    var int2 = 2

    class A {

    }
}
