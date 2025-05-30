package com.zj.kotlin

import android.os.Bundle
import android.support.v7.app.AppCompatActivity

/**
 * CreateTime:2025/5/30 17:31
 * @author zhengjiong
 */
class SecondActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)
        println("onCreate")
    }

    override fun onSaveInstanceState(outState: Bundle?) {
        super.onSaveInstanceState(outState)
        println("onSaveInstanceState")
    }

}