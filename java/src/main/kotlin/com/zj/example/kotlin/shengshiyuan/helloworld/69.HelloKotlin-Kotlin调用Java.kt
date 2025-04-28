package com.zj.example.kotlin.shengshiyuan.helloworld

import com.zj.example.kotlin.shengshiyuan.helloworld.java.KPerson
import com.zj.example.kotlin.shengshiyuan.helloworld.java.Person

/**
 * Kotlin平台类型的介绍.jpeg
 * 
 * Created by zhengjiong
 * date: 2018/10/4 15:59
 */

fun main(args: Array<String>) {
    /**
     * 在Java中, 所有应用都可能为null, 然而在kotlin中, 对null是有着严格的检查与限制的, 这就使得某个来自于Java的应用在kotlin中
     * 变得不再适合; 基于这个原因, 在kotlin中,将来自于Java的声明类型成为平台类型(Platform Types)。
     *
     * 对于这种类型(平台类型)来说, Kotlin的null检查就会得到一定的缓和,变得不再那么严格了。这样就使得空安全的语义变得与Java一致。
     *
     * 当我们调用平台类型引用的方法时, kotlin就不会在编译期间施加空安全的检查,使得编译可以正常通过;但是在运行期间可能会抛出异常,
     * 因为平台类型引用值可能为null.
     */
    //下面是使用Java的Person类
    val p1 = Person("name1")

    val item = p1

    val s1: String? = item.name  //允许
    /**
     * 如果我们使用了不可空类型,编译器会在赋值时生成一个断言,这会防止kotlin的不可空变量持有null值;同样,这一点也适用于kotlin
     * 方法参数传递, 我们在将一个平台类型值传递给方法的一个不可空参数时,也会产生一个断言.
     *
     * 总体来说,kotlin会竭尽所能防止null的赋值蔓延到程序的其他地方, 而是在发生问题之处就立刻通过断言来解决.
     */
    val s2: String = item.name   //允许,不过在运行期name如果为null就会报错
    println(s2)
    println("----------------")
    //下面是使用Kotlin的KPerson类
    val p2 = KPerson("name2")

    val item2 = p2

    val ss1: String? = item2.name  //允许
    //val ss2: String = item2.name   //不允许,编译器会报错,因为item2.name是可空类型

    println("----------------")
}