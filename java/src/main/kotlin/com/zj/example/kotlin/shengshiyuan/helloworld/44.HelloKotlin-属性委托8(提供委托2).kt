package com.zj.example.kotlin.shengshiyuan.helloworld

import kotlin.properties.ReadOnlyProperty
import kotlin.reflect.KProperty

/**
 *
 * CreateTime: 18/3/21  10:22
 * @author 郑炯
 */


/*
    7.提供委托:
    通过定义 provideDelegate 操作符，可以扩展创建属性实现所委托对象的逻辑。 如果 by 右侧所使用的对象将 provideDelegate 定义为成员或扩展函数，那么会调用该函数来 创建属性委托实例。
    provideDelegate 的一个可能的使用场景是在创建属性时（而不仅在其 getter 或 setter 中）检查属性一致性。
    例如，如果要在绑定之前检查属性名称，可以这样写：
 */



/*
    使用实例:
    如果要在绑定之前检查属性名称可以下面这样:
 */
class ResourceID {
    val imageId: String = "101"
    val textId: String = "102"
}

class ResourceLoader(id: ResourceID) {
    val d: ResourceID = id

    /**
     * 方法名必须是provideDelegate,参数和ReadOnlyProperty中的getValue一样
     *
     * 如果要在绑定之前检查属性名称可以下面这样:
     */
    operator fun provideDelegate(thisRef: MyUI, property: KProperty<*>): ReadOnlyProperty<MyUI, String> {
        if (checkProperty(thisRef, property.name)) {
            return DellImpl(d)
        } else {
            throw Exception("Error ${property.name}")
        }
    }

    private fun checkProperty(thisRef: MyUI, name: String): Boolean {
        return name == "image" || name == "text"
    }
}

class DellImpl(d: ResourceID) : ReadOnlyProperty<MyUI, String> {
    val id: ResourceID = d
    override fun getValue(thisRef: MyUI, property: KProperty<*>): String {
        return if (property.name == "image")
            property.name + "  " + id.imageId
        else
            property.name + "  " + id.textId
    }
}

fun bindResource(id: ResourceID): ResourceLoader {
    var res = ResourceLoader(id);
    return res
}


class MyUI {
    val image by bindResource(ResourceID())
    val text by bindResource(ResourceID())
    val image2 by DellImpl(ResourceID())
}

fun main(args: Array<String>) {
    try {
        val ui = MyUI()

        /**
         * 输出:
         * image  101
         * text  102
         */
        println(ui.image)
        println(ui.text)
        println(ui.image2)
    } catch (e: Exception) {
        println(e.message)
    }
}


