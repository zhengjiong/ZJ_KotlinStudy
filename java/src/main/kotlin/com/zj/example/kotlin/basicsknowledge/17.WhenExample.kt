package com.zj.example.kotlin.basicsknowledge

/**
 *
 * CreateTime: 17/9/13  14:50
 * @author 郑炯
 */


fun main(args: Array<String>) {
    var o = WhenExample()
    o.test1()
    o.test2()
}

class WhenExample {

    /**
     * 传统用法
     */
    var test1 = fun() {
        var x: Any = "5"
        when (x) {
            convertString(x) -> println("convertString")//表达convertString(x)执行的结果和x相等
            is String -> println("x is String")
            is Int-> println("x is Int")
            1 -> println("x = 1")//如果进入了上面的is Int将不会再进入这一行
            is Int, 1 -> println("is int && x=1")//如果想要两个条件可以用逗号隔开
            in 1..10 -> println("in 1..10")
            !in 1..10 -> println("in 1..10")
            else -> {
                println("else")
            }
        }
    }

    fun convertString(value: Any): String {
        return value.toString()
    }

    /**
     *
     * test2用匿名函数来写, 没有参数和返回值省略掉了fun()
     * when作为表达式来使用,作为表达式来使用必须要写else(和if一样)
     *
     * 输出:
     * x is string
     */
    var test2 = {
        var a: Any = "a"
        var x = when (a) {
            is String -> "x is string"
            else -> {
                "else"
            }
        }
        println(x)

        //when后面也可以不加(a)
        var y = when{
            a is String -> "y is string"
            else -> {
                "else"
            }
        }
    }
}