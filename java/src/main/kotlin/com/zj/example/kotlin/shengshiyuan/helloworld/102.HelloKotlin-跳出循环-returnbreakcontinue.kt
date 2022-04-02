package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 *
 * CreateTime: 2019/1/3  09:04
 * @author 郑炯
 */

fun main(args: Array<String>) {
    val demo = `HelloKotlin-跳出循环-returnbreakcontinue`()
    //demo.test1()
    demo.test2()
    //demo.test2Error()
    //demo.test2Error2()
    //demo.test3()
    //demo.test4()
    //demo.test5()
}

class `HelloKotlin-跳出循环-returnbreakcontinue` {

    /**
     * 输出:
     * 当前值为 0，使用continue 继续下一次循环
     * 当前值为 1，使用continue 继续下一次循环
     * 当前值为 2， 使用break标签 跳出循环
     */
    fun test1() {
        for (x in 0..10) {
            if (x == 2) {
                println("当前值为 $x， 使用break标签 跳出循环")
                break
            } else {
                println("当前值为 $x，使用continue 继续下一次循环")
                continue
            }
        }
    }

    /**
     * 输出:
     * 当外层值为 0 内层值为0，使用continue跳出内部循环 继续下一次外部循环
     * 当外层值为 1 内层值为1，使用continue跳出内部循环 继续下一次外部循环
     * 当外层值为 2 内层值为2，使用continue跳出内部循环 继续下一次外部循环
     * 当外层值为 3 内层值为3，使用break 跳出外层循环,结束整个方法
     */
    fun test2() {
        //loop@写在下面和写在这里是一样的
        loop@ for (j in 0..5) {
            for (i in j..5) {
                if (i == 3 && j == 3) {
                    println("当外层值为 $j 内层值为$i，使用break 跳出外层循环,结束整个方法")
                    break@loop
                } else {
                    println("当外层值为 $j 内层值为$i，使用continue跳出内部循环 继续下一次外部循环")
                    //这样相当于是break掉内部的for循环
                    continue@loop
                }
            }
        }
    }

    /**
     * 输出:
     * 当外层值为 0 内层值为0，使用continue 继续下一次循环
     * 当外层值为 1 内层值为0，使用continue 继续下一次循环
     * 当外层值为 2 内层值为0，使用continue 继续下一次循环
     * 当外层值为 5 内层值为0，使用continue 继续下一次循环
     */
    fun test2Error() {
        loop@
        for (j in 0..2) {
            for (i in 0..2) {
                println("当外层值为 $j 内层值为$i，使用continue 继续下一次循环")

                //这样相当于是break掉内部的for循环
                continue@loop
            }
        }
    }

    /**
     * 输出:
     * 当外层值为 0 内层值为0，使用continue 继续下一次循环
     */
    fun test2Error2() {
        loop@
        for (j in 0..2) {
            for (i in 0..2) {
                println("当外层值为 $j 内层值为$i，使用continue 继续下一次循环")

                //这样相当于是直接break掉外部的for循环
                break@loop
            }
        }
    }

    /**
     * 输出:
     * 当外层值为 0 内层值为0，使用continue 继续下一次循环
     * 当外层值为 0 内层值为1，使用continue 继续下一次循环
     * 当外层值为 0 内层值为2，使用continue 继续下一次循环
     * ---
     * 当外层值为 1 内层值为1，使用break 跳出循环
     * ---
     * 当外层值为 2 内层值为2，使用continue 继续下一次循环
     * ---
     */
    fun test3() {
        for (j in 0..2) {//如果把loop@写在这个地方,和写在下面是一样的
            loop@//loop@写在这里和写在下面的for前面是一样的:loop@ for (i in j..2)
            for (i in j..2) {
                if (i == 1 && j == 1) {
                    println("当外层值为 $j 内层值为$i，使用break 跳出循环")
                    break@loop
                } else {
                    println("当外层值为 $j 内层值为$i，使用continue 继续下一次循环")
                    continue@loop
                }
            }
            println("---")
        }
    }

    /**
     * 一个不带标签的 return 语句 总是在用 fun 关键字声明的函数中返回。
     *
     * 输出:
     * ---
     * 当外层值为 1 内层值为1，return 直接返回
     * return作用在for循环中的时候不管加不加标签都会直接返回整个函数,
     */
    fun test4() {
        loop1@
        for (j in 0..2) {

            for (i in 0..2) {
                if (i == 1 && j == 1) {
                    println("当外层值为 $j 内层值为$i，return 直接返回")

                    //这里的return相当于是直接break掉外层的for循环
                    /**
                     * kotlin1.5版本已经不能编译通过,1.3才能编译通过,
                     * 留作纪念,2022年04月03日01:29:59
                     */
                    //return@loop1

                    return
                }
            }
            println("---")
        }
    }

}