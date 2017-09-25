package com.zj.example.kotlin.helloworld

/**
 *
 * CreateTime: 17/9/6  10:40
 * @author 郑炯
 */

private val x = 10
private val y = 10

fun main(args: Array<String>) {

    //如果x在区间(1,Y)内，则打印OK
    /**
     * 如果用1..y,则代表[1, y] 包含y, 如果x=10,将会打印OK
     * 如果用1 until y,则代表[1, y) 不包含y, 如果x=10,将会打印NO
     */
    if (x in 1..y) {
        println("OK")//输出OK
    } else {
        println("NO")
    }
    if (x in 1 until y) {
        println("OK")
    } else {
        println("NO")//输出NO
    }

    //打印1到3
    for (x in 1..3) {
        print(x)//输出123
    }
    println("\n----------------")

    //打印1到2
    for (x in 1 until 3) {
        print(x)//输出12
    }

    println("\n----------------")

    var arrayA = arrayOf(2, 3, 4)//数组
    var listA = listOf(2, 3, 4)//集合

    //9不在数组当中, 将会输出out
    if (9 !in arrayA) {
        println("out")
    }

    //9不在集合中, 将会输出out
    if (9 !in listA) {
        println("out")
    }

    /**
     * 0..arrayA.size代表[0,3],
     * 所以除去0-3之外, 都会输出out
     */
    if (4 !in 0..arrayA.size) {
        println("out")
    }

    //输出234
    for (i in arrayA) {
        print(i)
    }
    println("\n----------------")

    //如果listA集合中包含2就会打印出yes
    if (2 in listA) {
        println("yes")
    }
}