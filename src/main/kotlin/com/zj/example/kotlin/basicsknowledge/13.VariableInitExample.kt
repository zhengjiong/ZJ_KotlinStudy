package com.zj.example.kotlin.basicsknowledge

/**
 *
 * 属性的初始化尽量在构造方法中完成
 * 无法在构造方法中初始化的,尝试降级为局部变量
 * var 用lateinit延迟初始化, val用lazy
 * 可空类型慎用null初始化
 *
 * CreateTime: 17/9/13  09:16
 * @author 郑炯
 */

fun main(args: Array<String>) {
    var a = A()

    /**
     * 如果这里不初始化a.b, kotlin会报错:
     * Exception in thread "main" kotlin.UninitializedPropertyAccessException: lateinit property b has not been initialized
     */
    //println(a.b)

    /**
     * 输出如下:
     * d lazy init
     * com.zj.example.kotlin.basicsknowledge.X@119d7047
     * com.zj.example.kotlin.basicsknowledge.X@119d7047
     *
     *
     * 根据输出层得知在 第一次调用a.d的时候才会执行lazy中的代码进行初始化
     * 第二次调用将不会再进行初始化
     *
     */
    println(a.d)
    println(a.d)
}

private class X{
}

private class A{
    //初始化值设置为0
    var a:Int = 0

    //不能这样设置, 如果要设置为null必须在前面加?
    //var b:String = null

    //告诉编译器b的值我们之后自己来初始化,如果自己不初始化, 会报错
    lateinit var b:String

    //告诉编译器c的值我们之后自己来初始化
    lateinit var c:X

    //这样是会报错的, Int, Long, Double不允许使用lateinit
    //lateinit var z:Int

    /**
     * val因为是final类型的, 所以不能使用lateinit, 编译器会报错,可以使用lazy延迟初始化
     *
     * lazy: 延迟初始化
     * 查看lazy源码得知lazy方法是传入一个参数类型为() -> T 的lambda表达式
     * T也就是X所以lambda表达式中返回一个X变量即可
     */
    //lateinit var val d:X
    val d:X by lazy {
        println("d lazy init")

        //lambda表达式的最后一行就是返回值
        X()
    }

    /**
     * 如果不想写lateinit也可以用?告诉编译器e可以为null
     * 这样写不推荐, 因为使用的时候还需要判断null, 或者是用!!强制告诉编译器不为null
     */
    var e:String? = null
}