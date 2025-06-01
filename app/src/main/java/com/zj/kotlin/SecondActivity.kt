package com.zj.kotlin

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

/**
 * CreateTime:2025/5/30 17:31
 * @author zhengjiong
 */
class SecondActivity : AppCompatActivity() {
    val map = hashMapOf<String, ByteArray>()

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)
        println("second onCreate")

        findViewById<Button>(R.id.btn).setOnClickListener {
            printMemoryStats()
            val byteArray = ByteArray(1024 * 1024 * 10)
            map[byteArray.hashCode().toString()] = byteArray
        }

        findViewById<Button>(R.id.btn2).setOnClickListener {
            startActivity(Intent(this@SecondActivity, SecondActivity::class.java))
        }
    }

    fun printMemoryStats() {
        val runtime = Runtime.getRuntime()
        val maxMemory = runtime.maxMemory() // 最大可用内存（堆上限）
        val allocatedMemory = runtime.totalMemory() // 当前已分配内存
        val freeMemory = runtime.freeMemory() // 剩余空闲内存
        val usedMemory = allocatedMemory - freeMemory // 实际使用内存

        println("Max memory: ${maxMemory / (1024 * 1024)} MB")
        println("Allocated memory: ${allocatedMemory / (1024 * 1024)} MB")
        println("Free memory: ${freeMemory / (1024 * 1024)} MB")
        println("Used memory: ${usedMemory / (1024 * 1024)} MB")
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        println("second onSaveInstanceState")
    }

    override fun onLowMemory() {
        super.onLowMemory()
        println("second onLowMemory")
    }
}