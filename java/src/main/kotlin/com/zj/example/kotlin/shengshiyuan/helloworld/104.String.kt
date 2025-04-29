package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 *
 * CreateTime: 2019/1/21  09:37
 * @author 郑炯
 */

fun main(args: Array<String>) {
    val demo = Demo104()
    demo.test1()
}

class Demo104 {

    /*
    创建字符串有两种方式：两种内存区域（pool,heap）

    1，" " 引号创建的字符串在字符串池中

    2，new，new创建字符串时首先查看池中是否有相同值的字符串，如果有，则拷贝一份到堆中，然后返回堆中的地址；
    如果池中没有，则在堆中创建一份，然后返回堆中的地址（注意，此时不需要从堆中复制到池中，否则，
    将使得堆中的字符串永远是池中的子集，导致浪费池的空间）！

    3.另外，对字符串进行赋值时，如果右操作数含有一个或一个以上的字符串引用时，
    则在堆中再建立一个字符串对象，返回引用；如String s=str1+ "blog";
     */
    fun test1() {
        val str1 = "z"
        val str2 = "j"

        val str3 = str1 + str2
        val str4 = "z" + "j"        //"z" + "j"会直接被编译成"zj"
        val str5 = str1 + "j"

        println(str3 == "zj")           //true

        //kotlin中===才是比较内存地址, str3是在堆中创建的,所以和右边字符串池的对象不相等
        println(str3 === "zj")          //false

        println(str3.equals("zj"))      //true

        //"z" + "j"会直接被编译成"zj"
        //str4会被直接编译成"zj", 所以它是在字符串池中,右边也是这样,所以内存地址相等
        println(str4 === ("z" + "j"))   //true


        //"z" + "j"会直接被编译成"zj",str5是在堆中创建的,所以不相等
        println(str5 === ("z" + "j"))   //false
        println(str5 === "zj")          //false
    }
}