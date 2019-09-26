package com.zj.example.kotlin.dsl

import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

/**
 * Created by zhengjiong
 * date: 2017/10/1 19:07
 */
class MapDelegate(val map: MutableMap<String, String>) : ReadWriteProperty<Any, String> {
    override fun setValue(thisRef: Any, property: KProperty<*>, value: String) {
        map[property.name] = value
    }

    override fun getValue(thisRef: Any, property: KProperty<*>): String {
        return map[property.name] ?: ""
    }

}