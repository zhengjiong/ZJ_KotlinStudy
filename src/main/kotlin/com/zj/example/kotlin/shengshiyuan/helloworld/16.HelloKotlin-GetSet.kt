package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 * Created by zhengjiong
 * date: 2017/12/3 21:26
 */

/*
    var propertyName: propertyType = initializer
        getter()...
        setter()...

     backing field 是支撑字段, 是真正存储值的目标, 只能在属性的访问器(get,set)中使用
     backing property 是支撑属性
 */
fun main(args: Array<String>) {

    val person = HelloKotlin16_GetSet.ThePerson("shanghai", "zhangsan")
    println(person.age)

    println(person.address)

    person.address = "tianjin"
    println(person.address)

    println(person.name)
    person.name = "lisi"
    println(person.name)

    println(person.sexName)//男
    person.sex = 1
    println(person.sexName)//女

}

class HelloKotlin16_GetSet {

    class ThePerson(address: String, name: String) {
        val age: Int
            get() = 20

        var address: String = address
            get() {
                println("address get invoke")
                return field
            }
            set(value) {
                println("address set invoke")
                field = value
            }

        //会默认生成set,和set方法, 默认生成的如下(注释掉的)
        var name: String = name
            /*get() {
                return field
            }
            set(value) {
                field = value
            }*/

        //这个sex就是backing property 是支撑属性
        var sex :Int = 0

        val sexName: String
            get() {
                if (sex == 0) {
                    return "男"
                } else {
                    return "女"
                }
            }
        /*var sexName2: String
            get() {
                if (sex == 0) {
                    return "男"
                } else {
                    return "女"
                }
            }*/


        private var name2: String = name
            private set//如果只想修改可见性不想修改实现,可以这样写
            private get
    }

}