package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 * Created by zhengjiong
 * date: 2017/11/12 11:12
 */

/**
 * 总结:
 *
 * 1.在kotlin中, 如果一个非抽象类没有声明任何构造方法, 编译器会自动生成一个primary构造方法,
 * 并且这个构造方法是没有参数的.
 *
 * 2.
 * 在JVM上, 如果类的primary构造方法的所有参数都拥有默认值,那么kotlin
 * 编译器就会为这个类生成一个不带参数的构造方法,这个不带参数的构造方法
 * 会使用这些参数的默认值,这样做的目的在于可以跟spring等框架更好的继承!
 */
fun main(args: Array<String>) {

    //InitOrderDemo("hello")
    InitOrderDemo("hello", 1)


    Constructors(1)

    /**
     * 输出:
     * init zhengjiong,0
     * child constructor zhengjiong , 1
     * child constructor zhengjiong , 30
     */
    //Person10(30)

}

/**
 * 主构造函数不能包含任何的代码。初始化的代码可以放到以 init 关键字作为前缀的初始化块（initializer blocks）中。
 * 在实例初始化期间，初始化块按照它们出现在类体中的顺序执行，与属性初始化器交织在一起.
 * 主构造的参数可以在初始化块中使用。它们也可以在类体内声明的属性初始化器中使用.
 *
 *
 *
 * First property: hello
 * First initializer block that prints hello
 * Second property: 5
 * Second initializer block that prints 5
 * child constructor
 */
class InitOrderDemo(name: String) {
    //属性初始化器
    val firstProperty = "First property: $name".also(::println)

    //初始化块, 按顺序执行
    init {
        println("First initializer block that prints ${name}")
    }

    val secondProperty = "Second property: ${name.length}".also(::println)

    init {
        println("Second initializer block that prints ${name.length}")
    }

    constructor(name: String, age: Int) : this(name) {
        println("child constructor")
    }
}

/**
 * 请注意，初始化块中的代码实际上会成为主构造函数的一部分。委托给主构造函数会作为次构造函数的第一条语句，因此所有初始化块中的代码都会在
 * 次构造函数体之前执行。即使该类没有主构造函数，这种委托仍会隐式发生，并且仍会执行初始化块.
 */
class Constructors {
    constructor(i: Int) {
        println("Constructor")
    }
    init {
        println("Init1 block")
    }


}