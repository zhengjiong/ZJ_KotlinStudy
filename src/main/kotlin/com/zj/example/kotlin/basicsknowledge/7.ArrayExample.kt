package com.zj.example.kotlin.basicsknowledge

/**
 * Created by zhengjiong
 * date: 2017/9/11 21:33
 */

fun main(args: Array<String>) {

    var example = ArrayExample()

    println(example.arrayOfInt.size)

    for (x in example.arrayOfInt) {
        println(x)
    }

    println(example.arrayOfString[0])


    println(example.arrayOfChar.joinToString())//H, e, l, l, o, W, o, r, l, d

    println(example.arrayOfString.slice(0..2))//[我, 是, 郑]
}

class ArrayExample{
    var arrayOfInt: IntArray = intArrayOf(1, 2, 3)

    var arrayOfChar: CharArray = charArrayOf('H', 'e', 'l', 'l', 'o', 'W', 'o', 'r', 'l', 'd')

    var arrayOfString: Array<String> = arrayOf("我", "是", "郑", "炯")


}