package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 *
 * CreateTime: 18/3/19  11:07
 * @author 郑炯
 */

//委托属性 (delegated property)

/*
    有4种情况在实际开发中比较有用

    1.延迟属性
    2.可观测属性
    3.非空属性
    4.map属性
 */


/*
    1.延迟属性:
      指的是属性只在第一次被访问的时候才会计算,之后则会将之前的计算结果缓存起来供后续调用
 */

class DelegateDemoClass1 {
    /**
     * 查看Lazy源码,发现Lazy只提供了getValue方法, 因为是val所以不能有setValue方法
     */
    val myLazyValue1: Int by lazy {
        println("lazy invoke")
        9
    }

    /**
     * 1. SYNCHRONIZED:默认情况下,延迟属性的计算是同步的:值只会在一个线程中得到计算,所有线程都会使用相同的一个结果.
     * 2. PUBLICATION: 如果不需要初始化委托的同步, 这样多个线程可以同时执行
     * 3. NONE: 如果确认初始化操作只会在一个线程中执行, 这样会减少线程安全方面的开销
     */
    val myLazyValue2: Int by lazy(LazyThreadSafetyMode.NONE) {
        println("lazy 2")

        9
    }
}

fun main(vararg args: String) {
    val class1 = DelegateDemoClass1()
    /**
     * 输出:
     * lazy invoke
     * 9
     * 9
     */
    println(class1.myLazyValue1)
    println(class1.myLazyValue1)
}