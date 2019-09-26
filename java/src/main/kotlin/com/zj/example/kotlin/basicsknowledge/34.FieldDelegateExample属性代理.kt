package com.zj.example.kotlin.basicsknowledge

import kotlin.reflect.KProperty

/**
 * 属性代理
 * Created by zhengjiong
 * date: 2017/9/17 20:40
 */


fun main(vararg args: String) {

    var d = FieldDelegateExample()

    /**
     * 输出:
     * Delegate1 getValue value=null property=y
     */
    println(d.y)

    /**
     * 输出:
     * Delegate1 getValue value=zzz property=z
     * zzz
     */
    d.z = "zzz"
    println(d.z)
}

class FieldDelegateExample {
    val x: String by lazy {
        "hello delegate"
    }

    //val只需要实现getValue
    val y: String by Delegate1()

    /**
     * var需要Delegate1实现setValue,getValue方法
     */
    var z: String by Delegate1()
}

/**
 * 代理者需要实现相应的setValue和getValue方法
 * val只需要实现getValue
 */
class Delegate1 {
    //这里名字可以不叫value, 但是下面必须用getValue和setValue并且加operator
    private var value: String? = null

    /**
     * thisRef就是FieldDelegateExample对象
     */
    operator fun getValue(thisRef: Any?, property: KProperty<*>): String {
        println("Delegate1 getValue value=" + value + " property=" + property.name)
        return value ?: ""
    }

    /**
     * 需要添加value:String参数
     */
    operator fun setValue(thisRef: Any?, property: KProperty<*>, value: String) {
        this.value = value
    }
}