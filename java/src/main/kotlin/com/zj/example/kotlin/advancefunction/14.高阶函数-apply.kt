package com.zj.example.kotlin.advancefunction

/**
 * apply
 * CreateTime: 17/9/29  16:58
 * @author 郑炯
 */


fun main(vararg args: String) {
    var e = ApplyExample()

    /**
     * apply源码:
     * public inline fun <T> T.apply(block: T.() -> Unit): T { block(); return this }
     *
     * 查看源码得知, apply传入的lambda表达式是一个T类型变量的扩展函数,
     * 也就是e.findPerson()得到对象的扩展函数, 所以在扩展函数的作用域当中,
     * this就是当前的对象, this可以省略不写,就是现在的效果,
     * apply最后会返回调用的对象(var p), 如果不想接收可以不要
     */
    var p = e.findPerson()?.apply { ->
        println(this.name)
        println(name)//this可以省略不写

        this.work()
        work()
    }

}

class ApplyExample {

    fun findPerson(): Person? {
        return null
    }

    data class Person(val name: String, val age: Int) {
        fun work() {
            println("$name work")
        }
    }

}