package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 *
 * CreateTime: 17/12/18  09:06
 * @author 郑炯
 */

/**
 * 扩展可以很好的解决java中充斥的各种辅助类问题.
 * 扩展的作用域
 *
 * 结论:
 * 1.扩展函数所定于在的类的实例叫做分发接收者(dispatch receiver)
 * 2.扩展函数所扩展的那个类的实例叫做扩展接收者(extension receiver)
 * 3.当以上两个名字出现冲突时, 扩展接受者的优先级最高
 * 4.如果不在顶层函数中声明扩展方法而在一个类的内部声明, 这个扩展函数将只能在这个类中使用, 其他地方将不能使用
 */

fun main(args: Array<String>) {
    val a = HelloKotlin_21.A()
    val b = HelloKotlin_21.B()

    b.test()
}

class HelloKotlin_21 {

    class A {
        fun methodA() {
            println("A method")
        }

        override fun toString(): String {
            return "A toString"
        }
    }

    class B {
        override fun toString(): String {
            return "B toString"
        }

        fun methodB() {
            println("B method")
        }

        /**
         * 在B中给A扩展一个hello方法,这个扩展的方法只能在B中使用
         *
         * 1.B类为分发接收者(dispatch receiver)
         * 2.A类为扩展接收者(extension receiver)
         *
         * 这个方法中可以使用A类的成员方法,也可以使用B类的成员方法
         */
        fun A.hello() {

            methodA()
            methodB()
        }

        fun world(a: A) {
            a.hello()
        }

        fun A.output() {
            /**
             * A和B中都有toString方法的时候, 看结论3, 最后调用的将是扩展接收者中的(A类)toString方法
             */
            // 默认情况看结论3, 输出 A toString
            println(toString())

            //调用B类中的toString方法, 输出:B toString
            println(this@B.toString())

            //调用A类中的toString方法, 输出:A toString
            println(this@output.toString())
        }

        fun test() {
            A().output()
        }
    }
}