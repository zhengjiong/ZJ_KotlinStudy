package com.zj.example.kotlin.basicsknowledge

/**
 * Created by zhengjiong
 * date: 2017/9/11 21:38
 */

fun main(args: Array<String>) {
    var example = LambdaExample();
    example.test1()
    example.test2()
}

class LambdaExample{


    fun test2() {
        var args: Array<Int> = arrayOf(1, 2, 3)

        //1.原始写法
        args.forEach({ it ->
            println(it)
        })

        /**
         * 2.简写(第1步)
         * 如果参数最后一个是lambda表达式, {}可以提出来放在()的后面
         * 参数只有一个的话, 可以不写默认叫it
         */
        args.forEach() {
            println(it)
        }

        /**
         * 2.简写(第2步)
         * 如果参数没有可以省略到()
         */
        args.forEach {
            println(it)
        }


        /**
         * 3.简写(第3步)
         * 如过forEach的返回值和println()的参数类型一样可以用::
         * println传入的类型是any, forEach传过来的参数类型是T也就是上面args定义的
         * int型, 因为int是any的子类所以可以认为参数相同,从而可以使用reference::
         */
        args.forEach(::println)
    }

    fun test1() {
        println(sum2(1, 2))//3
        println(sum2.invoke(1, 2))//3

        /**
         * 输出:
         * 1 + 2 = 3
         * 3
         */
        println(sum3(1, 2))
    }

    fun sum1(arg1: Int, arg2: Int) = arg1 + arg2


    val sum2 = fun(args1: Int, args2: Int) = args1 + args2


    /**
     * (Int, Int) -> int
     */
    val sum3 = { args1: Int, args2: Int ->
        println("$args1 + $args2 = ${args1 + args2}")
        args1 + args2
    }

    /**
     * () -> Unit
     */
    val printlnHello = {
        println("hello")
    }

    var int2Long = fun(args: Int) = args.toLong()
}