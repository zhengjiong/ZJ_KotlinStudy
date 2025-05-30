package com.zj.kotlin

import android.annotation.SuppressLint
import android.content.Intent
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button

class MainActivity : AppCompatActivity() {

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btn).setOnClickListener {
            startActivity(Intent(this@MainActivity, SecondActivity::class.java))
        }

        println("main onCreate")
    }

    override fun onStart() {
        super.onStart()
        println("main onStart")
    }

    override fun onResume() {
        super.onResume()
        println("main onResume")
    }

    override fun onPause() {
        super.onPause()
        println("main onPause")
    }

    override fun onStop() {
        super.onStop()
        println("main onStop")
    }

    override fun onRestart() {
        super.onRestart()
        println("main onRestart")
    }

    override fun onSaveInstanceState(outState: Bundle?) {
        super.onSaveInstanceState(outState)
        println("main onSaveInstanceState")
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle?) {
        super.onRestoreInstanceState(savedInstanceState)
        println("main onRestoreInstanceState")
    }
}
