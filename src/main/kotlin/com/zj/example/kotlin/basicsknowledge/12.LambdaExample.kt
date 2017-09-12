package com.zj.example.kotlin.basicsknowledge

/**
 * Created by zhengjiong
 * date: 2017/9/12 21:39
 */

fun main(args: Array<String>){
    var example = LambdaExample2()
    example.test1{i1, i2 ->
        println("$i1 + $i2 = ${i1 + i2}")
    }
}

class LambdaExample2 {

    fun test1(action: (Int, Int) -> Unit) {
        action.invoke(1, 2)
    }
}