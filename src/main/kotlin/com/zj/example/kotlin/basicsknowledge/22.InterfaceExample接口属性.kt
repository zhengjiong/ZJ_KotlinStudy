package com.zj.example.kotlin.basicsknowledge

/**
 * Created by zhengjiong
 * date: 2017/9/15 10:41
 */


fun main(vararg args: String) {
    var a = AClass(1, 2)

    a.hello()
}

private interface AInterface{
    /**
     * 在接口中定义一个属性, 这里不需要初始化
     */
    var x: Int

    val y:Int

    /**
     * 接口方法可以有默认实现, 子类不重写该方法,便会使用默认实现
     */
    fun hello(){
        println("hello $x")
    }
}

/**
 * 编译器会要求重写这个属性
 * 实现具有属性的接口的时候有两种方法:
 * 方法1:
 * 在构造方法中重写该属性字段
 */
private class AClass(override var x: Int, override val y: Int) : AInterface{

}

/**
 * 方法2:
 * 在类内部重写该字段
 */
private class A2Class : AInterface{
    //需要初始化
    override var x: Int = 0
    override val y: Int = 0
}

/**
 * 方法3:
 * 在类内部重写该字段
 */
private class A3Class: AInterface{
    /**
     * 如果不想初始化需要这样写,还没搞懂,以后再看
     */
    override var x: Int
        get() = TODO("not implemented") //To change initializer of created properties use File | Settings | File Templates.
        set(value) {}


    override val y: Int
        get() = TODO("not implemented") //To change initializer of created properties use File | Settings | File Templates.
}

