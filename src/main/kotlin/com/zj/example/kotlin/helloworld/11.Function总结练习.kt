package com.zj.example.kotlin.helloworld

/**
 *
 * CreateTime: 17/9/6  15:55
 * @author 郑炯
 */

fun main(args: Array<String>){

    val firstName = "Jiong"
    val lastName: String = "Zheng"

    //println(checkName(null))


}

fun checkName(name: String?) : String{
    /**
     * 如果name为null(只能是null空字符串不能判断)会返回unknow,
     * name值为不为空就直接返回name
     */
    return name ?: "unknow"
}

fun hasEmpty(vararg strArray: String?): Boolean{
    for (str in strArray) {
        //如果str为空会返回true
        str ?: return true
    }

    return false
}

