package com.example.myfirstandroidproject

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_constraints)
        println("my_test : MainActivity.onCreate()")
    }

    override fun onStart() {
        super.onStart()
        println("my_test : MainActivity.onStart()")
    }

    override fun onResume() {
        super.onResume()
        println("my_test : MainActivity.onResume()")
    }

    override fun onPause() {
        super.onPause()
        println("my_test : MainActivity.onPause()")
    }

    override fun onStop() {
        super.onStop()
        println("my_test : MainActivity.onStop()")
    }

    override fun onDestroy() {
        super.onDestroy()
        println("my_test : MainActivity.onDestroy()")
    }

    override fun onRestart() {
        println("my_test : MainActivity.onRestart()")
        super.onRestart()
    }
}