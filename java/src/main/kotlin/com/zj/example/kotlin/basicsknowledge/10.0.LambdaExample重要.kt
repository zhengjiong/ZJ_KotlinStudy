package com.zj.example.kotlin.basicsknowledge


/**
 * Created by zhengjiong
 * date: 2017/9/11 21:38
 */

fun main(args: Array<String>) {
    var example = LambdaExample();
    //example.test1()
    //example.test2()

    example.test3()
}

class LambdaExample {

    fun test3() {
        /**
         * 打印出匿名函数的类型
         * 输出:
         * Function2
         */
        println(sum2)

        /**
         * 自己总结:
         * ::就是使用函数的引用
         * ::println就是使用函数println的引用, 相当于就是把函数当做参数来传递
         *
         * 打印有名的函数不能像打印匿名函数那样必须要加::, 相当于是使用函数的引用
         * 打印出sum1方法的类型
         * 输出:
         * function sum1 (Kotlin reflection is not available)
         * 这样是不能打印出方法的类型的,所以只能根据自己猜测方法类型, 比如后面两个println
         */
        println(this::sum1)//有名字的方法这样是不能打印出方法的类型的
        println(this::sum1 is (args1: Int, args2: Int) -> Int)//true
        println(this::sum1 is Function2<*, *, *>)//true
    }

    fun test2() {
        var args: Array<Int> = arrayOf(1, 2, 3)

        /**
         * 1.把lambda表达式当成参数传入的完整写法
         */
        args.forEach({ it: Int ->
            println(it)
        })

        /**
         * 2.lambda表达式简写(第1步)
         * 如果最后一个参数是lambda表达式, {}可以提出来放在()的后面
         *
         */
        args.forEach() { it: Int ->
            println(it)
        }

        /**
         * 3.简写(第3步)
         * 如果除lambda表达式之外没有其他参数可以省略掉()
         * 参数只有一个的话, 可以不写默认叫it
         */
        args.forEach {
            println(it)
        }


        /**
         * 3.简写(第3步)
         * 如果forEach给lambda传入的参数类型和println()的方法类型一样可以用::
         * forEach传入的lambda表达式的类型是: (T) -> Unit
         * println的方法类型是(Any) -> Unit,
         * 所以可以用reference::写法
         *
         * 自己总结:
         * ::就是使用函数的引用
         * ::println就是使用函数println的引用, 相当于就是把函数当做参数来传递
         */
        args.forEach(::println)
        val aaa  = Array<Int>::forEach
        val function1: Array<Int>.(action: (Int) -> Unit) -> Unit = aaa
        val function2: (arr: Array<Int>, action: (Int) -> Unit) -> Unit = aaa
        aaa(args, ::println)

        val bbb  = args::forEach
        val bFunction1: (action: (Int) -> Unit) -> Unit = bbb
        bbb(::println)

        args.forEach { element ->
            customPrintln(element)
        }
        args.forEach {
            customPrintln(it)
        }

        /**
         * 从这里可以看出就算是参数相同, 方法的类型不同也是不能用reference::的
         * forEach传入的方法类型是(T) -> Unit,
         * customPrintln的类型是(Int) -> String
         */
        //args.forEach (this::customPrintln)


    }

    fun customPrintln(message: Int): String {
        println(message)
        return message.toString()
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

    //函数
    fun sum1(arg1: Int, arg2: Int) = arg1 + arg2

    //匿名函数
    val sum2 = fun(args1: Int, args2: Int) = args1 + args2

    /**
     * lambda表达式写法
     * (Int, Int) -> int
     */
    val sum3 = { args1: Int, args2: Int ->
        println("$args1 + $args2 = ${args1 + args2}")
        args1 + args2
    }

    /**
     * 匿名函数
     */
    val printHello1 = fun(){
        println("hello2")
    }

    /**
     * () -> Unit
     * 匿名函数(没有参数,并且没有返回值可以省略掉fun())
     */
    val printHello2 = {
        println("hello")
    }



    //匿名函数
    var int2Long = fun(args: Int) = args.toLong()

    //lambda表达式写法
    var int2LongLambda = { args: Int ->
        args.toLong()
    }
}