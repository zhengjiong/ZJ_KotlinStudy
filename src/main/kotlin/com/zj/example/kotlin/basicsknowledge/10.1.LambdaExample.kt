package com.zj.example.kotlin.basicsknowledge

/**
 *
 * CreateTime: 17/9/12  18:20
 * @author 郑炯
 */


fun main(args: Array<String>){
    var example = LambdaExample2()
    example.test1{i1, i2 ->
        println("$i1 + $i2 = ${i1 + i2}")
    }
}

class LambdaExample2 {

    /**
     * action参数为一个lambda表达式
     */
    fun test1(action: (Int, Int) -> Unit) {
        action.invoke(1, 2)
    }
}