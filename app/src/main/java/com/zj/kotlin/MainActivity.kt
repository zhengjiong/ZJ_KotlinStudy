package com.zj.kotlin

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

class MainViewModel : ViewModel() {
    var v2: String? = null
}

class MainViewModelSavedState(private val savedStateHandle: SavedStateHandle) : ViewModel() {
    private val _v3: MutableLiveData<String> = savedStateHandle.getLiveData("v3", "")
    val v3: MutableLiveData<String> = _v3

    var v4 = savedStateHandle.get<String?>("v4")
    var v5 = savedStateHandle.getStateFlow("v5", "")
    var v6 = savedStateHandle.get<String?>("v6")

    //属性代理
    var v9 by SavedStateLiveData(savedStateHandle, "v9", "")

    fun setV5Value(value: String) {
        savedStateHandle["v5"] = value
    }

    fun setV6Value(value: String) {
        savedStateHandle["v6"] = value
    }

    fun setV7Value(value: String) {
        savedStateHandle["v7"] = value
    }

    fun getV7Value(): String? {
        return savedStateHandle["v7"]
    }

    fun setV8Value(value: String?) {
        savedStateHandle["v8"] = value
    }

    fun getV8Value(): String? {
        return savedStateHandle.getLiveData<String?>("v8").value
    }
}


class SavedStateLiveData<T>(
    private val savedStateHandle: SavedStateHandle,
    private val key: String,
    private val defaultValue: T
) : ReadWriteProperty<Any, MutableLiveData<T>> {
    override fun getValue(thisRef: Any, property: KProperty<*>): MutableLiveData<T> {
        return savedStateHandle.getLiveData(key, defaultValue)
    }

    override fun setValue(thisRef: Any, property: KProperty<*>, value: MutableLiveData<T>) {
        //这里可以使用 savedStateHandle.set, 也可以使用savedStateHandle.getLiveData<T>(key).postValue(value.value)
        savedStateHandle.set(key, value.value)

        //savedStateHandle.getLiveData<T>(key).postValue(value.value)
    }
}

class MainActivity : AppCompatActivity() {
    var v1: String? = null
    val viewModel by viewModels<MainViewModel>()
    val viewModelSavedState by viewModels<MainViewModelSavedState>()

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btn).setOnClickListener {
            v1 = "v1"
            viewModel.v2 = "v2"
            viewModelSavedState.v3.value = "v3"
            viewModelSavedState.v4 = "v4"
            viewModelSavedState.setV5Value("v5")
            viewModelSavedState.setV6Value("v6")
            viewModelSavedState.setV7Value("v7")
            viewModelSavedState.setV8Value("v8")
            viewModelSavedState.v9.value = "v9"
            startActivity(Intent(this@MainActivity, SecondActivity::class.java))
            Runtime.getRuntime().gc()
        }

        println("main create v1=$v1, v2=${viewModel.v2}" +
                ", v3=${viewModelSavedState.v3.value}" +
                ", v4=${viewModelSavedState.v4}, v5=${viewModelSavedState.v5.value}" +
                ", v6=${viewModelSavedState.v6}, v7=${viewModelSavedState.getV7Value()}" +
                ", v8=${viewModelSavedState.getV8Value()} " +
                ", v9=${viewModelSavedState.v9.value}")
    }

    override fun onLowMemory() {
        super.onLowMemory()
        println("main onLowMemory")
    }

    override fun onStart() {
        super.onStart()
        println("main onStart")
    }

    override fun onResume() {
        super.onResume()
        println("main onResume v1=$v1, v2=${viewModel.v2}" +
                ", v3=${viewModelSavedState.v3.value}" +
                ", v4=${viewModelSavedState.v4}, v5=${viewModelSavedState.v5.value}" +
                ", v6=${viewModelSavedState.v6}, v7=${viewModelSavedState.getV7Value()}" +
                ", v8=${viewModelSavedState.getV8Value()}" +
                ", v9=${viewModelSavedState.v9.value}")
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
        println("main onRestart v1=$v1, v2=${viewModel.v2}" +
                ", v3=${viewModelSavedState.v3.value}" +
                ", v4=${viewModelSavedState.v4}, v5=${viewModelSavedState.v5.value}" +
                ", v6=${viewModelSavedState.v6}, v7=${viewModelSavedState.getV7Value()}" +
                ", v8=${viewModelSavedState.getV8Value()}" +
                ", v9=${viewModelSavedState.v9.value}")
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        println("main onSaveInstanceState")
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)
        println("main onRestoreInstanceState")
    }
}
