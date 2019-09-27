package com.zj.example.kotlin.renwuxian.generics.kotlin

/**
 *
 * CreateTime:2019-09-27  17:09
 * @author zhengjiong
 * @version 1.0
 */


class Monster<T> where T : Animal, T : Food {

}

class Alien {
    fun <K : Animal> kill1(k: K) {

    }

    fun <K> kill2(k: K) where K : Animal, K : Food {

    }

}

interface Food

interface Animal


