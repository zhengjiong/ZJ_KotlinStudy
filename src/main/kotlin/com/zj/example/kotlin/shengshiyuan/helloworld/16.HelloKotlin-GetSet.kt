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
        var sex: Int = 0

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


    class Person2(val name: String) {
        //这样写kotlin会生成一个nameHash属性.
        val nameHash = name.hashCode()
    }

    class Person3(val name: String) {
        /**
         * 这个 nameHash1和getNameHash2 属性并没有初始化，只定义了一个 getter 方法。这个属性在编译之后就会消失，只留下一个 getNameHash1()和getNameHash2() 方法.
         *
         * 我们可以这样说：「nameHash 是一个没有幕后字段的属性」，它作为类属性只存在于 Kotlin 代码中，
         * 并没有一个真正的 JVM 类属性与之对应。怎么给 nameHash 添加一个幕后字段呢？Kotlin 并不允许我们手动添加，
         * 但会自动为满足条件的类属性添加幕后字段：

         * 使用默认 getter / setter 的属性，一定有幕后字段。对于 var 属性来说，只要 getter / setter
         * 中有一个使用默认实现，就会生成幕后字段；

         * 在自定义 getter / setter 中使用了 field 的属性，一定有幕后字段。这个 field 就是我们
         * 访问幕后字段的「关键字」，它与 Lambda 表达式中的 it 类似，并不是一个真正的关键字，
         * 只在特定的语句内有特殊的意思，在其他语句内都不是关键字。
         */
        //两种写法效果一样
        val nameHash1 get() = name.hashCode()
        val nameHash2: Int
            get() {
                return name.hashCode()
            }
    }

    class Person5(val name: String) {
        val nameHash = 1
            get() {
                //这里必须加field,不然会报错, 因为nameHash已经被赋值成了1, 所有就肯定有幕后字段, 要有幕后字段就必须使用field,因为使用了field才会生成幕后字段
                field
                return name.hashCode()
            }
    }

    class Person6(val sex: String, age: Int) {

        /**
         * 虽然我们为 age 属性自定义了 getter，但因为在 getter 中用了 field 关键字，
         * Kotlin 就会为我们生成一个 private final int age 属性作为幕后字段。
         * 这个幕后字段同时需要初始化，我们就用主构造函数中传入的 age 来初始化它。
         */

        //通过幕后字段实现了 age属性根据性别的不同行为。
        val age = age
            get() {
                return if ("女" == sex) {
                    (field * 0.8).toInt()
                } else {
                    field
                }
            }
    }

    /**
     *
    幕后属性大用处:

    很多时候，我们希望定义这样的属性：

    对外表现为 val 属性，只能读不能写；

    在类内部表现为 var 属性，也就是说只能在类内部改变它的值。
     */

    /**
     * size 是对外的 API，只读且非空，每次访问都被委托到访问 _size 属性上，
     * _size 属性在内部可以改动也可以为 null，给我们带来方便。
     * 在设计类属性时，可以通过幕后属性灵活地实现功能。
     */
    class Person7 {
        var _size: Int? = null
        val size: Int
            get() {
                if (_size == null) {
                    _size = 0
                    return _size!!
                } else {
                    return _size as Int
                }
            }
    }

}