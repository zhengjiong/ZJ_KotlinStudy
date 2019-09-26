package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 * Created by zhengjiong
 * date: 2017/12/24 16:43
 */

//泛型(generics), 表示变量类型的参数化

fun main(args: Array<String>) {
    //按照之前java的写法需要加<String>
    var obj1 = HelloKotlin24.MyGeneric<String>("hello")

    //kotlin可以根据传入的参数自动推导出类型, 所以可以不用加<String>
    var obj2 = HelloKotlin24.MyGeneric("hello")

}

class HelloKotlin24 {
    class MyGeneric<T>(t: T){
        var variable: T = t
    }
}