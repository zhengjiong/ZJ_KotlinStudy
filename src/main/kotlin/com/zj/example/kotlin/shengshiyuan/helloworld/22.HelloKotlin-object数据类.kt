package com.zj.example.kotlin.shengshiyuan.helloworld

import kotlin.jvm.internal.Intrinsics

/**
 * Created by zhengjiong
 * date: 2017/12/21 20:48
 */

/**
 * 数据类需要满足如下要求:
 *  1.主构造方法至少要有一个参数
 *  2.所有的主构造方法参数都需要被标记为val或var
 *  3.数据类不能是抽象的、open的、sealed的(密封类)、以及inner的(内部类, 指声明了inner的非静态内部类, 没有声明inner是可以成为数据类的)
 *
 *
 * 对于数据类,编译器会自动生成如下内容:
 *  1.equals/hashCode对
 *  2.toString方法
 *  3.针对属性的componentN(1,2,3)方法,并且是按照属性的声明顺序来生成的
 *  4.copy方法
 *
 *
 * 关于数据类成员的继承要点:
 *  1.如果数据类中显示定义了equals,hashCode或是toString方法,或是在数据类的父类中将这些
 * 方法声明为了final,那么这些方法就不会再生成,转而使用已有的。
 *  2.如果父类拥有componetN方法, 并且是open的以及返回兼容的类型,那么编译器就会在数据类
 * 中生成相应的componentN方法,并且重写父类的这些方法;如果父类中的这些方法由于不兼容
 * 的签名或是被定义为final的,那么编译器就会报错.
 *  3.在数据类中显式提供componentN方法以及copy方法实现是不允许的(是和生成的copy一模一样的参数和返回类型).
 *
 *
 * 解构声明:
 *  var (name, age, address) = person
 *  1.在主构造方法中有多少个参数,就会依次生成对应的component1,component2,component3...方法,
 *  这些方法返回的就是对应字段的值, componentN方法就是用来实现解构声明的.(解构就是把对象分解了)
 *
 *
 * 因为数据类至少要有一个参数, 所以不会生成无参的构造方法.
 * 怎么生成无参构造方法:
 * 在jvm平台上,如果生成的类需要拥有无参构造方法, 那么就需要为所有属性指定默认的值.
 */

fun main(args: Array<String>) {
    var person = HelloKotlin21Object.Person("zhangsan", 20, "beijing")
    println(person)

    var person2 = person.copy(address = "hangzhou")
    println(person2)

    println(person.component1())//输出第1个参数的值
    println(person.component2())//输出第2个参数的值
    println(person.component3())//输出第3个参数的值

    /**
     * 解构对象:把person对象分解了
     * 这样定义就会把person这个对象中的component1赋值给name,component2赋值给age, component3赋值给address,
     */
    var (name, age, address) = person

    println("$name, $age, $address")


    HelloKotlin21Object.Person1()
}

class HelloKotlin21Object {
    data class Person(val name: String, val age: Int, var address: String) {
        //会报错, 不能在数据类中显示提供copy方法(和生成的copy一模一样的参数和返回类型)
        /*fun copy(name: String, age: Int, address: String): Person {
            return Person(name, age, address)
        }*/
    }

    //提供默认值,就会生成两个构造方法, 一个带3个参数的, 一个不带参数的
    data class Person1(val name: String = "", var age: Int = 0, var address: String = "")

    //这样是会报错的, 声明成为内部类就不能再使用数据类,不加inner的静态内部类是可以成为数据类的
    //data inner class Person2(val name: String)
}

