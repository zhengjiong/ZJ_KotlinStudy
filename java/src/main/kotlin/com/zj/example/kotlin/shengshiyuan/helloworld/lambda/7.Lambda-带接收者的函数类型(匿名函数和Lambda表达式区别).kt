package com.zj.example.kotlin.shengshiyuan.helloworld.lambda

/**
 *
 * “带接收者的函数类型（如 T.() -> Unit）定义了隐式接收者的作用域，
 * 而隐式接收者机制则在该作用域内让 this 可省略，使代码更简洁。”
 *
 * 带接收者的函数类型
 *
 * Kotlin提供了这样一种功能: 可以通过指定的接收者对象来调用一个函数字面值,
 * 在函数字面值内部,你可以调用接收者对象的方法而无需使用任何额外的修饰符,
 * 这一点非常类似于扩展函数
 *
 *
 * add1和add2定义在test1,test2方法内部, 就只能在test1,test2方法中使用, 其他类不能使用.
 * 如果定义在main方法外部就相当于是扩展属性.
 *
 * Created by zhengjiong
 * date: 2018/8/29 21:29
 */

fun main(args: Array<String>) {
    Lambda_7().apply {
        test1()
        test2()
    }

}


class Lambda_7 {

    /**
     * 1.带接收者的函数字面值, 匿名函数写法:
     * 匿名函数语法可以让我们指定函数字面值的接收者类型,这样,我们就可以先去声明一个带有接收者的函数类型变量, 然后再去使用它!
     * Int就是接收者, 后面的匿名函数就叫函数字面值
     */
    fun test1() {
        /**
         *
         * 带接收者的函数字面值, 匿名函数写法,
         */
        val add1 = fun Int.(x: Int): Int {
            return this + x
        }

        //这样写会报错, 不能像3.Lambda-匿名函数和Lambda表达式区别.kt中add3那样写!
        /*val add3 = Int.{ x: Int ->
            this + x
        }*/

        println(1.add1(1))
    }


    /**
     * 带接收者的函数类型, lambda表达式写法,
     */
    fun test2() {
        /**
         *  带接收者的函数类型, lambda表达式写法,
         *  前面的Int就是接收者, 后面的是函数的字面值
         *  必须定义add2的类型, 不能像2.Lambda-匿名函数和Lambda表达式区别.kt中add3那样写!
         */
        val add2: Int.(x: Int) -> Int = {
            this + it
        }

        println(1.add2(1))
        println(add2(1, 1))
    }
}

class FunWithReceiver {
    fun innerFun(param: Int): Int {
        return 1
    }
}

fun firstParam(receiver: FunWithReceiver, x: Int): Int {
    return 2
}
//https://zhuanlan.zhihu.com/p/539356738
fun receiverTest() {
    val receiver = FunWithReceiver()
    val local1: FunWithReceiver.(Int) -> Int = ::firstParam
    receiver.local1(1)     //正确
    local1(receiver, 1)    //正确，如果函数类型是带接收者的函数，接收者可以作为第一个参数传入
    val local2: (FunWithReceiver, Int) -> Int = FunWithReceiver::innerFun  //正确
    val local5: FunWithReceiver.(Int) -> Int = FunWithReceiver::innerFun   //正确
    //receiver.local2(1)     //错误，非带接收者的函数类型，不能以接收者加点的方式打开
    local2(receiver, 1)    //正确，如果函数类型是带接收者的函数，接收者可以作为第一个参数传入
    receiver.local5(1)      //正确
    val local3 = FunWithReceiver::innerFun
    //receiver.local3(1)     //错误，默认为非带接收者的函数类型，不能以接收者加点的方式打开
    local3(receiver, 1)   //正确
}

fun Person.configure(block: Person.() -> Unit) {
    block()  // 等价于 this.block()
}

fun test(){
    val person = Person()
    person.configure {
        name = "Alice"  // 直接访问属性
        age = 30
    }
}


class Person{
    lateinit var name: String
    var age: Int = 0
}