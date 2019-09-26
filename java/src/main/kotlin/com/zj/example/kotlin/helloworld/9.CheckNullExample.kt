package com.zj.example.kotlin.helloworld

/**
 *
 * CreateTime: 17/9/6  14:52
 * @author 郑炯
 */


fun main(args: Array<String>?) {
    var arraysA: Array<Any>? = arrayOf(1, 2, 3)
    var arraysB: Array<Any>? = arrayOf(1, 2, 3)

    //输出null
    println(arraysA?.size)
    //当arraysA为空会输出null, 不为空直接输出arraysA
    println(arraysA ?: "is null")


    checkNull(null)
    checkNull2(null)

    var a: String? = null
    var b: String? = null

    //val length = a.length  //这样编译不能通过, 因为a可能为空,所以要加?
    /**
     * a如果是null, 赋值0给length, a如果不为null,length=a.length, 这样length就不可能为null, 这样length后面就可以不用加?
     * length后面没有加?, 所以length不能为null, ?.是判断a不为null时, 赋值为a.length, ?:用于当a为null时候赋值为0
     */
    val length: Int = a?.length ?: 0
    println("length=$length")

    /**
     * 和上面不同的地方是 length2 后面加了?, 代表 length2 可以为null,
     * 将打印出length2=null
     */
    var length2: Int? = b?.length
    println("length2=$length2")
}

fun checkNull(args: String?) {
    println("--start--")
    args?.let {
        println("这一行代码将会再args不为null的时候才执行")
    }

    println("--end--")
}


fun checkNull2(args: String?) {
    if (args == null) {
        println("$args == null")
    } else {
        println("$args != null")
    }

}
