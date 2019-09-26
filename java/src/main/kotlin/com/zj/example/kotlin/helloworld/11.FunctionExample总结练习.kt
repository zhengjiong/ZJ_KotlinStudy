package com.zj.example.kotlin.helloworld

/**
 *
 * CreateTime: 17/9/6  15:55
 * @author 郑炯
 */

fun main(args: Array<String>) {

    val firstName = "Zheng"
    val lastName: String = "Jiong"

    //println(checkName(null))

    var name = getName(firstName, null)
    //var name2 = getName(null, lastName)
    println(name)
    //println(name2)
}

fun checkName(name: String?): String {
    /**
     * 如果name为null(只能是null空字符串不能判断)会返回unknow,
     * name值为不为空就直接返回name
     */
    return name ?: "unknow"
}

fun hasEmpty(vararg strArray: String?): Boolean {
    for (str in strArray) {
        //如果str为空会返回true
        str ?: return true
    }

    return false
}

fun getName(firstName: String?, lastName: String? = "unknow"): String {
    if (hasEmpty(firstName, lastName)) {
        firstName?.let {
            //return "unknow $lastName"
            //return getName(firstName)
            //return getName(firstName, checkName(lastName))
            return@getName "$firstName ${checkName(lastName)}"//这种写法目前还不能理解
        }
        lastName?.let {
            return getName("${checkName(firstName)} $lastName")
        }
    }
    return "$firstName $lastName"
}