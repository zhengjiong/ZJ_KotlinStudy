package com.zj.example.kotlin.javamixture.正则

import java.util.regex.Pattern

/**
 * Created by zhengjiong
 * date: 2017/10/3 11:23
 */

fun main(args: Array<String>) {
    KotlinMatch().test1()
    KotlinMatch().test2()
}

class KotlinMatch {

    /**
     * 使用java的方式来写正则
     */
    fun test1(){
        val source = "Hello, This my phone number: 028-84516732"
        val pattern = """(\d{3}-\d{8})"""
        val matcher = Pattern.compile(pattern).matcher(source)

        while (matcher.find()) {
            println(matcher.group())
        }
    }

    /**
     * 用kotlin的方式
     */
    fun test2(){
        val source = "Hello, This my phone number: 028-84516732"
        val pattern = "(\\d{3}-\\d{8})"

        Regex(pattern).findAll(source).toList().flatMap (MatchResult::groupValues).forEach(::println)
    }
}