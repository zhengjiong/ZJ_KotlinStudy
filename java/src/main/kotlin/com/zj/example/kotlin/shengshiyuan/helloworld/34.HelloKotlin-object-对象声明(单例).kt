package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 *
 * CreateTime: 18/3/8  09:49
 * @author 郑炯
 */

/*
    object的另外一种用法: 对象声明

    对象声明,是直接声明了一个对象, 而且是单例的.

    关于对象表达式与对象声明之间的区别:
    1.对象表达式是立刻初始化或是执行的
    2.对象声明是延迟初始化的, 在首次访问的时候进行, 是一个单例
    3.对象声明衍生出来的伴生对象是在其所对应的类被加载时初始化的, 对应于Java的静态初始化.
 */

object OutObject1 {
    init {
        println("outObject1 init")
    }

    fun method() {
        println("method")
    }
}

class HelloKotlin_Object对象声明 {
    /**
     * 对象声明, 直接定义一个myObject对象,
     * 在HelloKotlin_Object对象声明class内部可以直接使用,
     * 在外部可以使用HelloKotlin_Object对象声明.myObject1来使用
     */
    object MyObject1 {
        init {
            //该初始化方法只有在使用MyObject1对象的时候才会执行,而且只会执行一次,因为是单例模式
            println("myObject1 init")
        }

        fun method() = "hello world"
    }

    //对象声明, 也可以实现某个接口
    object MyObject2 : Runnable {

        init {
            println("myObject2 init")
        }

        override fun run() {
            println("run")
        }

    }

    //对象表达式
    val object3 = object : Runnable {
        init {
            //该方法会在HelloKotlin_Object对象声明这个class实例化的时候,也同时实例化,而且不是单例, 这一点和对象声明完全不同.
            println("object3 init")
        }

        override fun run() {
            println("object2 run")
        }
    }
}


fun main(args: Array<String>) {
    test1()
    test2()
    test3();
}

private fun test1() {
    val obj1 = HelloKotlin_Object对象声明()
}

private fun test2() {
    val obj1 = HelloKotlin_Object对象声明()
    HelloKotlin_Object对象声明.MyObject1.method()
    HelloKotlin_Object对象声明.MyObject2.run()

    OutObject1.method()
}

private fun test3() {

}