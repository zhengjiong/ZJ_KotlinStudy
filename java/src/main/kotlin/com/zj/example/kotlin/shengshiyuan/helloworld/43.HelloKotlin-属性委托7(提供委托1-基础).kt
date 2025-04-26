package com.zj.example.kotlin.shengshiyuan.helloworld

import kotlin.properties.ReadOnlyProperty
import kotlin.reflect.KProperty

/**
 * Kotlin提供委托.jpeg
 *
 * CreateTime: 18/4/18  09:41
 * @author 郑炯
 */

/**
 * Kotlin提供委托.jpeg
 *
 * 提供委托 (providing a delegate)
 *
 * 通过定义provideDelegate operator, 我们可以扩展委托的创建逻辑过程。如果对象定义了
 * provideDelegate方法, 那么该方法就会被调用来创建属性委托实例。
 */

fun main(vararg ags: String) {
    val people = HelloKotlin_属性委托7.People()
    println(people.age)
    println(people.address)
}

class HelloKotlin_属性委托7 {

    class People {
        val age by PeopleLauncher()
        val address by PeopleLauncher()
        val age2 by AgeDelegate2()
        val age3 by AgeDelegate3()
    }

    class PeopleLauncher {
        /**
         * 方法名必须是provideDelegate,参数和ReadOnlyProperty中的getValue一样
         *
         * 通过provideDelegate方法来判断到底使用哪个委托, 或者这里也可以加一些验证属性或者值的方法, 看44.HelloKotlin-属性委托8
         */
        operator fun provideDelegate(thisRef: People, property: KProperty<*>): ReadOnlyProperty<People, *> {
            when (property.name) {
                "age" -> {
                    return AgeDelegate()
                }
                "address" -> {
                    return AddressDelegate()
                }
                else -> {
                    throw Exception("不支持该属性")
                }
            }

        }
    }

    class AgeDelegate : ReadOnlyProperty<People, Int> {
        override fun getValue(thisRef: People, property: KProperty<*>): Int {
            return 30;
        }

    }

    class AgeDelegate2 {
        var value: Int = 99

        operator fun getValue(people: People, property: KProperty<*>): Any {
            return value
        }
    }

    class AgeDelegate3 {
        var value: Int = 0
            get() {
                return 39
            }
        //底部使用扩展方法实现getValue
    }

    class AddressDelegate : ReadOnlyProperty<People, String> {
        override fun getValue(thisRef: People, property: KProperty<*>): String {
            return "锦江区";
        }

    }
}

private operator fun HelloKotlin_属性委托7.AgeDelegate3.getValue(people: HelloKotlin_属性委托7.People, property: KProperty<*>): Any {
    return value
}
