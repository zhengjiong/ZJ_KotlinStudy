package com.zj.example.kotlin.basicsknowledge

/**
 *
 * CreateTime: 17/9/8  17:39
 * @author 郑炯
 */

/**
 * 必须要open才可以被继承, 不写默认是final
 */
private open class Animal2(open val name: String) {

}

/**
 *  这里name不能加val或者var, 不然会提示需要加override字段,
 *  因为加了val或者var就相当于给Cat2加了一个字段, 所以如果要
 *  重写父类的字段需要加override, (见Cat3)
 */
private class Cat2(name: String, val age: Int) : Animal2(name) {

}

/**
 * 如果子类没有主构造函数，那么每个次构造函数必须使用 super 关键字初始化其基类型，
 * 或委托给另一个构造函数做到这一点。 注意，在这种情况下，不同的次构造函数可以
 * 调用基类型的不同的构造函数：
 */
private class Cat2_1 : Animal2 {
    /**
     * 对于var的int,float等基本类型如果不想初始化,就必须在构造函数中初始化或者
     * 是在下面的次级构造函数中初始化(包含每一个次级构造函数),不然编译器会报错,
     * 或者加上get方法也是可以的(见Cat2_2)
     */
    var age: Int//下面有次级构造函数, 这里可以不用初始化

    /**
     * 对于非基本类型的var属性字段, 可以用lateinit
     */
    lateinit var color: String

    /*var height2: Int
        get() = 0//get() = height2不能这样写 是会报错的, 应该用field
        set(value) {
            println("set value=" + value)
            println("height2 = $height2")
            2
        }*/

    /**
     * 对于val的属性, 可以用by lazy来延迟初始化
     */
    val color2: String by lazy {
        ""
    }

    /**
     * 对于val的属性, 可以用by lazy来延迟初始化
     */
    val height: Int by lazy {
        1
    }

    /**
     * 对于val也可以使用get来初始化
     */
    val weight: Float
        get() = height * 0.5f


    constructor(name: String) : super(name) {
        this.age = 0
    }

    constructor(name: String, age: Int) : super(name) {
        this.age = age
    }
}



private class Cat2_2 : Animal2 {

    var age: Int
    lateinit var color: String

    constructor(name: String) : this(name, 0) {
        this.age = 0
    }

    constructor(name: String, age: Int) : super(name) {
        this.age = age
    }
}

//重写父类的字段需要加override, (见Cat3)
private class Cat3(override val name: String, val age: Int) : Animal2(name) {

}

private class Cat4(name: String) : Animal2(name) {
    /**
     * 因为是val所以不能使用lateinit,必须初始化值,或者使用by lazy(见Cat5), 或者重写get方法(见Cat6)
     */
    override val name: String = ""
}

private class Cat5(name: String) : Animal2(name) {
    //通过by lazy延迟设置name的值
    override val name: String by lazy {
        ""
    }
}

private class Cat6(name: String) : Animal2(name) {
    /**
     * 键盘输入override,然后选择name后, idea会自动生成get方法,
     * get方法有两种写法(方法2见Cat7)
     * 方法1:
     *
     */
    override val name: String
        /**
         * 如果只有一行代码,直接返回值, 可以直接使用=,
         */
        get() = super.name
}


private class Cat7(name: String) : Animal2(name) {
    /**
     * 方法2:
     */
    override val name: String
        get() {
            return ""
        }
}
