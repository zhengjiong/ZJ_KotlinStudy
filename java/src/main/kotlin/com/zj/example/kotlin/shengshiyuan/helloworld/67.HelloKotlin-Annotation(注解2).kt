package com.zj.example.kotlin.shengshiyuan.helloworld

import kotlin.reflect.KClass

/**
 * Created by zhengjiong
 * date: 2018/10/3 15:24
 */

// 注解也可以拥有自己的构造方法,并且构造方法也可以接收参数

/**
 * 注解构造方法所允许的参数类型:
 * 1.与java原生类型所对应的类型(Int,Long...)
 * 2.字符串:String
 * 3.class (MyClass::class)
 * 4.枚举: enums
 * 5.其他的注解
 * 6.上述类型的数组类型
 */

/**
 * Kotlin的注解参数是不允许为可空类型的,因为JVM不支持存储以null的形式存储注解属性值的.
 */


annotation class MyAnnotation2(val str: String)


@MyAnnotation2("zj")
class HelloKotlin671

/**
 * 1.
 * 如果某个注解被用做其他注解的参数,那么其名字就不需要以@字符开头(比如下面的MyAnnotation3的第二个参数)
 */
annotation class MyAnnotation3(val str: String, val annotation2: MyAnnotation2)

@MyAnnotation3("a", MyAnnotation2("zj"))
class HelloKotlin672

annotation class MyAnnotation4(val args1: KClass<*>, val args2: KClass<out Any>)

/**
 * 2.KClass
 * 如果需要将某个class作为注解的参数, 那么请使用kotlin class(KClass),
 * Kotlin编译器会自动将其转换为Java Class,
 * 这样java代码就可以正常看到注解与参数了.
 * 如:MyAnnotation4
 */
@MyAnnotation4(String::class, Int::class)
class HelloKotlin673


// 3.注解使用处目标 (use-site target):
/**
 * 在对类的属性或者是主构造方法的参数声明注解时, 会存在多个Java元素都可以通过对应的
 * kotlin元素生成出来,因此在所生成的Java字节码中, 就会存在多个可能的位置来生成相应的注解.
 * 若想精确指定如何来生成注解,那么可以使用注解的使用处目标方式来实现!
 */

//注释掉是为了下面更好的理解use_site target, 不加target,就相当于所有目标都能使用
//@Target(AnnotationTarget.FIELD)
@Retention(AnnotationRetention.SOURCE)
@MustBeDocumented
annotation class FieldAnnotation1

//注释掉是为了下面更好的理解use_site target, 不加target,就相当于所有目标都能使用
//@Target(AnnotationTarget.PROPERTY_GETTER)
@Retention(AnnotationRetention.SOURCE)
@MustBeDocumented
annotation class GetAnnotation1

//注释掉是为了下面更好的理解use_site target, 不加target,就相当于所有目标都能使用
//@Target(AnnotationTarget.CONSTRUCTOR)
@Retention(AnnotationRetention.SOURCE)
@MustBeDocumented
annotation class ConstructorAnnotation1

/**
 * @field:FieldAnnotation1这个注解是用于修饰args1这个属性本身:Java Field,
 * @get:GetAnnotation1这个注解是用于修饰args2的get方法      :Java getter
 * @param:ConstructorAnnotation1是用于修饰构造方法的参数    :Java构造方法参数
 */
class HelloKotlin674(
        @field:FieldAnnotation1 val args1: String,
        @get:GetAnnotation1 val args2: String,
        @param:ConstructorAnnotation1 val args3: String
)